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
public class InfoScreen implements Screen, CommandListener {
    private final ScreenManager nav;
    private final Screen backTarget;
    
    private final Form form;
    private final Command backCommand;
    
    public InfoScreen(ScreenManager nav, Screen backTarget) {
        this.nav = nav;
        this.backTarget = backTarget;
        
        form = new Form("Информация");
        form.append(
                "Модель: Nokia 5130\n" +
                "Платформа: Series 40\n" +
                "MIDP: 2.0\n" +
                "CLDC: 1.1"
        );
        
        backCommand = new Command("Назад", Command.BACK, 1);
        form.addCommand(backCommand);
        form.setCommandListener(this);
    }
    
    public Displayable getDisplayable() {
        return form;
    }
    
    public void onShow() {
        
    }
    
    public void commandAction(Command c, Displayable d) {
        if (c == backCommand) {
            nav.show(backTarget);
        }
    }
}
