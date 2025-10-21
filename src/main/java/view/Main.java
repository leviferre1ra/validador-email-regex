package view;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import service.ConsomeAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();

        ConsomeAPI consomeAPI = new ConsomeAPI();

        String json = consomeAPI.getComments();

        ArrayNode rootNode = (ArrayNode) mapper.readTree(json);

        String regexEmail = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9-]+\\.[a-zA-Z]{2,6}$";

        List<String> emails = new ArrayList<>();
        List<String> emailsValidos = new ArrayList<>();
        List<String> emailsNaoValidos = new ArrayList<>();

        for (JsonNode email : rootNode) {
            String e = email.get("email").asText();

            Pattern patternEmail = Pattern.compile(regexEmail);
            Matcher matcherEmail = patternEmail.matcher(e);

            if (matcherEmail.matches()) {
                System.out.println("Válido: " + e);
            } else {
                System.out.println("Não válido: " + e);
            }

        }



    }
}
