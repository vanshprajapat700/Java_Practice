package java_string;

public class java02 {
     
    public static void printletters(String str){
        for(int i=0; i<str.length(); i++){
            System.out.print(str.charAt(i)+" ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {

        //concatenation    
    String firstname = "vansh";
    String lastname = "prajapat";
    String fullname = firstname +" "+ lastname;
    System.out.println(fullname);

       //print letter at any idex
    //System.out.println(fullname.charAt(0));
    printletters(fullname);
    }
}
