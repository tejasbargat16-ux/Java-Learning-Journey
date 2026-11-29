public class BrokenBook {
    private final String title;

    public BrokenBook(String title) {
        this.title = title;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BrokenBook)) return false;
        return title.equals(((BrokenBook) o).title);
    }

    // hashCode() DELIBERATELY NOT overridden -> contract broken
}
