package fr.cours.troc.item;


import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/items")
public class ItemController {
    @GetMapping
    public Collection<Item> getItems(@RequestParam String ownerId) {
        //TODO
    }

    @GetMapping("/{id}")
    public Item getItemById(@PathVariable String id) {
        //TODO
    }

    @PostMapping
    public Item createItem(@RequestBody Item item) {

    }

    @PutMapping("/{id}")
    public Item updateItem(@RequestBody Item item, @PathVariable String id) {

    }

    @DeleteMapping("/{id}")
    public Item deleteItem(@PathVariable String id) {

    }
}
