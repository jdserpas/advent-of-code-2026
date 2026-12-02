import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    private final static String WAYPOINTS = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv";

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("input.txt"));
        System.out.println(solution1(input));
    }

    private static int solution1(String input) {
        int pointer = 0;
        int count = 0;
        for(int i = 0; i < input.length(); i++) {
            while(true) {
                count++;
                if(pointer + 1 == WAYPOINTS.length()) pointer = 0; else pointer++;
                if(input.charAt(i) == WAYPOINTS.charAt(pointer)) {
                    break;
                }
                
            }
        }
        return count;
    }
}
