package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {

    private final List<Character> characters = new ArrayList<>();

    public void addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Character tidak boleh null");
        }

        if (isNameTaken(character.getName())) {
            throw new IllegalArgumentException("Nama sudah digunakan");
        }

        characters.add(character);
    }

    public Character findByName(String name) {
        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name)) {
                return character;
            }
        }
        return null;
    }

    public boolean removeCharacter(String name) {
        Character character = findByName(name);

        if (character != null) {
            characters.remove(character);
            return true;
        }

        return false;
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0;
        }

        int total = 0;

        for (Character character : characters) {
            total += character.getLevel();
        }

        return (double) total / characters.size();
    }

    public boolean isNameTaken(String name) {
        for (Character character : getAllCharacters()) {
            if (character.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }

        return false;
    }

    public List<Character> findByType(CharacterType type) {
        List<Character> result = new ArrayList<>();

        for (Character character : characters) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    public Character findStrongest() {
        Character strongest = null;

        for (Character character : characters) {
            if (strongest == null
                    || character.getAttackPower() > strongest.getAttackPower()) {
                strongest = character;
            }
        }

        return strongest;
    }

    public int countByType(CharacterType type) {
        int count = 0;

        for (Character character : characters) {
            if (character.getType() == type) {
                count++;
            }
        }

        return count;
    }

    public boolean renameCharacter(String oldName, String newName) {
        Character character = findByName(oldName);

        if (character == null || isNameTaken(newName)) {
            return false;
        }

        character.setName(newName);
        return true;
    }
}