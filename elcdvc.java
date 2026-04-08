public class elcdvc {
    
    public static void main(String[] args) {
        // this is for overriding
        // ElectroDevice[] devices = {new ElectroDevice(), new Television(), new AC() }; 
        
        // for (ElectroDevice d : devices) {
        //     d.TurnOn();
          
        // }
     
        //tis is for runtime polymorphism
        // ElectroDevice obj = new ElectroDevice();

        Television obj = new Television();
        
        AC obj2 = new AC();
        
         
        obj.start();

        obj2.start();

       
        try {
            Thread.sleep(2);
        } catch (Exception e) {
            
        }


        bike jj = new bike(20,14, true);

        


         
        }
    }


// class ElectroDevice {

//      void TurnOn(){
//         System.out.println("Device is powering up");
//     }
// }

class Television extends Thread{

    
    public void run(){
        for(int i = 0; i < 5; i++){
            System.out.println("Screen on");
             try {
                Thread.sleep(1000);
             } catch (InterruptedException e) {
                
             }
    }
}
}

class AC extends Thread{
    
    public void run(){
         for(int i = 0; i < 5; i++){
            System.out.println("AC is on");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                
            }  
        }
        }

}

class bike{
    private int ab;
    private int bc;
    private boolean a;

    bike(int ab, int bc, boolean a){
        this.ab = ab;
        this.bc = bc;
        this.a = a;
    }

    public int getAb() {
        return ab;
    }

    public void setAb(int ab) {
        this.ab = ab;
    }

    public int getBc() {
        return bc;
    }

    public void setBc(int bc) {
        this.bc = bc;
    }

    public boolean isA() {
        return a;
    }

    public void setA(boolean a) {
        this.a = a;
    }
    
}