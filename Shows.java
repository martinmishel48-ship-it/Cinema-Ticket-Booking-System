package Shows;
//import java.util.ArrayList;
import java.time.LocalDate;
import java.time.Month;
import java.time.LocalTime;
import java.lang.*;
import java.io.*;
//import java.io.IOException;
public class Shows {
    private int hall;
    public static int counter;
    private int id=2000+counter;
    int price;
    int day;
    int year;
    int month;
    int min;
    int hour;
    int countOfSeats=0;
    Seats s[][]=new Seats[10][6];
    
   LocalDate date;
   LocalTime time;
    
    
   public Shows(int hall, int price, int min, int hour,
             int day, int month, int year) {
       
    boolean valid = true;

    if (min > 59 || min < 0 || hour > 23 || hour < 0 ||
        day < 1 || day > 31 || month < 1 || month > 12 ||
        year < 2026) {
        valid = false;
    }

    if (valid) {
        this.fill();
       counter++;
        this.hall = hall;
        this.price = price;
        this.min = min;
        this.hour = hour;
        this.day = day;
        this.month = month;
        this.year = year;
        this.date = LocalDate.of(year, month, day);
        this.time = LocalTime.of(hour, min);
      
    }
    else {
        System.out.println("Invalid input! Please use the manual methods.");
    }
}
    public Shows(){
        this.fill();
       this.counter++;
    this.price=200;
    this.date=LocalDate.now();
    System.out.println("you can use our internal methods to enter the data manulaly");
    
    
    }
 
   
    
   public void displayAll(){
       System.out.println("show time is"+time);
               System.out.println("date:"+date);
                       System.out.println("price in egypound"+price);
   }
   public void setPrice(int price){
       this.price=price;
   }
    
public void setHall(int hall){
this.hall=hall;
}
public int getHall(){
 return this.hall;
}
public void setTime(int hour,int min){
    this.time = LocalTime.of(hour,min);
    
}
public void setDate(int day,int month,int year){
    this.date = LocalDate.of(year, month, day);
}
    public void displaySeats(){
        
    }
    
 public int getPrice(){
     return this.price;
 }
 public LocalDate getDate(){
     return this.date;
 }
 public LocalTime getTime(){
     return this.time;
 }
 public int getId(){
     return this.id;
 }
 public int getCounter(){
    return this.counter;}
 
 public int getCountOfSeats(){
     return this.countOfSeats;
 }
 
 private void fill(){char c='A';
        for(int i=0;i<s.length;i++){
            for(int j=0;j<s[0].length;j++){
                s[i][j] = new Seats();
                s[i][j].seatID=c+(char)(j+1);           
            }
            c++;
        }
 }
}