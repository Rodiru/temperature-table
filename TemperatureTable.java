public class TemperatureTable{
   public static void main(String[] args){
      final int CENTIGRADE = 20;    // Final centigrade temperature
      double fahrenheit;            // Fahrenheit temperature
      
      // Temperature table header
      System.out.println("Centigrade: " + "\t Fahrenheit:");
      
      // Calculate centigrade to fahrenheit conversion 
      // using a for loop
      for(int count = 0; count <= CENTIGRADE; count++){
         fahrenheit = (count * 9/5.0) + 32;
         
         System.out.println(count + "\t\t\t\t\t " + fahrenheit);
      }
   }
}