package model;

import java.util.ArrayList;



public class Level {

    private ArrayList<ColoredRectangle> figures;

    public Level(ArrayList<int[]> ConfLivello) {
        this.figures = new ArrayList<>();
        for (int[] figura : ConfLivello) {
            this.figures.add(new ColoredRectangle(figura[0], figura[1], figura[2], figura[3]));
        }
    }

    public int getSizeOfLevel() {return this.figures.size();}

    public ColoredRectangle getFigura(int i){return this.figures.get(i);}

}


