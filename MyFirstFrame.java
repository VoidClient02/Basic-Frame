package za.ac.tut.ui;

import java.awt.Color;
import javax.swing.JFrame;
import static javax.swing.JFrame.setDefaultLookAndFeelDecorated;

public class MyFirstFrame extends JFrame{
    public MyFirstFrame(){
        //set the title
        setTitle("First GUI");
        //set the size 
        setSize(200, 250);
        //set the look amd deco
        setDefaultLookAndFeelDecorated(true);
        //set if the frame can be resized or not
        setResizable(true);
        //set if it should close the running app when closed or not
        setVisible(true);
        //set the background color
        setForeground(Color.BLUE);
        
    } 
}