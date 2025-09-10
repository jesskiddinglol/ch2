
public class Time {

    public static void main(String[] args) {
        // generate some simple output\
        // Declare Variables here
        double hour, minute, second;
        hour = 13.0;
        minute = 14.0;
        second = 0.0;
        
        System.out.println(hour*100/24 + minute*100/1440 + second*100/(24*60*60) + "% of the day that has passed");
        
    }
}