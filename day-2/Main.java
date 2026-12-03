import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class Main {

    private final static String WAYPOINTS = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv";

    public static void main(String[] args) throws IOException {
        String input = Files.readString(Path.of("input.txt"));
        System.out.println(solution1(input));
        System.out.println(solution2(input));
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

    private static int solution2(String input) {
        int total = 0;

        //keep track of how many of each waypoint there are in the input
        Map<Character, Integer> wayCount = new HashMap<>();
        for(char c : input.toCharArray()) {
            wayCount.put(c, wayCount.getOrDefault(c, 0) + 1);
        }
        int pointer = 0;
        while(!wayCount.isEmpty()) {
            //given the position we're at, which one of the waypoints is the furthest
            int spot = pointer;
            Map.Entry<Character, Integer> result = wayCount.keySet().stream()
                .map(key -> Map.entry(key, distance(spot, key)))
                .max(Map.Entry.comparingByValue())
                .orElse(null);
            //add the distance of that waypoint
            total += result.getValue();
            pointer = (pointer + result.getValue()) % WAYPOINTS.length();
            //subtract one from that waypoint in the original map
            char waypoint = result.getKey();
            int remaining = wayCount.get(waypoint) - 1;
            if (remaining == 0) {
                wayCount.remove(waypoint);
            } else {
                wayCount.put(waypoint, remaining);
            }
            //continue until map is empty
        }
        return total;
    }

    /**
     * Calculates the distance of an index to the next closest character in the WAYPOINTS
     * @param index the index we start at in the waypoints
     * @param target the target waypoint we're trying to find
     * @return the distance between our index and the next target waypoint
     */
    private static int distance(int index, char target) {
        int distance = 0;
        int pointer = index;
        while(true) {
            if(pointer + 1 == WAYPOINTS.length()) pointer = 0; else pointer++;
            distance++;
            if(target == WAYPOINTS.charAt(pointer)) {
                break;
            }
        }
        return distance;
    }
}
