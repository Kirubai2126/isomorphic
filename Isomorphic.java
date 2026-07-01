import java.util.Scanner;
public class Isomorphic{
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      String s1=sc.nextLine();
      String s2=sc.nextLine();
      boolean isIsomorphic=true;
      if(s1.length()!=s2.length()){
        //isIsomorphic=false;
        System.out.print("Not Isomorphic");
        return;
      } 
      else{
          for(int i=0;i<s1.length();i++){
              for(int j=0;j<s1.length();j++){
                   if(s1.charAt(i)==s1.charAt(j) && s2.charAt(i)!=s2.charAt(j)){
                        isIsomorphic=false;
                        break;
                    }
                   if(s1.charAt(i)!=s1.charAt(j) && s2.charAt(i)==s2.charAt(j)){
                       isIsomorphic=false;
                       break;
                   }
               }
           }
        }
       if(isIsomorphic ) {
        System.out.print("Isomorphic");
       }
       else{
        System.out.print("Not Isomorphic");
       }
    }
}
