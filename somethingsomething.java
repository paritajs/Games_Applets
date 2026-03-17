import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.applet.Applet;
public class somethingsomething extends Applet implements ActionListener
{
    JButton b1, b2, b3, b4, b5, b6, b7, b8;
    public void init ()
    {
	resize (350, 400);
	JLabel title = new JLabel ("The Something Something ");
	title.setFont (new Font ("Arial", Font.BOLD, 20));
	add (title);
	JLabel prompt = new JLabel ("Press the button to randomize a sentence.");
	add (prompt);
	b1 = new JButton ("The");
	b1.setBackground (Color.green);
	b1.setForeground (Color.blue);
	b1.setFont (new Font ("Arial", Font.BOLD, 33));
	b1.setPreferredSize (new Dimension (250, 38));
	b1.addActionListener (this);
	b1.setActionCommand ("1");
	add (b1);
	b2 = new JButton ("Beautiful");
	b2.setBackground (Color.black);
	b2.setForeground (Color.pink);
	b2.setFont (new Font ("Arial", Font.BOLD, 33));
	b2.setPreferredSize (new Dimension (250, 38));
	b2.addActionListener (this);
	b2.setActionCommand ("2");
	add (b2);
	b3 = new JButton ("Dragon");
	b3.setBackground (Color.pink);
	b3.setForeground (Color.blue);
	b3.setFont (new Font ("Arial", Font.BOLD, 33));
	b3.setPreferredSize (new Dimension (250, 38));
	b3.addActionListener (this);
	b3.setActionCommand ("3");
	add (b3);
	b4 = new JButton ("Crawled");
	b4.setBackground (Color.red);
	b4.setForeground (Color.yellow);
	b4.setFont (new Font ("Arial", Font.BOLD, 33));
	b4.setPreferredSize (new Dimension (250, 38));
	b4.addActionListener (this);
	b4.setActionCommand ("4");
	add (b4);
	b5 = new JButton ("From");
	b5.setBackground (Color.blue);
	b5.setForeground (Color.pink);
	b5.setFont (new Font ("Arial", Font.BOLD, 33));
	b5.setPreferredSize (new Dimension (250, 38));
	b5.addActionListener (this);
	b5.setActionCommand ("5");
	add (b5);
	b6 = new JButton ("The");
	b6.setBackground (Color.magenta);
	b6.setForeground (Color.green);
	b6.setFont (new Font ("Arial", Font.BOLD, 33));
	b6.setPreferredSize (new Dimension (250, 38));
	b6.addActionListener (this);
	b6.setActionCommand ("6");
	add (b6);
	b7 = new JButton ("Crooked");
	b7.setBackground (Color.yellow);
	b7.setForeground (Color.blue);
	b7.setFont (new Font ("Arial", Font.BOLD, 33));
	b7.setPreferredSize (new Dimension (250, 38));
	b7.addActionListener (this);
	b7.setActionCommand ("7");
	add (b7);
	b8 = new JButton ("Trunk");
	b8.setBackground (Color.green);
	b8.setForeground (Color.magenta);
	b8.setFont (new Font ("Arial", Font.BOLD, 33));
	b8.setPreferredSize (new Dimension (250, 38));
	b8.addActionListener (this);
	b8.setActionCommand ("8");
	add (b8);
    }


    public void actionPerformed (ActionEvent e)
    {
	if (e.getActionCommand ().equals ("1"))
	{
	    int r = (int) (Math.random () * 3);
	    if (r == 0)
		b1.setText ("The");
	    else if (r == 1)
		b1.setText ("A");
	    else
		b1.setText ("This");
	}
	if (e.getActionCommand ().equals ("2"))
	{
	    int r = (int) (Math.random () * 5);
	    if (r == 0)
		b2.setText ("Tall");
	    else if (r == 1)
		b2.setText ("Green");
	    else if (r == 2)
		b2.setText ("Silent");
	    else if (r == 3)
		b2.setText ("Old");
	    else
		b2.setText ("Expensive")
		    ;
	}
	if (e.getActionCommand ().equals ("3"))
	{
	    int r = (int) (Math.random () * 3);
	    if (r == 0)
		b3.setText ("Boy");
	    else if (r == 1)
		b3.setText ("Wheat");
	    else
		b3.setText ("Policy");
	}
    }


protected static ImageIcon createImageIcon (String path) 
{
    java.net.URL imgURL = somethingsomething.class.getResource (path);
    if (imgURL != null)
	return new ImageIcon (imgURL);
    else
	return null;
}
}
