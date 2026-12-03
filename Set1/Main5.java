import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter working hours: ");
        int wh = sc.nextInt();

        double salary;

       int rwh=40;
       int rp=200;
       int op=300;
       salary=rwh*rp;
       for(int i=40;i<=wh;i++){
        
        if(i>40){
            salary=salary+op;
        }
       }

        System.out.println("Weekly Salary: Rs. " + salary);
    }
}