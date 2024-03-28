package ibf2023.day18.service;

import java.util.Date;

import org.springframework.http.MediaType;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import ibf2023.day18.model.User;
import jakarta.json.Json;
import jakarta.json.JsonObject;

@Service
public class HttpbinService {



    public void postByJson(User user) {
        JsonObject data = Json.createObjectBuilder()
                .add("name", user.name())
                .add("email", user.email())
                .build();

        RequestEntity<String> req = RequestEntity
                .post("https://httpbin.org/post") // httpbin.org is for echoing back the request data in the response, helps with debug & test
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .header("X-Date", new Date().toString()) // YOU CAN ADD HEADER TOO
                .body(data.toString());

        RestTemplate template = new RestTemplate();
        ResponseEntity<String> resp = template.exchange(req, String.class);

        System.out.printf(">>> body: %s\n", resp.getBody());
    }



    public void postByUrlEncodedForm(User user) {
        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("name", user.name());
        form.add("email", user.email());
        form.add("hobbies", "jogging");
        form.add("hobbies", "swimming");
        form.add("hobbies", "travelling");

        // construct our own form and content type etc to conduct the call ourselves
        RequestEntity<MultiValueMap<String, String>> post = RequestEntity
                .post("https://httpbin.org/post")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .accept(MediaType.APPLICATION_JSON)
                .body(form);

        RestTemplate template = new RestTemplate();
        ResponseEntity<String> resp = template.exchange(post, String.class);
        System.out.println(">>>>>>> formbody    " + resp.getBody());
    }

}
