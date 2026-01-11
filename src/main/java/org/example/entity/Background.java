package org.example.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Background {

    @Id
    private String id;

    private String name;

    @ManyToOne
    private User user;

    private boolean selected;

    public Background(){}

    public String getId(){return this.id;}

    public void setId(String id){this.id=id;}

    public String getName(){return this.name;}

    public void setName(String name){this.name=name;}

    public User getUser(){return this.user;}

    public void setUser(User user){this.user=user;}

    public boolean isSelected(){return this.selected;}

    public void setSelected(boolean selected){this.selected=selected;}
}
