/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

import entities.Orderdetails;
import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author 96894
 */
@Local
public interface OrderdetailsFacadeLocal {

    void create(Orderdetails orderdetails);

    void edit(Orderdetails orderdetails);

    void remove(Orderdetails orderdetails);

    Orderdetails find(Object id);

    List<Orderdetails> findAll();

    List<Orderdetails> findRange(int[] range);

    int count();

    public List<Orderdetails> findSumPrice();
    
}
