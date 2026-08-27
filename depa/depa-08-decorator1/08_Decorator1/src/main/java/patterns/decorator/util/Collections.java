package patterns.decorator.util;

import java.util.Collection;
import java.util.Iterator;

public class Collections {

    public static <T> Collection<T> unmodifiableCollection(Collection<T> c) {
        return new UnmodifiableCollectionDecorator<>(c);
    }

    public static <T> Iterator<T> unmodifiableIterator(Iterator<T> i) {
        return new UnmodifiableIteratorDecorator<>(i);
    }

}
