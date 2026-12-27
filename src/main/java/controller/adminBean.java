/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package controller;

import jakarta.ejb.EJB;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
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
public String adminlogin()
 {
     if(this.ademail.equals("admin@example.com")&& this.adpassword.equals("password123")){
         this.msg=null;
         return "admin?faces-redirect=true";
     }
     else {this.msg="Email or password is incorrect.";
             return "loginAdmin";
          }
 } 
public String adminlogout(){
    this.ademail=null;
    this.adpassword=null;
    return "index?faces-redirect=true";
}      
}

