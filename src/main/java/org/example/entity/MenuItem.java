package org.example.entity;

import jakarta.persistence.*;

@Entity
public class MenuItem {

    @Id
    private String id;

    private String name;

    @ManyToOne
    private Application application;

    @OneToOne
    private Icon icon;

    @ManyToOne
    private Menu menu;

    public MenuItem() {
    }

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

    public Application getApplication() {
        return application;
    }
    public void setApplication(Application application) {
        this.application = application;
    }
    public Icon getIcon() {
        return icon;
    }
    public void setIcon(Icon icon) {
        this.icon = icon;
    }
    public Menu getMenu() {
        return menu;
    }
    public void setMenu(Menu menu) {
        this.menu = menu;
    }
}
