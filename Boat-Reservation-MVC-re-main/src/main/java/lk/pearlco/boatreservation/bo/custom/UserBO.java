package lk.pearlco.boatreservation.bo.custom;

import lk.pearlco.boatreservation.bo.SuperBO;
import lk.pearlco.boatreservation.dto.UserDto;

public interface UserBO extends SuperBO {

    UserDto authenticateUser(String username, String password) throws Exception;
    boolean verifyOtp(String inputOtp) throws Exception;
}