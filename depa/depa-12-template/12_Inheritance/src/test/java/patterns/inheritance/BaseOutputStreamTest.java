package patterns.inheritance;

import java.io.IOException;
import java.util.stream.Stream;

import org.junit.jupiter.params.provider.Arguments;

import patterns.inheritance.StringOutputStream.StringOutputStreamImpl;

public class BaseOutputStreamTest {

    public static Stream<Arguments> getParams() {
        return Stream.of(
                Arguments.of(new StringOutputStreamImpl1()),
                Arguments.of(new StringOutputStreamImpl2()),
                Arguments.of(new StringOutputStreamImpl3()),
                Arguments.of(new StringOutputStreamImpl4a()),
                Arguments.of(new StringOutputStreamImpl4b()),
                Arguments.of(new StringOutputStreamImpl4c()),
                Arguments.of(new StringOutputStreamImpl5())
        );
    }

    static class StringOutputStreamImpl1 implements StringOutputStreamImpl {
        @Override
        public void write(StringOutputStream sos, char ch) throws IOException {
            sos.write((int) ch);
        }
        @Override
        public void write(StringOutputStream sos, String s) throws IOException {
            sos.write(s.getBytes());
        }
    }

    static class StringOutputStreamImpl2 implements StringOutputStreamImpl {
        @Override
        public void write(StringOutputStream sos, char ch) throws IOException {
            sos.write((int) ch);
        }
        @Override
        public void write(StringOutputStream sos, String s) throws IOException {
            for (char c : s.toCharArray()) sos.write(c);
        }
    }

    static class StringOutputStreamImpl3 implements StringOutputStreamImpl {
        @Override
        public void write(StringOutputStream sos, char ch) throws IOException {
            sos.write(new String(new char[]{ch}));
        }
        @Override
        public void write(StringOutputStream sos, String s) throws IOException {
            sos.write(s.getBytes());
        }
    }

    static class StringOutputStreamImpl4a implements StringOutputStreamImpl {
        @Override
        public void write(StringOutputStream sos, char ch) throws IOException {
            sos.write((int) ch);
        }
        @Override
        public void write(StringOutputStream sos, String s) throws IOException {
            sos.write(s.charAt(0));
            if (s.length() > 1) sos.write(s.substring(1));
        }
    }

    static class StringOutputStreamImpl4b implements StringOutputStreamImpl {
        @Override
        public void write(StringOutputStream sos, char ch) throws IOException {
            sos.write((int) ch);
        }
        @Override
        public void write(StringOutputStream sos, String s) throws IOException {
            sos.write((int) s.charAt(0));
            if (s.length() > 1) sos.write(s.substring(1));
        }
    }

    static class StringOutputStreamImpl4c implements StringOutputStreamImpl {
        @Override
        public void write(StringOutputStream sos, char ch) throws IOException {
            sos.write((int) ch);
        }
        @Override
        public void write(StringOutputStream sos, String s) throws IOException {
            sos.write(s.charAt(0));
            sos.write(s.substring(1).getBytes());
        }
    }

    static class StringOutputStreamImpl5 implements StringOutputStreamImpl {
        @Override
        public void write(StringOutputStream sos, char ch) throws IOException {
            sos.write((int) ch);
        }
        @Override
        public void write(StringOutputStream sos, String s) throws IOException {
            if (s.length() == 1) {
                sos.write(s.charAt(0));
            } else {
                int n1 = s.length() / 2;
                int n2 = s.length() - n1;
                if (n1 > 0) {
                    sos.write(s.substring(0, n1));
                }
                if (n2 > 0) {
                    sos.write(s.substring(n1, n1 + n2));
                }
            }
        }
    }

}
