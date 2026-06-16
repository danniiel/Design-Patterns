package Prototype;

import java.util.ArrayList;
import java.util.List;

public class Character implements Prototype<Character>{

    private String name;
    private String CharacterClass;      // Guerrero, Mago, Arquero
    private int health;
    private int attack;
    private List<Ability> skills;

    public Character(String name, String CharacterClass, int health, int attack, List<Ability> skills) {
        this.name = name;
        this.CharacterClass = CharacterClass;
        this.health = health;
        this.attack = attack;
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCharacterClass() {
        return CharacterClass;
    }

    public void setCharacterClass(String characterClass) {
        this.CharacterClass = characterClass;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public List<Ability> getSkills() {
        return skills;
    }

    public void setSkills(List<Ability> skills) {
        this.skills = skills;
    }

    @Override
    public String toString() {
        return "Character{" +
                "nombre='" + name + '\'' +
                ", clase='" + CharacterClass + '\'' +
                ", vida=" + health +
                ", ataque=" + attack +
                ", habilidades=" + skills +
                '}';
    }

    @Override
    public Character clone() {
        // Clona la lista de habilidades individualmente
        List<Ability> clonedSkills= new ArrayList<>();
        for (Ability h : this.skills) {
            clonedSkills.add(new Ability(h.getName(), h.getPower()));
        }
        return new Character(this.name, this.CharacterClass,
                             this.health, this.attack, clonedSkills);
    }
}
