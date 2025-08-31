package model;

public interface IModel {

    public GameConfiguration getGioco();

    public Level getLivello(int numlvl);

    public int getSizeOfLevels(int numlvl);

    public ColoredRectangle getFigura(int numlvl, int numfig);

    public int getStartColor();

    //public boolean isLevelComplete( int actualLevel);    
}
