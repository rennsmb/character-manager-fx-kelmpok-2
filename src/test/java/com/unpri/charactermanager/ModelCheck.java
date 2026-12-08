
package com.unpri.charactermanager;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

public class ModelCheck {

    public static void main(String[] args) {

        System.out.println("=== MODEL CHECK ===");

        // 1. Membuat Character
        Character arjuna = new Character("Arjuna", CharacterType.WARRIOR, 5);
        System.out.println("1. Create Character: " + arjuna);

        // 2. Menguji Level Up
        arjuna.levelUp();
        System.out.println("2. Level Up: " + arjuna.getLevel());

        // 3. Menguji validasi nama
        boolean nameValidation = false;
        try {
            new Character("", CharacterType.MAGE, 1);
        } catch (IllegalArgumentException e) {
            nameValidation = true;
        }
        System.out.println("3. Name Validation: " + nameValidation);

        // 4. Menguji validasi level
        boolean levelValidation = false;
        try {
            new Character("Test", CharacterType.MAGE, 100);
        } catch (IllegalArgumentException e) {
            levelValidation = true;
        }
        System.out.println("4. Level Validation: " + levelValidation);

        // 5. Menguji duplikasi nama
        CharacterManager manager = new CharacterManager();
        manager.addCharacter(arjuna);
        manager.addCharacter(new Character("Merlin", CharacterType.MAGE, 8));

        boolean duplicateValidation = false;
        try {
            manager.addCharacter(new Character("ARJUNA", CharacterType.ARCHER, 3));
        } catch (IllegalArgumentException e) {
            duplicateValidation = true;
        }
        System.out.println("5. Duplicate Name Validation: " + duplicateValidation);

        // 6. Menguji rata-rata level
        System.out.println("6. Average Level: " + manager.getAverageLevel());

        CharacterManager emptyManager = new CharacterManager();
        System.out.println("   Empty Average: " + emptyManager.getAverageLevel());

        System.out.println("=== CHECK SELESAI ===");

        // 7. Menguji batas maksimal level MAGE
        boolean mageValidation = false;
        try {
            new Character("MageTest", CharacterType.MAGE, 61);
        } catch (IllegalArgumentException e) {
            mageValidation = true;
        }
        System.out.println("7. MAGE Maximum Level Validation: " + mageValidation);

    }
    
}

