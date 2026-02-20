package com.narxoz.rpg.builder;

import com.narxoz.rpg.enemy.DragonBoss;
import com.narxoz.rpg.enemy.Enemy;
import com.narxoz.rpg.factories.character.EnemyComponentFactory;

public class DragonBossBuilder implements EnemyBuilder {
    private final EnemyComponentFactory factory;

    private String name = "Dragon";
    private int health = 1000;
    private int damage = 100;

    public DragonBossBuilder(EnemyComponentFactory factory) {
        this.factory = factory;
    }

    @Override
    public EnemyBuilder setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public EnemyBuilder setHealth(int health) {
        this.health = health;
        return this;
    }

    @Override
    public EnemyBuilder setDamage(int damage) {
        this.damage = damage;
        return this;
    }

    @Override
    public Enemy build() {
        // Factory Method здесь — всегда создаём DragonBoss
        DragonBoss boss = new DragonBoss(name, health, damage);

        // Абстрактная фабрика даёт согласованные компоненты
        boss.setAbilities(factory.createAbilities());
        boss.setLootTable(factory.createLootTable());
        boss.setAIBehavior(factory.createAIBehavior());

        return boss;
    }
}