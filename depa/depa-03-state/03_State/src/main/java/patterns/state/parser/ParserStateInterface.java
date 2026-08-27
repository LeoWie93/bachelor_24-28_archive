package patterns.state.parser;

public interface ParserStateInterface {
    public FloatConverterState.CurrentStateParameters parse(char ch, FloatConverterState.CurrentStateParameters cp);
}
