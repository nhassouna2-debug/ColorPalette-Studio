package colorproject.model;
import java.util.ArrayList;
import java.util.List;

public class Palette {
    private String name;
    private List<String> colors;

    public Palette(String name) {
        this.name = name;
        this.colors = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<String> getColors() {
        return colors;
    }

    public void addColor(String hexColor) {
        if (hexColor.matches("^#([A-Fa-f0-9]{6})$")) {
            colors.add(hexColor);
        } else {
            throw new IllegalArgumentException("Invalid HEX color format!");
        }
    }

    public void removeColor(String hexColor) {
        colors.remove(hexColor);
    }
}
