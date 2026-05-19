public class CartCalculatorTest {

    static void assertEquals(int expected, int actual) {

        if(expected == actual) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED");
        }
    }

    static void testCartTotal() {

        int total = 100 + 50;

        assertEquals(150, total);
    }

    public static void main(String[] args) {

        testCartTotal();
    }
}