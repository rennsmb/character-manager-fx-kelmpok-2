
package com.unpri.charactermanager.model;

public class Character {

    private String name;
    private CharacterType type;
    private int level;
    private int hitPoints;
    private int attackPower;
    private int mana;

    public Character(String name, CharacterType type, int level) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }

        if (type == null) {
            throw new IllegalArgumentException("Role wajib dipilih");
        }

        validateLevel(type, level);

        this.name = name;
        this.type = type;
        this.level = level;
        this.mana = 0;

        updateStats();
    }

    public Character(String name, CharacterType type) {
        this(name, type, 1);
    }

    private void validateLevel(CharacterType type, int level) {
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException("Level harus 1-99");
        }

        if (type == CharacterType.MAGE && level > 60) {
            throw new IllegalArgumentException("Level MAGE maksimal 60");
        }
    }

    private void updateStats() {
        this.hitPoints = 100 + (level * 10);
        this.attackPower = 10 + (level * 5);
    }

    public void levelUp() {
        if (level < 99 && !(type == CharacterType.MAGE && level >= 60)) {
            level++;
            updateStats();
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }
        this.name = name;
    }

    public CharacterType getType() {
        return type;
    }

    public void setType(CharacterType type) {
        if (type == null) {
            throw new IllegalArgumentException("Role wajib dipilih");
        }

        validateLevel(type, level);
        this.type = type;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        validateLevel(type, level);
        this.level = level;
        updateStats();
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        if (mana < 0) {
            throw new IllegalArgumentException("Mana tidak boleh negatif");
        }
        this.mana = mana;
    }

    public boolean isAlive() {
        return hitPoints > 0;
    }

    @Override
    public String toString() {
        return name + " [" + type + "] Lv." + level
                + " HP:" + hitPoints
                + " ATK:" + attackPower
                + " Mana:" + mana;
    }
}
