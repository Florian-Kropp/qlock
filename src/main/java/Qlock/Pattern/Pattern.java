package Qlock.Pattern;

public class Pattern {

    private final String name;
    private final FileSegment grid;
    private final Lexicon lexicon;
    private final PatternType type;

    public Pattern(String name, PatternType type, Lexicon lexicon, FileSegment grid) {
        this.name = name;
        this.type = type;
        this.lexicon = lexicon;
        this.grid = grid;
    }

    public String getName() {return name;}
    public FileSegment getGrid() {return grid;}
    public Lexicon getLexicon() {return lexicon;}
    public PatternType getType() {return type;}
}
