package myform;


import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class myform extends Frame implements ActionListener {

    final String URL = "jdbc:mysql://localhost:3306/adform";
    final String USER = "root";
    final String PASS = "Sandip@25";

    Connection conn = null;
    PreparedStatement preparedStatement = null;

    TextField t1, t2, t3, tEmail, tMobile;
    TextArea ta1;
    Checkbox r1, r2;
    Checkbox c1, c2, c3, c4;

    Scrollbar hScroll;
    Label lScrollValue;

    public myform() {
        super("My Admission Form");

        setSize(500, 900);
        setLayout(null);

        Label l1, l2, l3, l4, l5, l6, lEmail, lMobile;

        CheckboxGroup cbg = new CheckboxGroup();
        Button submit = new Button("Submit");

        r1 = new Checkbox("Male", cbg, true);
        r2 = new Checkbox("Female", cbg, false);

        c1 = new Checkbox("Java");
        c2 = new Checkbox("Python");
        c3 = new Checkbox("C");
        c4 = new Checkbox("C++");

        l1 = new Label("First Name");
        l2 = new Label("Middle Name");
        l3 = new Label("Last Name");
        lEmail = new Label("Email");
        lMobile = new Label("Mobile No");
        l4 = new Label("Gender");
        l5 = new Label("Address");
        l6 = new Label("Select Programming Language");

        t1 = new TextField();
        t2 = new TextField();
        t3 = new TextField();
        tEmail = new TextField();
        tMobile = new TextField();

        ta1 = new TextArea();


        l1.setBounds(30, 50, 80, 20);
        t1.setBounds(120, 50, 300, 25);

        l2.setBounds(30, 90, 80, 20);
        t2.setBounds(120, 90, 300, 25);

        l3.setBounds(30, 130, 80, 20);
        t3.setBounds(120, 130, 300, 25);

        lEmail.setBounds(30, 170, 80, 20);
        tEmail.setBounds(120, 170, 300, 25);

        lMobile.setBounds(30, 210, 80, 20);
        tMobile.setBounds(120, 210, 300, 25);

        l4.setBounds(30, 250, 80, 20);
        r1.setBounds(120, 250, 80, 25);
        r2.setBounds(210, 250, 100, 25);

        l5.setBounds(30, 290, 80, 20);
        ta1.setBounds(120, 290, 300, 120);



        hScroll = new Scrollbar(Scrollbar.HORIZONTAL, 0, 5, 0, 105);
        hScroll.setBounds(120, 430, 300, 20);

        lScrollValue = new Label("Value: 0");
        lScrollValue.setBounds(120, 455, 100, 20);

        hScroll.addAdjustmentListener(new AdjustmentListener() {
            public void adjustmentValueChanged(AdjustmentEvent ae) {
                lScrollValue.setText("Value: " + hScroll.getValue());
            }
        });

        l6.setBounds(30, 500, 250, 20);
        c1.setBounds(30, 530, 80, 20);
        c2.setBounds(130, 530, 80, 20);
        c3.setBounds(230, 530, 80, 20);
        c4.setBounds(330, 530, 80, 20);

        submit.setBounds(150, 600, 100, 30);


        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(t3);
        add(lEmail); add(tEmail);
        add(lMobile); add(tMobile);

        add(l4); add(r1); add(r2);
        add(l5); add(ta1);

        add(hScroll);
        add(lScrollValue);

        add(l6);
        add(c1); add(c2); add(c3); add(c4);

        add(submit);

        submit.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new myform();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        System.out.println("First Name: " + t1.getText());
        System.out.println("Middle Name: " + t2.getText());
        System.out.println("Last Name: " + t3.getText());
        System.out.println("Email: " + tEmail.getText());
        System.out.println("Mobile: " + tMobile.getText());
        System.out.println("Gender: " + (r1.getState() ? "Male" : "Female"));
        System.out.println("Address: " + ta1.getText());

        System.out.println("Scrollbar Value: " + hScroll.getValue());

        String langs = "";
        if (c1.getState()) langs += "Java ";
        if (c2.getState()) langs += "Python ";
        if (c3.getState()) langs += "C ";
        if (c4.getState()) langs += "C++ ";

        System.out.println("Languages Known: " + langs);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASS);

            String sql = "INSERT INTO form (first_name, middle_name, last_name, email, mobile, gender, address, language) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            preparedStatement = conn.prepareStatement(sql);

            preparedStatement.setString(1, t1.getText());
            preparedStatement.setString(2, t2.getText());
            preparedStatement.setString(3, t3.getText());
            preparedStatement.setString(4, tEmail.getText());
            preparedStatement.setString(5, tMobile.getText());
            preparedStatement.setString(6, (r1.getState() ? "Male" : "Female"));
            preparedStatement.setString(7, ta1.getText());
            preparedStatement.setString(8, langs);

            int rows = preparedStatement.executeUpdate();

            if (rows > 0)
                System.out.println("Record inserted successfully!");
            else
                System.out.println("Failed to insert record.");

        } catch (Exception ex) {
            System.err.println(ex);
        }
    }
}
