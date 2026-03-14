package lk.pearlco.boatreservation.dao.custom.impl;

import lk.pearlco.boatreservation.dao.CrudUtil;
import lk.pearlco.boatreservation.dao.custom.UserDAO;
import lk.pearlco.boatreservation.entity.User;

import java.sql.ResultSet;
import java.util.ArrayList;

public class UserDAOImpl implements UserDAO {

    @Override
    public User findByUsername(String username) throws Exception {

        ResultSet rst = CrudUtil.execute("SELECT username, password, email FROM user WHERE username = ?", username);
        if (rst.next()) {
            return new User(
                    rst.getString("username"),
                    rst.getString("password"),
                    rst.getString("email")
            );
        }
        return null;
    }

    @Override
    public boolean save(User entity) throws Exception {

        return CrudUtil.execute("INSERT INTO user (username, password, email) VALUES (?,?,?)",
                entity.getUsername(),
                entity.getPassword(),
                entity.getEmail());
    }

    @Override
    public ArrayList<User> getAll() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT username, password, email FROM user");
        ArrayList<User> userList = new ArrayList<>();
        while (rst.next()) {
            userList.add(new User(
                    rst.getString("username"),
                    rst.getString("password"),
                    rst.getString("email")
            ));
        }
        return userList;
    }

    @Override
    public boolean update(User entity) throws Exception {
        return CrudUtil.execute("UPDATE user SET password = ?, email = ? WHERE username = ?",
                entity.getPassword(),
                entity.getEmail(),
                entity.getUsername());
    }

    @Override
    public boolean delete(String username) throws Exception {
        return CrudUtil.execute("DELETE FROM user WHERE username = ?", username);
    }

    @Override
    public User search(String username) throws Exception {
        return findByUsername(username);
    }

    @Override
    public String getNextId() throws Exception {

        return null;
    }
}