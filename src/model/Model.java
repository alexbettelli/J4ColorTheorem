package model;

import conf.Config;

import java.awt.*;
import java.util.Arrays;
import java.util.Collections;


public class Model implements IModel  {

    private GameConfiguration gameConfiguration = new GameConfiguration(Config.getInstance().getLevels());    
    private static Model instance = null;
    private Color startColor = new Color(0,3,7);

    private Model(){
        //To-do
    }

    // return della configurazione del gioco
    public GameConfiguration getGioco() {return this.gameConfiguration;}

    // return di un livello del gioco
    public Level getLivello(int numlvl) {return gameConfiguration.getLivello(numlvl);}

    // return della grandezza di un livello
    public int getSizeOfLevels(int numlvl) {return gameConfiguration.getLivello(numlvl).getSizeOfLevel();}

    // return di una figura di un livello
    public ColoredRectangle getFigura(int numlvl,int numfig) { return gameConfiguration.getLivello(numlvl).getFigura(numfig);}

    public int getStartColor(){ return this.startColor.getRGB();}

    // controlla se tutti i rettangoli hanno un rettangolo vicino dello stesso colore
    /*public boolean isLevelComplete(int actualLevel) {

        boolean levelCompleted=true;

        for (int i = 0; i < gameConfiguration.getLivello(actualLevel).getSizeOfLevel() && levelCompleted; i++) {

            for (int j = 0; j < gameConfiguration.getLivello(actualLevel).getSizeOfLevel() && levelCompleted; j++) {

                if(uncoloredRectangle(actualLevel , i,j)) {
                    levelCompleted = false;
                }

               if( adjancentRectangles(actualLevel , i, j) &&  sameColoredRectangles(actualLevel, i , j)) {
                   levelCompleted = false;
                }

             }
        }
        return levelCompleted;
    }
    public boolean uncoloredRectangle(int actualLevel , int i , int j) {

        boolean startingColor;
        if(gameConfiguration.getLivello(actualLevel).getFigura(i).getRectangleColor().getRGB() == startColor.getRGB() || gameConfiguration.getLivello(actualLevel).getFigura(j).getRectangleColor().getRGB() == startColor.getRGB())
            startingColor=true;
        else
            startingColor=false;

        return startingColor;
    }

    public boolean adjancentRectangles( int actualLevel , int i , int j) {

        boolean areAdjacent;
        int xI = (int) gameConfiguration.getLivello(actualLevel).getFigura(i).getX();
        int yI = (int) gameConfiguration.getLivello(actualLevel).getFigura(i).getY();
        int widthI = (int) gameConfiguration.getLivello(actualLevel).getFigura(i).getWidth();
        int hegthI = (int) gameConfiguration.getLivello(actualLevel).getFigura(i).getHeight();
        int xJ = (int) gameConfiguration.getLivello(actualLevel).getFigura(j).getX();
        int yJ = (int) gameConfiguration.getLivello(actualLevel).getFigura(j).getY();
        int widthJ = (int) gameConfiguration.getLivello(actualLevel).getFigura(j).getWidth();
        int heigthJ = (int) gameConfiguration.getLivello(actualLevel).getFigura(j).getHeight();
        int minX = Collections.min(Arrays.asList(xI,xI+widthI,xJ,xJ+widthJ));
        int maxX = Collections.max(Arrays.asList(xI,xI+widthI,xJ,xJ+widthJ));
        int minY = Collections.min(Arrays.asList(yI,yI+hegthI,yJ,yJ+heigthJ));
        int maxY = Collections.max(Arrays.asList(yI,yI+hegthI,yJ,yJ+heigthJ));

        if( (widthI + widthJ) >= (maxX - minX) && (hegthI + heigthJ) >= (maxY - minY) && i != j && !((widthI +widthJ) == (maxX - minX) && (hegthI+heigthJ) == (maxY-minY)))
            areAdjacent=true;
        else
            areAdjacent=false;

        return areAdjacent;
    }

    public boolean sameColoredRectangles( int actualLevel , int i , int j) {

        boolean areTheSameColor;
        if( gameConfiguration.getLivello(actualLevel).getFigura(i).getRectangleColor().getRGB() == gameConfiguration.getLivello(actualLevel).getFigura(j).getRectangleColor().getRGB() )
            areTheSameColor=true;
        else
            areTheSameColor=false;

        return areTheSameColor;
   }*/


    

    public static IModel getInstance() {
        if (instance == null)
            instance = new Model();
        return instance;
    }
}
