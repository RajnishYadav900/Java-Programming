package inherit;

public class car extends vehicle {
    void groundClearance() {
    }
    void speed() {
        System.out.println("mero speed 120km/hr");
        }
    }
   class test{
       public static void main(String[] args) {
           car c=new car();
           c.speed();
           c.mileage();
           c.power();
       }
   }


