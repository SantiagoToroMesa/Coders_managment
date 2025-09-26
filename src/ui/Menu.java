package ui;

import Controller.CoderController;
import utils.JOptionPaneUtils;

public class Menu {
    public static void start(){
        String [] options = {"Create Coder", "Show Coders", "Delete Coder", "Update Coder" , "Exit"};
        String opti = "";

        do {
            opti = JOptionPaneUtils.InputOptionList("Welcome to the Coders Managment System\nWhat do you dant to do today ?", "Menu", options);
            switch(opti){
                case "Create Coder":
                    CoderController.CreateCoder();
                    break;
                case "Show Coders":
                    CoderController.AllCoders();
                    break;
                case "Delete Coder":
                    CoderController.DeleteCoder();
                    break;
                case "Update Coder":
                    CoderController.UpdateCoder();
            }

        }while(!opti.equalsIgnoreCase("Exit"));
    }
}
