import java.util.*;
import java.lang.*;

public class Save {
  public static void main (String [] args)
    {
      //Syntax for a new Arraylist object:
      ArrayList<Integer> numbers=new ArrayList<Integer>();

      //Things the list holds are called elements
      //Where the elements are located are referred to as an index
      //Array lists always start empty and expand as data is added
      //Key methods: add(element), remove(index), size(), add (element,index), get (index), set (index)

      //Want to enter an unknown amount of data until we type 'stop' and store it

      Scanner input=new Scanner(System.in);
      System.out.println("Enter integers (or stop to quit): ");
      String entry=input.next().trim();

      while(!entry.equals("stop"))
        {
          numbers.add(Integer.parseInt(entry));
          entry=input.next();
        }

      System.out.println(numbers);

      //Determine the average:
      //TIP: Anytime you deal with Arraylists, you will need 2 loops

      int size=numbers.size();
      int total=0;
      int i=0;
      while (i<numbers.size())
        {
          total+=numbers.get(i);
          i++;
        }

      double avg=(double)total/numbers.size();
      System.out.println("Average: "+avg);

    }
}
