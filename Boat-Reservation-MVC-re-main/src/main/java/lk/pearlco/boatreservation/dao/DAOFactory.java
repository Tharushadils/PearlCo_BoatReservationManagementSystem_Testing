package lk.pearlco.boatreservation.dao;

import lk.pearlco.boatreservation.dao.custom.impl.*;

public class DAOFactory {
    private static DAOFactory daoFactory;

    private DAOFactory() {}

    public static DAOFactory getDaoFactory() {
        return (daoFactory == null) ? daoFactory = new DAOFactory() : daoFactory;
    }

    public enum DAOTypes {
        CUSTOMER, ITEM, ORDER, ORDER_DETAIL, RESERVATION, PAYMENT, REFUND, QUERY, TIME_SLOT, USER
    }

    public SuperDAO getDAO(DAOTypes types) {
        switch (types) {
            case CUSTOMER: return new CustomerDAOImpl();
            case ITEM: return new ItemDAOImpl();
            case ORDER: return new OrderDAOImpl();
            case ORDER_DETAIL: return new OrderDetailDAOImpl();
            case RESERVATION: return new ReservationDAOImpl();
            case PAYMENT: return new PaymentDAOImpl();
            case REFUND: return new RefundDAOImpl();
            case QUERY: return new QueryDAOImpl();
            case TIME_SLOT: return new SlotDAOImpl();
            case USER: return new UserDAOImpl();

            default: return null;
        }
    }
}