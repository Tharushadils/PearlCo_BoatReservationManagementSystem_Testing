package lk.pearlco.boatreservation.bo;

import lk.pearlco.boatreservation.bo.custom.impl.*;

public class BOFactory {
    private static BOFactory boFactory;

    private BOFactory() {}

    public static BOFactory getBoFactory() {
        return (boFactory == null) ? boFactory = new BOFactory() : boFactory;
    }

    public enum BOTypes {
        CUSTOMER, ITEM, PURCHASE_ORDER, RESERVATION, PAYMENT,DASHBOARD,TIME_SLOT,AVAILABILITY,REFUND,USER
    }

    public SuperBO getBO(BOTypes types) {
        switch (types) {
            case CUSTOMER:
                return new CustomerBOImpl();
            case ITEM:
                return new ItemBOImpl();
            case PURCHASE_ORDER:
                return new PurchaseOrderBOImpl();
            case RESERVATION:
                return new ReservationBOImpl();
            case PAYMENT:
                return new PaymentBOImpl();
            case AVAILABILITY:
                return new AvailabilityBOImpl();
            case TIME_SLOT:
                return new TimeSlotBOImpl();
            case DASHBOARD:
                return new DashboardBOImpl();
            case REFUND: return new RefundBOImpl();
            case USER: return new UserBOImpl();
            default:
                return null;
        }
    }
}