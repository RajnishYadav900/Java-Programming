package inherit;

public class cow extends Animal {
    int no_legs;
    public cow(String breed,String colour,String name,int no_legs){
        super(breed,colour,name);
        this.no_legs=no_legs;
    }
    void sound(){
        System.out.println("i will sound mow mow mow");
    }
}
