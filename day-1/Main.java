import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

class Main {
    public static void main(String[] args) throws IOException {
        List<String> eLines = Files.readAllLines(Path.of("input.txt"));

        var solution = solution1(eLines);
        var solution2 = solution2(eLines);
        

        System.out.println("Solution 1 is: " + solution);
        System.out.println("Solution 2 is: " + solution2);
    }

    private static int solution1(List<String> input) {
        Map<String, Integer> counts = new HashMap<>();
        for(String val : input) {
            if(counts.containsKey(val)) {
                int temp = counts.get(val);
                counts.put(val, temp + 1);
            }
            else counts.put(val, 1);
        }
        
        PriorityQueue<Map.Entry<String, Integer>> q = new PriorityQueue<>(
            Map.Entry.comparingByValue()
        );
        for(Map.Entry<String, Integer> pair: counts.entrySet()) {
            q.offer(pair);
            if(q.size() > 3){
                q.poll();
            }
        }

        return q.stream()
            .map(Map.Entry::getKey)
            .mapToInt(Integer::parseInt)
            .reduce(1, (a, b) -> a * b);
    }

    private static int solution2(List<String> input) {
        Map<String, Integer> counts = new HashMap<>();
        for(String val : input) {
            if(counts.containsKey(val)) {
                int temp = counts.get(val);
                counts.put(val, temp + 1);
            }
            else counts.put(val, 1);
        }
        
        PriorityQueue<Map.Entry<String, Integer>> q = new PriorityQueue<>(
            Map.Entry.comparingByValue()
        );
        for(Map.Entry<String, Integer> pair: counts.entrySet()) {
            q.offer(pair);
        }

        int num1 = Integer.parseInt(q.poll().getKey());
        int num2 = Integer.parseInt(q.poll().getKey());
        int num3 = Integer.parseInt(q.poll().getKey());
        return num1 * num2 * num3;
    }
}