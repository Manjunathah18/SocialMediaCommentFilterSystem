// CommentUI.java

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;

public class CommentUI extends JFrame {

    JLabel userLabel, commentLabel, likesLabel;

    JTextField userField, commentField, likesField;

    JTextArea outputArea;

    JButton addButton, displayButton, sortButton, clearButton;

    ArrayList<Comment> comments = new ArrayList<>();

    public CommentUI() {

        setTitle("Social Media Comment Filter System");

        setSize(1400, 900);

        setLayout(null);

        getContentPane().setBackground(Color.WHITE);

        // Username
        userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.BOLD, 20));
        userLabel.setBounds(50, 30, 150, 30);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(180, 30, 180, 35);
        add(userField);

        // Comment
        commentLabel = new JLabel("Comment:");
        commentLabel.setFont(new Font("Arial", Font.BOLD, 20));
        commentLabel.setBounds(420, 30, 150, 30);
        add(commentLabel);

        commentField = new JTextField();
        commentField.setBounds(550, 30, 350, 35);
        add(commentField);

        // Likes
        likesLabel = new JLabel("Likes:");
        likesLabel.setFont(new Font("Arial", Font.BOLD, 20));
        likesLabel.setBounds(940, 30, 100, 30);
        add(likesLabel);

        likesField = new JTextField();
        likesField.setBounds(1020, 30, 100, 35);
        add(likesField);

        // Add Button
        addButton = new JButton("Add Comment");
        addButton.setFont(new Font("Arial", Font.BOLD, 18));
        addButton.setBounds(1160, 25, 200, 45);
        add(addButton);

        // Output Area
        outputArea = new JTextArea();

        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 22));

        outputArea.setEditable(false);

        JScrollPane scroll = new JScrollPane(outputArea);

        scroll.setBounds(30, 120, 1320, 600);

        add(scroll);

        // Buttons
        displayButton = new JButton("Display All");
        displayButton.setFont(new Font("Arial", Font.BOLD, 18));
        displayButton.setBounds(350, 760, 180, 50);
        add(displayButton);

        sortButton = new JButton("Sort By Likes");
        sortButton.setFont(new Font("Arial", Font.BOLD, 18));
        sortButton.setBounds(600, 760, 220, 50);
        add(sortButton);

        clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Arial", Font.BOLD, 18));
        clearButton.setBounds(900, 760, 150, 50);
        add(clearButton);

        // Add Comment
        addButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                addComment();
            }
        });

        // Display
        displayButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                displayComments();
            }
        });

        // Sort
        sortButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                sortComments();
            }
        });

        // Clear
        clearButton.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                outputArea.setText("");
            }
        });

        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // ADD COMMENT
    void addComment() {

        try {

            String username = userField.getText();

            String comment = commentField.getText();

            int likes = Integer.parseInt(likesField.getText());

            // StringBuffer Formatting
            StringBuffer sb = new StringBuffer(comment);

            String formattedComment = sb.toString();

            // Extract Multiple Hashtags using substring()

            ArrayList<String> hashtagList = new ArrayList<>();

            String hashtag = "";

            for (int i = 0; i < formattedComment.length(); i++) {

                if (formattedComment.charAt(i) == '#') {

                    int start = i;

                    int end = i;

                    while (end < formattedComment.length()
                            && formattedComment.charAt(end) != ' ') {

                        end++;
                    }

                    String tag = formattedComment.substring(start, end);

                    hashtagList.add(tag);
                }
            }

            // Sort Hashtags Alphabetically
            Collections.sort(hashtagList);

            // Convert List to String
            if (hashtagList.size() > 0) {

                hashtag = String.join(", ", hashtagList);

            } else {

                hashtag = "No Hashtag";
            }

            // Create Object
            Comment c = new Comment(
                    username,
                    formattedComment,
                    likes,
                    hashtag
            );

            // Store in ArrayList
            comments.add(c);

            // Database Connection
            Connection con = DBConnection.getConnection();

            if (con == null) {

                JOptionPane.showMessageDialog(this,
                        "Database Connection Failed");

                return;
            }

            // JDBC Insert
            String query =
                    "INSERT INTO comments(username, commenttext, likes, hashtag) VALUES(?,?,?,?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, username);

            pst.setString(2, formattedComment);

            pst.setInt(3, likes);

            pst.setString(4, hashtag);

            pst.executeUpdate();

            // Display Output
            outputArea.append(
                    "Username : " + username
                    + "\nComment  : " + formattedComment
                    + "\nLikes    : " + likes
                    + "\nHashtags : " + hashtag
                    + "\n------------------------------------------\n"
            );

            // Clear Fields
            userField.setText("");

            commentField.setText("");

            likesField.setText("");

            con.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this, ex);
        }
    }

    // DISPLAY COMMENTS
    void displayComments() {

        outputArea.setText("");

        outputArea.append("=========== ALL COMMENTS ===========\n\n");

        for (Comment c : comments) {

            outputArea.append(
                    "Username : " + c.getUserName()
                    + "\nComment  : " + c.getCommentText()
                    + "\nLikes    : " + c.getLikes()
                    + "\nHashtags : " + c.getHashtag()
                    + "\n------------------------------------------\n"
            );
        }
    }

    // SORT COMMENTS BY LIKES
    void sortComments() {

        Collections.sort(comments, new CommentComparator());

        outputArea.setText("");

        outputArea.append("======= SORTED BY LIKES =======\n\n");

        for (Comment c : comments) {

            outputArea.append(
                    "Username : " + c.getUserName()
                    + "\nComment  : " + c.getCommentText()
                    + "\nLikes    : " + c.getLikes()
                    + "\nHashtags : " + c.getHashtag()
                    + "\n------------------------------------------\n"
            );
        }
    }
}