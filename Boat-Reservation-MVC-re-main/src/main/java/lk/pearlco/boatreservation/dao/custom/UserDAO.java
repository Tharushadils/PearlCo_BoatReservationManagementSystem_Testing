package lk.pearlco.boatreservation.dao.custom;

import lk.pearlco.boatreservation.dao.CrudDAO;
import lk.pearlco.boatreservation.entity.User;


public interface UserDAO extends CrudDAO<User> {

    User findByUsername(String username) throws Exception;
}