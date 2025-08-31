package controller;

import model.GameConfiguration;
import model.Model;
import view.View;
import model.Level;
import model.ColoredRectangle;

public class ControllerForView implements IControllerForView {

    private static ControllerForView istance = null;
    private AudioSetting audioSetting = new AudioSetting();
    private CompleteLevelController levelController = new CompleteLevelController();

    public ControllerForView() {
    }

    public void openMainWindow() {View.getInstance().openMainWindow();}

    public GameConfiguration getGioco() {return ControllerForModel.getInstance().getGioco();}

    public Level getLivello(int numlvl) { return ControllerForModel.getInstance().getLivello(numlvl);}

    public int getSizeOfLevels(int numlvl) { return ControllerForModel.getInstance().getSizeOfLevels(numlvl);}

    public ColoredRectangle getFigura(int numlvl, int numfig) { return ControllerForModel.getInstance().getFigura(numlvl,numfig);}

    public boolean isLevelComplete( int actualLevel) { return  levelController.isLevelComplete(actualLevel);}

    public void playClickEffect(){ audioSetting.playClickEffect();    }
    
    public void playAnimationSound(){ audioSetting.playAnimationSound();}

    public void playColoringSound(){audioSetting.playColoringSound();}

    public boolean getStatusOfSound(){ return audioSetting.getStatusOfSound();}

    public void setSoundOn(){audioSetting.setSoundOn();}

    public void setSoundOff(){audioSetting.setSoundOff();}


    public static IControllerForView getInstance() {
        if (istance==null) {
            istance = new ControllerForView();
        }
        return istance;
    }
}
