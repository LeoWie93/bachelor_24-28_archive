package patterns.inheritance;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import patterns.inheritance.StringOutputStream.StringOutputStreamImpl;

public class StringOutputStreamTest extends BaseOutputStreamTest {
    private ByteArrayOutputStream os;
    private StringOutputStream sos;

    private void setUp(StringOutputStreamImpl impl) {
        os = new ByteArrayOutputStream();
        sos = new StringOutputStream(os);
        sos.setStringOutputStreamImpl(impl);
    }

    @ParameterizedTest
    @MethodSource("getParams")
    public void testWrite1(StringOutputStreamImpl impl) throws IOException {
        setUp(impl);
        sos.write("Hello");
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
            sos.write(ch);
        }
        os.close();
        byte[] buf = os.toByteArray();
        assertArrayEquals(new byte[]{'H', 'e', 'l', 'l', 'o'}, buf, "error in write(char)");
    }

    @ParameterizedTest
    @MethodSource("getParams")
    public void testWrite3(StringOutputStreamImpl impl) throws IOException {
        setUp(impl);
        sos.write("X");
        os.close();
        byte[] buf = os.toByteArray();
        assertArrayEquals(new byte[]{'X'}, buf, "error in write(String)");
    }

    @ParameterizedTest
    @MethodSource("getParams")
    public void testWrite4(StringOutputStreamImpl impl) throws IOException {
        setUp(impl);
        sos.write('X');
        os.close();
        byte[] buf = os.toByteArray();
        assertArrayEquals(new byte[]{'X'}, buf, "error in write(char)");
    }

}
