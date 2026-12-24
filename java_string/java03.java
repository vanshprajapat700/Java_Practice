package java_string;

public class java03 {
    
  public static boolean ispalindrome(String str){
  for(int i=0; i<str.length()/2; i++){
    int n = str.length();
    if(str.charAt(i) != str.charAt(n-i-1)){
        //not palindrome
        return false;

    }
  }
  return true;
  } 
  
public static void main (String arg[]){
    String str = "noon";
    System.out.println(ispalindrome(str));
}
}
