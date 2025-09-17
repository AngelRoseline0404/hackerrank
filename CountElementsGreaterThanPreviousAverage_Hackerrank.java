package Learning;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
/*
Given an array of positive integers, return the number of elements that are strictly greater than the average of all previous elements. Skip the first element.			
Constraints			
0 <= responseTimes.length <= 1000			
1 <= responseTimes[i] <= 10^9 for 0 <= i < responseTimes.length	
Explanation			
- Day 0: 100 (no previous days, skip) 			
- Day 1: 200 > average(100) = 100 → count = 1 			
- Day 2: 150 vs average(100, 200) = 150 → not greater → count = 1 			
- Day 3: 300 > average(100, 200, 150) = 150 → count = 2 Return 2.			
Input Format			
The first line contains an integer n (0 ≤ n ≤ 1000), the number of days.			
If n > 0, the next n lines contains an integer representing responseTimes[i].			
If n = 0, the second line is omitted or empty.
Output Format			
A single integer depicting the count of days.			
Sample Input 0		0	
Sample Output 0		0	
Sample Input 1		1	
		100	
Sample Output 1		0	
*/
public class CountElementsGreaterThanPreviousAverage_Hackerrank {
	public static int countResponseTimeRegressions(List<Integer> responseTimes) {
        int count = 0;
        int sum = 0;

        for (int i = 0; i < responseTimes.size(); i++) {
            if (i > 0) {
                double avg = (double) sum / i;
                if (responseTimes.get(i) > avg) {
                    count++;
                }
            }
            sum += responseTimes.get(i);
        }
        return count;
    }
	
	public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

        int responseTimesCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> responseTimes = IntStream.range(0, responseTimesCount).mapToObj(i -> {
            try {
                return bufferedReader.readLine().replaceAll("\\s+$", "");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        })
            .map(String::trim)
            .map(Integer::parseInt)
            .collect(Collectors.toList());

        int result = countResponseTimeRegressions(responseTimes);

        System.out.println(result);

        bufferedReader.close();
    }
}
