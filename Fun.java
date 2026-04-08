public class Fun {
    public static void main(String[] args) {
        
      Car obj = new Car("jas", 20);
      System.out.println(obj.getX());
    }
}




class Car {
    private String name;
    private int x;

    public Car(String name, int x){
        this.name = name;
        this.x = x;

    }

    public String getName(){
        return name;
    }
    
    public void setX(int x){
        if(x<40){
            throw new ArithmeticException("cant do that shit");
        }
        this.x = x;
    }

    public int getX(){
        return x;
    }
        
    }

 
    
  


 
        
