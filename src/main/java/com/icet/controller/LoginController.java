package com.icet.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {
    public TextField txtUserNme;
    public Button btnSignIn;
    public Label lblIncorrectPwdMsg;
    public Button btnSignUp;
    public PasswordField txtPwd;
    public Label lblForgotPwd;

    Stage dashboardStage = new Stage();

    public void lblForgotPwdOnAction(MouseEvent mouseEvent) {
    }

    public void btnSignUpOnAction(ActionEvent actionEvent) {
    }

    public void btnSignInOnAction(ActionEvent actionEvent) {
        String userName = txtUserNme.getText();
        String pwd = txtPwd.getText();

        if(userName.isEmpty() || pwd.isEmpty()) {
            System.out.println("Please fill all the fields");
        } else if (userName.equals("Buddika") && (pwd.equals("Buddika@123"))) {
            try {
                dashboardStage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/dashboard.fxml"))));
                dashboardStage.show();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("Invalid username or password!");
        }
    }
}
