package colorproject;

import colorproject.model.Palette;
import colorproject.view.PaletteView;
import colorproject.controller.PaletteController;

public class colorproject {

    public static void main(String[] args) {
        
        PaletteView view = new PaletteView();
        String paletteName = view.getPaletteName();

        Palette model = new Palette(paletteName);
        PaletteController controller = new PaletteController(model, view);

        controller.addColorToPalette();
        controller.addColorToPalette();
        controller.displayPalette();
    
    }
    
}
