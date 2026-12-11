// Import Applet base class for creating Java applets
import java.applet.Applet;
// Import Graphics class for rendering text and shapes on the applet display area
import java.awt.Graphics;

// Applet subclass that displays a greeting message
public class MessageApplet extends Applet {
    // Render the applet's visual content whenever it needs to be drawn or refreshed
    public void paint(Graphics g) {
        // Draw the text "Hello Students" at horizontal position 50 and vertical position 50
        g.drawString("Hello Students", 50, 50);
    }
}
