package patterns.inheritance;

import java.io.*;

public class CountedOutputStream {
    private int counter = 0;
    private StringOutputStream stringOutputStream;

    public CountedOutputStream(OutputStream s) {
        this.stringOutputStream = new StringOutputStream(s);
    }

    public void setStringOutputStreamImpl(StringOutputStream.StringOutputStreamImpl impl) {
        this.stringOutputStream.setStringOutputStreamImpl(impl);
    }

    public int writtenChars() {
        return this.counter;
    }

    public void write(char ch) throws IOException {
        this.counter++;
        this.stringOutputStream.write(ch);
    }

    public void write(String s) throws IOException {
        this.counter++;
        this.stringOutputStream.write(s);
    }
}
