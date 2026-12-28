package drills.week1;

import java.util.ArrayList;
import java.util.Optional;

public class Day3 {
    static void main() {
        var font1 = "Gotham";
        var font2 = new String("Gotham");
        IO.println("font1 == font2: " + (font1 == font2));
        IO.println("font1.equals(font2): " + (font1.equals(font2)));

        var fontRecord1 = new Font("Helvetica");
        var fontRecord2 = new Font("Roboto");
        var fontRecord3 = new Font("Futura");
        var fonts = new ArrayList<Font>(3);
        fonts.add(fontRecord1);
        fonts.add(fontRecord2);
        fonts.add(fontRecord3);

        String fontName = findFont(fonts, "Helvetica")
                .map(Font::name)
                .orElse(fontRecord1.name());
        IO.println("Found font: " + fontName);

//        Optional<Font> font = findFont(fonts, "Times New Roman").get();
    }

    public record Font(String name) {
    }

    public static Optional<Font> findFont(ArrayList<Font> fonts, String name) {
        Optional<Font> foundFont = Optional.empty();
        for (var font : fonts) {
            if (font.name == name) {
                foundFont = Optional.of(font);
                break;
            }
        }

        return foundFont;
    }
}
