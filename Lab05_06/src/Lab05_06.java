import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Lab05_06 {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Save File with menu");
        frame.setSize(500,400);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //TextArea + ScrollPane
        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);

        // สร้าง Menu Bar
        JMenuBar menuBar = new JMenuBar();

        // Menu File
        JMenu fileMenu = new JMenu("File");

        //เมนูย่อย save
        JMenuItem saveItem = new JMenuItem("Save");

        //เมนูย่อย exit
        JMenuItem exitItem = new JMenuItem("Exit");

        //Action save
        saveItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JFileChooser fileChooser = new JFileChooser();
                int result = fileChooser.showSaveDialog(frame);

                if (result == JFileChooser.APPROVE_OPTION) {
                    File file = fileChooser.getSelectedFile();

                    try {
                        PrintWriter writer = new PrintWriter(file);
                        writer.write(textArea.getText());
                        writer.close();

                        JOptionPane.showMessageDialog(frame, "Save file succesfully");
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, "Unable to dave file");
                    }
                }
            }
        });

        //Action exit
        exitItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        //เพิ่มเมนูย่อยเข้าเมนูfile
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        //เพิ่มเมนูfileเข้าmenubar
        menuBar.add(fileMenu);

        //ใส่menubarให้frame
        frame.setJMenuBar(menuBar);

        //Layout
        frame.setLayout(new BorderLayout());
        frame.add(scrollPane, BorderLayout.CENTER);

        frame.setVisible(true);
    }
}
