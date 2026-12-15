package com.gavmish;

public class CrosshairStudioTest {

    public static void main(String[] args) {

        CrosshairSettings crosshair = new CrosshairSettings();

        crosshair.setShape("Circle");
        crosshair.setColor("#00FF00");
        crosshair.setSize(20);
        crosshair.setThickness(4);
        crosshair.setGap(8);
        crosshair.setOpacity(85);
        crosshair.setOutline(true);
        crosshair.setDynamic(true);

        crosshair.showSettings();
    }
}
