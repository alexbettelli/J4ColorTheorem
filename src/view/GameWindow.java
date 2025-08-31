package view;

import controller.ControllerForView;
import model.ColoredRectangle;
import conf.Config;

import javax.swing.*;
import java.awt.*;
import javax.swing.Timer;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;

public class GameWindow extends JPanel implements ActionListener,MouseListener,MouseMotionListener {

    private ArrayList<Rectangle> rectangleList;
    private int actualLevel;
    private int mX,mY,mX1,mY1;
    private boolean mouseClicked=false;
    private boolean levelComplete;
    private boolean boardReset;
    private boolean mouseMoving=false;
    private boolean mouseExited;
    private JButton nextlevelButton;
    private Animation animazione;
	private Timer time;
	private int delay;
    private boolean animationStatus = true;

    public GameWindow(JButton nextLevelbutton) {

        this.setVisible(true);
        this.setSize(400,400);
        this.setBackground(new Color(255, 255, 255));

        delay = Config.getInstance().getDelayTime();//millisecondi
        time = new Timer(delay, this);
        animazione = new Animation(time);

        rectangleList = new ArrayList<Rectangle>();
        this.nextlevelButton=nextLevelbutton;

        addMouseListener(this);
        addMouseMotionListener(this);

    }

    private void setAnimationStatus(boolean status){
        animationStatus = status;
    }

    // carica il livello passato per argomento
    public void loadLevel(int actualLevel) {
        rectangleList.clear();
        for(int i=0; i<ControllerForView.getInstance().getSizeOfLevels(actualLevel) ; i++) {
            Rectangle rect = ControllerForView.getInstance().getFigura(actualLevel,i);
            rectangleList.add(rect);
        }
        this.actualLevel=actualLevel;
        setAnimationStatus(true);
    }

    // si occupa di disegnare la gui
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        paintLevel(g2d);

        if(mouseExited==false) {
            paintMouseOverRectangles(g2d);
        }
        if(boardReset==false) {
            paintRectangle(g2d);
        }
        levelComplete = ControllerForView.getInstance().isLevelComplete(actualLevel);
        if(levelComplete && boardReset==false && actualLevel != 9) {
            this.nextlevelButton.setEnabled(true);
        } else {
            this.nextlevelButton.setEnabled(false);
        }
        animazione.paintAnimationFrame(g2d);
        if(levelComplete && boardReset==false && animationStatus == true) {
            animazione.playAnimation();
            setAnimationStatus(false);
        }
    }

    // Disegna il livello
    public void paintLevel(Graphics2D g2d) {
        for (Rectangle currentRectangle : rectangleList) {
            g2d.setStroke(new BasicStroke(2));
            g2d.draw(currentRectangle);
        }
    }

    //disegna i rettangoli
    public void paintRectangle(Graphics2D g2d) {
        for (int i = 0; i < ControllerForView.getInstance().getSizeOfLevels(actualLevel); i++) {
            ColoredRectangle rect = ControllerForView.getInstance().getFigura(actualLevel, i);
            if(rect.contains(mX, mY) & mouseClicked & ! rect.getSelected() & mouseMoving==false) {
                rect.setSelected(true);
                g2d.setColor(ColorSetting.getInstance().getColor(ColorSetting.getInstance().getSelectedColor()));
                g2d.fillRect(rect.x+2,rect.y+2,rect.width-2,rect.height-3);
                rect.setRectangleColor( ColorSetting.getInstance().getColor(ColorSetting.getInstance().getSelectedColor()));
                if (ControllerForView.getInstance().getStatusOfSound()) {
			        ControllerForView.getInstance().playColoringSound();
		        }
            }
            if(rect.contains(mX, mY) & mouseClicked &  rect.getSelected() & (ColorSetting.getInstance().getColor(ColorSetting.getInstance().getSelectedColor()).getRGB() != (rect.getRectangleColor()).getRGB() ) && mouseMoving==false) {
                g2d.setColor(ColorSetting.getInstance().getColor(ColorSetting.getInstance().getSelectedColor()));
                g2d.fillRect(rect.x+2,rect.y+2,rect.width-2,rect.height-3);
                rect.setRectangleColor(ColorSetting.getInstance().getColor(ColorSetting.getInstance().getSelectedColor()));
                if (ControllerForView.getInstance().getStatusOfSound()) {
			        ControllerForView.getInstance().playColoringSound();
		        }
            }
            if( rect.getSelected() ) {
                g2d.setColor(rect.getRectangleColor());
                g2d.fillRect(rect.x+2,rect.y+2,rect.width-2,rect.height-3);
            }
        }
    }

    public void paintMouseOverRectangles(Graphics2D g2d) {
        for (int i = 0; i < ControllerForView.getInstance().getSizeOfLevels(actualLevel); i++) {
            ColoredRectangle rect = ControllerForView.getInstance().getFigura(actualLevel, i);
            if (rect.contains(mX1, mY1)) {
                g2d.setColor(new Color(230, 249, 255));
                g2d.fillRect(rect.x + 2, rect.y + 2, rect.width - 2, rect.height - 3);
            }
        }
    }

    //resetta la board
    public void resetBoard() {
        boardReset = true;
        repaint();
        for (int i = 0; i < ControllerForView.getInstance().getSizeOfLevels(actualLevel); i++) {
            ColoredRectangle rect = ControllerForView.getInstance().getFigura(actualLevel, i);
            rect.setSelected(false);
            rect.setRectangleColor(new Color(0,3,7));
            setAnimationStatus(true);
        }
    }

    //controllo per vedere se l'utente ha cliccato almeno un volta nel pannello
    public void setMouseClickedFalse() {this.mouseClicked=false;}

    public void setBoardReset() {this.boardReset=false;}

    @Override
    public void actionPerformed(ActionEvent e){
    	animazione.updateFrame();
        this.repaint();
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        this.mouseMoving=false;
        this.mouseClicked=true;
        this.boardReset=false;
        this.mX = e.getX();
        this.mY = e.getY();
        repaint();
    }

    @Override
    public void mousePressed(MouseEvent e) {
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        this.mouseExited=false;
        repaint();
    }
    @Override
    public void mouseExited(MouseEvent e) {
        this.mouseExited=true;
        repaint();
    }

    @Override
    public void mouseDragged(MouseEvent e) {
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        this.mouseMoving=true;
        this.mX1 = e.getX();
        this.mY1 = e.getY();
        repaint();
    }
}



