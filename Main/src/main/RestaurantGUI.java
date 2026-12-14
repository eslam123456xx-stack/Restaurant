package main;

import javax.swing.*;   // مكتبة Swing: فيهاbotton والنوافذ والقوايم
import java.awt.*;      // فيها BorderLayout 
import java.util.ArrayList;

public class RestaurantGUI extends JFrame {

    // ========== البيانات ==========
    private Restaurant restaurant = new Restaurant();             
    private ArrayList<Table> tables = new ArrayList<>();          
    private ArrayList<Table> freeTables = new ArrayList<>();      
    private ArrayList<Order> activeOrders = new ArrayList<>();    

    // ========== العناصر اللي بتظهر على الشاشة ==========
    private JComboBox<String> tableBox = new JComboBox<>();       
    private JComboBox<String> orderBox = new JComboBox<>();       
    private DefaultListModel<String> menuModel = new DefaultListModel<>();  
    private JList<String> menuList = new JList<>(menuModel);      
    private JTextArea receiptArea = new JTextArea(10, 25);        // مربع عرض الفاتورة
    private JLabel statusLabel = new JLabel("Welcome! Choose a free table and press New Order.");  

    // ========== Constructor 
    public RestaurantGUI() {
        // إعدادات النافذة
        setTitle("Restaurant System");              
        setSize(700, 420);                          
        setDefaultCloseOperation(EXIT_ON_CLOSE);    
        setLayout(new BorderLayout(5, 5));          
        // بيانات تجريبية: منيو
        restaurant.addMenuItem(new Food("Burger", 50));
        restaurant.addMenuItem(new Food("Pizza", 80));
        restaurant.addMenuItem(new Drink("Orange Juice", 20));
        restaurant.addMenuItem(new Drink("Cola", 15));

        // بيانات تجريبية: 3 طاولات
        for (int i = 1; i <= 4; i++) {
            Table t = new Table(i);
            tables.add(t);            
            restaurant.addTable(t);   
        }

        // نملّى قائمة المنيو في الشاشة بوصف كل عنصر
        for (MenuItem item : restaurant.getMenu()) {
            menuModel.addElement(item.getDetails());
        }
        refreshTables();   

        // ----- الجزء العلوي: اختيار الطاولة والأوردر -----
        JButton newOrderBtn = new JButton("New Order");
        JPanel top = new JPanel();                          // JPanel = صندوق بنحط فيه عناصر
        top.add(new JLabel("Free table:"));                 // JLabel = نص ثابت
        top.add(tableBox);
        top.add(newOrderBtn);
        top.add(new JLabel("   Active orders:"));
        top.add(orderBox);
        add(top, BorderLayout.NORTH);                       // NORTH = فوق

        // ----- الجزء الشمال: المنيو وزرار الإضافة -----
        JButton addItemBtn = new JButton("Add Item");
        JPanel left = new JPanel(new BorderLayout());
        left.add(new JScrollPane(menuList), BorderLayout.CENTER);   // JScrollPane = بيضيف scroll
        left.add(addItemBtn, BorderLayout.SOUTH);
        add(left, BorderLayout.WEST);                       

        // ----- النص: الفاتورة -----
        receiptArea.setEditable(false);                     // المستخدم ميقدرش يكتب فيها
        add(new JScrollPane(receiptArea), BorderLayout.CENTER);

        // ----- الجزء السفلي: أزرار الدفع والرسائل -----
        JButton cashBtn = new JButton("Pay Cash");
        JButton cardBtn = new JButton("Pay Card");
        JPanel buttons = new JPanel();
        buttons.add(cashBtn);
        buttons.add(cardBtn);
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(buttons, BorderLayout.CENTER);           // أزرار الدفع في النص
        bottom.add(statusLabel, BorderLayout.SOUTH);        // الرسائل تحتهم
        add(bottom, BorderLayout.SOUTH);                    

        // ----- ربط الأزرار بالوظائف -----
        
        newOrderBtn.addActionListener(e -> newOrder());
        addItemBtn.addActionListener(e -> addItem());
        cashBtn.addActionListener(e -> pay(new CashPayment()));   
        cardBtn.addActionListener(e -> pay(new CardPayment()));   
        orderBox.addActionListener(e -> showSelectedReceipt());   //لما يلغي
    }

   
    private void showMessage(String message) {
        statusLabel.setText(message);
    }

    private void refreshTables() {
        tableBox.removeAllItems();   
        freeTables.clear();
        for (Table t : tables) {
            if (!t.isOccupied()) {                       
                freeTables.add(t);                       
                tableBox.addItem("Table " + t.getNumber());  
            }
        }
    }

    
    private void refreshOrders() {
        orderBox.removeAllItems();
        for (Order o : activeOrders) {
            orderBox.addItem("Table " + o.getTable().getNumber());
        }
        if (activeOrders.size() > 0) {
            orderBox.setSelectedIndex(activeOrders.size() - 1);   // نختار آخر أوردر
        }
        showSelectedReceipt();
    }

    // بترجّع الأوردر المختار في القائمة (أو null لو مفيش)
    private Order getSelectedOrder() {
        int index = orderBox.getSelectedIndex();   // رقم الاختيار (-1 لو مفيش)
        if (index < 0 || index >= activeOrders.size()) {
            return null;
        }
        return activeOrders.get(index);
    }

    // بتعرض فاتورة الأوردر المختار في مربع الفاتورة
    private void showSelectedReceipt() {
        Order order = getSelectedOrder();
        if (order == null) {
            receiptArea.setText("");                 // مفيش أوردر: نفضّي المربع
        } else {
            receiptArea.setText(order.getReceipt()); // وإلا نعرض فاتورته
        }
    }

    // ========== زرار New Order ==========
    private void newOrder() {
        // لو مفيش طاولة فاضية: الزبون ملوش مكان
        if (freeTables.isEmpty()) {
            showMessage("Sorry, there are no free tables!");
            return;
        }
        // نجيب الطاولة المختارة ونشغّلها
        Table table = freeTables.get(tableBox.getSelectedIndex());
        table.occupy();

        // ننشئ أوردر جديد للطاو ونخزنه في المطعم وفي الأوردرات المفتوحة
        Order order = new Order(table);
        restaurant.addOrder(order);
        activeOrders.add(order);

        // نحثدّ القوايم في الشاشة
        refreshTables();
        refreshOrders();
        showMessage("Order created for Table " + table.getNumber() + ". Now add items.");
    }

    // ========== زرار Add Item ==========
    private void addItem() {
        Order order = getSelectedOrder();
        if (order == null) {                         // مفيش أوردر مختار
            showMessage("Create a new order first.");
            return;
        }
        int index = menuList.getSelectedIndex();     // العنصر المختار من المنيو
        if (index < 0) {
            showMessage("Select an item from the menu.");
            return;
        }
        order.addItem(restaurant.getMenu().get(index));   // نضيفه للأوردر
        showSelectedReceipt();                            // نحدّث الفاتورة
        showMessage("Item added to Table " + order.getTable().getNumber() + ".");
    }

    // ========== أزرار الدفع ==========
    // Payment payment: ممكن يكون CashPayment أو CardPayment (Polymorphism)
    private void pay(Payment payment) {
        Order order = getSelectedOrder();
        if (order == null || order.getTotal() == 0) {     // مفيش حاجة تتدفع
            showMessage("Nothing to pay.");
            return;
        }
        double total = order.getTotal();
        payment.pay(total);              // كل نوع دفع بيتصرف بطريقته

        order.setStatus("PAID");         // الأوردر اتدفع
        order.getTable().free();         // الطاولة تفضى
        activeOrders.remove(order);      // نشيله من الأوردرات المفتوحة

        refreshTables();
        refreshOrders();
        showMessage("Table " + order.getTable().getNumber() + " paid " + total + " EGP. Thank you!");
    }

}
