// Import Applet base class for creating Java applets
import java.applet.Applet;
// Import Graphics class for rendering shapes on the applet display area
import java.awt.Graphics;

// Applet subclass that draws a rectangle and an oval
public class ShapesApplet extends Applet {
    // Render the applet's visual content whenever it needs to be drawn or refreshed
    public void paint(Graphics g) {
        // Draw a rectangle outline at (50, 50) with width 150 and height 80
        g.drawRect(50, 50, 150, 80);
        // Draw an oval outline at (50, 160) with width 150 and height 80
        g.drawOval(50, 160, 150, 80);
    }
}
