package example;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizApp extends JFrame {

    // Questions
    private String[] questions = {
            "What is the capital of France?",
            "Which planet is known as the Red Planet?",
            "Who wrote 'Romeo and Juliet'?",
            "What is the boiling point of water?",
            "What is the largest mammal?"
    };

    // Options
    private String[][] options = {
            {"Berlin", "Madrid", "Paris", "London"},
            {"Earth", "Mars", "Jupiter", "Venus"},
            {"William Shakespeare", "Charles Dickens", "Mark Twain", "Leo Tolstoy"},
            {"100°C", "90°C", "120°C", "80°C"},
            {"Elephant", "Blue Whale", "Giraffe", "Hippopotamus"}
    };

    // Correct answers (index)
    private int[] answers = {2, 1, 0, 0, 1};

    private int currentQuestion = 0;
    private int score = 0;

    private JLabel lblQuestion;
    private JRadioButton[] radioOptions;
    private ButtonGroup buttonGroup;
    private JButton btnNext;

    public QuizApp() {

        setTitle("Quiz Application");
        setSize(600, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Question Label
        lblQuestion = new JLabel();
        lblQuestion.setFont(new Font("Arial", Font.BOLD, 18));
        lblQuestion.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        add(lblQuestion, BorderLayout.NORTH);

        // Options Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4,1,10,10));

        radioOptions = new JRadioButton[4];
        buttonGroup = new ButtonGroup();

        for(int i=0;i<4;i++){
            radioOptions[i]=new JRadioButton();
            radioOptions[i].setFont(new Font("Arial",Font.PLAIN,16));
            buttonGroup.add(radioOptions[i]);
            panel.add(radioOptions[i]);
        }

        add(panel,BorderLayout.CENTER);

        // Next Button
        btnNext = new JButton("Next");
        btnNext.setFont(new Font("Arial",Font.BOLD,16));

        btnNext.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if(!isSelected()){
                    JOptionPane.showMessageDialog(null,"Please select an answer.");
                    return;
                }

                checkAnswer();
                currentQuestion++;

                if(currentQuestion < questions.length){
                    loadQuestion(currentQuestion);
                }
                else{
                    showResult();
                }

            }
        });

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnNext);
        add(bottomPanel,BorderLayout.SOUTH);

        loadQuestion(currentQuestion);
    }

    // Load Question
    private void loadQuestion(int index){

        lblQuestion.setText("Q" + (index+1) + ". " + questions[index]);

        buttonGroup.clearSelection();

        for(int i=0;i<4;i++){
            radioOptions[i].setText(options[index][i]);
        }

        if(index == questions.length-1){
            btnNext.setText("Submit");
        }else{
            btnNext.setText("Next");
        }
    }

    // Check answer
    private void checkAnswer(){

        for(int i=0;i<4;i++){

            if(radioOptions[i].isSelected()){

                if(i == answers[currentQuestion]){
                    score++;
                }

                break;
            }
        }
    }

    // Check if any option selected
    private boolean isSelected(){

        for(JRadioButton rb : radioOptions){

            if(rb.isSelected()){
                return true;
            }
        }

        return false;
    }

    // Show Result
    private void showResult(){

        JOptionPane.showMessageDialog(
                this,
                "Quiz Completed!\n\nYour Score: " + score + " / " + questions.length,
                "Result",
                JOptionPane.INFORMATION_MESSAGE
        );

        System.exit(0);
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new QuizApp().setVisible(true);
            }
        });

    }
}