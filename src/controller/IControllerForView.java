package controller;

import model.GameConfiguration;
import model.Level;
import model.ColoredRectangle;

public interface IControllerForView {

    public void openMainWindow();

    public GameConfiguration getGioco();

    public Level getLivello(int numlvl);

    public int getSizeOfLevels(int numlvl);

    public ColoredRectangle getFigura(int numlvl, int numfig);

    public boolean isLevelComplete ( int actualLevel);
    
    public void playClickEffect();
    
    public void playAnimationSound();

    public void playColoringSound();

    public boolean getStatusOfSound();

    public void setSoundOn();

    public void setSoundOff();

}
