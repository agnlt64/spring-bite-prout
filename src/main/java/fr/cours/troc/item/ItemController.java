package fr.cours.troc.item;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import fr.cours.troc.item.exceptions.ItemLimitExceededException;

import java.net.URI;
import java.util.Collection;

/**
 * Contrôleur REST des objets accessibles sous le chemin {@code /items}.
 */
@RestController
@RequestMapping("/items")
public class ItemController {
    private final ItemService itemService;

    /**
     * Initialise le contrôleur avec le service des objets.
     *
     * @param itemService service chargé de rechercher et de créer les objets
     */
    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    /**
     * Route prévue pour lister les objets d'un propriétaire.
     *
     * @param ownerId identifiant du propriétaire, fourni en paramètre de requête
     * @throws UnsupportedOperationException systématiquement, car la route reste à implémenter
     */
    @GetMapping
    public ResponseEntity<Collection<Item>> getItems(@RequestParam Long ownerId) {
        Collection<Item> items = itemService.findAll();

        if(ownerId != null) {
            items = items.stream().filter(item -> item.getOwnerId().equals(ownerId)).toList();
        }

        return new ResponseEntity<>(items, HttpStatus.OK);
    }

    /**
     * Recherche un objet par son identifiant.
     *
     * @param id identifiant de l'objet recherché
     * @return une réponse HTTP 200 avec l'objet, ou HTTP 404 si l'objet est introuvable
     */
    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {
        Item item = itemService.findItemById(id);

        if(item == null)
            return ResponseEntity.notFound().build();

        return new ResponseEntity<>(item, HttpStatus.OK);
    }


    /**
     * Soumet un nouvel objet au service de création.
     *
     * @param request requête contenant le nom, l'identifiant du propriétaire et la quantité
     * @return en cas de succès, une réponse HTTP 201 avec l'objet renvoyé par le service
     *         et l'en-tête {@code Location} indiquant son URI
     *         ou une réponse HTTP 400 si le propriétaire est introuvable
     */
    @PostMapping
    public ResponseEntity<Item> createItem(@RequestBody ItemRequest request) {
        Item item = new Item();
        item.setName(request.name());
        item.setOwnerId(request.ownerId());
        item.setQuantity(request.quantity());
        Item created = itemService.create(item);
        URI location = URI.create("/items/" + created.getId());
        return ResponseEntity.created(location).body(created);
    }

    /**
     * Met à jour un objet existant.
     *
     * @param request données de mise à jour
     * @param id identifiant de l'objet à mettre à jour
     * @return HTTP 200 avec l'objet mis à jour, HTTP 404 si l'objet est introuvable,
     *         ou HTTP 400 si le propriétaire est introuvable
     */
    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(@RequestBody ItemRequest request, @PathVariable Long id) {
        Item item = new Item();
        item.setName(request.name());
        item.setOwnerId(request.ownerId());
        item.setQuantity(request.quantity());
        Item updated = itemService.update(id, item);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleInvalidItem(IllegalArgumentException exception) {
        return ResponseEntity.badRequest().body(exception.getMessage());
    }

    @ExceptionHandler(ItemLimitExceededException.class)
    public ResponseEntity<String> handleItemLimitExceeded(ItemLimitExceededException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(exception.getMessage());
    }

    /**
     * Route prévue pour supprimer un objet.
     *
     * @param id identifiant de l'objet à supprimer
     * @throws UnsupportedOperationException systématiquement, car la route reste à implémenter
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Item> deleteItem(@PathVariable Long id) {
        Item item = itemService.deleteById(id);
        if (item == null)
            return ResponseEntity.notFound().build();

        return new ResponseEntity<>(item, HttpStatus.NO_CONTENT);
    }
}
