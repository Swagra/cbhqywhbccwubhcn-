package com.kodnest.Spring;

import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int pid;

    @Column
    private String pname;

    @Column
    private String pimg;

    @ManyToOne
    @JoinColumn(name = "categoryid") // FK to Category
    private Category category;

    @Column
    private int price;

    @Column
    private int stock;

    // Constructors
    public Product() {}

    public Product(String pname, String pimg, Category category, int price, int stock) {
        this.pname = pname;
        this.pimg = pimg;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    // Getters & Setters
    public int getPid() { return pid; }
    public void setPid(int pid) { this.pid = pid; }

    public String getPname() { return pname; }
    public void setPname(String pname) { this.pname = pname; }

    public String getPimg() { return pimg; }
    public void setPimg(String pimg) { this.pimg = pimg; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}
