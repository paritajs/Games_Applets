//The word REPLACE should become the class name
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.Applet;
public class Welcome extends Applet implements ActionListener
{
    public void init ()
    {

	JLabel Welcome = new JLabel ("*****Welcome*****");
	JLabel Enter = new JLabel ("Please enter the following.");
	JLabel name = new JLabel ("Name:");
	JTextField n = new JTextField (9);
	JLabel age = new JLabel ("Age:");
	JTextField a = new JTextField (9);
	JLabel level = new JLabel ("Level");
	JTextField l = new JTextField (9);
	JButton done = new JButton ("Done!");
	add (Welcome);
	    add (Enter);
	    add (name);
	    add (n);
	    add (age);
	    add (a);
	    add (level);
	    add (l);
	    add (done);



	    resize (150, 170);
    }


    public void actionPerformed (ActionEvent e)
    {
    }


    protected static ImageIcon createImageIcon (String path)
    {
	java.net.URL imgURL = Welcome.class.getResource (path);
	if (imgURL != null)
	    return new ImageIcon (imgURL);
	else
	    return null;
    }
}
