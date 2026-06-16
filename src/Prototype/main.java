package Prototype;

import java.util.Arrays;

public class main {
    public static void main(String[] args) {
        // Crear personajes base
        Character guerreroBase = new Character("Guerrero", "Guerrero", 100, 50,
                                               Arrays.asList(new Ability("Golpe", 30), new Ability("Escudo", 20)));

        // Mago base
        Character magoBase = new Character("Mago", "Mago", 60, 90,
                                           Arrays.asList(new Ability("Bola de fuego", 80),
                                                         new Ability("Escudo mágico", 40)));

        // Arquero base
        Character arqueroBase = new Character("Arquero", "Arquero", 75, 65,
                                              Arrays.asList(new Ability("Flecha", 45),
                                                            new Ability("Lluvia de flechas", 70)));

// Registrar prototipos
        CharacterRegistration registro = new CharacterRegistration();
        registro.register("guerrero", guerreroBase);
        registro.register("mago", magoBase);
        registro.register("arquero", arqueroBase);

// Clonar y personalizar sin afectar el original
        Character g1 = registro.getCharacter("guerrero");
        g1.setName("Leonidas");
        g1.setHealth(120);

        Character g2 = registro.getCharacter("guerrero");
        g2.setName("Maximus");
        g2.setAttack(80);

        Character mago1 = registro.getCharacter("mago");
        mago1.setName("Gandalf");

        Character arquero1 = registro.getCharacter("arquero");
        arquero1.setName("Legolas");
        arquero1.setHealth(90);

// El original no cambió
        System.out.println(guerreroBase);
        System.out.println(g1);
        System.out.println(g2);
        System.out.println(mago1);
        System.out.println(arquero1);
    }
}
