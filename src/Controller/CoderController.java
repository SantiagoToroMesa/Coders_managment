package Controller;

import DataBase.ConfigDB;
import Entity.Coder;
import Model.CoderModel;
import utils.InputRequester;
import utils.JOptionPaneUtils;

import javax.swing.*;
import java.sql.Connection;
import java.util.List;
import java.util.Objects;

public class CoderController {


    public static void CreateCoder(){
        CoderModel coderModel = new CoderModel();

        Coder objCoder = new Coder();
        objCoder.setName(InputRequester.requestString("Enter the coder's name"));
        objCoder.setAge(InputRequester.requestInteger("Enter the coder's age"));
        objCoder.setClan(InputRequester.requestString("Enter the coder's clan"));

        objCoder = (Coder) coderModel.insert(objCoder);

        JOptionPaneUtils.ShowMessage(objCoder.toString());
    }

    public static void AllCoders(){
        CoderModel coderModel = new CoderModel();
        List<Object> coders = coderModel.findall();

        if (coders.isEmpty()) {
            JOptionPaneUtils.ShowMessage("The inventory is empty");
            return;
        }

        String[] columnNames = {"ID", "Name", "Age", "Clan"};
        Object[][] data = new Object[coders.size()][4];

        for (int i = 0; i < coders.size(); i++) {
            Coder coder = (Coder) coders.get(i);
            data[i][0] = coder.getId();
            data[i][1] = coder.getName();
            data[i][2] = coder.getAge();
            data[i][3] = coder.getClan();
        }
        JOptionPaneUtils.showTable("Coders inventory", columnNames, data);
    }

    public static void DeleteCoder(){
        CoderModel coderModel = new CoderModel();

        AllCoders();
        int idCoder = InputRequester.requestInteger("Enter the coder's id that you want to delete");

        Coder objcoder = coderModel.FindById(idCoder);

        if (objcoder == null){
            JOptionPaneUtils.ShowMessage("Coder not found");
        }else{
            int confirm = JOptionPane.showConfirmDialog(null, "Are you sure?");
            if (confirm == 0) coderModel.delete(objcoder);
        }

    }
    public static void UpdateCoder(){
        CoderModel coderModel = new CoderModel();

        AllCoders();
        int idselected = JOptionPaneUtils.InputInt("Enter the coder's id that you want to updated");
        Coder objCoder = coderModel.FindById(idselected);

        if(objCoder == null){
            JOptionPaneUtils.ShowMessage("Coder not found");
        }else{
            objCoder.setName(JOptionPane.showInputDialog("Give a new name", objCoder.getName()));
            objCoder.setAge( Integer.parseInt(JOptionPane.showInputDialog("Give a new age", objCoder.getAge())));
            objCoder.setClan(JOptionPane.showInputDialog("Give me a new clan", objCoder.getClan()));

            coderModel.update(objCoder);
        }

    }
}
