package model;

import java.awt.*;

public class ColoredRectangle extends Rectangle {

    private Color startColor= new Color(0,3,7);
    private boolean selected;

    public ColoredRectangle( int x , int y , int width , int height){
        super(x, y, width, height);
    }
        
    public Color getRectangleColor() { return this.startColor;}

    public void setRectangleColor(Color newColor) { this.startColor=newColor;}

    public boolean getSelected() {
        return selected;
    }

    public void setSelected(boolean a) {
        selected=a;
    }
}
