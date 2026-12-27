/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package controller;

import entities.Customers;
import jakarta.ejb.EJB;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import model.CustomersFacadeLocal;

/**
 *
 * @author 96894
 */
@Named(value = "custBean")
@SessionScoped
public class custBean implements Serializable {
    
    @EJB
    private CustomersFacadeLocal customersFacade;
    private Customers customer=new Customers();
    private String email;
    @Size(min=6,max=15)
    private String password;
    private String msg="";

    public Customers getCustomer() {
        return customer;
    }

    public void setCustomer(Customers customer) {
        this.customer = customer;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public custBean() {
    }
  public String insert()
  {
      this.customersFacade.create(customer);
      this.email=customer.getEmail();
      this.customer=new Customers();
      return "products?faces-redirect=true";
  }
 
public String login(){
  if(email.equals("omaima@gmail.com")&& password.equals("password123"))
  {
      return "products?faces-redirect=true";
  }
  else{
      this.msg="Account's Invalid!";
          return "login";
     }
  }

public String logout(){
    this.email=null;
    this.password=null;
    return "index?faces-redirect=true";
}

}
