package lk.pearlco.boatreservation.bo.custom;

import lk.pearlco.boatreservation.bo.SuperBO;
import lk.pearlco.boatreservation.dto.StockDto;
import java.util.List;

public interface ItemBO extends SuperBO {
    boolean saveItem(StockDto dto) throws Exception;
    boolean updateItem(StockDto dto) throws Exception;
    boolean deleteItem(String id) throws Exception;

    List<StockDto> getAllItems() throws Exception;

    String getNextItemId() throws Exception;
    StockDto searchItem(String id) throws Exception;
}