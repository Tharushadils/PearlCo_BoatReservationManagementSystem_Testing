package lk.pearlco.boatreservation.bo.custom.impl;

import lk.pearlco.boatreservation.bo.custom.UserBO;
import lk.pearlco.boatreservation.dao.DAOFactory;
import lk.pearlco.boatreservation.dao.custom.UserDAO;
import lk.pearlco.boatreservation.dto.UserDto;
import lk.pearlco.boatreservation.entity.User;

import java.util.Random;

public class UserBOImpl implements UserBO {


    private final UserDAO userDAO = (UserDAO) DAOFactory.getDaoFactory().getDAO(DAOFactory.DAOTypes.USER);


    public static String generatedOtp;

    @Override
    public UserDto authenticateUser(String username, String password) throws Exception {

        User user = userDAO.findByUsername(username.trim());


        if (user != null && user.getPassword().trim().equals(password.trim())) {

            generatedOtp = String.format("%06d", new Random().nextInt(1000000));


            System.out.println(">>> LOGIN SUCCESS: " + username);
            System.out.println(">>> GENERATED OTP: " + generatedOtp);


            return new UserDto(
                    user.getUsername(),
                    user.getPassword(),
                    user.getEmail(),
                    "Admin"
            );
        }

        System.out.println(">>> LOGIN FAILED: Invalid credentials for " + username);
        return null;
    }

    @Override
    public boolean verifyOtp(String inputOtp) throws Exception {
        if (inputOtp == null || inputOtp.isEmpty()) {
            throw new Exception("OTP cannot be empty");
        }

        if (generatedOtp != null && generatedOtp.equals(inputOtp)) {
            generatedOtp = null;
            return true;
        } else {
            throw new Exception("Invalid OTP Code");
        }
    }



}