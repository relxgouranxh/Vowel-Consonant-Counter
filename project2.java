import java.util.Scanner;
public class project2 {
    public static void main(String[] args) {
        // Count Vowels and Consonent
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Sentence : ");
        int total=0;
        int Consonents=0;
        int vowels=0;
        String str=sc.nextLine();
        int i=0;
        while(i<str.length()){
            if(str.charAt(i)=='a' || str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o' ||str.charAt(i)=='u'){
                vowels++;
                i++;
            }
            else if(str.charAt(i)==' '){
                i++;
            }
            else{
                Consonents++;
                i++;
            }
        }
        total=vowels+Consonents;
        System.out.println("The total numbers of characters are : "+total);
        System.out.println("The total number of vowels are : "+vowels);
        System.out.println("The total number of consonents are : "+Consonents); 
    }
}
