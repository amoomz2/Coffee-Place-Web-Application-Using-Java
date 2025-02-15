package controller;

import entities.Products;
import jakarta.ejb.EJB;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.List;

import model.ProductsFacadeLocal;

@Named(value = "prodBean")
@SessionScoped
public class prodBean implements Serializable {
    @EJB
    private ProductsFacadeLocal ProductsFacade;

    private Products selectedProduct; // The currently selected product
    private String name;
    private double price;
    private String description;
    private int stock;
    private String category;

    public prodBean() {
        this.selectedProduct = new Products();
    }

    // Getters and Setters
    public Products getSelectedProduct() {
        return selectedProduct;
    }

    public void setSelectedProduct(Products selectedProduct) {
        this.selectedProduct = selectedProduct;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    // Methods
    public List<Products> findAll() {
        return this.ProductsFacade.findAll();
    }

    public List<Products> listProductsByCategory() {
        if (this.category != null && !this.category.isEmpty()) {
            return ProductsFacade.findProductsByCategory(this.category);
        } else {
            return ProductsFacade.findAll(); // Show all products if no category is selected
        }
    }

    public List<String> listCategories() {
        return ProductsFacade.findAllCategories(); // Return a list of categories from DB
    }

    public String insert() {
        this.ProductsFacade.create(selectedProduct);
        return "insertB";
    }

    public String update(Products product) {
        this.selectedProduct = product;
        return "insertB";
    }

    public String saveUpdate() {
        if (this.selectedProduct != null) {
            this.ProductsFacade.edit(this.selectedProduct);
        }
        return "UBD";
    }

    public void delete(Products product) {
        this.ProductsFacade.remove(product);
    }
    
    public List<String> findCategories() {
    // استدعاء من الـ facade لجلب الفئات المميزة
    return ProductsFacade.findAllCategories(); // يجب أن تُرجع قائمة من الفئات (Distinct categories)
}
    public List<Products> findProductsByCategory() {
        return this.ProductsFacade.findProductsFromGivenCategory(this.category);
    }
       


    public List<Products> getProductList() {
        return ProductsFacade.findAll(); 
    }

    public List<Products> getCoffeeProducts() {
        return ProductsFacade.findByCategory("coffee");
    }

    public List<Products> findCategory() {
        return this.ProductsFacade.findCategory();
    }
    public List<Products> displayQunM15()
{
    return this.ProductsFacade.findStock15();
}
public List<Products> displayQunL5()
{
    return this.ProductsFacade.findStock5();
}
public List<Products> displayQunE0()
{
    return this.ProductsFacade.findStock0();
} 
 public String imageFilePath(String productId){
        return productId+".png";
    }


}
