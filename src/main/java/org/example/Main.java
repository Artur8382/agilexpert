package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.example.entity.*;

import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        // Create EntityManagerFactory
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");
        EntityManager em = emf.createEntityManager();

        try {

            em.getTransaction().begin();


            User user = new User();
            user.setId(UUID.randomUUID().toString());
            user.setName("Artur");


            Menu mainMenu = new Menu();
            mainMenu.setId(UUID.randomUUID().toString());
            mainMenu.setName("Main Menu");
            mainMenu.setUser(user);
            user.setMenu(mainMenu);


            Menu subMenu1 = new Menu();
            subMenu1.setId(UUID.randomUUID().toString());
            subMenu1.setName("Games");
            subMenu1.setParentMenu(mainMenu);
            mainMenu.getSubMenus().add(subMenu1);

            Menu subMenu2 = new Menu();
            subMenu2.setId(UUID.randomUUID().toString());
            subMenu2.setName("Work");
            subMenu2.setParentMenu(mainMenu);
            mainMenu.getSubMenus().add(subMenu2);


            Application app1 = new Application();
            app1.setId(UUID.randomUUID().toString());
            app1.setName("Calculator");

            Application app2 = new Application();
            app2.setId(UUID.randomUUID().toString());
            app2.setName("Chess");


            Icon icon1 = new Icon();
            icon1.setId(UUID.randomUUID().toString());
            icon1.setName("calc-icon.png");

            Icon icon2 = new Icon();
            icon2.setId(UUID.randomUUID().toString());
            icon2.setName("chess-icon.png");


            MenuItem menuItem1 = new MenuItem();
            menuItem1.setId(UUID.randomUUID().toString());
            menuItem1.setName("Calculator");
            menuItem1.setApplication(app1);
            menuItem1.setIcon(icon1);
            menuItem1.setMenu(subMenu2);
            subMenu2.getMenuItems().add(menuItem1);

            MenuItem menuItem2 = new MenuItem();
            menuItem2.setId(UUID.randomUUID().toString());
            menuItem2.setName("Play Chess");
            menuItem2.setApplication(app2);
            menuItem2.setIcon(icon2);
            menuItem2.setMenu(subMenu1);
            subMenu1.getMenuItems().add(menuItem2);

            Background bg = new Background();
            bg.setId(UUID.randomUUID().toString());
            bg.setName("random.jpg");
            bg.setUser(user);
            bg.setSelected(true);
            user.getBackgrounds().add(bg);


            em.persist(user);
            em.persist(mainMenu);
            em.persist(subMenu1);
            em.persist(subMenu2);
            em.persist(app1);
            em.persist(app2);
            em.persist(icon1);
            em.persist(icon2);
            em.persist(menuItem1);
            em.persist(menuItem2);
            em.persist(bg);


            em.getTransaction().commit();

            System.out.println("Done");


            em.getTransaction().begin();
            User foundUser = em.find(User.class, user.getId());
            System.out.println("\n User: " + foundUser.getName());
            System.out.println(" Main Menu: " + foundUser.getMenu().getName());
            System.out.println(" Submenus:");
            for (Menu sub : foundUser.getMenu().getSubMenus()) {
                System.out.println("  - " + sub.getName());
                for (MenuItem item : sub.getMenuItems()) {
                    System.out.println("    → " + item.getName() + " (" + item.getApplication().getName() + ")");
                }
            }
            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}