package edu.wccnet.hsaghir.App.DAO;

import edu.wccnet.hsaghir.App.Entity.Checkout;
import java.util.List;

public interface CheckoutDAO {
    void saveCheckout(Checkout checkout);
    void updateCheckout(Checkout checkout);
    List<Checkout> getCheckoutHistoryByCustomerId(int customerId);
    List<Checkout> getActiveCheckoutsByCustomerId(int customerId);
    Checkout getActiveCheckout(int customerId, int movieId);
}