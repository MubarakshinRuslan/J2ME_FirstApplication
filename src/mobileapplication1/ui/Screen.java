/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mobileapplication1.ui;

import javax.microedition.lcdui.Displayable;
/**
 *
 * @author MyLaptop
 */
public interface Screen {
    Displayable getDisplayable();
    void onShow();
}
