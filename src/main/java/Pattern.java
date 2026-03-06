public class Pattern {

    private final FileSegment grid;
    private final Lexicon lexicon;

    public Pattern(FileSegment grid, Lexicon lexicon) {
        this.lexicon = lexicon;
        this.grid = grid;
    }

    public FileSegment getGrid() {return grid;}
    public Lexicon getLexicon() {return lexicon;}

}
