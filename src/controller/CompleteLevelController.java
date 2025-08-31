package controller;

import java.util.Arrays;
import java.util.Collections;

public class CompleteLevelController{

	CompleteLevelController(){		
	}


	// controlla se tutti i rettangoli hanno un rettangolo vicino dello stesso colore
    public boolean isLevelComplete(int actualLevel) {

        boolean levelCompleted=true;

        for (int i = 0; i < ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getSizeOfLevel() && levelCompleted; i++) {

            for (int j = 0; j < ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getSizeOfLevel() && levelCompleted; j++) {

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

    private boolean uncoloredRectangle(int actualLevel , int i , int j) {

        boolean startingColor;
        if(ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getFigura(i).getRectangleColor().getRGB() == ControllerForModel.getInstance().getStartColor() || ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getFigura(j).getRectangleColor().getRGB() == ControllerForModel.getInstance().getStartColor())
            startingColor=true;
        else
            startingColor=false;

        return startingColor;
    }

    private boolean adjancentRectangles( int actualLevel , int i , int j) {

        boolean areAdjacent;
        int xI = (int) ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getFigura(i).getX();
        int yI = (int) ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getFigura(i).getY();
        int widthI = (int) ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getFigura(i).getWidth();
        int hegthI = (int) ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getFigura(i).getHeight();
        int xJ = (int) ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getFigura(j).getX();
        int yJ = (int) ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getFigura(j).getY();
        int widthJ = (int) ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getFigura(j).getWidth();
        int heigthJ = (int) ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getFigura(j).getHeight();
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

    private boolean sameColoredRectangles( int actualLevel , int i , int j) {

        boolean areTheSameColor;
        if( ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getFigura(i).getRectangleColor().getRGB() == ControllerForModel.getInstance().getGioco().getLivello(actualLevel).getFigura(j).getRectangleColor().getRGB() )
            areTheSameColor=true;
        else
            areTheSameColor=false;

        return areTheSameColor;
   }
	
}