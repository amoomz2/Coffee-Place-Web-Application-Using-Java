package controller;

import entities.Orderdetails;
import entities.Products;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * The shopper's cart. It lives in the session, so every visitor has their own,
 * and nothing is written to the database.
 */
@Named(value = "cartBean")
@SessionScoped
public class cartBean implements Serializable {

    private final List<Orderdetails> lines = new ArrayList<>();
    private String paymentType = "1"; // 1 = cash, 2 = card
    private BigDecimal confirmedTotal;

    public cartBean() {
    }

    /** Adds one of the product, up to what is in stock. */
    public void insert(Products item) {
        Orderdetails line = find(item);
        int next = (line == null ? 0 : line.getQuantity()) + 1;
        if (next > item.getStock()) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Only " + item.getStock() + " of " + item.getName() + " in stock, and they are all in your cart.", null));
            return;
        }
        if (line == null) {
            line = new Orderdetails();
            line.setProductId(item);
            line.setPrice(item.getPrice());
            lines.add(line);
        }
        line.setQuantity(next);
    }

    public void decrease(Orderdetails line) {
        if (line.getQuantity() > 1) {
            line.setQuantity(line.getQuantity() - 1);
        }
    }

    public void delete(Orderdetails line) {
        // Compare products: unsaved Orderdetails have no id, so equals() treats them all as the same.
        lines.removeIf(l -> l.getProductId().equals(line.getProductId()));
    }

    public List<Orderdetails> displayView() {
        return lines;
    }

    public BigDecimal displaySum() {
        return lines.stream()
                .map(l -> l.getPrice().multiply(BigDecimal.valueOf(l.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public int getCount() {
        return lines.stream().mapToInt(Orderdetails::getQuantity).sum();
    }

    public int quantityOf(Products item) {
        Orderdetails line = find(item);
        return line == null ? 0 : line.getQuantity();
    }

    /** Empties the cart and shows the confirmation page. The order itself is not stored yet. */
    public String confirm() {
        if (lines.isEmpty()) {
            return null;
        }
        confirmedTotal = displaySum();
        lines.clear();
        return "pay?faces-redirect=true";
    }

    private Orderdetails find(Products item) {
        return lines.stream().filter(l -> l.getProductId().equals(item)).findFirst().orElse(null);
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(String paymentType) {
        this.paymentType = paymentType;
    }

    public BigDecimal getConfirmedTotal() {
        return confirmedTotal;
    }
}
