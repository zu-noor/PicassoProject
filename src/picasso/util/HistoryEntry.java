package picasso.util;

/**
 * Represents a single entry in the history list.
 * Tracks the expression string and whether it is favorited.
 * 
 * @author Ayman Chowdhury
 */
public class HistoryEntry {
    private String expression;
    private boolean isFavorite;

    public HistoryEntry(String expression) {
        this.expression = expression;
        this.isFavorite = false;
    }

    public String getExpression() {
        return expression;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }

    @Override
    public String toString() {
        // If favorited, add a star.
        return (isFavorite ? "★ " : "") + expression;
    }
}