
package bouncingtextapplet;

import java.applet.Applet;
import java.awt.Color;
import java.awt.Graphics;

/* <applet code="BouncingTextApplet.class" width="400" height="200">
    </applet> */

public class BouncingTextApplet extends Applet implements Runnable {
    private Thread animationThread;
    private String displayText = "Efrata Zewdu"; 
    private int xPosition = 0;
    private int speed = 5; 
    private boolean running = false;

    @Override
    public void init() {
        setSize(400, 200); 
        setBackground(Color.BLACK); 
    }

    @Override
    public void start() {
        if (animationThread == null) {
            animationThread = new Thread(this);
            running = true;
            animationThread.start();
        }
    }

    @Override
    public void stop() {
        running = false;
        animationThread = null;
    }

    @Override
    public void run() {
        while (running) {
            xPosition += speed;
           
            // Wrap text when it goes off the right edge
            if (xPosition > getWidth()) {
                xPosition = 0;
            }
           
            repaint();
          
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println("Animation interrupted: " + e.getMessage());
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        // Clear the background to avoid ghosting (critical for standalone run)
        g.setColor(Color.BLUE);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Draw the text
        g.setColor(Color.RED);
        g.drawString(displayText, xPosition, 100);
    }

   
    public static void main(String[] args) {
        BouncingTextApplet applet = new BouncingTextApplet();
        applet.init();

        // Create a simple AWT Frame (no Swing!)
        java.awt.Frame frame = new java.awt.Frame("Bouncing Text - Efrata Zewdu");
        frame.add(applet);
        frame.setSize(400, 200);
        frame.setVisible(true);

        applet.start();

        // Close window ? stop animation and exit
        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                applet.stop();
                System.exit(0);
            }
        });
    }
}