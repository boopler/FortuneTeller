import javax.swing.*;

public class FortuneTellerViewer
{
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
            FortuneTellerFrame frame = new FortuneTellerFrame();
            frame.setTitle("Fortune Teller");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
