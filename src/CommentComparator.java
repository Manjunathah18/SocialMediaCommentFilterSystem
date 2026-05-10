// CommentComparator.java

import java.util.Comparator;

public class CommentComparator implements Comparator<Comment> {

    @Override
    public int compare(Comment c1, Comment c2) {

        return c2.getLikes() - c1.getLikes();
    }
}