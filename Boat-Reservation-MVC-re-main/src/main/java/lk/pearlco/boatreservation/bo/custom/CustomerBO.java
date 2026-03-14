package lk.pearlco.boatreservation.bo.custom;

import lk.pearlco.boatreservation.bo.SuperBO;
import lk.pearlco.boatreservation.dto.CustomerDto;
import java.util.List;

public interface CustomerBO extends SuperBO {
    boolean saveCustomer(CustomerDto dto) throws Exception;
    boolean updateCustomer(CustomerDto dto) throws Exception;
    boolean deleteCustomer(String id) throws Exception;
    List<CustomerDto> getAllCustomers() throws Exception;
    String getNextCustomerId() throws Exception;
    CustomerDto searchCustomer(String id) throws Exception;
}