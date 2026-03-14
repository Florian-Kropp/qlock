package Qlock.Pattern;

public class Pattern {

    private final String name;
    private final FileSegment grid;
    private final Lexicon lexicon;

    public Pattern(String name, Lexicon lexicon, FileSegment grid) {
        this.name = name;
        this.lexicon = lexicon;
        this.grid = grid;
    }

    public String getName() {return name;}
    public FileSegment getGrid() {return grid;}
    public Lexicon getLexicon() {return lexicon;}
}
