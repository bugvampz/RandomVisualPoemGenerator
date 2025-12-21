import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.text.BadLocationException;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class TextFrame {

    public TextFrame() {
        JFrame jFrame = new JFrame();
        jFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JEditorPane editorPane = new JEditorPane();
        editorPane.setEditable(true);
        JScrollPane editorScrollPane = new JScrollPane(editorPane);
        editorScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        editorScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        editorScrollPane.setPreferredSize(new Dimension(500, 345));
        editorScrollPane.setMinimumSize(new Dimension(100, 100));

        jFrame.setContentPane(editorScrollPane);

        JMenuBar menuBar = new JMenuBar();
        menuBar.setOpaque(true);
        menuBar.setPreferredSize(new Dimension(500, 20));

        JMenu menu = new JMenu("File");
        menuBar.add(menu);

        JMenuItem menuItemNew = new JMenuItem("New");
        menuItemNew.addActionListener(e -> new TextFrame());
        menu.add(menuItemNew);

        JMenuItem menuItemAbout = new JMenuItem("About");
        menuItemAbout.addActionListener(e -> aboutText(jFrame));
        menu.add(menuItemAbout);

        JMenuItem menuItemSave = new JMenuItem("Save");
        menuItemSave.addActionListener(e -> {
            try {
                saveText(jFrame, editorPane);
            } catch (IOException | BadLocationException ex) {
                throw new RuntimeException(ex);
            }
        });
        menu.add(menuItemSave);

        JMenuItem menuItemExit = new JMenuItem("Exit");
        menuItemExit.addActionListener(e -> exitWindow(jFrame));
        menu.add(menuItemExit);

        JMenu createMenu = new JMenu("Create");
        menuBar.add(createMenu);

        JMenuItem menuItemRandom = new JMenuItem("Create Random");
        menuItemRandom.addActionListener(e -> createRandom());
        createMenu.add(menuItemRandom);

        JMenuItem menuItemStructured = new JMenuItem("Create Structured");
        menuItemRandom.addActionListener(e -> createStructured());
        createMenu.add(menuItemStructured);

        jFrame.setJMenuBar(menuBar);



        jFrame.pack();
        jFrame.setVisible(true);




    }

    private void aboutText(JFrame frame) {
        JOptionPane.showMessageDialog(
                frame,
                "A gift for my love!\n" +
                "Text editor that creates a word poem!\n" +
                "Two options - completely random + more structured\n" +
                "Created by Noah de Beus",
                "About :)",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    private String getContent(JEditorPane editor) throws BadLocationException {
        return editor.getText(0, editor.getText().getBytes().length);
    }

    private void saveText(JFrame frame, JEditorPane editor) throws IOException, BadLocationException {
        String filename;
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogType(JFileChooser.SAVE_DIALOG);
        fileChooser.setSelectedFile(new File("untitled.txt"));
        FileNameExtensionFilter restrict = new FileNameExtensionFilter(".txt", "txt");
        fileChooser.addChoosableFileFilter(restrict);
        int returnNum = fileChooser.showSaveDialog(frame);
        if (returnNum == JFileChooser.APPROVE_OPTION) {
            filename = fileChooser.getSelectedFile().toString();
            if (!filename.endsWith(".txt")) {
                filename += ".txt";
            }
            File file = new File(filename);
            FileWriter writer = new FileWriter(file.getAbsolutePath());
            writer.write(getContent(editor));
            writer.close();
        }
    }

    private void exitWindow(JFrame frame) {
        Object[] options = {"Confirm Exit and Continue", "Cancel Exit"};
        int n = JOptionPane.showOptionDialog(frame,
                "Careful - all windows will close and unsaved progress will be lost",
                "Exiting...",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);
        if (n == 0) {
            System.exit(0);
        }
    }



    private void createRandom() {

    }

    private void createStructured() {

    }

    public static void main (String args[]) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new TextFrame();
            }
        });
    }


}
