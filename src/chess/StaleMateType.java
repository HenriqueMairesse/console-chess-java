package chess;

public enum StaleMateType {
    STALEMATE("Stalemate"),
    INSUFFICIENTMATERIAL("Insufficient Material");

    private String name;

    StaleMateType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
