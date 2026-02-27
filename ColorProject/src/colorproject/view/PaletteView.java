package colorproject.view;

import java.util.Scanner;
import colorproject.model.Palette;

public class PaletteView {
    private Scanner scanner = new Scanner(System.in);

    public String getPaletteName() {
        System.out.print("Enter palette name: ");
        return scanner.nextLine();
    }

    public String getColorInput() {
        System.out.print("Enter HEX color (#FFFFFF): ");
        return scanner.nextLine();
    }

    public void displayPalette(Palette palette) {
        System.out.println("\nPalette: " + palette.getName());
        System.out.println("Colors:");
        for (String color : palette.getColors()) {
            System.out.println(color);
        }
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
