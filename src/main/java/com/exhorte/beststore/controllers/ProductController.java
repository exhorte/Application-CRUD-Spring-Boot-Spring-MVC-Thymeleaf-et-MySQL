package com.exhorte.beststore.controllers;

import com.exhorte.beststore.models.ProductDto;
import com.exhorte.beststore.models.Product;
import com.exhorte.beststore.services.ProductRepository;

import java.nio.file.Path;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Date;
import java.util.List;

// ProductController class
@Controller
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    // show product list
    @GetMapping({"", "/"})
    public String showProductList(Model model){
        List<Product> products = repo.findAll();
        model.addAttribute("products", products);
        return "product/ListProduct";
    }
    
    // show create page
    @GetMapping("/create")
    public String showCreateProductForm(Model model) {
        ProductDto productDto = new ProductDto();
        model.addAttribute("productDto", productDto);
        return "product/CreateProduct";
    }
    
    // create product
    @PostMapping("/create")
    public String createProduct(@Valid @ModelAttribute ProductDto productDto, BindingResult result) {
        if (productDto.getImageFile().isEmpty()) {
            result.addError(new FieldError("productDto", "imageFile", "The image file is required"));
        }

        if (result.hasErrors()){
            return "product/CreateProduct";
        }
            return "redirect:/products";
    }

    // show edit page
    @GetMapping ("/edit")
    public String showEditPage (
    Model model,
    @RequestParam int id
    ) {

    try {
        // find product by id
        Product product = repo.findById(id) .get ();
        model.addAttribute ("product", product) ;

        // create productDto
        ProductDto productDto = new ProductDto () ;
        productDto.setName (product.getName () );
        productDto.setBrand (product.getBrand () );
        productDto. setCategory (product.getCategory () ) ;
        productDto.setPrice(product.getPrice());
        productDto.setDescription (product.getDescription () );

        model.addAttribute ("productDto", productDto) ;
    }

    catch (Exception ex) {
        System. out.println ("Exception: " + ex.getMessage () ) ;
        return "redirect:/products";
    }

    return "product/EditProduct";
    }

    // update product
    @PostMapping("/edit")
    public String updateProduct(
    Model model,
    @RequestParam int id,
    @Valid @ModelAttribute ProductDto productDto,
    BindingResult result
    ) {
        
        Product product = repo.findById(id).get();
        model.addAttribute("product", product);

        if(result.hasErrors()){
            return "product/EditProduct";
        }

        try{
            if (!productDto.getImageFile().isEmpty()){
                // delete old image
                String uploadDir = "public/images/";
                Path oldImagePath = Paths.get(uploadDir + product.getImageFileName());

                try {
                    Files.delete(oldImagePath);
                }
                catch (Exception ex) {
                    System.out.println("Exception: " + ex.getMessage());
                }

                // save new image file
                MultipartFile image = productDto.getImageFile();
                Date createdAt = new Date();
                String storageFileName = createdAt.getTime() + " " + image.getOriginalFilename();

                try(InputStream inputStream = image.getInputStream()){
                    Files.copy(inputStream, Paths.get(uploadDir + storageFileName),
                    StandardCopyOption.REPLACE_EXISTING);
                }
                product.setImageFileName(storageFileName);
            }
        }
        catch (Exception ex){
            System.out.println("Exception: " + ex.getMessage());
        }

        // update product fields
        product.setName(productDto.getName());
        product.setBrand(productDto.getBrand());
        product.setCategory(productDto.getCategory());
        product.setPrice(productDto.getPrice());
        product.setDescription(productDto.getDescription());
        
        repo.save(product);
        
        return "redirect:/products";
    }

    @GetMapping ("/delete")
    public String deleteProduct (
        @RequestParam int id) {

        try {
            Product product = repo.findById (id).get();

            Path imagePath = Paths.get("public/images/" + product.getImageFileName());

            try{
                Files.delete(imagePath);
            }
            catch (Exception ex) {
                System.out.println ("Exception: " + ex.getMessage () ) ;
            }

            // delete product
            repo.delete(product);
        }
        catch (Exception ex) {
            System.out.println ("Exception: " + ex.getMessage () ) ;
        }
    return "redirect:/products";
    }
}
