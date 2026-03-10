package Qlock.Pattern;

public class Pattern {

    private final FileSegment grid;
    private final Lexicon lexicon;
    private final PatternType type;

    public Pattern(FileSegment grid, Lexicon lexicon, PatternType type) {
        this.lexicon = lexicon;
        this.grid = grid;
        this.type = type;
    }

    public FileSegment getGrid() {return grid;}
    public Lexicon getLexicon() {return lexicon;}
    public PatternType getType() {return type;}
}
