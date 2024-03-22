package ibf2023.day19revision.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
// import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import ibf2023.day19revision.model.Order;
import ibf2023.day19revision.service.OrderService;
import jakarta.json.JsonObject;

// @RestController
@Controller
@RequestMapping
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping(path = "/api/order", // method resource
            consumes = MediaType.APPLICATION_JSON_VALUE, // content type
            produces = MediaType.APPLICATION_JSON_VALUE // accept
    )
    @ResponseBody // if use restcontroller we dont need this
    public ResponseEntity<String> postOrder(@RequestBody String payload) throws JsonProcessingException { // getting web
                                                                                                          // response
                                                                                                          // body

        System.err.println(payload); // check if reading payload from web

        Order order = orderService.jsonToObject(payload); // convert payload data into java obj

        if (order != null) {
            ObjectMapper mapper = new ObjectMapper();
            String resp = mapper.writeValueAsString(order); // convert java obj into json string
            System.out.println("rsp" + resp);

            return ResponseEntity.ok().body(resp); // return resp entity
        } else {
            String errorMessage = "Order submission failed. Please check your input.";
            return ResponseEntity.badRequest().body(errorMessage);
        }

    }

}
