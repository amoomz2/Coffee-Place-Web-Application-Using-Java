/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package controller;

import entities.Admin;
import jakarta.ejb.EJB;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.servlet.http.HttpServletRequest;
import java.io.Serializable;
import model.AdminFacadeLocal;

/**
 *
 * @author 96894
 */
@Named(value = "adminBean")
@SessionScoped
public class adminBean implements Serializable {

    /**
     * Creates a new instance of adminBean
     */
    @EJB
    private AdminFacadeLocal AdminFacade;
    private String ademail;
    private String adpassword;
    private String msg;
    private boolean loggedIn;

    public String getAdemail() {
        return ademail;
    }

    public void setAdemail(String ademail) {
        this.ademail = ademail;
    }

    public String getAdpassword() {
        return adpassword;
    }

    public void setAdpassword(String adpassword) {
        this.adpassword = adpassword;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

   



    public adminBean() {
    }

    /** Checks the admin table. */
    public String adminlogin() {
        for (Admin admin : AdminFacade.findByEmail(ademail)) {
            if (Passwords.matches(adpassword, admin.getAdpassword())) {
                if (Passwords.needsHash(admin.getAdpassword())) {
                    admin.setAdpassword(Passwords.hash(adpassword));
                    AdminFacade.edit(admin);
                }
                // A new session id, so one seen before log in is no use afterwards.
                ((HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest()).changeSessionId();
                loggedIn = true;
                adpassword = null;
                msg = null;
                return "admin?faces-redirect=true";
            }
        }
        adpassword = null;
        msg = "Email or password is incorrect.";
        return null;
    }

    public String adminlogout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "index?faces-redirect=true";
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }
}
