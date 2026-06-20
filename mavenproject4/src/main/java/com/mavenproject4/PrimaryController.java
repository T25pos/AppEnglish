package com.mavenproject4;

import com.mavenproject4.ultis.MyAlertSingleton;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ComboBox;
import com.mavenproject4.ultis.MyAlertSingleton;
import com.mavenproject4.themes.ThemeTypes;

public class PrimaryController {

    @FXML private Combobox<ThemeTypes> cbThemes;
    
    @Override
    public void initalize(URL url, ResourceBundle rb){
        this.cbThems.setItems()
    }
    
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }

    
    public void manageQuestion(ActionEvent e){
//        MyAlertSingleton.getInstance();
          Alert al = new Alert(AlertType.INFORMATION);
          al.showmsg("Coming Soon");
    }
}


