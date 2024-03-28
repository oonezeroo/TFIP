package revision.task1.service;

import org.springframework.stereotype.Service;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;

import revision.task1.model.Products;
import revision.task1.repo.DataRepo;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;

import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

@Service
public class DataService {

    @Autowired
    DataRepo dataRepo;


    public List<Products> readJson() throws FileNotFoundException, IOException {
        Resource resource = new ClassPathResource("products.json");
        InputStream is = resource.getInputStream();
        BufferedReader br = new BufferedReader(new InputStreamReader(is));
        StringBuilder sb = new StringBuilder();
        String line = "";
        while ((line = br.readLine()) != null) {
            sb.append(line);
        }
        br.close();
        String jsonFile = sb.toString();

        JsonReader jsonReader = Json.createReader(new StringReader(jsonFile));
        List<Products> listOfProducts = jsonReader.readArray().stream()
                                                    .map(v -> v.asJsonObject())
                                                    .map(v -> {
                                                        Products product = new Products();
                                                        product = parseToProducts(v.toString()); 
                                                        return product;                                                        
                                                    }).toList();
        return listOfProducts;
    }


    public void saveProducts(String id, String products){
        dataRepo.saveProduct(id, products);
    }

    public List<Products> getAll() {
        Map<String, String> all = dataRepo.getAll();
        List<Products> listOfJson = new LinkedList<>();

        for (Map.Entry<String, String> product : all.entrySet()) {
            String jsonString = product.getValue();
            Products oneProduct = parseToProducts(jsonString);

            listOfJson.add(oneProduct);
        }

        return listOfJson;
    }

    public Products getById(String id) {
        String oneProduct = dataRepo.getById(id);
        Products productById = parseToProducts(oneProduct);
        return productById;
    }

    public List<Products> getByGenderProducts(String gender){
        Map<String, String> allProducts = dataRepo.getAll();
        List<Products> listOfJson = new LinkedList<>();

        for (Map.Entry<String, String> product : allProducts.entrySet()) {
            String jsonString = product.getValue();
            Products oneProduct = parseToProducts(jsonString);
            if (gender.equals("f")) {
                if (oneProduct.getCategory().equals("fragrances") || oneProduct.getCategory().equals("skincare") || oneProduct.getCategory().equals("groceries")) {
                listOfJson.add(oneProduct);
                }  
            } else if (gender.equals("m")) {
                if (oneProduct.getCategory().equals("smartphones") || oneProduct.getCategory().equals("laptops") || oneProduct.getCategory().equals("home-decoration")) {
                listOfJson.add(oneProduct);
                }
            } else {
                listOfJson.add(oneProduct);
            }
        }
        System.out.println("\n\n list by genderrrrrrr" + listOfJson.toString());
        return listOfJson;
    }


    public void deleteById(String id){
        dataRepo.deleteById(id);
    }

    public void buyById(String id){
        String updatedBuy = dataRepo.getById(id);
        System.out.println(updatedBuy + "updated by for buy");
        Products product = parseToProducts(updatedBuy);
        System.out.println("\n  after passssingggggggg" + product.toString() + "\n\n");
        product.setBuy(product.getBuy() + 1);
        product.setStock(product.getStock() -1);
        String updatedProduct = product.toString();
        dataRepo.saveBuy(id, updatedProduct);
        System.out.println("buy successfully");
    }



    public Products parseToProducts(String oneProduct) {
        JsonReader reader = Json.createReader(new StringReader(oneProduct));
        JsonObject oneJson = reader.readObject();
        Products product = new Products();
        product.setId(oneJson.getInt("id"));
        product.setTitle(oneJson.getString("title"));
        product.setDescription("description");
        product.setPrice(oneJson.getInt("price"));
        Double discount = oneJson.getJsonNumber("discountPercentage").doubleValue();
        product.setDiscountPercentage(discount);
        Double rating = oneJson.getJsonNumber("rating").doubleValue();
        product.setRating(rating);
        Integer stock = oneJson.getJsonNumber("stock").intValue();
        product.setStock(stock);
        product.setBrand(oneJson.getString("brand"));
        product.setCategory(oneJson.getString("category"));
        Long longDate = Long.valueOf(oneJson.getInt("dated"));
        Date date = new Date(longDate);
        product.setDated(date);
        product.setBuy(oneJson.getInt("buy"));
        return product;
    }

}
