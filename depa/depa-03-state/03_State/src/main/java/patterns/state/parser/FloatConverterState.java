package patterns.state.parser;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class FloatConverterState {

    public static void main(String[] args) throws Exception {
        BufferedReader r = new BufferedReader(new InputStreamReader(System.in));
        String s = r.readLine();
        while (s != null && s.length() > 0) {
            try {
                double d = parseFloat(s);
                System.out.println(d);
            } catch (IllegalArgumentException e) {
                System.out.println("Illegal Format");
            }
            s = r.readLine();
        }
    }

    public static boolean isDigit(char ch) {
        return Character.isDigit(ch);
    }

    public static int getNumericValue(char ch) {
        return Character.getNumericValue(ch);
    }

    public static State s = State.S0;

    static private final Map<State, ParserStateInterface> stateMap = new HashMap<>(Map.of(
            State.S0, new S0ParserState(),
            State.S1, new S1ParserState(),
            State.S2, new S2ParserState(),
            State.S3, new S3ParserState(),
            State.S4, new S4ParserState(),
            State.S5, new S5ParserState(),
            State.S6, new S6ParserState()
    ));

    private static double parseFloat(String str) {
        CurrentStateParameters cp = new CurrentStateParameters();
        ParserStateInterface parserState = stateMap.get(State.S0);

        int pos = 0;
        while (pos < str.length()) {
            char ch = str.charAt(pos++);
            cp = parserState.parse(ch, cp);

            parserState = stateMap.get(s);
        }

        if (s == State.S3 || s == State.S6) {
            return cp.m * Math.pow(10, cp.exp_sign * cp.exp);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public enum State {
        S0, S1, S2, S3, S4, S5, S6, ERROR
    }

    public static class CurrentStateParameters {
        public double m = 0;
        public double quo = 10;
        public int exp = 0;
        public int exp_sign = 1;
    }

    public static class S0ParserState implements ParserStateInterface {
        @Override
        public CurrentStateParameters parse(char ch, CurrentStateParameters cp) {
            if (isDigit(ch)) {
                cp.m = getNumericValue(ch);
                s = State.S1;
            } else if (ch == '.') {
                s = State.S2;
            } else
                throw new IllegalStateException();

            return cp;
        }
    }

    static public class S1ParserState implements ParserStateInterface {
        @Override
        public FloatConverterState.CurrentStateParameters parse(char ch, FloatConverterState.CurrentStateParameters cp) {
            if (isDigit(ch)) {
                cp.m = 10 * cp.m + getNumericValue(ch);
            } else if (ch == '.') {
                s = State.S3;
            } else if (ch == 'e') {
                s = State.S4;
            } else if (ch == 'E') {
                s = FloatConverterState.State.S4;
            } else
                throw new IllegalStateException();
            return cp;
        }
    }

    static public class S2ParserState implements ParserStateInterface {
        @Override
        public FloatConverterState.CurrentStateParameters parse(char ch, FloatConverterState.CurrentStateParameters cp) {
            if (isDigit(ch)) {
                cp.m = cp.m + getNumericValue(ch) / cp.quo;
                cp.quo = cp.quo * 10;
                s = FloatConverterState.State.S3;
            } else
                throw new IllegalStateException();

            return cp;
        }
    }


    static public class S3ParserState implements ParserStateInterface {
        @Override
        public FloatConverterState.CurrentStateParameters parse(char ch, FloatConverterState.CurrentStateParameters cp) {
            if (isDigit(ch)) {
                cp.m = cp.m + getNumericValue(ch) / cp.quo;
                cp.quo = cp.quo * 10;
            } else if (ch == 'e') {
                s = FloatConverterState.State.S4;
            } else if (ch == 'E') {
                s = FloatConverterState.State.S4;
            } else
                throw new IllegalStateException();

            return cp;
        }
    }

    static public class S4ParserState implements ParserStateInterface {
        @Override
        public CurrentStateParameters parse(char ch, FloatConverterState.CurrentStateParameters cp) {
            if (ch == '+')
                s = FloatConverterState.State.S5;
            else if (ch == '-') {
                cp.exp_sign = -1;
                s = State.S5;
            } else if (isDigit(ch)) {
                cp.exp = getNumericValue(ch);
                s = State.S6;
            } else
                throw new IllegalStateException();

            return cp;
        }
    }

    static public class S5ParserState implements ParserStateInterface {
        @Override
        public FloatConverterState.CurrentStateParameters parse(char ch, FloatConverterState.CurrentStateParameters cp) {
            if (isDigit(ch)) {
                cp.exp = getNumericValue(ch);
                s = FloatConverterState.State.S6;
            } else
                throw new IllegalStateException();

            return cp;
        }
    }

    static public class S6ParserState implements ParserStateInterface {
        @Override
        public FloatConverterState.CurrentStateParameters parse(char ch, FloatConverterState.CurrentStateParameters cp) {
            if (isDigit(ch)) {
                cp.exp = 10 * cp.exp + getNumericValue(ch);
            } else throw new IllegalStateException();

            return cp;
        }
    }
}
