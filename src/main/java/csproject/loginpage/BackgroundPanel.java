
package csproject.loginpage;

import javax.swing.*;
import javax.swing.*;
import java.awt.*;

public class BackgroundPanel extends JPanel {
    private Image bgImage;

    public BackgroundPanel(Image bgImage) {
        this.bgImage = bgImage;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgImage != null) {
            g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
}
}
}