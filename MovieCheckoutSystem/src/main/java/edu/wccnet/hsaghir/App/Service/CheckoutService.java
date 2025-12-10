package edu.wccnet.hsaghir.App.Service;

import edu.wccnet.hsaghir.App.Entity.Checkout;
import java.util.List;

public interface CheckoutService {
    boolean checkoutMovie(int customerId, int movieId);
    boolean returnMovie(int customerId, int movieId);
    List<Checkout> getCheckoutHistory(int customerId);
}