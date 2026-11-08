package com.Woshi68.TianjingFumie.client;

public class ClientEatAnimation {
    public static boolean active = false;
    public static int tick = 0;
    public static final int MAX_TICK = 60;

    public static void startAnim() {
        active = true;
        tick = 0;
    }

    public static void tick() {
        if (!active) return;
        tick++;
        if (tick >= MAX_TICK) {
            active = false;
            tick = 0;
        }
    }
}