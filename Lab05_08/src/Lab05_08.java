import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Lab05_08 {
    JFrame frame;
    JTextArea textArea;
    File currentFile = null;

    public Lab05_08() {
        //สร้างframe
        frame = new JFrame("Simple Text Editor");
        frame.setSize(600,400);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        //สร้างtextarea
        textArea = new JTextArea();
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        //menubar
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");

        JMenuItem itemNew = new JMenuItem("New");
        JMenuItem itemOpen = new JMenuItem("Open");
        JMenuItem itemSave = new JMenuItem("Save");
        JMenuItem itemSaveAs= new JMenuItem("Save As");
        JMenuItem itemExit = new JMenuItem("Exit");

        menuFile.add(itemNew);
        menuFile.add(itemOpen);
        menuFile.add(itemSave);
        menuFile.add(itemSaveAs);
        menuFile.addSeparator();
        menuFile.add(itemExit);

        menuBar.add(menuFile);
        frame.setJMenuBar(menuBar);

        //Action
        itemNew.addActionListener(e -> newFile());
        itemOpen.addActionListener(e -> openFile());
        itemSave.addActionListener(e -> savefile());
        itemSaveAs.addActionListener(e -> saveAsFile());
        itemExit.addActionListener(e -> System.exit(0));

        frame.setVisible(true);

    }

    //new
    void newFile() {
        textArea.setText("");
        currentFile = null;
        frame.setTitle("Simple Text Editor");
    }

    //Open
    void openFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(frame);

        if (result == JFileChooser.APPROVE_OPTION) {
            currentFile = chooser.getSelectedFile();
            try (BufferedReader br = new BufferedReader(new FileReader(currentFile))) {
                textArea.setText("");
                String line;
                while ((line = br.readLine()) != null) {
                    textArea.append(line + "\n");
                }
                frame.setTitle("Simple Text Editor -" + currentFile.getName());
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Cannot open file");
            }
        }
    }
    //save
    void savefile() {
        if (currentFile == null) {
            saveAsFile();
        } else {
            writeFile(currentFile);
        }
    }
    //save as
    void saveAsFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showSaveDialog(frame);

        if (result == JFileChooser.APPROVE_OPTION) {
            currentFile = chooser.getSelectedFile();
            writeFile(currentFile);
            frame.setTitle("Simple Text Editor-" + currentFile.getName());
        }
    }
    //write file
    void writeFile(File file) {
        try (PrintWriter writer = new PrintWriter(file)) {
            writer.write(textArea.getText());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Cannot save file");
        }
    }
    public static void main(String[] args) {
        new Lab05_08();
    }
}
