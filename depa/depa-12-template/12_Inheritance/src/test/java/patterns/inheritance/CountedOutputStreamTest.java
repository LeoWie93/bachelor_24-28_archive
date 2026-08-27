package patterns.inheritance;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import patterns.inheritance.StringOutputStream.StringOutputStreamImpl;

public class CountedOutputStreamTest extends BaseOutputStreamTest {
    private ByteArrayOutputStream os;
    private CountedOutputStream cos;

    private void setUp(StringOutputStreamImpl impl) {
        os = new ByteArrayOutputStream();
        cos = new CountedOutputStream(os);
        cos.setStringOutputStreamImpl(impl);
    }

    @ParameterizedTest
    @MethodSource("getParams")
    public void testCounter1(StringOutputStreamImpl impl) throws IOException {
        setUp(impl);
        cos.write("Hello");
        assertEquals(
                5, cos.writtenChars(),
                "wrong counter result when writing \"Hello\" with method write(String)");
    }

    @ParameterizedTest
    @MethodSource("getParams")
    public void testCounter2(StringOutputStreamImpl impl) throws IOException {
        setUp(impl);
        char[] str = {'H', 'e', 'l', 'l', 'o'};
        for (char ch : str) {
            cos.write(ch);
        }
        assertEquals(
                5, cos.writtenChars(),
                "wrong counter result when writing \"Hello\" with method write(char)");
    }

    @ParameterizedTest
    @MethodSource("getParams")
    public void testCounter3(StringOutputStreamImpl impl) throws IOException {
        setUp(impl);
        cos.write("X");
        assertEquals(
                1, cos.writtenChars(),
                "wrong counter result when writing \"X\" with method write(String)");
    }

    @ParameterizedTest
    @MethodSource("getParams")
    public void testCounter4(StringOutputStreamImpl impl) throws IOException {
        setUp(impl);
        cos.write('X');
        assertEquals(
                1, cos.writtenChars(),
                "wrong counter result when writing \"X\" with method write(char)");
    }

    @ParameterizedTest
    @MethodSource("getParams")
    public void testCounter5(StringOutputStreamImpl impl) throws IOException {
        setUp(impl);
        cos.write("Hi");
        cos.write("Hello");
        assertEquals(
                7, cos.writtenChars(),
                "wrong counter result when first writing \"Hi\" then \"Hello\" with method write(String)");
    }

    @ParameterizedTest
    @MethodSource("getParams")
    public void testWrite1(StringOutputStreamImpl impl) throws IOException {
        setUp(impl);
        cos.write("Hello");
        os.close();
        byte[] buf = os.toByteArray();
        assertArrayEquals(new byte[]{'H', 'e', 'l', 'l', 'o'}, buf, "error in write(String)");
    }

    @ParameterizedTest
    @MethodSource("getParams")
    public void testWrite2(StringOutputStreamImpl impl) throws IOException {
        setUp(impl);
        char[] str = {'H', 'e', 'l', 'l', 'o'};
        for (char ch : str) {
            cos.write(ch);
        }
        os.close();
        byte[] buf = os.toByteArray();
        assertArrayEquals(new byte[]{'H', 'e', 'l', 'l', 'o'}, buf, "error in write(char)");
    }

    @ParameterizedTest
    @MethodSource("getParams")
    public void testWrite3(StringOutputStreamImpl impl) throws IOException {
        setUp(impl);
        cos.write("X");
        os.close();
        byte[] buf = os.toByteArray();
        assertArrayEquals(new byte[]{'X'}, buf, "error in write(String)");
    }

    @ParameterizedTest
    @MethodSource("getParams")
    public void testWrite4(StringOutputStreamImpl impl) throws IOException {
        setUp(impl);
        cos.write('X');
        os.close();
        byte[] buf = os.toByteArray();
        assertArrayEquals(new byte[]{'X'}, buf, "error in write(char)");
    }
}
