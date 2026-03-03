import java.util.Scanner;
class MyThread1 extends Thread{
    int id;
    MyThread1(int id){
        this.id=id;
    }
    @Override
    public void run(){
       for(int i=1;i<=5;i++) System.out.println("ID-" + id + " number is " + i);

    }
}

public class Main {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            MyThread1 t= new MyThread1(i);
            t.start();
        }
    }
}
