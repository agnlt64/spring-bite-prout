package fr.cours.troc.item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

@Repository
public class InMemoryItemRepository implements ItemRepository {
    private final Map<Long, Item> items = new HashMap<>();
    private final AtomicLong nextId = new AtomicLong(1); // compteur : 1, 2, 3…

    public Item save(Item item) {
        if (item.getId() == null) {
            item.setId(nextId.getAndIncrement()); // renvoie la valeur, puis l'augmente de 1
        }
        items.put(item.getId(), item);
        return item;
    }

    @Override
    public List<Item> findAll() {
        return new ArrayList<>(items.values());
    }

    @Override
    public Item findById(Long id) {
        return items.get(id); // null si absent
    }

    @Override
    public Item deleteById(Long id){
        return items.remove(id);
    }

    @Override 
    public long countByOwnerId(Long ownerId) {
        return items.values().stream().filter(i -> ownerId.equals(i.getOwnerId())).count();
    }
}
