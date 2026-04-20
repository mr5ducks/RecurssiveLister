import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
public class RecursiveLister extends JFrame
{
private JTextArea outputArea;
private JButton startButton;
private JButton quitButton;
public RecursiveLister()
{
setTitle("Recursive File Lister");
setSize(700,500);
setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
setLocationRelativeTo(null);
JLabel titleLabel = new JLabel("Recursive File Lister", SwingConstants.CENTER);
titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
outputArea = new JTextArea();
outputArea.setEditable(false);
JScrollPane scrollPane = new JScrollPane(outputArea);
startButton = new JButton("Start");
quitButton = new JButton("Quit");
JPanel buttonPanel = new JPanel();
buttonPanel.add(startButton);
buttonPanel.add(quitButton);
setLayout(new BorderLayout());
add(titleLabel, BorderLayout.NORTH);
add(scrollPane, BorderLayout.CENTER);
add(buttonPanel, BorderLayout.SOUTH);
startButton.addActionListener((ActionEvent e) ->
{
chooseDirectory();
});
quitButton.addActionListener((ActionEvent e) ->
{
System.exit(0);
});
setVisible(true);
}
private void chooseDirectory()
{
JFileChooser chooser = new JFileChooser();
chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
int result = chooser.showOpenDialog(this);
if(result == JFileChooser.APPROVE_OPTION)
{
File selectedDirectory = chooser.getSelectedFile();
outputArea.setText("");
outputArea.append("Listing files in:\n");
outputArea.append(selectedDirectory.getAbsolutePath() + "\n\n");
listFilesRecursive(selectedDirectory);
}
}
private void listFilesRecursive(File folder)
{
File[] files = folder.listFiles();
if(files != null)
{
for(File file : files)
{
outputArea.append(file.getAbsolutePath() + "\n");
if(file.isDirectory())
{
listFilesRecursive(file);
}
}
}
}
public static void main(String[] args)
{
SwingUtilities.invokeLater(() ->
{
new RecursiveLister();
});
}
}