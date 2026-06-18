
package javaapplication12;

/*
 @author neoHussain Jafari and Abdullah Ahadi
Date: June 18 2026

*/
public class TV { // it is a class
    
    /*
    each class has :
    1. properties or attributes
    2. methods
    3. constructor
    4. 
    
    */
    static int counter =1; // without static keyword it is 1 for every onject that we creat
    String model = "Lenovo";
    int price = 3400;
    int channel = 1;
    int volumeLevel = 10;
    boolean isOn = false;
  
    
    
    
    TV(){// this is the constructor
        System.out.println("You Created the "+counter+" TV object!");
        counter++;
    }
    

public void start(){
    isOn = true;
    System.out.println("you turned on the TV!");
}    

 public void setVolume(int v){
    this.volumeLevel = v;
    System.out.println("you set the volume: "+v);
}
public void setChannel(int ch){
    this.channel = ch;
    System.out.println("you set the channel to : "+ch);
}

public void turnOff(){
    isOn = false;
    System.out.println("you turned the "+model+" TV off!");
}
   public void volumeUp(){
       this.volumeLevel++;
       System.out.println("the Volume is : "+volumeLevel);
   }
   public void volumeDown(){
       this.volumeLevel--;
       System.out.println("the volume is : "+volumeLevel);
   }
   
   public void channelUp(){
       this.channel++;
       System.out.println("the channel is : "+channel);
   }
    
     public void channelDown(){
       this.channel--;
       System.out.println("the channel is : "+channel);
   }
     
     
    
    
    
}
