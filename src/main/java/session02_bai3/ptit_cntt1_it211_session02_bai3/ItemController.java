package session02_bai3.ptit_cntt1_it211_session02_bai3;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/items")

// Đánh dấu ở cấp độ class
//@RequestMapping(
//        value = "/api/items",
//        produces = {
//                MediaType.APPLICATION_JSON_VALUE,
//                MediaType.APPLICATION_XML_VALUE
//        }
//)

public class ItemController {

    @JacksonXmlRootElement(localName = "items")
    @NoArgsConstructor
    @AllArgsConstructor
    @Setter
    @Getter
    public static class Item {
        private Long id;
        private String name;
        private int quantity;
        private double price;
    }

    private final Map<Long, Item> items = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public ItemController() {
        items.put(1L, new Item(1L, "Nước rửa tay", 100, 25000));
        items.put(2L, new Item(2L, "Khẩu trang y tế", 500, 5000));
        nextId.set(3);
    }

    @GetMapping(produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ResponseEntity<Collection<Item>> getAllItems() {
        return ResponseEntity.ok(items.values());
    }

    @GetMapping(value = "/{id}", produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {
        Item item = items.get(id);
        if (item == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(item);
    }

    @PostMapping(consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE },
            produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ResponseEntity<Item> createItem(@RequestBody Item item) {
        Long id = nextId.getAndIncrement();
        item.setId(id);
        items.put(id, item);

        return ResponseEntity.created(URI.create("/api/items/" + id)).body(item);
    }

    @PutMapping(value = "/{id}",
            consumes = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE },
            produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
    public ResponseEntity<Item> updateItem(@PathVariable Long id, @RequestBody Item updatedItem) {
        Item existingItem = items.get(id);
        if (existingItem == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        existingItem.setName(updatedItem.getName());
        existingItem.setQuantity(updatedItem.getQuantity());
        existingItem.setPrice(updatedItem.getPrice());

        return ResponseEntity.ok(existingItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        Item removed = items.remove(id);
        if (removed == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.noContent().build();
    }
}
