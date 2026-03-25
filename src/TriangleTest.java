import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TriangleTest {

    Triangle triangle = new Triangle();

    // Boundary Value Analysis

    @Test
    void testAJustBelowMinimum() {
        assertEquals("Value of a is not in the range of permitted values.",
                triangle.checkTriangle(0, 10, 10));
    }

    @Test
    void testAAtMinimum() {
        assertEquals("Equilateral",
                triangle.checkTriangle(1, 1, 1));
    }

    @Test
    void testAJustAboveMinimum() {
        assertEquals("Isosceles",
                triangle.checkTriangle(2, 2, 3));
    }

    @Test
    void testAAtMaximum() {
        assertEquals("Isosceles",
                triangle.checkTriangle(200, 200, 199));
    }

    @Test
    void testAJustAboveMaximum() {
        assertEquals("Value of a is not in the range of permitted values.",
                triangle.checkTriangle(201, 10, 10));
    }

    @Test
    void testBJustBelowMinimum() {
        assertEquals("Value of b is not in the range of permitted values.",
                triangle.checkTriangle(10, 0, 10));
    }

    @Test
    void testBAtMinimum() {
        assertEquals("Isosceles",
                triangle.checkTriangle(2, 1, 2));
    }

    @Test
    void testBAtMaximum() {
        assertEquals("Isosceles",
                triangle.checkTriangle(199, 200, 200));
    }

    @Test
    void testBJustAboveMaximum() {
        assertEquals("Value of b is not in the range of permitted values.",
                triangle.checkTriangle(10, 201, 10));
    }

    @Test
    void testCJustBelowMinimum() {
        assertEquals("Value of c is not in the range of permitted values.",
                triangle.checkTriangle(10, 10, 0));
    }

    @Test
    void testScalene() {
        assertEquals("Scalene",
                triangle.checkTriangle(2, 3, 4));
    }

    @Test
    void testCAtMaximum() {
        assertEquals("Isosceles",
                triangle.checkTriangle(200, 199, 200));
    }

    @Test
    void testCJustAboveMaximum() {
        assertEquals("Value of c is not in the range of permitted values.",
                triangle.checkTriangle(10, 10, 201));
    }

    // Equivalence Partitioning

    @Test
    void testEquilateralTriangle() {
        assertEquals("Equilateral",
                triangle.checkTriangle(5, 5, 5));
    }

    @Test
    void testIsoscelesTriangleXY() {
        assertEquals("Isosceles",
                triangle.checkTriangle(5, 5, 3));
    }

    @Test
    void testIsoscelesTriangleYZ() {
        assertEquals("Isosceles",
                triangle.checkTriangle(3, 5, 5));
    }

    @Test
    void testIsoscelesTriangleXZ() {
        assertEquals("Isosceles",
                triangle.checkTriangle(5, 3, 5));
    }

    @Test
    void testScaleneTriangle() {
        assertEquals("Scalene",
                triangle.checkTriangle(4, 5, 6));
    }

    // Error Guessing / branch coverage

    @Test
    void testNotATriangleBoundaryCase() {
        assertEquals("NotATriangle",
                triangle.checkTriangle(1, 2, 3));
    }

    @Test
    void testNotATriangleLargeSide() {
        assertEquals("NotATriangle",
                triangle.checkTriangle(2, 3, 6));
    }

    @Test
    void testInvalidAOnly() {
        assertEquals("Value of a is not in the range of permitted values.",
                triangle.checkTriangle(-1, 50, 50));
    }

    @Test
    void testInvalidBOnly() {
        assertEquals("Value of b is not in the range of permitted values.",
                triangle.checkTriangle(50, -1, 50));
    }

    @Test
    void testInvalidCOnly() {
        assertEquals("Value of c is not in the range of permitted values.",
                triangle.checkTriangle(50, 50, -1));
    }
}