class prg2 {
    public static void main(String[] args) {
        int n = 10;
        
        // Check if number is even or odd using bitwise AND operator
        // Even numbers have LSB (Least Significant Bit) as 0
        // Odd numbers have LSB as 1
        if ((n & 1) == 0) {
            System.out.println(n + " is even");
        } else {
            System.out.println(n + " is odd");
        }
    }
}
