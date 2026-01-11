package org.example.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "real_user")
public class User {

    @Id
    private String id;

    private String name;

    @OneToMany(mappedBy = "user")
    private List<Background> backgrounds = new ArrayList<>();

    @OneToOne(mappedBy = "user")
    private Menu menu;

    @ManyToMany
    @JoinTable(
            name = "user_style",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "style_id")
    )
    private List<Style> styles= new ArrayList<>();

    public User() {}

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

    public List<Background> getBackgrounds() {
        return backgrounds;
    }

    public void addBackground(Background background) {
        this.backgrounds.add(background);
        background.setUser(this);
    }

    public Menu getMenu() {
        return menu;
    }
    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    public void addStyle(Style style) {
        this.styles.add(style);
        style.getUsers().add(this);
    }
    public void removeStyle(Style style) {
        this.styles.remove(style);
        style.getUsers().remove(this);
    }
}
