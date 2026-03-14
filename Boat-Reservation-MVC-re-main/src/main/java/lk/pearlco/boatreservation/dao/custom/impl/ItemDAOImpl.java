package lk.pearlco.boatreservation.dao.custom.impl;

import lk.pearlco.boatreservation.dao.CrudUtil;
import lk.pearlco.boatreservation.dao.custom.ItemDAO;
import lk.pearlco.boatreservation.entity.Item;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ItemDAOImpl implements ItemDAO {

    @Override
    public boolean save(Item entity) throws Exception {

        return CrudUtil.execute("INSERT INTO souvenir VALUES(?,?,?,?,?,?)",
                entity.getItemId(),
                entity.getItemName(),
                entity.getCategory(),
                entity.getUnitPrice(),
                entity.getQty(),
                "Available");
    }

    @Override
    public boolean update(Item entity) throws Exception {
        return CrudUtil.execute("UPDATE souvenir SET name=?, category=?, price=?, qty_on_hand=? WHERE souvenir_id=?",
                entity.getItemName(), entity.getCategory(), entity.getUnitPrice(), entity.getQty(), entity.getItemId());
    }

    @Override
    public boolean delete(String id) throws Exception {
        return CrudUtil.execute("DELETE FROM souvenir WHERE souvenir_id=?", id);
    }

    @Override
    public List<Item> getAll() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT * FROM souvenir");
        List<Item> items = new ArrayList<>();
        while (rst.next()) {
            items.add(new Item(
                    rst.getString("souvenir_id"),
                    rst.getString("name"),
                    rst.getString("category"),
                    rst.getInt("qty_on_hand"),
                    rst.getDouble("price")
            ));
        }
        return items;
    }

    @Override
    public Item search(String id) throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT * FROM souvenir WHERE souvenir_id=?", id);
        if (rst.next()) {
            return new Item(rst.getString(1), rst.getString(2), rst.getString(3), rst.getInt(5), rst.getDouble(4));
        }
        return null;
    }

    @Override
    public String getNextId() throws Exception {
        ResultSet rst = CrudUtil.execute("SELECT souvenir_id FROM souvenir ORDER BY souvenir_id DESC LIMIT 1");
        if (rst.next()) {
            String lastId = rst.getString(1);
            int idNum = Integer.parseInt(lastId.substring(1)) + 1;
            return String.format("S%03d", idNum);
        }
        return "S001";
    }

    @Override
    public boolean updateStock(String itemId, int qty) throws Exception {
        return CrudUtil.execute("UPDATE souvenir SET qty_on_hand = qty_on_hand - ? WHERE souvenir_id = ?", qty, itemId);
    }
}