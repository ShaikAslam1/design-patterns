package templatemethod;

import javax.swing.*;
import java.awt.*;

/*
We’re extending JFrame, which contains a
method update() that controls the algorithm
for updating the screen. We can hook into that
algorithm by overriding the paint() hook method.
 */
public class MyFrame extends JFrame {

    public MyFrame(String title) {
        super(title);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.setSize(300, 200);
        this.setVisible(true);
    }

    /*
    JFrame’s update algorithm calls paint(). By
    default, paint() draws nothing...it’s a hook.
    We’re overriding paint() and telling the
    JFrame to draw a message in the window.
     */
    @Override
    public void paint(Graphics graphics) {
        super.paint(graphics);
        String msg = "I rule!!";
        graphics.drawString(msg, 50, 50);
    }

    public static void main(String[] args) {
        MyFrame myFrame = new MyFrame("Design patterns");
    }
}
