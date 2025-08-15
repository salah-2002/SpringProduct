package com.example.productapp.web;

import com.example.productapp.entities.Product;
import com.example.productapp.repositories.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {
  private final ProductRepository repo;
  public ProductController(ProductRepository repo) { this.repo = repo; }

  @GetMapping("/")
  public String home(){ return "redirect:/products"; }

  @GetMapping("/products")
  public String list(@RequestParam(defaultValue="") String keyword,
                     @RequestParam(defaultValue="0") int page,
                     @RequestParam(defaultValue="8") int size,
                     Model model){
    Page<Product> p = keyword.isBlank()
        ? repo.findAll(PageRequest.of(page, size, Sort.by("id").descending()))
        : repo.findByNameContainingIgnoreCase(keyword, PageRequest.of(page, size));
    model.addAttribute("page", p);
    model.addAttribute("keyword", keyword);
    return "products/list";
  }

  @GetMapping("/products/new")
  public String createForm(Model model){
    model.addAttribute("product", new Product());
    return "products/form";
  }

  @PostMapping("/products")
  public String create(@Valid @ModelAttribute("product") Product product, BindingResult br){
    if (br.hasErrors()) return "products/form";
    repo.save(product);
    return "redirect:/products";
  }

  @GetMapping("/products/{id}/edit")
  public String editForm(@PathVariable Long id, Model model){
    Product p = repo.findById(id).orElseThrow();
    model.addAttribute("product", p);
    return "products/form";
  }

  @PostMapping("/products/{id}")
  public String update(@PathVariable Long id, @Valid @ModelAttribute("product") Product product, BindingResult br){
    if (br.hasErrors()) return "products/form";
    product.setId(id);
    repo.save(product);
    return "redirect:/products";
  }

  @PostMapping("/products/{id}/delete")
  public String delete(@PathVariable Long id){
    repo.deleteById(id);
    return "redirect:/products";
  }
}
