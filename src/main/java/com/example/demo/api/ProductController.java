package com.example.demo.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/products")
@Tag(name = "Products", description = "Simple product API")
public class ProductController {

  private final Map<Long, ProductResponse> store = new ConcurrentHashMap<>();
  private final AtomicLong seq = new AtomicLong(2);

  public ProductController() {
    store.put(1L, new ProductResponse(1L, "Keyboard", new BigDecimal("99.99")));
    store.put(2L, new ProductResponse(2L, "Mouse", new BigDecimal("49.99")));
  }

  @GetMapping
  @Operation(summary = "Get all products")
  public List<ProductResponse> getAll() {
    return new ArrayList<>(store.values());
  }

  @GetMapping("/{id}")
  @Operation(summary = "Get product by id")
  public ProductResponse getById(@PathVariable Long id) {
    ProductResponse p = store.get(id);
    if (p == null) throw new NoSuchElementException("Product not found: " + id);
    return p;
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Create product")
  public ProductResponse create(@Valid @RequestBody CreateProductRequest req) {
    long id = seq.incrementAndGet();
    ProductResponse p = new ProductResponse(id, req.name(), req.price());
    store.put(id, p);
    return p;
  }

  @ExceptionHandler(NoSuchElementException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  public Map<String, String> handleNotFound(NoSuchElementException ex) {
    return Map.of("error", ex.getMessage());
  }
}