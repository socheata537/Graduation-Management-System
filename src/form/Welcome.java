package form;

import cls.KeyValue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Welcome extends JFrame {

    private JLabel lblWelcome;
    private JLabel iconWelcome;
    private JLabel lblID;
    private JTextField txtID;
    private JLabel lblPosition;
    private JComboBox<KeyValue> cboPosition;
    private JButton btnNext;
    private JPanel MainPanel;

    private KeyValue[] items = {
            new KeyValue(0, ""),
            new KeyValue(1, "Admin"),
            new KeyValue(2, "Student")
    };

    public Welcome() {

        setTitle("Student Form");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(650, 300));
        setLocationRelativeTo(null);
        setContentPane(MainPanel);

        // MUST come after setContentPane
        initializedComboBox();
        txtID.setEditable(true);

        btnNext.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                compare(cboPosition);
                dispose();
            }
        });
    }

    private void initializedComboBox() {
        for (KeyValue kw : items) {
            cboPosition.addItem(kw);
        }
    }

    private static void setSelectedItemByKey(JComboBox<KeyValue> comboBox, int key) {

        for (int i = 0; i < comboBox.getItemCount(); i++) {
            KeyValue item = comboBox.getItemAt(i);
            if (item.getKey() == key) {
                comboBox.setSelectedItem(item);
                break;
            }
        }
    }

    private int getKeyFromSelectedItem(JComboBox<KeyValue> comboBox) {

        KeyValue selectedItem = (KeyValue) comboBox.getSelectedItem();
        return (selectedItem != null) ? selectedItem.getKey() : 0;
    }

    private void compare(JComboBox<KeyValue> comboBox) {
        KeyValue selectedItem = (KeyValue) comboBox.getSelectedItem();

        if (selectedItem != null && selectedItem.getKey() == 1) {
            CreateEvent createEvent = new CreateEvent();
            createEvent.setVisible(true);
            dispose();

        } else {

            LoginForm loginForm = new LoginForm();
            loginForm.setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Welcome welcome = new Welcome();
            welcome.setVisible(true);
        });
    }
}