public class NestedIf {
    public static void main(String[] args) {
        Double n1=1.0, n2=4.5, n3=5.2, largest;
        if (n1>=n2){
            if (n1>=n3){
                System.out.println("largest number is :"+n1);
            }
            else{
                System.out.println("largest number is:"+n3);
            }
        }
        else {
            if (n2>=n3){
                System.out.println("largest number is :"+n2);
            }
            else {
                System.out.println("largest number is :"+n3);
            }
        }
//        System.out.println("the largest number is:"+n3);
    }
}
