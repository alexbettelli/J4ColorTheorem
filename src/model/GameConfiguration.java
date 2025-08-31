package model;

import java.util.ArrayList;

public class GameConfiguration {

    private ArrayList<Level> levels = new ArrayList<>();

    public GameConfiguration(ArrayList<ArrayList<int[]>> confLivelli){
        for (ArrayList<int[]> confLivello : confLivelli) {
            this.levels.add(new Level(confLivello));
        }
    }

    public Level getLivello(int i) {return this.levels.get(i);}

}
