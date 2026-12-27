package com.infinitystones;

public enum StoneType {
    YELLOW("yellow_stone", 0xFFD700),
    GREEN("green_stone", 0x00C853),
    DARK("dark_stone", 0x1A1A1A),
    CYAN("cyan_stone", 0x00E5FF),
    PINK("pink_stone", 0xFF1744);

    public final String id;
    public final int color;

    StoneType(String id, int color) {
        this.id = id;
        this.color = color;
    }
}
