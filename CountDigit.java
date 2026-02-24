public class CountDigit {
    public static void main(String[] args) {
        int number = 234;
        int digitCount = 0;
        while(number > 0){
            digitCount = digitCount + number%10;
            number = number / 10;
        }
        System.err.println("Digit Count = "+digitCount);
    }
}