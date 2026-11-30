package fr.cours.troc.item;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.cours.troc.item.exceptions.ItemLimitExceededException;
import fr.cours.troc.user.UserRepository;

@Service 
public class ItemService {
    private final ItemRepository items;
    private final UserRepository users;
    private final ItemProperties properties;

    public ItemService(ItemRepository items, UserRepository users, ItemProperties properties) {
        this.users = users;
        this.items = items;
        this.properties = properties;
    }

    public List<Item> findAll() {
        return items.findAll();
    }

    public Item create(Item item) {
        if (items.countByOwnerId(item.getOwnerId()) >= properties.maxPerUser()) {
            throw new ItemLimitExceededException("Number of items for a given user can't be greater than " + properties.maxPerUser());
        }
        return save(item);
    }


    public Item update(Long id, Item item) {
        if (items.findById(id) == null) {
            return null;
        }
        item.setId(id);
        return save(item);
    }

    private Item save(Item item) {
        if (users.findById(item.getOwnerId()) == null) {
            throw new IllegalArgumentException("Utilisateur introuvable : " + item.getOwnerId());
        }
        return items.save(item);
    }

    public Item findItemById(Long id) {
        return items.findById(id);
    }

    public Item deleteById(Long id) {
        Item item = items.deleteById(id);
        return item;
    }
}
