package fr.cours.troc.item;


import org.springframework.http.HttpStatus;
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
    public ResponseEntity<Collection<Item>> getItems(@RequestParam Long ownerId) {
        Collection<Item> items = itemService.findAll();

        if(ownerId != null) {
            items = items.stream().filter(item -> item.getOwnerId().equals(ownerId)).toList();
        }

        return new ResponseEntity<>(items, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {
        Item item = itemService.findItemById(id);

        if(item == null)
            return ResponseEntity.notFound().build();

        return new ResponseEntity<>(item, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Item> createItem(@RequestBody ItemRequest item) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(@RequestBody ItemRequest item, @PathVariable String id) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Item> deleteItem(@PathVariable Long id) {
        Item item = itemService.deleteById(id);
        if (item == null)
            return ResponseEntity.notFound().build();

        return new ResponseEntity<>(item, HttpStatus.NO_CONTENT);
    }
}
