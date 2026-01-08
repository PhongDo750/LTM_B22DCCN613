public class Test {
    public static void main(String[] args) {
        String s = "abcqwe";
        for (char c : s.toCharArray()) {
            System.out.println((char)(c + 3));
        }
    }
}
