package com.example.inventory;

public class CategoryService {
    public interface Categories { void delete(long id); }
    public interface Dishes { long countByCategory(long id); }
    public interface SetMeals { long countByCategory(long id); }

    private final Categories categories;
    private final Dishes dishes;
    private final SetMeals setMeals;

    public CategoryService(Categories categories, Dishes dishes, SetMeals setMeals) {
        this.categories = categories; this.dishes = dishes; this.setMeals = setMeals;
    }

    public void delete(long id) {
        categories.delete(id);
    }
}
