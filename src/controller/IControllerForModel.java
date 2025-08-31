package controller;

import model.GameConfiguration;
import model.Level;
import model.ColoredRectangle;

public interface IControllerForModel{

	public GameConfiguration getGioco();

    public Level getLivello(int numlvl);

    public int getSizeOfLevels(int numlvl);

    public ColoredRectangle getFigura(int numlvl, int numfig);

    public int getStartColor();
	
}