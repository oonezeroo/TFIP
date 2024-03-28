package ibf2023.day13addressbook.controller;



import java.io.IOException;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.annotation.JsonGetter;
import com.fasterxml.jackson.annotation.JsonCreator.Mode;

import ibf2023.day13addressbook.Contacts;
import ibf2023.day13addressbook.model.Addressbook;
import jakarta.validation.Valid;

@Controller
@RequestMapping
public class AddressBookController {

   

    @GetMapping
    public ModelAndView goFormPage(){
        ModelAndView mav = new ModelAndView("form");
        Addressbook addressBook = new Addressbook();
        mav.addObject("addressbook", addressBook);
        return mav;
    }


    @PostMapping("/contact")
    public ModelAndView postContact(@ModelAttribute("addressbook") @Valid Addressbook addressbook, BindingResult bindings) throws IOException{
        ModelAndView mav = new ModelAndView("form");
        if (bindings.hasErrors()) {
            return mav;
        }
        if (validateAge(addressbook.getBirthDate()) < 11 ) {
            System.out.println("underage");
            return mav;
        } 

        Contacts contacts = new Contacts();
        contacts.saveContact(addressbook.getId(), addressbook);
        mav.setStatus(HttpStatusCode.valueOf(200));
        System.out.println(addressbook.toString());

        return mav;
    }


    public int validateAge(Date dob){
        LocalDate now = LocalDate.now();
        Period period = Period.between(dob.toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), now);
        int age = period.getYears();
        return age;
    }


    @GetMapping("/contact/{id}")
    public ModelAndView getContact(@PathVariable("id") String id) throws IOException{
        ModelAndView mav = new ModelAndView();
        Contacts contact = new Contacts();
        Addressbook address = (contact.getContact(id)).getBody();

        if (address == null) {
        
            mav.setViewName("redirect:/error.html");
            return mav;
        }
        mav.addObject("address", address);
        System.out.println(address.getBirthDate().toString());
        mav.setViewName("address");
        return mav;
    }

    @GetMapping("/contacts")
    public ModelAndView listAll(){
        ModelAndView mav = new ModelAndView("list");
        Contacts contacts = new Contacts();
        List<String> files = contacts.getListOfFilePaths();
        System.out.println(files.toString());
        mav.addObject("files", files);
        return mav;

    }

    
}
