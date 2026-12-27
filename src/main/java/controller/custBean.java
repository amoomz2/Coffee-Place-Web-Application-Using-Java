/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package controller;

import entities.Customers;
import jakarta.ejb.EJB;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.http.HttpServletRequest;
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
    private String password;
    private String msg="";
    private boolean loggedIn;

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

    /** Creates the account and logs the customer in. */
    public String insert() {
        if (!customersFacade.findByEmail(customer.getEmail()).isEmpty()) {
            FacesContext.getCurrentInstance().addMessage("register:email", new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "This email already has an account. Log in instead.", null));
            return null;
        }
        customer.setEmail(customer.getEmail().trim());
        customer.setPassword(Passwords.hash(customer.getPassword()));
        customersFacade.create(customer);
        customer = new Customers();
        return welcome();
    }

    public String login() {
        for (Customers found : customersFacade.findByEmail(email)) {
            if (Passwords.matches(password, found.getPassword())) {
                if (Passwords.needsHash(found.getPassword())) {
                    found.setPassword(Passwords.hash(password));
                    customersFacade.edit(found);
                }
                return welcome();
            }
        }
        password = null;
        msg = "Email or password is incorrect.";
        return null;
    }

    private String welcome() {
        // A new session id, so one seen before log in is no use afterwards.
        ((HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest()).changeSessionId();
        loggedIn = true;
        password = null;
        msg = "";
        return "products?faces-redirect=true";
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "index?faces-redirect=true";
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }
}
