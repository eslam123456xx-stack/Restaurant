package main;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
//واجهه البرنامج
public class RestaurantGUI extends JFrame {

    private Restaurant restaurant = new Restaurant();

   
    private ArrayList<Table> tables = new ArrayList<>();

  
    private ArrayList<Table> freeTables = new ArrayList<>();

    
    private Order currentOrder = null;


    // عناصر الواجهة الرسوميه
    // قائمة منسدلة علشان نختار الترابيزة
    private JComboBox<String> tableBox = new JComboBox<>();

    // تخزين عناصر المنيو اللي هتظهر في القائمة
    private DefaultListModel<String> menuModel = new DefaultListModel<>();

    // عرض قائمة الأكل والمشروبات للمستخدم
    private JList<String> menuList = new JList<>(menuModel);

    // مساحة لعرض الفاتورة
    private JTextArea receiptArea = new JTextArea(10, 25);

    // عرض الرسائل للمستخدم داخل النافذة
    private JLabel statusLabel = new JLabel(
        "Welcome! Choose a table and press New Order."
    );


    // Constructor: بيشتغل أول ما نعمل كائن من الكلاس
    // ومسؤول عن تجهيز النافذة وإضافة البيانات والعناصر
    public RestaurantGUI() {

        // تحديد اسم النافذة
        setTitle("Restaurant System");

        // تحديد حجم النافذة (العرض والارتفاع)
        setSize(650, 400);

        // قفل البرنامج عند الضغط على علامة X
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // تقسيم النافذة إلى أجزاء
        setLayout(new BorderLayout(5, 5));


        // =================================
        // إضافة بيانات المطعم
        // =================================

        // إضافة الأكلات إلى المنيو مع تحديد السعر
        restaurant.addMenuItem(new Food("Burger", 50));
        restaurant.addMenuItem(new Food("Pizza", 80));

        // إضافة المشروبات إلى المنيو مع تحديد السعر
        restaurant.addMenuItem(new Drink("Orange Juice", 20));
        restaurant.addMenuItem(new Drink("Cola", 15));


        // إنشاء 3 ترابيزات وإضافتها إلى المطعم
        for (int i = 1; i <= 3; i++) {

            // إنشاء ترابيزة جديدة برقم i
            Table t = new Table(i);

            // إضافة الترابيزة إلى قائمة كل الترابيزات
            tables.add(t);

            // إضافة الترابيزة إلى بيانات المطعم
            restaurant.addTable(t);
        }


        // المرور على كل الأصناف الموجودة في المنيو
        for (MenuItem item : restaurant.getMenu()) {

            // إضافة تفاصيل كل صنف إلى القائمة اللي هتظهر للمستخدم
            menuModel.addElement(item.getDetails());
        }

        // تحديث قائمة الترابيزات الفاضية
        refreshTables();


        // =================================
        // الجزء العلوي: اختيار الترابيزة
        // =================================

        // إنشاء زر لبدء أوردر جديد
        JButton newOrderBtn = new JButton("New Order");

        // إنشاء Panel علشان نجمع فيه العناصر
        JPanel top = new JPanel();

        // إضافة عنوان اختيار الترابيزة
        top.add(new JLabel("Table:"));

        // إضافة القائمة المنسدلة لاختيار الترابيزة
        top.add(tableBox);

        // إضافة زر الأوردر الجديد
        top.add(newOrderBtn);

        // وضع الجزء ده أعلى النافذة
        add(top, BorderLayout.NORTH);


        // =================================
        // الجزء الأيسر: قائمة الطعام
        // =================================

        // إنشاء زر لإضافة صنف إلى الأوردر
        JButton addItemBtn = new JButton("Add Item");

        // إنشاء Panel خاص بقائمة الطعام
        JPanel left = new JPanel(new BorderLayout());

        // إضافة قائمة الطعام مع إمكانية التمرير
        left.add(new JScrollPane(menuList), BorderLayout.CENTER);

        // وضع زر إضافة الصنف أسفل القائمة
        left.add(addItemBtn, BorderLayout.SOUTH);

        // وضع قائمة الطعام في يسار النافذة
        add(left, BorderLayout.WEST);


        // =================================
        // الجزء الأوسط: الفاتورة
        // =================================

        // منع المستخدم من تعديل الفاتورة بنفسه
        receiptArea.setEditable(false);

        // عرض الفاتورة في منتصف النافذة
        add(new JScrollPane(receiptArea), BorderLayout.CENTER);


        // =================================
        // الجزء السفلي: الدفع والرسائل
        // =================================

        // إنشاء زر الدفع نقدًا
        JButton cashBtn = new JButton("Pay Cash");

        // إنشاء زر الدفع بالكارت
        JButton cardBtn = new JButton("Pay Card");

        // إنشاء Panel لتجميع أزرار الدفع
        JPanel buttons = new JPanel();

        // إضافة أزرار الدفع إلى الـ Panel
        buttons.add(cashBtn);
        buttons.add(cardBtn);

        // إنشاء Panel للجزء السفلي
        JPanel bottom = new JPanel(new BorderLayout());

        // وضع أزرار الدفع في منتصف الجزء السفلي
        bottom.add(buttons, BorderLayout.CENTER);

        // وضع الرسائل أسفل أزرار الدفع
        bottom.add(statusLabel, BorderLayout.SOUTH);

        // إضافة الجزء السفلي إلى النافذة
        add(bottom, BorderLayout.SOUTH);


        // =================================
        // ربط الأزرار بالوظائف
        // =================================

        // عند الضغط على New Order يتم إنشاء أوردر جديد
        newOrderBtn.addActionListener(e -> newOrder());

        // عند الضغط على Add Item يتم إضافة الصنف المختار
        addItemBtn.addActionListener(e -> addItem());

        // عند الضغط على Pay Cash يتم تنفيذ الدفع نقدًا
        cashBtn.addActionListener(e -> pay(new CashPayment()));

        // عند الضغط على Pay Card يتم تنفيذ الدفع بالكارت
        cardBtn.addActionListener(e -> pay(new CardPayment()));
    }


    // =================================
    // Method عرض الرسائل
    // =================================

    // الميثود دي بتعرض رسالة للمستخدم داخل النافذة
    // وبتستقبل نص الرسالة كـ Parameter
    private void showMessage(String message) {

        // تغيير النص الموجود في مكان الرسائل
        statusLabel.setText(message);
    }


    // =================================
    // Method تحديث الترابيزات
    // =================================

    // الميثود دي بتعرض الترابيزات الفاضية فقط
    private void refreshTables() {

        // مسح الترابيزات القديمة من القائمة المنسدلة
        tableBox.removeAllItems();

        // مسح القائمة القديمة للترابيزات الفاضية
        freeTables.clear();

        // المرور على كل ترابيزات المطعم
        for (Table t : tables) {

            // التأكد إن الترابيزة مش مشغولة
            if (!t.isOccupied()) {

                // إضافة الترابيزة إلى قائمة الترابيزات الفاضية
                freeTables.add(t);

                // عرض رقم الترابيزة في القائمة المنسدلة
                tableBox.addItem("Table " + t.getNumber());
            }
        }
    }


    // =================================
    // Method إنشاء أوردر جديد
    // =================================

    // الميثود دي مسؤولة عن إنشاء أوردر للترابيزة المختارة
    private void newOrder() {

        // التأكد إن مفيش أوردر شغال حاليًا
        if (currentOrder != null) {

            // إظهار رسالة للمستخدم إنه ينهي الأوردر الحالي الأول
            showMessage("Finish the current order first.");

            // إيقاف تنفيذ الميثود
            return;
        }

        // معرفة رقم الترابيزة اللي المستخدم اختارها
        int index = tableBox.getSelectedIndex();

        // التأكد إن المستخدم اختار ترابيزة
        if (index < 0) {

            // إظهار رسالة إن مفيش ترابيزات فاضية
            showMessage("No free table.");

            // إيقاف تنفيذ الميثود
            return;
        }

        // الحصول على الترابيزة المختارة من قائمة الترابيزات الفاضية
        Table table = freeTables.get(index);

        // تغيير حالة الترابيزة إلى مشغولة
        table.occupy();

        // إنشاء أوردر جديد وربطه بالترابيزة المختارة
        currentOrder = new Order(table);

        // إضافة الأوردر إلى قائمة أوردرات المطعم
        restaurant.addOrder(currentOrder);

        // عرض الفاتورة الخاصة بالأوردر الجديد
        receiptArea.setText(currentOrder.getReceipt());

        // تحديث قائمة الترابيزات بعد حجز الترابيزة
        refreshTables();
    }


    // =================================
    // Method إضافة صنف إلى الأوردر
    // =================================

    // الميثود دي بتضيف الأكل أو المشروبات إلى الأوردر الحالي
    private void addItem() {

        // التأكد إن فيه أوردر موجود
        if (currentOrder == null) {

            // إظهار رسالة تطلب إنشاء أوردر الأول
            showMessage("Create a new order first.");

            // إيقاف تنفيذ الميثود
            return;
        }

        // معرفة رقم الصنف اللي المستخدم اختاره من المنيو
        int index = menuList.getSelectedIndex();

        // التأكد إن المستخدم اختار صنف
        if (index < 0) {

            // إظهار رسالة تطلب اختيار صنف من المنيو
            showMessage("Select an item from the menu.");

            // إيقاف تنفيذ الميثود
            return;
        }

        // الحصول على الصنف المختار من المنيو وإضافته إلى الأوردر
        currentOrder.addItem(restaurant.getMenu().get(index));

        // تحديث الفاتورة بعد إضافة الصنف الجديد
        receiptArea.setText(currentOrder.getReceipt());
    }


    // =================================
    // Method الدفع
    // =================================

    // الميثود دي مسؤولة عن تنفيذ عملية الدفع
    // وبتستقبل نوع الدفع سواء كاش أو كارت
    private void pay(Payment payment) {

        // التأكد إن فيه أوردر وإن إجمالي الفاتورة مش بصفر
        if (currentOrder == null || currentOrder.getTotal() == 0) {

            // إظهار رسالة إنه مفيش حاجة محتاجة دفع
            showMessage("Nothing to pay.");

            // إيقاف تنفيذ الميثود
            return;
        }

        // حساب إجمالي سعر الأوردر
        double total = currentOrder.getTotal();

        // تنفيذ الدفع حسب نوع الدفع المختار
        payment.pay(total);

        // إظهار رسالة بتأكيد إتمام الدفع
        showMessage("Payment done: " + total + " EGP");

        // تغيير حالة الأوردر إلى مدفوع
        currentOrder.setStatus("PAID");

        // تحرير الترابيزة بعد انتهاء الدفع
        currentOrder.getTable().free();

        // إنهاء الأوردر الحالي
        currentOrder = null;

        // مسح الفاتورة القديمة
        receiptArea.setText("");

        // تحديث قائمة الترابيزات بعد الدفع
        refreshTables();
    }

}