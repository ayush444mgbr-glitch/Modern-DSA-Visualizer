package ui;

import java.awt.*;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class UIConstants {
    // Refined Modern Slate Theme (Tailwind Slate inspired)
    public static final Color BACKGROUND = new Color(15, 23, 42);   // slate-900
    public static final Color SIDEBAR_BG = new Color(30, 41, 59);   // slate-800
    public static final Color ACCENT = new Color(99, 102, 241);     // indigo-500
    public static final Color ACCENT_BRIGHT = new Color(129, 140, 248); // indigo-400
    public static final Color TEXT_PRIMARY = new Color(248, 250, 252);   // slate-50
    public static final Color TEXT_SECONDARY = new Color(148, 163, 184); // slate-400
    public static final Color CARD_BG = new Color(51, 65, 85);      // slate-700
    public static final Color BORDER = new Color(71, 85, 105);      // slate-600
    
    public static final Color SUCCESS = new Color(34, 197, 94);     // green-500
    public static final Color ERROR = new Color(239, 68, 68);       // red-500
    public static final Color INFO = new Color(59, 130, 246);       // blue-500
    public static final Color WARNING = new Color(245, 158, 11);    // amber-500

    // Fonts - Prioritizing modern sans-serif
    public static final Font FONT_HEADER;
    public static final Font FONT_SUBHEADER;
    public static final Font FONT_MAIN;
    public static final Font FONT_BOLD;
    public static final Font FONT_SMALL;
    public static final Font FONT_MONO;

    static {
        String mainFont = "Inter";
        String monoFont = "JetBrains Mono";
        
        String[] families = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
        Set<String> familySet = new HashSet<>(Arrays.asList(families));
        
        if (!familySet.contains(mainFont)) {
            if (System.getProperty("os.name").toLowerCase().contains("win")) mainFont = "Segoe UI";
            else if (System.getProperty("os.name").toLowerCase().contains("mac")) mainFont = "San Francisco";
            else mainFont = "SansSerif";
        }
        
        if (!familySet.contains(monoFont)) {
            monoFont = "Monospaced";
        }

        FONT_HEADER = new Font(mainFont, Font.BOLD, 24);
        FONT_SUBHEADER = new Font(mainFont, Font.BOLD, 18);
        FONT_MAIN = new Font(mainFont, Font.PLAIN, 14);
        FONT_BOLD = new Font(mainFont, Font.BOLD, 14);
        FONT_SMALL = new Font(mainFont, Font.PLAIN, 12);
        FONT_MONO = new Font(monoFont, Font.PLAIN, 14);
    }

    // Sizes
    public static final int SIDEBAR_WIDTH = 300;
    public static final int BOTTOM_PANEL_HEIGHT = 160;
}
