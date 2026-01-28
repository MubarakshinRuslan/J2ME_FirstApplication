/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mobileapplication1;

import javax.microedition.midlet.*;
import javax.microedition.lcdui.*;
import mobileapplication1.ui.*;

/**
 * @author MyLaptop
 */
public class Midlet extends MIDlet {
    private ScreenManager screenManager;
    
    private MenuScreen menuScreen;
    private GreetScreen greetScreen;
    private InfoScreen infoScreen;
    
    public void startApp() {
        Display display = Display.getDisplay(this);
        screenManager = new ScreenManager(display);
        
        menuScreen = new MenuScreen(screenManager);
        greetScreen = new GreetScreen(screenManager, menuScreen);
        infoScreen = new InfoScreen(screenManager, menuScreen);
        
        menuScreen.setTargets(greetScreen, infoScreen);
        
        screenManager.show(menuScreen);
    }
    

    
    public void pauseApp() {
    }
    
    public void destroyApp(boolean unconditional) {
    }
}
