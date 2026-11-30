package fr.cours.troc.item;

public class Item {
    private Long id;
    private String name;
    private int quantity;
    private Long ownerId;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public Long getOwnerId() {
        return ownerId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
    }
}
