
package com.SpringBootMVC.ExpensesTracker.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "category")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name")
    private String name;

    // Default Constructor
    public Category() {
    }

    // Parameterized Constructor
    public Category(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter
    public Integer getId() {
        return id;
    }

    // Setter
    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Category{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
