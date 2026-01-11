package org.example.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Menu {

    @Id
    private String id;

    private String name;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "parent_menu_id")
    private Menu parentMenu;

    @OneToMany(mappedBy = "parentMenu")
    private List<Menu> subMenus = new ArrayList<>();

    @OneToMany(mappedBy = "menu")
    private List<MenuItem> menuItems = new ArrayList<>();

    public Menu() {
    }

    public String getId() {return id;}

    public void setId(String id) {this.id = id;}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public Menu getParentMenu() {return parentMenu;}

    public void setParentMenu(Menu parentMenu) {this.parentMenu = parentMenu;}

    public List<Menu> getSubMenus() {return subMenus;}

    public List<MenuItem> getMenuItems() {return menuItems;}

    public void setMenuItems(List<MenuItem> menuItems) {this.menuItems = menuItems;}

    public User getUser() {return user;}

    public void setUser(User user) {this.user = user;}

}
