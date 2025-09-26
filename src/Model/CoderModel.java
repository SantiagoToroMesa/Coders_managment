package Model;

import DataBase.CRUD;
import DataBase.ConfigDB;
import Entity.Coder;
import utils.JOptionPaneUtils;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CoderModel implements CRUD {

    @Override
    public Object insert(Object object) {
        Connection objConnection = ConfigDB.openConnection();
        Coder objCoder = (Coder) object;
        try{
            String sql = "INSERT INTO coders (name, age, clan) VALUES (?,?,?)";

            PreparedStatement objprepare = objConnection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

            objprepare.setString(1, objCoder.getName());
            objprepare.setInt(2, objCoder.getAge());
            objprepare.setString(3, objCoder.getClan());

            objprepare.execute();

            ResultSet objRest = objprepare.getGeneratedKeys();

            while (objRest.next()){
                objCoder.setId(objRest.getInt(1));
            }
            JOptionPane.showMessageDialog(null,"Coder was succesfully added");
        }catch(Exception error){
            JOptionPane.showMessageDialog(null, error.getMessage());
        }
        ConfigDB.closeConnection();
        return objCoder;
    }

    @Override
    public List<Object> findall() {
        List<Object> listcoder = new ArrayList<>();
        Connection objConection = ConfigDB.openConnection();
        try {
            String sql = "SELECT * FROM coders";
            PreparedStatement objPrepare = objConection.prepareStatement(sql);
            ResultSet objResult = objPrepare.executeQuery();
            while(objResult.next()){
                Coder objCoder = new Coder();
                objCoder.setId(objResult.getInt("id"));
                objCoder.setName(objResult.getString("name"));
                objCoder.setAge(objResult.getInt("age"));
                objCoder.setClan(objResult.getString("clan"));
                listcoder.add(objCoder);
            }
        } catch (Exception e) {
            JOptionPaneUtils.ShowMessage(e.getMessage());
        }
        ConfigDB.closeConnection();
        return listcoder;
    }

    @Override
    public boolean update(Object object) {
        Connection objConnection = ConfigDB.openConnection();
        Coder objCoder = (Coder) object;
        boolean isUpdated = false;
        try{
            String sql = "UPDATE coders SET name = ?, age = ?, clan = ? WHERE id = ?";
            PreparedStatement objPrepared = objConnection.prepareStatement(sql);
            objPrepared.setString(1,objCoder.getName());
            objPrepared.setInt(2,objCoder.getAge());
            objPrepared.setString(3,objCoder.getClan());
            objPrepared.setInt(4,objCoder.getId());

            int objResult = objPrepared.executeUpdate();

            if(objResult > 0){
                JOptionPaneUtils.ShowMessage("The coder " + objCoder.getName() + " was updated");
                isUpdated = true;
            }


        } catch (Exception e) {
            JOptionPaneUtils.ShowMessage(e.getMessage());
        }
        ConfigDB.closeConnection();
        return isUpdated;
    }

    @Override
    public boolean delete(Object object) {
        Coder objCoder = (Coder) object;
        Connection objConnection = ConfigDB.openConnection();
        boolean isDeleted = false;

        try{
            String sql = "DELETE FROM coders WHERE id = ?";
            PreparedStatement objPrepare = objConnection.prepareStatement(sql);
            objPrepare.setInt(1,objCoder.getId());
            int objResult = objPrepare.executeUpdate();

            if(objResult > 0){
                JOptionPaneUtils.ShowMessage("The coder " + objCoder.getName() + " was removed");
                isDeleted = true;
            }

        } catch (Exception e) {
            JOptionPaneUtils.ShowMessage(e.getMessage());
        }

        ConfigDB.closeConnection();
        return isDeleted;
    }

    public Coder FindById(int id){
        Connection ObjectConnection = ConfigDB.openConnection();
        Coder objCoder = null;

        try {

            String sql = "SELECT * FROM coders WHERE id = ?;";
            PreparedStatement objPrepare = ObjectConnection.prepareStatement(sql);
            objPrepare.setInt(1,id);
            ResultSet objResult = objPrepare.executeQuery();

            if(objResult.next()){
                objCoder = new Coder();
                objCoder.setId(objResult.getInt("id"));
                objCoder.setName(objResult.getString("name"));
                objCoder.setAge(objResult.getInt("age"));
                objCoder.setClan(objResult.getString("clan"));
            }

        } catch (Exception e) {
            JOptionPaneUtils.ShowMessage(e.getMessage());
        }
        ConfigDB.closeConnection();
        return objCoder;
    }
}
