/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package model;

import entities.Products;
import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author 96894
 */
@Local
public interface ProductsFacadeLocal {

    void create(Products products);

    void edit(Products products);

    void remove(Products products);

    Products find(Object id);

    List<Products> findAll();

    List<Products> findRange(int[] range);

    int count();

     List<Products> findProductsByCategory(String category);

    public List<String> findAllCategories();

    public List<Products> findByCategory(String coffee);

    public List<Products> findCategory();

    public List displayAllPCategory();

    public List<Products> findPCategory(String category);

   
    public List<Products> findProductsFromGivenCatagory(String category);

    public List<Products> findStock15();

    public List<Products> findStock5();

    public List<Products> findStock0();

    public List<Products> findProductsFromGivenCategory(String category);

    
}
