/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mobileapplication1.ui;

import javax.microedition.lcdui.*;
import mobileapplication1.ui.ScreenManager;
/**
 *
 * @author MyLaptop
 */
public class MenuScreen implements Screen, CommandListener {
    private final ScreenManager nav;
    private List list;
    
    private Screen greetScreen;
    private Screen infoScreen;
    
    public MenuScreen(ScreenManager nav) {
        this.nav = nav;
        list = new List("Меню", List.IMPLICIT);
        list.append("Привет", null);
        list.append("Инфо", null);
        list.setCommandListener(this);
    }
    
    public void setTargets(Screen greet, Screen info) {
        this.greetScreen = greet;
        this.infoScreen = info;
    }
    
    public Displayable getDisplayable() {
        return list;
    }
    
    public void onShow() {}
    
    public void commandAction(Command c, Displayable d) {
        int i = list.getSelectedIndex();
        if (i == 0) nav.show(greetScreen);
        if (i == 1) nav.show(infoScreen);
    }
}
