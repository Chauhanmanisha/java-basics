public class ABSTRACT {
    
    public static void main(String args[]){
        /*  Horse h = new Horse();
         h.eat();
         h.walk();
         h.changeColor();
         System.out.println(h.color); 
         */ 

       //  Mustang myHorse = new Mustang();

     // Animal -> Horse -> Mustang
    }
}
abstract class Animal{
        String color;

        Animal(){
          //  color = "brown";

          System.out.println("Horse constructor called");
        }

        void eat(){
            System.out.println("animals eats");
        }

        abstract void walk();
}

class Horse extends Animal{

       Horse(){
        System.out.println("Horse contructor called");
       }

       void changeColor(){
           color = "dark brown";
        }

        void walk(){
            System.out.println("walks on 4 legs");
        }
}

class Mustang extends Horse{

    Mustang(){
        System.out.println("Mustange constructor called");
    }
}

class chicken extends Animal{
   //     void changeColor(){
    //        color = "yellow";
    //    }

        void walk(){
            System.out.println("walks on 2 legs");
        }
}
