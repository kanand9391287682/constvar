import java.util.Scanner;
public class program6 {

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
       
        System.out.println("enter the marks");
          int marks=sc.nextInt();
        if(marks<=35){
            System.out.println("fail");
        }else if(marks<=60){
            System.out.println("pass");
        }else if(marks>70){
            System.out.println("passed with distinction");
        }
        else{
            System.out.println("outstsanding");
        }
        }



    }



    

