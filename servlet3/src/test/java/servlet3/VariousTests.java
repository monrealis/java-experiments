package servlet3;

import static java.lang.Character.isLetter;
import static java.lang.Integer.MIN_VALUE;
import static java.lang.Integer.parseInt;
import static java.lang.Integer.toBinaryString;
import static java.lang.Math.sqrt;
import static java.lang.String.join;
import static java.util.Arrays.stream;
import static java.util.Collections.emptyList;
import static java.util.Collections.emptyMap;
import static java.util.Collections.reverseOrder;
import static java.util.Collections.sort;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Stream.concat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Predicate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class VariousTests {
    @Test
    public void palyndrome() {
        String palyndrome = "madam";

        String s = reversed(palyndrome);

        assertEquals(s, palyndrome);
    }

    @Test
    public void nonPalyndrome() {
        String nonPalyndrome = "Madam";

        String s = reversed(nonPalyndrome);

        assertNotEquals(s, nonPalyndrome);
    }

    private String reversed(String nonPalyndrome) {
        return new StringBuilder(nonPalyndrome).reverse().toString();
    }

    @Test
    public void reversesString() {
        String s = "ABC";

        String reversed = reversed(s);

        assertEquals(reversed, "CBA");
    }

    @ParameterizedTest
    @CsvSource({ "4181,20", "34,10", "0,1", "1,2", "1,3", "2,4", "3,5" })
    public void fibonacci(int expected, int nTh) {
        assertEquals(expected, fibonacci(nTh));
    }

    @ParameterizedTest
    @CsvSource({ "-1", "0", "-1" })
    public void fibonacci_Throws(int nTh) {
        assertThrows(IllegalArgumentException.class, () -> fibonacci(nTh));
    }

    private int fibonacci(int n) {
        if (n < 1)
            throw new IllegalArgumentException();
        if (n == 1)
            return 0;
        return fibonacciNoChecks(n);
    }

    private int fibonacciNoChecks(int n) {
        int i = 0;
        int j = 1;
        for (int k = 2; k < n; ++k) {
            int l = i + j;
            i = j;
            j = l;
        }
        return j;
    }

    @ParameterizedTest
    @CsvSource({ "2,true", "3,true", "4,false", "5,true", "9,false", "16,false", "25,false", "49,false", "64,false",
            "81,false", "97,true", "99,false", "97,true", "98,false", "99,false", "100,false", "101,true", "103,true",
            "109,true", "113,true", "119,false", "121,false", "127,true", "129,false", "131,true", "133,false",
            "137,true", "139,true", "149,true", "151,true", "153,false", "157,true", "161,false", "163,true",
            "195,false", "167,true", "169,false", "173,true", "179,true", "181,true", "183,false", "187,false",
            "191,true", "193,true", "197,true", "199,true", "201,false", "203,false", "209,false", "211,true",
            "217,false", "221,false", "223,true", "227,true", "229,true", "231,false", "233,true", "237,false",
            "239,true", "241,true", "243,false", "247,false", "249,false", "251,true", "253,false", "257,true",
            "259,false", "263,true", "267,false", "269,true", "271,true", "273,false", "277,true", "279,false",
            "281,true", "283,true", "287,false", "289,false", "291,false", "293,true", "293,true", "297,false",
            "299,false", "301,false", "303,false", "307,true", "311,true", "313,true", "317,true", "319,false",
            "321,false", "323,false", "327,false", "329,false", "331,true", "333,false", "337,true", "339,false",
            "341,false", "343,false", "347,true", "349,true", "351,false", "353,true", "357,false", "359,true",
            "361,false", "363,false", "367,true", "369,false", "371,false", "373,true", "377,false", "379,true",
            "381,false", "383,true", "387,false", "389,true", "391,false", "393,false", "397,true", "399,false",
            "401,true", "403,false", "407,false", "409,true", "411,false", "413,false", "417,false", "419,true",
            "421,true", "423,false", "427,false", "429,false", "441,false", "443,true", "447,false", "449,true",
            "451,false", "453,false", "457,true", "459,false", "461,true", "463,true", "467,true", "469,false",
            "471,false", "473,false", "477,false", "479,true", "481,false", "483,false", "487,true", "489,false",
            "491,true", "493,false", "497,false", "499,true", "501,false", "503,true", "507,false", "509,true",
            "511,false", "513,false", "517,false", "519,false", "521,true", "523,true", "527,false", "529,false",
            "531,false", "533,false", "537,false", "539,false", "541,true", "543,false", "547,true", "549,false",
            "551,false", "553,false", "555,false", "557,true", "559,false", "601,true", "603,false", "607,true",
            "609,false", "611,false", "613,true", "617,true", "619,true", "701,true", "703,false", "707,false",
            "709,true", "711,false", "713,false", "717,false", "719,true", "721,false", "723,false", "727,true",
            "729,false", "731,false", "733,true", "737,false", "739,true", "741,false", "743,true", "747,false",
            "749,false", "751,true", "753,false", "757,true", "759,false", "761,true", "763,false", "767,false",
            "769,true", "771,false", "773,true", "777,false", "779,false", "801,false", "803,false", "807,false",
            "809,true", "811,true", "813,false", "817,false", "819,false", "821,true", "823,true", "827,true",
            "829,true", "831,false", "833,false", "837,false", "839,true", "841,false", "843,false", "847,false",
            "849,false", "851,false", "853,true", "855,false", "857,true", "859,true", "861,false", "863,true",
            "865,false", "867,false", "869,false", "871,false", "873,false", "877,true", "879,false", "881,true",
            "883,true", "887,true", "889,false", "891,false", "893,false", "897,false", "891,false", "893,false",
            "897,false", "899,false", "901,false", "903,false", "907,true", "909,false", "911,true", "913,false",
            "917,false", "919,true", "913,false", "915,false", "917,false", "919,true", "921,false", "923,false",
            "927,false", "929,true", "931,false", "933,false", "937,true", "939,false", "941,true", "943,false",
            "947,true", "949,false", "951,false", "953,true", "957,false", "959,false", "961,false", "963,false",
            "967,true", "769,true", "771,false", "773,true", "777,false", "779,false", "881,true", "883,true",
            "887,true", "889,false", "891,false", "893,false", "897,false", "899,false", "901,false", "903,false",
            "907,true", "909,false", "911,true", "913,false", "917,false", "919,true", "921,false", "923,false",
            "927,false", "929,true" })
    public void isPrimeNumber(int n, boolean expectedResult) {
        assertEquals(expectedResult, isPrimeNumber(n));
    }

    @Test
    public void primeNumbersInRange() {
        List<String> result = new ArrayList<>();
        for (int i = 10; i <= 20; ++i)
            if (isPrimeNumber(i))
                result.add(i + "");
        String joined = String.join(",", result.toArray(new String[] {}));

        assertEquals("11,13,17,19", joined);
    }

    @ParameterizedTest
    @CsvSource({ "-1", "0", "1" })
    public void primeNumbers_Throws(int n) {
        assertThrows(IllegalArgumentException.class, () -> isPrimeNumber(n));
    }

    private boolean isPrimeNumber(int n) {
        if (n < 2)
            throw new IllegalArgumentException();
        for (int i = 2; i <= sqrt(n); ++i)
            if (n % i == 0) {
                if (loggablePrimeNumberCandidate(i))
                    System.out.println(i);
                return false;
            }
        return true;
    }

    private boolean loggablePrimeNumberCandidate(int i) {
        if (i % 9 == 0)
            return false;
        return i > 5;
    }

    @ParameterizedTest
    @CsvSource({ "1,0", "1,1", "2,2", "6,3", "24,4", "120,5", "720,6" })
    public void factorial(int expected, int n) {
        int f = factorial(n);

        assertEquals(expected, f);
    }

    @ParameterizedTest
    @CsvSource({ "-1", "-2" })
    public void factorial_Throws(int n) {
        assertThrows(IllegalArgumentException.class, () -> factorial(n));
    }

    private int factorial(int n) {
        if (n < 0)
            throw new IllegalArgumentException();
        int f = 1;
        for (int i = 1; i < n; ++i)
            f *= i + 1;
        return f;
    }

    @ParameterizedTest
    @CsvSource({ "1-2-2-1", "1-1-2-1" })
    public void findsDuplicates(String array) {
        List<Integer> l = stream(array.split("-")).map(Integer::parseInt).collect(toList());

        assertEquals(distinct(l), unique(l));
    }

    private List<Integer> distinct(List<Integer> list) {
        List<Integer> distinct = new ArrayList<>();
        for (Integer i : list)
            if (!distinct.contains(i))
                distinct.add(i);
        return new ArrayList<Integer>(distinct);
    }

    private List<Integer> unique(List<Integer> list) {
        return new ArrayList<>(new LinkedHashSet<Integer>(list));
    }

    @ParameterizedTest
    @CsvSource({ "-123", "-1", "0", "12", "123" })
    public void reversesANumber(int num) {
        int initial = num;
        int reversed = 0;
        int sign = num < 0 ? -1 : 1;

        while (sign * num > 0) {
            reversed *= 10;
            reversed += num % 10;
            num = num / 10;
        }

        assertEquals(parseInt(reversed("" + sign * initial)), sign * reversed);
    }

    @ParameterizedTest
    @CsvSource({ "60,48,12", "10,3,1", "10,3,1", "10,0,10", "0,9,9", "-2,4,2", "3,-6,3", "-4,-8,4" })
    public void gcd(int a, int b, int expected) {
        int gcd = gcd(a, b);

        assertEquals(expected, gcd);
    }

    @ParameterizedTest
    @CsvSource({ "10,15,30", "2,3,6", "2,-3,6", "-2,3,6", "-2,-3,6" })
    public void lcm(int a, int b, int expected) {
        int product = nonNegative(a) * b;

        int gcd = gcd(a, b);

        assertEquals(expected, product / gcd);
    }

    private int nonNegative(int a) {
        return a < 0 ? -a : a;
    }

    static int gcd(int a, int b) {
        a = a < 0 ? -a : a;
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    @ParameterizedTest
    @CsvSource({ "hello,world,false", "alus,sula,true", "'','',true" })
    public void anagram(String first, String second, boolean expected) {
        List<String> f = sortedList(first);
        List<String> s = sortedList(second);

        assertEquals(f.equals(s), expected);
    }

    private List<String> sortedList(String input) {
        List<String> l = new ArrayList<>();
        for (Character i : input.toCharArray())
            l.add(i.toString());
        sort(l);
        return l;
    }

    @ParameterizedTest
    @CsvSource({ "5,1,5", "0,0,1", "1,0,1", "1,1,1", "2,2,1", "3,3,1", "10,1,10", "10,2,45", "5,3,10", "5,4,5", "5,5,1",
            "6,2,15" })
    public void pascalsTriangle(int row, int col, int expected) {
        int result = 0;
        for (int i = 0; i <= row; i++) {
            int num = 1;
            for (int j = 0; j <= i; j++) {
                indent(num);
                if (row == i && col == j)
                    result = num;
                num = num * (i - j) / (j + 1);
            }
            newLine();
        }

        assertEquals(result, expected);
    }

    private void indent(Number num) {
        System.out.format("%4d", num);
    }

    private void newLine() {
        System.out.println();
    }

    @ParameterizedTest
    @CsvSource({ "2,false", "6,true", "28,true", "27,false", "496,true", "8128,true" })
    public void perfect(int n, boolean perfect) {
        int p = 0;
        for (int i = 1; i < n; ++i)
            if (n % i == 0)
                p += i;

        assertEquals(p == n, perfect);
    }

    @ParameterizedTest
    @CsvSource({ "2 ! 3", "2 # 3" })
    public void simpleCalculator_Throws(String expression) {
        scan(expression, null);
    }

    private void scan(String expression, Integer expectedResult) {
        try (Scanner sc = new Scanner(expression)) {
            int first = sc.nextInt();
            char operation = sc.next().charAt(0);
            int second = sc.nextInt();
            if (expectedResult == null)
                assertThrows(IllegalArgumentException.class, () -> result(first, operation, second));
            else
                assertEquals(expectedResult, result(first, operation, second));
        }
    }

    @ParameterizedTest
    @CsvSource({ "2 + 3,5", "2 - 3, -1", "2 * 3, 6", "6 / 3, 2" })
    public void simpleCalculator(String expression, int expectedResult) {
        scan(expression, expectedResult);
    }

    private int result(int first, char operation, int second) {
        switch (operation) {
        case '+':
            return first + second;
        case '-':
            return first - second;
        case '*':
            return first * second;
        case '/':
            return first / second;
        default:
            throw new IllegalArgumentException();
        }
    }

    @ParameterizedTest
    @CsvSource({ "12345,15", "123456,21", "222,6", "0,0", "5,5", "223,7" })
    public void sumOfDigits(int num, int expectedResult) {
        int sum = 0;
        while (num != 0) {
            sum += num % 10;
            num /= 10;
        }
        assertEquals(sum, expectedResult);
    }

    @ParameterizedTest
    @CsvSource({ "0,1", "1,1", "3,6", "5,120" })
    public void factorialRecursively(int num, int expectedResult) {
        assertEquals(factorialRecurse(num), expectedResult);
    }

    private int factorialRecurse(int n) {
        if (n <= 0)
            return 1;
        return n * factorialRecurse(n - 1);
    }

    @ParameterizedTest
    @CsvSource({ "1984,true", "1983,false", "1982,false", "2000,true", "0,true", "-4,true", "-6,false" })
    public void leapYear(int year, boolean expectedResult) {
        boolean leap = year % 4 == 0 && year % 100 != 0 || year % 400 == 0;

        assertEquals(leap, expectedResult);
    }

    @ParameterizedTest
    @CsvSource({ "97,true", "2,true", "3,true", "4,false", "5,true", "6,false", "98,false", "1,true" })
    public void eratostenesSieve(int prime, boolean isPrime) {
        boolean[] nonPrimes = new boolean[prime + 1];

        for (int i = 2; i <= prime; ++i)
            for (int j = 2 * i; j <= prime; j += i)
                nonPrimes[j] = true;

        assertEquals(nonPrimes[prime], !isPrime);
    }

    @ParameterizedTest
    @CsvSource({ "1-2-5,4-5,1-2-5-4-5" })
    public void mergeArrays(String array1, String array2, String expectedResult) {
        assertEquals(join("-", concat(stream(array1.split("-")), stream(array2.split("-"))).toArray(String[]::new)),
                expectedResult);
    }

    @ParameterizedTest
    @CsvSource({ "automation,6,4", "AUTOMATION,6,4", "/*-+ ,0,0" })
    public void countVowels(String string, int expectedVowelCount, int expectedConsonantCount) {
        int vowelCount = 0;
        int consonantCount = 0;
        for (char a : string.toCharArray())
            if ("aoiueAOIUE".indexOf(a) >= 0)
                vowelCount++;
            else if (isLetter(a))
                consonantCount++;

        assertEquals(expectedVowelCount, vowelCount);
        assertEquals(expectedConsonantCount, consonantCount);
    }

    @ParameterizedTest
    @CsvSource({ "4-3-2-1,1-2-3-4" })
    public void sortAnArray(String array, String expectedResult) {
        assertEquals(join("-",
                stream(array.split("-")).map(Integer::parseInt).sorted().map(Object::toString).toArray(String[]::new)),
                expectedResult);
    }

    @ParameterizedTest
    @CsvSource({ "4-3-2-1,4" })
    public void findLargest(String array, int expectedLargest) {
        assertEquals(stream(array.split("-")).map(Integer::parseInt).sorted(reverseOrder()).findFirst().get(), 4);
    }

    @ParameterizedTest
    @CsvSource({ "4-4-2-2,4-2" })
    public void removeDuplicates(String array, String expectedResult) {
        assertEquals(join("-", stream(array.split("-")).distinct().toArray(String[]::new)), expectedResult);
    }

    @ParameterizedTest
    @CsvSource({ "0,true", "1,true", "2,false", "370,true", "371,true", "372,false", "373,false" })
    public void armstrongNumber(int n, boolean armstrong) {
        int sum = 0;
        int initial = n;
        while (n != 0) {
            int mod10 = n % 10;
            sum += mod10 * mod10 * mod10;
            n /= 10;
        }

        if (armstrong)
            assertEquals(initial, sum);
        else
            assertNotEquals(initial, sum);
    }

    @ParameterizedTest
    @CsvSource({ "0,1", "9,1", "100,3" })
    public void countDigits(int n, int expectedResult) {
        int count = 0;
        do {
            count++;
            n = n / 10;
        } while (n != 0);

        assertEquals(count, expectedResult);
    }

    @ParameterizedTest
    @CsvSource({ "1-2-9-3-5,5", "1-1-2,1", "1-2-2,2" })
    public void findSecondLargest(String inputArray, int result) {
        int[] array = stream(inputArray.split("-")).mapToInt(Integer::parseInt).toArray();
        if (array.length < 2)
            throw new IllegalArgumentException();
        int first = MIN_VALUE;
        int second = MIN_VALUE;

        for (int num : array)
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second)
                second = num;

        assertEquals(result, second);
    }

    @ParameterizedTest
    @CsvSource({ "1-2-9-3-5,5", "1-2-9-9-5,9" })
    public void findSecondLargestWithStreams(String inputArray, int expectedResult) {
        int[] array = stream(inputArray.split("-")).mapToInt(Integer::parseInt).toArray();

        int max = stream(array).boxed().reduce(Integer::max).get();
        int secondMax = stream(array).boxed().filter(new SkipOneGreatest(max)).reduce(Integer::max).get();

        assertEquals(expectedResult, secondMax);
    }

    private static class SkipOneGreatest implements Predicate<Integer> {
        private final int greatest;
        private boolean found;

        public SkipOneGreatest(int number) {
            this.greatest = number;
        }

        @Override
        public boolean test(Integer number) {
            if (found)
                return true;
            return handleNotFound(number);
        }

        private boolean handleNotFound(int number) {
            boolean result = number == greatest;
            if (result)
                found = true;
            return false;
        }
    }

    @ParameterizedTest
    @CsvSource({ "9-5-5,5", "7-7-7,7", "9-5-3,5", "1-1-9-9,9", "1-1-1-9,1" })
    public void findSecondLargestWithStreamsOtherWay(String numbers, int secondMax) {
        assertEquals(stream(numbers.split("-")).map(Integer::parseInt).sorted(reverseOrder()).skip(1).findFirst().get(),
                secondMax);
    }

    @ParameterizedTest
    @CsvSource({ "9,5,5,9", "-1,-2,-2,-1", "-1,1,1,-1" })
    public void swapNumbers1(int first, int second, int third, int fourth) {
        first += second;
        second = first - second;
        first -= second;

        assertEquals(first, third);
        assertEquals(second, fourth);
    }

    @ParameterizedTest
    @CsvSource({ "9,5,5,9", "-1,-2,-2,-1", "-1,1,1,-1" })
    public void swapNumbers2(int first, int second, int third, int fourth) {
        second += first;
        first = second - first;
        second -= first;

        assertEquals(first, third);
        assertEquals(second, fourth);
    }

    @ParameterizedTest
    @CsvSource({ "9,5,5,9", "-1,-2,-2,-1", "-1,1,1,-1" })
    public void swapNumbers3(int first, int second, int third, int fourth) {
        first -= second;
        second += first;
        first = second - first;

        assertEquals(first, third);
        assertEquals(second, fourth);
    }

    @ParameterizedTest
    @CsvSource({ "9,5,5,9", "-1,-2,-2,-1", "-1,1,1,-1" })
    public void swapNumbers4(int first, int second, int third, int fourth) {
        second -= first;
        first += second;
        second = first - second;

        assertEquals(first, third);
        assertEquals(second, fourth);
    }

    @ParameterizedTest
    @CsvSource({ "9,5,5,9", "-1,-2,-2,-1", "-1,1,1,-1" })
    public void swapNumbersBitwise1(int first, int second, int third, int fourth) {
        first ^= second;
        second ^= first;
        first ^= second;

        assertEquals(first, third);
        assertEquals(second, fourth);
    }

    @ParameterizedTest
    @CsvSource({ "9,5,5,9", "-1,-2,-2,-1", "-1,1,1,-1" })
    public void swapNumbersBitwise2(int first, int second, int third, int fourth) {
        second ^= first;
        first ^= second;
        second ^= first;

        assertEquals(first, third);
        assertEquals(second, fourth);
    }

    @ParameterizedTest
    @CsvSource("1-2-3-5-6-7,4")
    public void findMissingNumberInAnArray(String inputArray, int expectedResult) {
        int[] array = stream(inputArray.split("-")).mapToInt(Integer::parseInt).toArray();

        int n = array.length + 1;
        int sum = n * (n + 1) / 2;
        for (int i : array)
            sum -= i;

        assertEquals(expectedResult, sum);
    }

    @ParameterizedTest
    @CsvSource({ "swiss,w", "ss,", "swswa,a", "s,s", "," })
    public void findFirstNonRepeatedCharacter(String text, Character expectedResult) {
        Map<Character, Integer> characterCounts = getCountsByCharacter(text);
        List<Character> exactlyOne = getExactlyOne(text, characterCounts);

        if (exactlyOne.isEmpty())
            assertEquals(null, expectedResult);
        else
            assertEquals(exactlyOne.iterator().next(), expectedResult);
    }

    private List<Character> getExactlyOne(String text, Map<Character, Integer> counts) {
        if (text == null)
            return emptyList();
        List<Character> r = new ArrayList<>();
        for (char c : text.toCharArray())
            if (counts.get(c) == 1)
                r.add(c);
        return r;
    }

    private Map<Character, Integer> getCountsByCharacter(String text) {
        if (text == null)
            return emptyMap();
        Map<Character, Integer> counts = new TreeMap<>();
        for (char c : text.toCharArray())
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        return counts;
    }

    @ParameterizedTest
    @CsvSource({ "sswww,xxxw,1", "abcd,efgh,0", "aaaa,aaa,1" })
    public void findNumberOfRepeatedElements(String first, String second, int expectedResult) {
        Set<Character> f = toSet(first);
        Set<Character> s = toSet(second);
        Set<Character> i = intersection(f, s);

        assertEquals(expectedResult, i.size());
    }

    private Set<Character> intersection(Set<Character> first, Set<Character> second) {
        Set<Character> temp = new HashSet<>(first);
        temp.retainAll(second);
        return temp;
    }

    private Set<Character> toSet(String string) {
        Set<Character> r = new HashSet<>();
        for (int i = 0; i < string.length(); ++i)
            r.add(string.charAt(i));
        return r;
    }

    @ParameterizedTest
    @CsvSource({ "0,0", "1,1", "2,3", "3,6", "4,10", "100,5050" })
    public void sunOfNaturalNumbers(int n, int expectedSum) {
        int sum = 0;
        for (int i = 1; i <= n; ++i)
            sum += i;

        assertEquals(sum, expectedSum);
    }

    @ParameterizedTest
    @CsvSource({ "0,0", "1,1", "2,3", "3,6", "4,10", "100,5050" })
    public void sunOfNaturalNumbersProgression(int n, int expectedSum) {
        int sum = n * (n + 1) / 2;

        assertEquals(sum, expectedSum);
    }

    @ParameterizedTest
    @CsvSource("1-5-3-1-2,1-1-2-3-5")
    public void bubbleSort(String inputArray, String expectedResult) {
        int[] arr = stream(inputArray.split("-")).mapToInt(Integer::parseInt).toArray();
        for (int i = 0; i < arr.length; i++)
            for (int j = i + 1; j < arr.length; j++)
                if (arr[i] > arr[j]) {
                    arr[i] ^= arr[j];
                    arr[j] ^= arr[i];
                    arr[i] ^= arr[j];
                }
        assertEquals(join("-", stream(arr).boxed().map(Object::toString).toArray(String[]::new)), expectedResult);
    }

    @ParameterizedTest
    @CsvSource("1-5-3-1-2,1-1-2-3-5")
    public void minimaxSort(String inputArray, String expectedResult) {
        int[] arr = stream(inputArray.split("-")).mapToInt(Integer::parseInt).toArray();
        for (int i = 0; i < arr.length; i++) {
            int min = arr[i];
            for (int j = i + 1; j < arr.length; j++)
                if (min > arr[j]) {
                    arr[j] ^= arr[i];
                    arr[i] ^= arr[j];
                    arr[j] ^= arr[i];
                    min = arr[i];
                }
        }

        assertEquals(join("-", stream(arr).boxed().map(Object::toString).toArray(String[]::new)), expectedResult);
    }

    @ParameterizedTest
    @CsvSource({ "aa,a", "bbaa,b", "baaa,a" })
    public void maxOccursInString(String string, char expectedResult) {
        Map<Character, Integer> counts = new LinkedHashMap<>();
        for (int i = 0; i < string.toCharArray().length; i++)
            counts.put(string.charAt(i), counts.getOrDefault(string.charAt(i), 0) + 1);

        int maxOccurs = -1;
        Character result = null;
        for (int i = 0; i < string.toCharArray().length; i++) {
            int count = counts.get(string.charAt(i));
            if (count > maxOccurs) {
                maxOccurs = count;
                result = string.charAt(i);
            }
        }

        assertEquals(result, expectedResult);
    }

    @ParameterizedTest
    @CsvSource({ " a  aa  ,aaa" })
    public void removeAllWhitespace(String string, String expectedResult) {
        String withoutWhitespace = string.replaceAll("\\s", "");

        assertEquals(withoutWhitespace, expectedResult);
    }

    @ParameterizedTest
    @CsvSource({ "test,true", "Test,false" })
    public void stringContains(String string, boolean contains) {
        boolean stringContains = string.contains("test");

        assertEquals(stringContains, contains);
    }

    @Test
    public void randomNumbersAreNotSoRandom() {
        Random random = new Random(0);
        int sum = 0;
        for (int i = 0; i < 10; i++)
            sum += random.nextInt(10);

        assertNotEquals(0, sum);
    }

    @ParameterizedTest
    @CsvSource("10,1010")
    public void convertsNumberToBinary(int decimal, String binary) {
        String b = toBinaryString(decimal);

        assertEquals(binary, b);
    }

    @ParameterizedTest
    @CsvSource({ "automation,z,0", "automation,a,2" })
    public void numberOfCharacterOccurences(String string, char character, int expectedCount) {
        int n = 0;
        for (char c : string.toCharArray())
            if (c == character)
                ++n;

        assertEquals(expectedCount, n);
    }

    @ParameterizedTest
    @CsvSource({ "user,pwd,userpwd" })
    public void login(String username, String password, String expectedJoined) {
        String string = username + " " + password;
        try (Scanner scanner = new Scanner(string)) {
            String joined = scanner.next() + scanner.next();

            assertEquals(expectedJoined, joined);
        }
    }

    @ParameterizedTest
    @CsvSource({ "automation,automation,true", "automation,Automation,false", "aAA,AA,true", "AA,AAa,false" })
    public void stringContains(String first, String second, boolean expectedValue) {
        boolean contains = first.contains(second);

        assertEquals(contains, expectedValue);
    }

    @ParameterizedTest
    @CsvSource({ "1-3-2-2,1-2-2-3" })
    public void sortArrays(String input, String expectedResult) {
        assertEquals(
                join("-", stream(input.split("-")).map(Integer::parseInt).sorted().map(i -> i + "").collect(toList())),
                expectedResult);
    }

    @ParameterizedTest
    @CsvSource({ "72,180", "60,165", "50,150", "30,140", "90,180" })
    public void bodyMassIndex(int weight, int height) {
        float bmi = 1.0f * weight / height / height * 1000;
        // System.out.println(bmi);

        assertTrue(18.5 > bmi, "Too lightweight");
        assertTrue(24.9 > bmi, "Too heavy");
    }
}
