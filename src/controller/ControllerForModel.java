package controller;

import model.ColoredRectangle;
import model.GameConfiguration;
import model.Level;
import model.Model;


public class ControllerForModel implements IControllerForModel{

	private static ControllerForModel istance = null;


	public GameConfiguration getGioco() {return Model.getInstance().getGioco();}

    public Level getLivello(int numlvl) { return Model.getInstance().getLivello(numlvl);}

    public int getSizeOfLevels(int numlvl) { return Model.getInstance().getSizeOfLevels(numlvl);}

    public ColoredRectangle getFigura(int numlvl, int numfig) { return Model.getInstance().getFigura(numlvl,numfig);}

    public int getStartColor(){ return Model.getInstance().getStartColor();}



	public static IControllerForModel getInstance() {
        if (istance==null) {
            istance = new ControllerForModel();
        }
        return istance;
    }
	
}