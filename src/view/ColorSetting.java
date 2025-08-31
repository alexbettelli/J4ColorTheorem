package view;

import java.awt.Color;
import java.util.ArrayList;

public class ColorSetting{

	private static ColorSetting instance = null;

	private int selectedPalette;
	private int selectedColor;

	private ArrayList<Color[]> palettes = new ArrayList<>();
    private Color[] firstPaletteColors = new Color[] {Color.RED,Color.BLUE,Color.YELLOW,Color.GREEN};
    private Color[] secondPaletteColors = new Color[]{Color.BLACK,Color.PINK,Color.CYAN,Color.MAGENTA};
    private Color[] thirdPaletteColors = new Color[] {Color.ORANGE,Color.GRAY,Color.GREEN,Color.RED};

	public ColorSetting(){
		selectedPalette = 0;
		palettes.add(firstPaletteColors);
        palettes.add(secondPaletteColors);
        palettes.add(thirdPaletteColors);
	}

	public void setSelectedPalette(int nPaletteSelected) {
        selectedPalette=nPaletteSelected;
    }

    public void setSelectedColor(int nColorSelected) {
        selectedColor=nColorSelected;
    }

    public int getSelectedPalette(){
    	return selectedPalette;
    }

	public int getSelectedColor(){
    	return selectedColor;
    }
    public Color getColor(int nOfColorIndex){
    	return palettes.get(getSelectedPalette())[nOfColorIndex];
    }

	public static ColorSetting getInstance() {
		if (instance == null)
			instance = new ColorSetting();
		return instance;
	}
}