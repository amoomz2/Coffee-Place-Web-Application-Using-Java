/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package controller;

import entities.Orderdetails;
import entities.Products;
import jakarta.ejb.EJB;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.List;
import model.OrderdetailsFacadeLocal;

/**
 *
 * @author 96894
 */
@Named(value = "cartBean")
@SessionScoped
public class cartBean implements Serializable {
   
    @EJB
    private OrderdetailsFacadeLocal OrderdetailsFacade;
    private Orderdetails orderDetails = new Orderdetails();
    private Products products=new Products();

    public Products getProducts() {
        return products;
    }

    public void setProducts(Products products) {
        this.products = products;
    }
    
    public Orderdetails getOrderDetails() {
        return orderDetails;
    }

    public void setOrderDetails(Orderdetails orderDetails) {
        this.orderDetails = orderDetails;
    }

    public cartBean() {
    }

    // Insert new order detail
    public String insert(Products item) {
        this.orderDetails.setName(item.getName());
        this.orderDetails.setCategory(item.getCategory());
        this.orderDetails.setStock(item.getStock());
        this.orderDetails.setPrice(item.getPrice());
        this.OrderdetailsFacade.create(orderDetails);

        return "proudcts"; // Redirect to order details page
    }

    // Display all order details
    public List<Orderdetails> displayView() {
        return this.OrderdetailsFacade.findAll();
    }

    // Delete an order detail
    public void delete(Orderdetails orderDetails) {
        this.OrderdetailsFacade.remove(orderDetails);
    }

    // Display the sum of prices (if applicable)
    public List<Orderdetails> displaySum() {
        // Assuming you have a method to calculate sum price in your facade
        return this.OrderdetailsFacade.findSumPrice();
    }
}
