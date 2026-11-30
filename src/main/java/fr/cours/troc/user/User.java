package fr.cours.troc.user;

public class User {
    private Long id;
    private String name;

    public Long getId() {
        return id;
    }

    public void setId(Long newId) {
        id = newId;
    } 

    public String getName() {
        return name;
    }

    public void setName(String newName) {
        name = newName;
    }
}
