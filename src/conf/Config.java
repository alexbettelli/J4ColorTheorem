package conf;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Properties;

public class Config {

    private static Config instance = null;
    private Properties properties;

    private Config(){
        try {
            BufferedReader buffRead = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream("/config.txt"), "ISO-8859-1"));
            this.properties = new Properties();
            this.properties.load(buffRead);
        }
        catch(FileNotFoundException fnfe) {
            fnfe.printStackTrace();
        }
        catch(IOException ioe) {
            ioe.printStackTrace();
        }
    }


    public ArrayList<ArrayList<int[]>> getLevels() {

        ArrayList<ArrayList<int[]>> livelli = new ArrayList<>();

        for(int i = 0 ;properties.containsKey("livello" + i + "figura0primo") ; i++) {
            ArrayList<int[]> livello = new ArrayList<>();
            for (int j = 0; properties.containsKey("livello"+i+"figura" + j + "primo"); j++) {
                int[] figura = new int[4];
                figura[0] = Integer.parseInt(this.properties.getProperty("livello" + i + "figura" + j + "primo"));
                figura[1] = Integer.parseInt(this.properties.getProperty("livello" + i + "figura" + j + "secondo"));
                figura[2] = Integer.parseInt(this.properties.getProperty("livello" + i + "figura" + j + "terzo"));
                figura[3] = Integer.parseInt(this.properties.getProperty("livello" + i + "figura" + j + "quarto"));
                livello.add(figura);
            }
            livelli.add(livello);
        }
        return livelli;
    }


    public String getJTextPaneText(){
        return this.properties.getProperty("JTextPaneText");
    }

    public int getDelayTime() {
		return Integer.valueOf(this.properties.getProperty("delayTime"));
	}


    public static Config getInstance() {
        if (instance == null)
            instance = new Config();
        return instance;
    }

}
