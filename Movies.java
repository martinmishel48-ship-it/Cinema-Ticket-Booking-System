package Shows;

/**
 *
 * @author M S I
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Movies {
    public String name;
    private int ID;
    public ArrayList<Shows> shows;

    public Movies() {
        shows = new ArrayList<>();
    }
    
     public Movies(String name,int ID) {
         this.name=name;
         this.ID=ID;
        shows = new ArrayList<>();
    }

    public int getMovieID() { return ID; }
    public void setMovieID(int ID) { this.ID = ID; }
    public void setMovieName(String name) { this.name = name; }

    public void displayShows() {
        for (Shows s : shows) {
            s.displayAll();
        }
    }
    
   
    
       private void saveShows() {

    try (BufferedWriter writer =
         new BufferedWriter(new FileWriter("shows.txt", true))) {

        for (Shows s : shows) {

            writer.write(
                s.getId() + "|" +
                s.getHall() + "|" +
                s.getPrice() + "|" +
                s.getDate() + "|" +
                s.getTime()
            );
            
            writer.newLine();
        }

    }
    catch (IOException e) {
        System.out.println("Error saving shows");
    }
}
    
       public void loadShows() {

    try (BufferedReader reader =
         new BufferedReader(new FileReader("shows.txt"))) {

        String line;

        while ((line = reader.readLine()) != null) {

            String[] data = line.split("\\|");

            int id = Integer.parseInt(data[0]);
            int hall = Integer.parseInt(data[1]);
            int price = Integer.parseInt(data[2]);

            int day = Integer.parseInt(data[3]);
            int month = Integer.parseInt(data[4]);
           /* int year = Integer.parseInt(data[5]);

            int hour = Integer.parseInt(data[6]);
            int min = Integer.parseInt(data[7]);*/
              LocalDate date = LocalDate.parse(data[3]);
            LocalTime time = LocalTime.parse(data[4]);
            Shows s = new Shows
        ( hall, price,time.getMinute(),time.getHour(),date.getDayOfMonth(),date.getMonthValue(),date.getYear());

            shows.add(s);
        }

    }
    catch (IOException e) {
        System.out.println("Error reading shows");
    }
}
}
