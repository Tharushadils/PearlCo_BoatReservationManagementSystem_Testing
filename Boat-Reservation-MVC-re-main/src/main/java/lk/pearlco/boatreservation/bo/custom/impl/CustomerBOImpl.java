package lk.pearlco.boatreservation.bo.custom.impl;

import lk.pearlco.boatreservation.bo.custom.CustomerBO;
import lk.pearlco.boatreservation.dao.DAOFactory;
import lk.pearlco.boatreservation.dao.custom.CustomerDAO;
import lk.pearlco.boatreservation.dto.CustomerDto;
import lk.pearlco.boatreservation.entity.Customer;
import java.util.ArrayList;
import java.util.List;

public class CustomerBOImpl implements CustomerBO {
    CustomerDAO customerDAO = (CustomerDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.CUSTOMER);

    @Override
    public boolean saveCustomer(CustomerDto dto) throws Exception {
        return customerDAO.save(new Customer(dto.getCustomerId(), dto.getName(), dto.getEmail(), dto.getPhone(), dto.getAddress()));
    }

    @Override
    public boolean updateCustomer(CustomerDto dto) throws Exception {
        return customerDAO.update(new Customer(dto.getCustomerId(), dto.getName(), dto.getEmail(), dto.getPhone(), dto.getAddress()));
    }

    @Override
    public boolean deleteCustomer(String id) throws Exception {
        return customerDAO.delete(id);
    }

    @Override
    public List<CustomerDto> getAllCustomers() throws Exception {
        List<Customer> entities = customerDAO.getAll();
        List<CustomerDto> dtos = new ArrayList<>();
        for (Customer c : entities) {
            dtos.add(new CustomerDto(c.getId(), c.getName(), c.getEmail(), c.getPhone(), c.getAddress()));
        }
        return dtos;
    }

    @Override
    public CustomerDto searchCustomer(String id) throws Exception {

        Customer entity = customerDAO.search(id);


        if (entity != null) {
            return new CustomerDto(
                    entity.getId(),
                    entity.getName(),
                    entity.getEmail(),
                    entity.getPhone(),
                    entity.getAddress()
            );
        }
        return null;
    }

    @Override
    public String getNextCustomerId() throws Exception {
        return customerDAO.getNextId();
    }
}