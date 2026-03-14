package lk.pearlco.boatreservation.dao.custom.impl;

import lk.pearlco.boatreservation.dao.CrudUtil;
import lk.pearlco.boatreservation.dao.custom.CustomerDAO;
import lk.pearlco.boatreservation.entity.Customer;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAOImpl implements CustomerDAO {

    @Override
    public boolean save(Customer entity) throws Exception {
        return CrudUtil.execute(
                "INSERT INTO customer (customer_id, name, email, phone, address) VALUES(?,?,?,?,?)",
                entity.getId(), entity.getName(), entity.getEmail(), entity.getPhone(), entity.getAddress()
        );
    }

    @Override
    public boolean update(Customer entity) throws Exception {
        return CrudUtil.execute("UPDATE customer SET name=?, email=?, phone=?, address=? WHERE customer_id=?",
                entity.getName(), entity.getEmail(), entity.getPhone(), entity.getAddress(), entity.getId());
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.execute("DELETE FROM customer WHERE customer_id=?", id);
    }

    @Override
    public List<Customer> getAll() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT * FROM customer");
        List<Customer> customerList = new ArrayList<>();
        while (rst.next()) {
            customerList.add(new Customer(rst.getString(1), rst.getString(2), rst.getString(3), rst.getString(4), rst.getString(5)));
        }
        return customerList;
    }

    @Override
    public String getNextId() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT customer_id FROM customer ORDER BY customer_id DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1);
            int idNum = Integer.parseInt(lastId.replace("C", "")) + 1;
            return String.format("C%03d", idNum);
        }
        return "C001";
    }

    @Override
    public Customer search(String id) throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT * FROM customer WHERE customer_id=?", id);
        if (rst.next()) {
            return new Customer(rst.getString(1), rst.getString(2), rst.getString(3), rst.getString(4), rst.getString(5));
        }
        return null;
    }
}