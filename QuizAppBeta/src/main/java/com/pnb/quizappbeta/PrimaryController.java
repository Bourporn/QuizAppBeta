package com.pnb.quizappbeta;

import com.pnb.quizappbeta.themes.ThemeStyle;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;


public class PrimaryController implements Initializable {

    @FXML
    private ComboBox<ThemeStyle> cbThemes;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.cbThemes.setItems(FXCollections.observableArrayList(ThemeStyle.values()));
    }

    public void manageQuestion(ActionEvent e) {
        com.pnb.utils.AlertSingleton.getInstance().showMsg("Coming soon...");
    }

    public void practice(ActionEvent e) {
        com.pnb.utils.AlertSingleton.getInstance().showMsg("Coming soon...");
    }

    public void exam(ActionEvent e) {
        com.pnb.utils.AlertSingleton.getInstance().showMsg("Coming soon...");
    }
    
    public void changeThemes(ActionEvent e) {
        switch(this.cbThemes.getSelectionModel().getSelectedItem()){
            case DARKMODE:
                this.cbThemes.getScene().getRoot().getStylesheets().clear();
                this.cbThemes.getScene().getRoot().getStylesheets().add(App.class.getResource("DarkMode.css").toExternalForm());
                break;
            case LIGHTMODE:
                this.cbThemes.getScene().getRoot().getStylesheets().clear();
                this.cbThemes.getScene().getRoot().getStylesheets().add(App.class.getResource("LightMode.css").toExternalForm());
                break;
            case DEFAULT:
                this.cbThemes.getScene().getRoot().getStylesheets().clear();
                this.cbThemes.getScene().getRoot().getStylesheets().add(App.class.getResource("styleDs.css").toExternalForm());
                break;
        }
    }

}
