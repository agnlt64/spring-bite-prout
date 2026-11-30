package fr.cours.troc.item;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/items")
public class ItemController {
    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public ResponseEntity<Collection<Item>> getItems(@RequestParam String ownerId) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable String id) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    @PostMapping
    public ResponseEntity<Item> createItem(@RequestBody Item item) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(@RequestBody Item item, @PathVariable String id) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Item> deleteItem(@PathVariable String id) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }
}
