import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Lab05_04 {
    public static void main(String[] args) {

        //สร้าง Frame
        JFrame frame = new JFrame("Program with JTextArea");
        frame.setSize(400,300);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //สร้าง TextArea
        JTextArea textArea = new JTextArea(8,30);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        //ใส่ ScrollBar
        JScrollPane scrollPane = new JScrollPane(textArea);

        //สร้างปุ่ม
        JButton showButton = new JButton("Show message");
        JButton saveButton = new JButton("Save");

        //ปุ่ม Show message
        showButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String text = textArea.getText();

                JOptionPane.showMessageDialog(frame, text, "Your message", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        //ปุ่ม Save
        saveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    FileWriter writer = new FileWriter("D:\\message.txt");

                    writer.write(textArea.getText());
                    writer.close();

                    JOptionPane.showMessageDialog(frame, "Data has been saved", "Save", JOptionPane.INFORMATION_MESSAGE);

                } catch (IOException ex) {

                    JOptionPane.showMessageDialog(frame, "Unable to save", "Error", JOptionPane.ERROR_MESSAGE);
                }
        }
        });

        //Panel สำหรับปุ่ม
        JPanel panel = new JPanel();
        panel.add(showButton);
        panel.add(saveButton);

        //จัด Layout
        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(panel, BorderLayout.SOUTH);

        //แสดงหน้าจ
        frame.setVisible(true);

    }
}
