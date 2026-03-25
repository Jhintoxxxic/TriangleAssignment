public class Triangle {

    public String checkTriangle(int a, int b, int c) {

        // Range checks
        if (a < 1 || a > 200) {
            return "Value of a is not in the range of permitted values.";
        }
        if (b < 1 || b > 200) {
            return "Value of b is not in the range of permitted values.";
        }
        if (c < 1 || c > 200) {
            return "Value of c is not in the range of permitted values.";
        }

        // Triangle inequality checks
        if (a + b <= c || a + c <= b || b + c <= a) {
            return "NotATriangle";
        }

        // Triangle type
        if (a == b && b == c) {
            return "Equilateral";
        }

        if (a == b || a == c || b == c) {
            return "Isosceles";
        }

        return "Scalene";
    }
}
