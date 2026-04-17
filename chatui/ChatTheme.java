package chatui;

import java.awt.Color;
import java.awt.Font;

public class ChatTheme {
    // Colors - Dark Theme
    public static final Color BG_DARK = new Color(26, 26, 46);      // #1a1a2e
    public static final Color CARD_SURFACE = new Color(22, 33, 62); // #16213e
    public static final Color HEADER_BG = new Color(15, 52, 96);    // #0f3460
    public static final Color ACCENT_TEAL = new Color(0, 210, 255); // #00d2ff
    
    public static final Color SENT_BUBBLE = new Color(0, 92, 75);   // #005c4b
    public static final Color RECVD_BUBBLE = new Color(32, 44, 51); // #202c33
    
    public static final Color TEXT_PRIMARY = Color.WHITE;
    public static final Color TEXT_MUTED = new Color(134, 150, 160); // #8696a0

    public static final Color INPUT_BG = new Color(42, 57, 66);      // #2a3942

    public static final Color ONLINE_DOT = new Color(0, 200, 83);    // #00c853

    // Typography
    public static Font getHeaderFont() {
        return new Font("Segoe UI", Font.BOLD, 18);
    }
    
    public static Font getBodyFont() {
        return new Font("Segoe UI", Font.PLAIN, 16);
    }
    
    public static Font getTimeFont() {
        return new Font("Segoe UI", Font.PLAIN, 11);
    }
}
