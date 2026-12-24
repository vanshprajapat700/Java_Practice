package java_string;

public class java08 {
    public static void main(String[] args) {
      StringBuilder sb = new StringBuilder("");
      for(char ch='a'; ch<='z';ch++){
        sb.append(ch);
        //abcdefghijklmnopqrstuvwxyz
        //0(26)
        System.out.print(ch);
    }

      System.out.println(sb.length());

    }
}
