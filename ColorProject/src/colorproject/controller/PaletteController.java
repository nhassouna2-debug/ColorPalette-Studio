package colorproject.controller;
import colorproject.model.Palette;
import colorproject.view.PaletteView;

public class PaletteController {
    private Palette model;
    private PaletteView view;

    public PaletteController(Palette model, PaletteView view) {
        this.model = model;
        this.view = view;
    }

    public void addColorToPalette() {
        try {
            String color = view.getColorInput();
            model.addColor(color);
            view.showMessage("Color added successfully!");
        } catch (Exception e) {
            view.showMessage("Error: " + e.getMessage());
        }
    }

    public void displayPalette() {
        view.displayPalette(model);
    }
}
