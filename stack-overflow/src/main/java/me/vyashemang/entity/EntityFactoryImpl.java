package me.vyashemang.entity;

public class EntityFactoryImpl implements EntityFactory {
    @Override
    public Entity createEntity(EntityType type) {
        switch (type) {
            case QUESTION:
                return new Question();
            case ANSWER:
                return new Answer();
            case COMMENT:
                return new Comment();
            default:
                throw new IllegalArgumentException("Unknown entity type");
        }
    }
}
