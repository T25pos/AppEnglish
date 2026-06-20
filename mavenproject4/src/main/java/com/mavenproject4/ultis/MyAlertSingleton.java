/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mavenproject4.ultis;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 *
 * @author admin
 */
public class MyAlertSingleton {
    private static Alert instance;

    private MyAlertSingleton(){
        
    }
    
    public static Alert getInstance(){
        if(instance == null)
            instance = new Alert(AlertType.INFORMATION);
        return instance;
    }
}
