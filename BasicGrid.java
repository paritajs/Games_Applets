import javax.swing.*;
import java.applet.*;
import java.awt.event.*;
import java.awt.*;
public class BasicGrid extends Applet implements ActionListener
{
    int row = 6;
    int col = 7;
    int b[] [] = {{3, 0, 0, 3, 3, 3, 3},
	    {3, 6, 6, 6, 6, 1, 0},
	    {3, 6, 4, 4, 4, 1, 2},
	    {3, 6, 4, 5, 4, 1, 2},
	    {0, 6, 4, 4, 4, 1, 2},
	    {0, 1, 1, 1, 1, 1, 2}};
    JLabel pics[] = new JLabel [row * col];
    int sqDimension = 68;
    String picStart = "c";
    String picFileType = ".png";
    public void init ()
    {
	resize (500,420);
	setBackground (new Color (116, 179, 194));
	Panel grid = new Panel (new GridLayout (row, col));
	int m = 0;
	for (int i = 0 ; i < row ; i++)
	{
	    for (int j = 0 ; j < col ; j++)
	    {
		pics [m] = new JLabel (createImageIcon (picStart + b [i] [j] + picFileType));
		pics [m].setPreferredSize (new Dimension (sqDimension, sqDimension));
		grid.add (pics [m]);
		m++;
	    }
	}
	add (grid);
    }


    public void actionPerformed (ActionEvent e)
    {
    }


    protected static ImageIcon createImageIcon (String path)
    {
	java.net.URL imgURL = BasicGrid.class.getResource (path);
	if (imgURL != null)
	    return new ImageIcon (imgURL);
	else
	    return null;
    }
}
