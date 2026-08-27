package patterns.clone.comparison;

import patterns.clone.comparison.util.ReflectiveClone;

@SuppressWarnings("unused")
public class Dictionary implements Cloneable {
    private String language;
    private int size;
    private String[] words;


    private Dictionary() {

    }

    public Dictionary(String language, int size) {
        this.language = language;
        this.size = size;
        this.words = new String[size];
        for (int i = 0; i < size; i++)
            this.words[i] = "sample word " + i;
    }

    @Override
    public Dictionary clone() {

        //return (Dictionary) ReflectiveClone.clone(this);
        try {
            Dictionary d = (Dictionary) super.clone();
            if (words != null) {
                d.words = words.clone();
            }
            return d;
        } catch (CloneNotSupportedException e) {
            throw new InternalError();
        }
    }
}
