class Car
{
    String name;
    String model;
    int year;

    void display()

{       
     
    System.out.println("car name :"+name);
    System.out.println("car model:" + model);
    System.out.println("car manufacturing year:" +year);
    
    }
    public static void main(String[] args){
         Car car1 =new Car();
         car1.name = "toyota";
         car1.model = "corolla";
         car1.year =2020;

         Car car2 =new Car();
         car2.name = "hyundai";
         car2.model = "Exter";
         car2.year =2024;
         

         car1.display();
         car2.display();
    }
    }

         




