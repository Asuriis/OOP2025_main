
import java.awt.GridBagConstraints;
import java.awt.Insets;

public class GBC extends GridBagConstraints{
    public GBC(int x, int y){
        gridx = x;
        gridy = y;
        insets = new Insets(5, 5, 5, 5);
    }

     public GBC span(int width, int height) {
        gridwidth = width;
        gridheight = height;
        return this;
    }

    public GBC weight(double x, double y) {
        weightx = x;
        weighty = y;
        return this;
    }

    public GBC fill(int fill) {
        this.fill = fill;
        return this;
    }

     public GBC anchor(int anchor) {
        this.anchor = anchor;
        return this;
    }
}