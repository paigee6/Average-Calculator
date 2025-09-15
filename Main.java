import java.util.*;
import java.io.*;

class ArrayListandFilesDemo
{
public static void main(String [] args) throws FileNotFoundException //throws prepares for if they cannot find the file
  {
    //Scanner class can be used to read files as well as user input:
    Scanner fileScan = new Scanner( new File("src/ArrayListDemo/Values.csv") );
    //print the contents of the file:
    //Need to use an ITERATOR: an object that can be used to loop through collections, like ArrayList
    //next() -> stops at a space or \n
    //nextLine() -> stops s at \n
    //nextInt() -> can only take integers
    
    //change how next() behaves by altering the DELIMETER (separates things)
    ArrayList<Integer> allVals=new ArrayList<Integer>();
    fileScan.useDelimiter(",");
    while( fileScan.hasNextInt() ) //check to see if there is more content later on
    {
      allVals.add(fileScan.nextInt());
    }
    System.out.println(allVals);
    
  }
}