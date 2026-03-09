import javax.swing.*; //makes the JFrame work
public class Main {
    public static void main(String[] args) {
        int boardWidth = 360; // measured in pixels
        int boardHeight = 640; // measured in pixels

        JFrame frame = new JFrame("Flappy Bird");
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null); // places the window at the center of the screen
        frame.setResizable(false); // makes the user not be able to resize the window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // the program terminates when the user click on the "X" button

        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        flappyBird.requestFocus();
        frame.setVisible(true); // makes the frame visible
    }
}