import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.Applet;
public class dice extends Applet implements ActionListener
{
    JLabel pic;
    public void init ()
    {
	resize (300, 200);

	pic = new JLabel (createImageIcon ("dice1.gif"));
	add (pic);
	JButton roll = new JButton ("Roll!");
	roll.addActionListener (this);
	roll.setActionCommand ("roll");
	add (roll);
    }


    public void actionPerformed (ActionEvent e)
    {
	int n = (int) (Math.random () * 6) + 1;
	if (n == 1)
	    pic.setIcon (createImageIcon ("dice1.gif"));
	else if (n == 2)
	    pic.setIcon (createImageIcon ("dice2.gif"));
	else if (n == 3)
	    pic.setIcon (createImageIcon ("dice3.gif"));
	else if (n == 4)
	    pic.setIcon (createImageIcon ("dice4.gif"));
	else if (n == 5)
	    pic.setIcon (createImageIcon ("dice5.gif"));
	else
	    pic.setIcon (createImageIcon ("dice6.gif"));

    }


    protected static ImageIcon createImageIcon (String path)
    {
	java.net.URL imgURL = dice.class.getResource (path);
	if (imgURL != null)
	{
	    return new ImageIcon (imgURL);
	}


	else
	{
	    System.err.println ("Couldn't find file: " + path);
	    return null;
	}
    }
}
