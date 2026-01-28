/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mobileapplication1.ui;

import javax.microedition.lcdui.Display;
import mobileapplication1.ui.Screen;

/**
 *
 * @author MyLaptop
 */
public class ScreenManager {
    private final Display display;
    
    public ScreenManager(Display display) {
        this.display = display;
    }
    
    public void show(Screen screen) {
        screen.onShow();
        display.setCurrent(screen.getDisplayable());
    }
}
