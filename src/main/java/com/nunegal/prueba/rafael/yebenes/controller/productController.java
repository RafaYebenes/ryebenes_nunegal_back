package com.nunegal.prueba.rafael.yebenes.controller;
import java.util.List;
import java.util.Optional;

import com.nunegal.prueba.rafael.yebenes.model.Product;
import com.nunegal.prueba.rafael.yebenes.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/product")
public class productController {

    @Autowired
    ProductService productService;

    @GetMapping("/{productId}/similar")
    public List<Optional<Product>> getSimilarProduct(@PathVariable("productId") Integer productId){
        return productService.getProductSimilarities(productId);
    }

}
