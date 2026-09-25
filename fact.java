import java.util.Scanner;
public class fact {
    public static void main(String args[]){
Scanner sc= new Scanner(System.in);
System.out.println("Enter a number:");
int a=sc.nextInt(); 
int i, f=1; 
for(i=a;i>=1;i--)
{
    if (i==0)
    {
        f=1; 
        break;
    } 
    else 
        f=f*i;
} 
System.out.println("fact:"+f);
    }
}
