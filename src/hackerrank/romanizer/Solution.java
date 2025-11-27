package hackerrank.romanizer;

import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

class Result {

    /*
     * Complete the 'romanizer' function below.
     *
     * The function is expected to return a STRING_ARRAY.
     * The function accepts INTEGER_ARRAY numbers as parameter.
     */

    public static List<String> romanizer(List<Integer> numbers) {
        // Write your code here
        // int to roman numeral

        List<String> result = new ArrayList<>();
        String resultStr = "";
        int tmp;

        // Numbers are not resetting

        // for each number
        for (int i = 0; i < numbers.size(); i++) {
            tmp = numbers.get(i);
            // biggest numbers first
            while (tmp > 0) {
                if (tmp >= 1000) {
                    resultStr += "M";
                    tmp -= 1000;
                    continue;
                }
                if (tmp >= 900) {
                    resultStr += "CM";
                    tmp -= 900;
                    continue;
                }
                if (tmp >= 500) {
                    resultStr += "D";
                    tmp -= 500;
                    continue;
                }
                if (tmp >= 400) {
                    resultStr += "CD";
                    tmp -= 400;
                    continue;
                }
                if (tmp >= 100) {
                    resultStr += "C";
                    tmp -= 100;
                    continue;
                }
                if (tmp >= 90) {
                    resultStr += "XC";
                    tmp -= 90;
                    continue;
                }
                if (tmp >= 50) {
                    resultStr += "L";
                    tmp -= 50;
                    continue;
                }
                if (tmp >= 40) {
                    resultStr += "XL";
                    tmp -= 40;
                    continue;
                }
                if (tmp >= 10) {
                    resultStr += "X";
                    tmp -= 10;
                    continue;
                }
                if (tmp >= 9) {
                    resultStr += "IX";
                    tmp -= 9;
                    continue;
                }
                if (tmp >= 8) {
                    resultStr += "VIII";
                    tmp -= 8;
                    continue;
                }
                if (tmp >= 7) {
                    resultStr += "VII";
                    tmp -= 7;
                    continue;
                }
                if (tmp >= 6) {
                    resultStr += "VI";
                    tmp -= 6;
                    continue;
                }
                if (tmp >= 5) {
                    resultStr += "V";
                    tmp -= 5;
                    continue;
                }
                if (tmp >= 4) {
                    resultStr += "IV";
                    tmp -= 4;
                    continue;
                }
                if (tmp >= 3) {
                    resultStr += "III";
                    tmp -= 3;
                    continue;
                }
                if (tmp >= 2) {
                    resultStr += "II";
                    tmp -= 2;
                    continue;
                }
                if (tmp >= 1) {
                    resultStr += "I";
                    tmp -= 1;
                }
            }
            // add resultStr to array
            result.add(resultStr);
            // reset resultStr
            resultStr = "";
        }
        return result;
    }
}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new FileReader("src/hackerrank/romanizer/input.txt"));
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(System.out));

        int numbersCount = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> numbers = IntStream.range(0, numbersCount).mapToObj(i -> {
            try {
                return bufferedReader.readLine().replaceAll("\\s+$", "");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        })
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(toList());

        List<String> result = Result.romanizer(numbers);

        bufferedWriter.write(
                result.stream()
                        .collect(joining("\n"))
                        + "\n");

        bufferedReader.close();
        bufferedWriter.close();
    }
}
