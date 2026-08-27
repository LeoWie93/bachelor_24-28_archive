package patterns.decorator.util;

import java.util.Iterator;
import java.util.function.Consumer;

public class UnmodifiableIteratorDecorator<T> implements Iterator<T> {
    private final Iterator<T> iterator;

    UnmodifiableIteratorDecorator(Iterator<T> i) {
        this.iterator = i;
    }

    @Override
    public boolean hasNext() {
        return iterator.hasNext();
    }

    @Override
    public T next() {
        return iterator.next();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override
    public void forEachRemaining(Consumer<? super T> action) {
        iterator.forEachRemaining(action);
    }

}
