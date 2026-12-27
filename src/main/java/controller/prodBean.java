package controller;

import entities.Products;
import jakarta.ejb.EJB;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.List;
import java.util.stream.Collectors;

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
    private String category = "All";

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
        if (this.category != null && !this.category.isEmpty() && !this.category.equals("All")) {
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
        done(selectedProduct.getName() + " added. Name its photo " + imageFilePath(selectedProduct.getProductId().toString()) + ".");
        return "UBD?faces-redirect=true";
    }

    /** Opens an empty form, so details from an earlier edit don't carry over. */
    public String newProduct() {
        this.selectedProduct = new Products();
        return "insertB?faces-redirect=true";
    }

    /** Confirms on the next page and clears the form. */
    private void done(String text) {
        FacesContext context = FacesContext.getCurrentInstance();
        context.getExternalContext().getFlash().setKeepMessages(true);
        context.addMessage(null, new FacesMessage(text));
        this.selectedProduct = new Products();
    }

    public String update(Products product) {
        this.selectedProduct = product;
        return "insertB?faces-redirect=true";
    }

    public String saveUpdate() {
        if (this.selectedProduct != null) {
            this.ProductsFacade.edit(this.selectedProduct);
            done(this.selectedProduct.getName() + " saved.");
        }
        return "UBD?faces-redirect=true";
    }

    public void delete(Products product) {
        this.ProductsFacade.remove(product);
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(product.getName() + " deleted."));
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

    /** The product's photo, or a placeholder when there is no file for it. */
    public String imageFor(Integer productId) {
        String file = imageFilePath(String.valueOf(productId));
        boolean exists = FacesContext.getCurrentInstance().getApplication()
                .getResourceHandler().createResource(file, "images") != null;
        return exists ? file : "placeholder.svg";
    }

    /** The first four products in stock, for the home page. */
    public List<Products> getFeatured() {
        return ProductsFacade.findAll().stream()
                .filter(p -> p.getStock() > 0).limit(4).collect(Collectors.toList());
    }

    /** Category names. The query returns strings, although findCategory() is typed as products. */
    public List<String> getCategoryNames() {
        return ((List<?>) ProductsFacade.findCategory()).stream()
                .filter(c -> c != null && !c.toString().isBlank())
                .map(Object::toString).sorted().collect(Collectors.toList());
    }
}
