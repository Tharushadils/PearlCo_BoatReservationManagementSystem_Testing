package lk.pearlco.boatreservation.dao.custom;

import lk.pearlco.boatreservation.dao.CrudDAO;
import lk.pearlco.boatreservation.entity.Item;

public interface ItemDAO extends CrudDAO<Item> {

    boolean updateStock(String itemId, int qty) throws Exception;
}