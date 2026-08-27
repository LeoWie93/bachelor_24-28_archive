package patterns.clone.company;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CloningTest {
    private Company c1;
    private Employee p1;

    @BeforeEach
    public void setUp() throws Exception {
        p1 = new Employee("P1", 1990);
        Employee p2 = new Employee("P2", 1989);
        Employee p3 = new Employee("P3", 1993);
        c1 = new Company("C1");
        c1.addEmployee(p1);
        c1.addEmployee(p2);
        c1.addEmployee(p3);
    }

    @Test
    public void testCompanyClone() {
        Company c2 = c1.clone();
        assertTrue(c1 != c2,
                "clone must return a new instance");
        assertEquals(c1.getClass(), c2.getClass(),
                "the dynamic types of the original instance and its clone must be identical");
        assertEquals(c1.getName(), c2.getName(),
                "the attributes of the original instance and its clone must be equal");
    }

    @Test
    public void testEmployeeClone() {
        Employee p2 = p1.clone();
        assertTrue(p1 != p2,
                "clone must return a new instance");
        assertEquals(p1.getClass(), p2.getClass(),
                "the dynamic types of the original instance and its clone must be identical");
        assertEquals(p1.getName(), p2.getName(),
                "the attributes of the original instance and its clone must be equal");
        assertEquals(p1.getYearOfBirth(), p2.getYearOfBirth(),
                "the attributes of the original instance and its clone must be equal");
    }

    @Test
    public void testShallow() {
        Company c2 = c1.clone();
        assertEquals(c1, c2,
                "the original instance and its clone must be equal");
    }

    @Test
    public void testDeep1() {
        Company c2 = c1.clone();
        assertEquals(c1, c2,
                "the original instance and its clone must be equal");
        c1.addEmployee(new Employee("new", 1993));
        assertFalse(c1.equals(c2),
                "this is only a shallow copy, but a deep copy is expected");
    }

    @Test
    public void testDeep2() {
        Company c2 = c1.clone();
        assertEquals(c1, c2,
                "the original instance and its clone must be equal, "
                        + "i.e. this is not even a shallow copy");
        c1.addEmployee(new Employee("new", 1993));
        assertFalse(c1.equals(c2),
                "this is only a shallow copy,  but a deep copy is expected");
        c2 = c1.clone();
        p1.setName("Changed");
        assertFalse(c1.equals(c2),
                "this is not a shallow copy, but you didn't copy deep enough");
    }

    @Test
    public void testDeepWithPartTimeEmployee() {
        PartTimeEmployee pte = new PartTimeEmployee("new", 1993, 42);
        c1.addEmployee(pte);
        Company c2 = c1.clone();
        assertEquals(c1, c2,
                "the original instance and its clone must be equal, "
                        + "i.e. this is not even a shallow copy");
        pte.setWorkload(10);
        assertFalse(c1.equals(c2),
                "this is not a shallow copy, but you didn't copy deep enough");
    }
}
