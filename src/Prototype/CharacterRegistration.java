package Prototype;

import java.util.HashMap;
import java.util.Map;

public class CharacterRegistration {
    private Map<String, Character> prototypes = new HashMap<>();

    public void register(String clave, Character character) {
        prototypes.put(clave, character);
    }

    public Character getCharacter(String clave) {
        return prototypes.get(clave).clone(); // ← siempre retorna un clon
    }
}
