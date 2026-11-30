package fr.cours.troc.item;

import java.util.List;

public interface ItemRepository {
    Item save(Item item);

    List<Item> findAll();

    Item findById(Long id);

    Item deleteById(Long id);

    long countByOwnerId(Long ownerId);
}
