public class Oops {
    public static void main (String args[]){
         //  Student s1 = new Student();
         //  s1.name= "Mohit"; 
         //  s1.roll = 238;
         //  s1.password = "abcd";
         //  Student s2 = new Student(s1);
         //  System.out.println(s2.name );


         // Horse h = new Horse();
         //   h.eat();
         //   h.walk();

         // Chicken c = new Chicken();
         //    c.eat();
         //    c.walk();
         
         // Horse h = new Horse();
         // System.out.println(h.color);
         // h.changeColor();
         // System.out.println(h.color);

         // Queen q = new Queen ();
         // q.move();

         Beer b= new Beer();
         b.eatGrass();
         b.eatMeat();
           }
}

 class Student{
     String name;
     int roll;
     String password;

     Student(Student s1){//copy constructor
        this.name = s1.name;
        this.roll= s1.roll;

     }

     Student(){ //non - parameterized cinstructor
        System.out.println("The constructor is called ");

     }

     Student(String name){  //parameterised constructor
        this.name = name;
     }

     Student(int roll){
        this.roll = roll;
     }
}

abstract class Animal{
     String color ;
     Animal(){
        this.color = "brown";
     }
      void eat(){
         System.out.println("animal eats");
      }

      abstract void walk();
}

class Horse extends Animal{
   void changeColor(){
      this.color = "dark brown";
   }
   void walk(){
      System.out.println("walks on 4 legs");
   }
}

class Chicken extends Animal{
   void walk(){
      System.out.println("walks on two legs");
   }
}


//interface total abstraction
interface ChessPlayer {
   void move();
}

class Queen implements ChessPlayer {
      public void move(){
         System.out.println("up , down , left , right , diagonally");
      }
}

class Rake implements ChessPlayer{
   public void move(){
      System.out.println("up , down ,left , right");
   }
}

class King implements ChessPlayer{
   public void move(){
      System.out.println("up , down , left , right , diagonal (One Step Only)");
   }
}

//interface multiple inheritance

interface carnivore {
   void eatGrass();
}

interface herbivore {
   void eatMeat();
}

class Beer implements carnivore , herbivore{
   public void eatGrass(){
      System.out.println("beer eats grass");
   }

   public void eatMeat(){
      System.out.println("beer eats meat");
   }
}
