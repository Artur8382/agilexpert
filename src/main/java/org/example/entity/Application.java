package org.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Application {

    @Id
    private String id;

    private String name;

    @OneToMany(mappedBy = "application")
    private List<MenuItem> menuItem = new ArrayList<>();

    public Application() {}

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public List<MenuItem> getMenuItems() {
        return menuItem;
    }
    public void setMenuItems(List<MenuItem> menuItem) {
        this.menuItem = menuItem;
    }
}
