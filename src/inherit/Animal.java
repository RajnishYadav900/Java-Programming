package inherit;

public class Animal {
    String breed;
    String colour;
    String name;

    public Animal(String breed, String colour, String name) {
        this.breed = breed;
        this.colour = colour;
        this.name = name;
    }

    void test(){
        System.out.println(" i am test method of animals");
    }
}
