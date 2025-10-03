package poly.edu.model;

public class Category {
    private int id;
    private String name;

    // Constructor 
    public Category(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // START: Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    // END: Getters

    // START: Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
    // END: Setters
}