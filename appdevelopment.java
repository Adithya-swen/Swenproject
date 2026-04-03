import java.io.*;
import java.util.*;

class Appdevelopment
{ 
    public static void main(String args[])
    { 
        Scanner sc = new Scanner(System.in);
        System.out.println("Login / Sign up");
        System.out.println("Enter your phone number");
        String n = sc.nextLine();
        System.out.println("Enter otp");
        int s = sc.nextInt();
        
        System.out.println("Hi! My name is SWEN, I am your new AI Assistant  ");
        System.out.println("Enter your name");
        sc.nextLine();
        String d = sc.nextLine();
        System.out.println("Welcome"+ " " +d);
        
        System.out.println("How can I help you today" + " "+d);
        String q = sc.nextLine();
        System.out.println("SWEN: I can understand your query -->>"+q);
        
        if(q.toLowerCase().contains( "iit")) { 
            System.out.println("IIT means Indian Institute of Technology. It is one of the top engineering institutes in India.");
            
    } 
     else if(q.toLowerCase().contains("jee")) { 
        System.out.println("JEE is the entrance exam used for admissions into IITs and other top engineering colleges.");
     } 
      else if(q.toLowerCase().contains("cbse")) { 
        System.out.println("CBSE syllabus is very useful for JEE preparation using NCERT books.");
      } 
      else if(q.toLowerCase().contains("bye")){ 
         System.out.println("bye! for now " + " "+d);
      }

     else { 
         System.out.println("Sorry, I am learning yet!");
     } 
     sc.close();
    } 
} 