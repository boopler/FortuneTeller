import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class FortuneTellerFrame extends JFrame
{
    private final JTextArea txtFortunes;
    private final JButton btnRead;
    private final JButton btnQuit;
    private final String[] fortunes =
            {
            "Luck is coming your way, watch out, he hits hard.",
            "Less people appreciate you than you know!",
            "Make the leap, your new life is at the bottom of this pit.",
            "You get what you give, keep giving til you're broke.",
            "Ideas flow on a full belly, make sure to overeat.",
            "You are NOT chopped liver!",
            "Someone will... DROP A MILLION DOLLARS ON YOUR LAP!",
            "Be the exception, because everyone thinks the world needs it.",
            "Bravery is blindness, never leave your comfort zone!",
            "Dream small, act big and stupid.",
            "Pay for tinder gold.",
            "You are going to become hyper aware of your clothes touching your skin!"
            };

    private int lastIndex = -1;
    private final Random rand = new Random();

    public FortuneTellerFrame()
    {
        setTitle("Fortune Teller");
        Font titleFont  = new Font("Serif", Font.BOLD, 36);
        Font buttonFont = new Font("SansSerif", Font.PLAIN, 20);
        Font textFont   = new Font("Monospaced", Font.PLAIN, 20);

            setLayout(new BorderLayout());

            JPanel top = new JPanel();
            ImageIcon icon = new ImageIcon("fortune.jpeg");
            JLabel lblTitle = new JLabel("Fortune Teller", icon, JLabel.CENTER);
            lblTitle.setFont(titleFont);
            lblTitle.setHorizontalTextPosition(JLabel.CENTER);
            lblTitle.setVerticalTextPosition(JLabel.BOTTOM);
            top.add(lblTitle);
            add(top, BorderLayout.NORTH);

            txtFortunes = new JTextArea(10, 40);
            txtFortunes.setEditable(false);
            txtFortunes.setFont(textFont);
            txtFortunes.setLineWrap(true);
            txtFortunes.setWrapStyleWord(true);
            JScrollPane scroller = new JScrollPane(txtFortunes);
            add(scroller, BorderLayout.CENTER);

            JPanel bottom = new JPanel();
            btnRead = new JButton("Read My Fortune!");
            btnRead.setFont(buttonFont);
            btnQuit = new JButton("Quit");
            btnQuit.setFont(buttonFont);
            bottom.add(btnRead);
            bottom.add(btnQuit);
            add(bottom, BorderLayout.SOUTH);

            btnRead.addActionListener(e -> showRandomFortune());
            btnQuit.addActionListener(e -> System.exit(0));

            Toolkit kit = Toolkit.getDefaultToolkit();
            Dimension screen = kit.getScreenSize();
            int screenWidth  = screen.width;
            int screenHeight = screen.height;

            setSize(screenWidth / 2, screenHeight / 2);
            setLocation(screenWidth / 4, screenHeight / 4);
    }

    private void showRandomFortune()
    {
        if (fortunes.length == 0) return;

        int idx = rand.nextInt(fortunes.length);
        if (lastIndex >= 0 && fortunes.length > 1)
        {
            while (idx == lastIndex)
                idx = rand.nextInt(fortunes.length);
        }

        txtFortunes.append(fortunes[idx] + "\n");
        lastIndex = idx;
    }
}
