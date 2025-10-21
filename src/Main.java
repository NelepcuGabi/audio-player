import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        String path = "src/On The Flip - The Grey Room _ Density & Time.wav";

        File file = new File(path);

        try(Scanner scanner = new Scanner(System.in);AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file)){

            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            System.out.println("good");
            clip.start();
            String response="";
            while(!response.equals("Q")){

                System.out.println("P= play");
                System.out.println("S= Stop");
                System.out.println("R= reset");
                System.out.println("Q= quit");
                System.out.print("Enter your choice: ");
                response = scanner.next().toUpperCase();

                switch(response){
                    case "P"-> clip.start();
                    case "S"-> clip.stop();
                    case"R"-> clip.setMicrosecondPosition(0);
                    case "Q"-> clip.stop();
                    default -> System.out.println("Wrong input");
                }

            }


        }
        catch (FileNotFoundException e){
            System.out.println("File not found");
        }
        catch(IOException  e){
            System.out.println(e);
        }
        catch (UnsupportedAudioFileException e){
            System.out.println(e);
        }
        catch (LineUnavailableException e ){
            System.out.println(e);
        }
        finally {
            System.out.println("done");

        }

    }
}
