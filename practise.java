// MULTITHREADING PRACTISE - 05/12/2026
// class Main {
//       public static void main(String[] args) {
//          System.out.println("hello java");
//          System.out.println("main thread");
//          System.out.println(Thread.currentThread().getName()); // this line is uses to know which thread is cunrrently running with name.s 
         
//       }
    
// }

//                     creating threads
// class Mythread extends Thread{
//       public void run(){
//             System.out.println("thread is working");
//       }
// }
// class Main{
//       public static void main(String[] args) {
//             Mythread t1= new Mythread();
//             t1.start();
//             System.out.println("hi from main thread");
//             System.out.println(Thread.currentThread().getName());
//       }
// }
   

//                        creating our own method in threads

// class Mythread extends Thread{
//       public void run(){
//              show();
//       }
//       public void show(){
//             System.out.println("hi from show");
//             System.out.println(Thread.currentThread().getName());
//       }
// }
// class Main{
//       public static void main(String[] args) {
//             Mythread t1 = new Mythread();
//             t1.start();                              //when we execute start(), jvm invokes run() .    
//             t1.show();                       
//       }
// }

//                         METHOD 2: RUNNABLE INTRFACE
// in this method we can extend another class ,it is more flexible than thread class.
// class animal{
//       public void show(){
//             System.out.println("hi from animals");
//             System.out.println(Thread.currentThread().getName());
//       }
// }

// class Mytask extends animal implements Runnable{
//       public void run(){
//             System.out.println("Runnable thread running!");
//             System.out.println(Thread.currentThread().getName());
//       }
// }
// class Main{
//       public static void main(String[] args) {
//             Mytask task =new Mytask();
//             Thread t1 = new Thread(task);
//             task.show();
//             t1.start();
//       }
// }

// EXAMPLES OF SOME IMPORTATNT METHODS IN MULTITHREADING sleep(),join(),setname(),getname() .

// example of using Java Multithreading + ArrayList + sleep() + join()+Exception Handling.
import java.util.*;
class Mythread extends Thread{
      public void run(){
            ArrayList <String> list =new ArrayList<>();
            list.add("harsha");
            list.add("pavan");
            list.add("mohan");
            list.add("chanti");
            for(int i=0;i<list.size();i++){
                  System.out.println(list.get(i));
            }
      }

}
class Main{
      public static void main(String[] args)
       throws InterruptedException {
            Mythread t1 = new Mythread();
            t1.start();
            t1.sleep(2000);
            t1.join();
            System.out.println("hi from main thread!");
            
      }
}