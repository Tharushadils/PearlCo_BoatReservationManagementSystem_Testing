package lk.pearlco.boatreservation.bo.custom.impl;

import lk.pearlco.boatreservation.bo.custom.ItemBO;
import lk.pearlco.boatreservation.dao.DAOFactory;
import lk.pearlco.boatreservation.dao.custom.ItemDAO;
import lk.pearlco.boatreservation.dto.StockDto;
import lk.pearlco.boatreservation.entity.Item;
import java.util.ArrayList;
import java.util.List;

public class ItemBOImpl implements ItemBO {
    ItemDAO itemDAO = (ItemDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.ITEM);

    @Override
    public boolean saveItem(StockDto dto) throws Exception {
        return itemDAO.save(new Item(dto.getItemId(), dto.getItemName(), dto.getCategory(), dto.getQtyOnHandlers(), dto.getUnitPrice()));
    }

    @Override
    public boolean updateItem(StockDto dto) throws Exception {
        return itemDAO.update(new Item(dto.getItemId(), dto.getItemName(), dto.getCategory(), dto.getQtyOnHandlers(), dto.getUnitPrice()));
    }

    @Override
    public List<StockDto> getAllItems() throws Exception {
        List<Item> items = itemDAO.getAll();
        List<StockDto> dtos = new ArrayList<>();
        for (Item i : items) {
            dtos.add(new StockDto(i.getItemId(), i.getItemName(), i.getCategory(), i.getUnitPrice(), i.getQty(), "Available"));
        }
        return dtos;
    }

    @Override
    public boolean deleteItem(String id) throws Exception {
        return itemDAO.delete(id);
    }

    @Override
    public String getNextItemId() throws Exception {
        return itemDAO.getNextId();
    }

    @Override
    public StockDto searchItem(String id) throws Exception {
        Item i = itemDAO.search(id);
        return (i == null) ? null : new StockDto(i.getItemId(), i.getItemName(), i.getCategory(), i.getUnitPrice(), i.getQty(), "Available");
    }
}