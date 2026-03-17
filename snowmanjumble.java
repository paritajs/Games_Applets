import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.Applet;
public class snowmanjumble extends Applet implements ActionListener
{
    JTextField guess;
    public void init ()
    {
	resize (415, 500);
	setBackground (Color.red);
	JLabel pic = new JLabel (createImageIcon ("SnowmanJumble.jpg"));
	JLabel pmt = new JLabel ("Enter your guess here:");
	guess = new JTextField (5);
	JButton enter = new JButton ("Enter");
	enter.addActionListener (this);
	enter.setActionCommand ("enter");
	add (pic);
	add (pmt);
	add (guess);
	add (enter);
    }


    public void actionPerformed (ActionEvent e)
    {
	if (e.getActionCommand ().equals ("enter"))
	{
	    int value = Integer.parseInt (guess.getText ());
	    if (value == 16)
		showStatus ("You got it!");
	    else if (value >= 12 && value <= 22)
		showStatus ("Very close, try again.");
	    else
		showStatus ("Try reading the instructions.");
	}
    }


    protected static ImageIcon createImageIcon (String path)
    {
	java.net.URL imgURL = snowmanjumble.class.getResource (path);
	if (imgURL != null)
	    return new ImageIcon (imgURL);
	else
	    return null;
    }
}
