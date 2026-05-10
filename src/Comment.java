// Comment.java

public class Comment {

    private String userName;
    private String commentText;
    private int likes;
    private String hashtag;

    public Comment(String userName, String commentText, int likes, String hashtag) {

        this.userName = userName;
        this.commentText = commentText;
        this.likes = likes;
        this.hashtag = hashtag;
    }

    public String getUserName() {
        return userName;
    }

    public String getCommentText() {
        return commentText;
    }

    public int getLikes() {
        return likes;
    }

    public String getHashtag() {
        return hashtag;
    }
}