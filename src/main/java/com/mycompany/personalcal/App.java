package com.mycompany.personalcal;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    private void appendText(TextField txtf, String value) {
        txtf.setText(txtf.getText() + value);
    }
    

    @Override
    public void start(Stage stage) {
        BorderPane bp = new BorderPane();
        GridPane gp = new GridPane();
        gp.setGridLinesVisible(true);
        //  gp.setPadding(new Insets(10, 0, 0, 10));
        // gp.setHgap(5); 
        //gp.setVgap(5);
        TextField txtf = new TextField();
        txtf.setStyle("-fx-background-color:#FFE0FB; ");
       // txtf.setPrefWidth(300);
        txtf.setPrefHeight(100);
        bp.setTop(txtf);
        Button btn7 = new Button("7");
        Button btn8 = new Button("8");
        Button btn9 = new Button("9");
        Button btn4 = new Button("4");
        Button btn5 = new Button("5");
        Button btn6 = new Button("6");
        Button btn1 = new Button("1");
        Button btn2 = new Button("2");
        Button btn3 = new Button("3");
        Button ACbtn = new Button("AC");
        Button signBtn = new Button("+/-");
        Button btn0 = new Button("0");
        Button dotBtn = new Button(".");
        Button addBtn = new Button("+");
        Button multiBtn = new Button("×");
        Button minusBtn = new Button("-");
        Button divBtn = new Button("/");
        Button equalBtn = new Button("=");
        Button deleteBtn = new Button("Del");

        btn0.setOnAction(e -> appendText(txtf, "0"));
        btn1.setOnAction(e -> appendText(txtf, "1"));
        btn2.setOnAction(e -> appendText(txtf, "2"));
        btn3.setOnAction(e -> appendText(txtf, "3"));
        btn4.setOnAction(e -> appendText(txtf, "4"));
        btn5.setOnAction(e -> appendText(txtf, "5"));
        btn6.setOnAction(e -> appendText(txtf, "6"));
        btn7.setOnAction(e -> appendText(txtf, "7"));
        btn8.setOnAction(e -> appendText(txtf, "8"));
        btn9.setOnAction(e -> appendText(txtf, "9"));
        dotBtn.setOnAction(e -> appendText(txtf, "."));
        addBtn.setOnAction(e -> appendText(txtf, "+"));
        minusBtn.setOnAction(e -> appendText(txtf, "-"));
        multiBtn.setOnAction(e -> appendText(txtf, "×"));
        divBtn.setOnAction(e -> appendText(txtf, "/"));
        ACbtn.setOnAction(e -> txtf.clear());

        deleteBtn.setOnAction(e -> {
            String text = txtf.getText();
            if (!text.isEmpty()) {
                txtf.setText(text.substring(0, text.length() - 1));
            }
        });

        signBtn.setOnAction(e -> {
            String text = txtf.getText();
            if (!text.isEmpty()) {
                if (text.startsWith("-")) {
                    txtf.setText(text.substring(1));
                } else {
                    txtf.setText("-" + text);
                }
            }
        });
        equalBtn.setOnAction(e -> {
            try {
                double result = evaluateExpression(txtf.getText());
                txtf.setText(String.valueOf(result));
            } catch (Exception ex) {
                txtf.setText("Error");
            }
        });

        btn7.setPrefSize(50, 50);
        btn8.setPrefSize(50, 50);
        btn9.setPrefSize(50, 50);
        btn4.setPrefSize(50, 50);
        btn5.setPrefSize(50, 50);
        btn6.setPrefSize(50, 50);
        btn1.setPrefSize(50, 50);
        btn2.setPrefSize(50, 50);
        btn3.setPrefSize(50, 50);
        btn0.setPrefSize(100, 50);
        ACbtn.setPrefSize(50, 50);
        signBtn.setPrefSize(50, 50);
        dotBtn.setPrefSize(50, 50);
        addBtn.setPrefSize(50, 50);
        multiBtn.setPrefSize(50, 50);
        minusBtn.setPrefSize(50, 50);
        divBtn.setPrefSize(50, 50);
        equalBtn.setPrefSize(50, 50);
        deleteBtn.setPrefSize(50, 50);

        ACbtn.setStyle("-fx-background-color: #C73083; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        signBtn.setStyle("-fx-background-color: #C73083; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        addBtn.setStyle("-fx-background-color: #C73083; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        multiBtn.setStyle("-fx-background-color: #C73083; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        minusBtn.setStyle("-fx-background-color: #C73083; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        divBtn.setStyle("-fx-background-color: #C73083; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        equalBtn.setStyle("-fx-background-color: #C73083; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        deleteBtn.setStyle("-fx-background-color: #C73083; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");


        btn0.setStyle("-fx-background-color: #FCA4E2; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        btn1.setStyle("-fx-background-color: #FCA4E2; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        btn2.setStyle("-fx-background-color: #FCA4E2; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        btn3.setStyle("-fx-background-color: #FCA4E2; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        btn4.setStyle("-fx-background-color: #FCA4E2; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        btn5.setStyle("-fx-background-color: #FCA4E2; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        btn6.setStyle("-fx-background-color: #FCA4E2; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        btn7.setStyle("-fx-background-color: #FCA4E2; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        btn8.setStyle("-fx-background-color: #FCA4E2; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        btn9.setStyle("-fx-background-color: #FCA4E2; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");
        dotBtn.setStyle("-fx-background-color: #FCA4E2; -fx-text-fill: white; -fx-border-color: black; -fx-border-width: 2; -fx-border-radius: 5;");




//FCA4E2
        gp.add(btn7, 0, 0);
        gp.add(btn8, 1, 0);
        gp.add(btn9, 2, 0);
        gp.add(deleteBtn, 3, 0);

        gp.add(btn4, 0, 1);
        gp.add(btn5, 1, 1);
        gp.add(btn6, 2, 1);
        gp.add(minusBtn, 3, 1);

        gp.add(btn1, 0, 2);
        gp.add(btn2, 1, 2);
        gp.add(btn3, 2, 2);
        gp.add(multiBtn, 3, 2);

        gp.add(dotBtn, 0, 3);
        gp.add(btn0, 1, 3, 2, 1);//i want it to take tow col and one row
        gp.add(addBtn, 3, 3);

        gp.add(signBtn, 0, 4);
        gp.add(ACbtn, 1, 4);
        gp.add(equalBtn, 2, 4);
        gp.add(divBtn, 3, 4);

        bp.setCenter(gp);
        var scene = new Scene(bp, 200, 350);
        stage.setScene(scene);
        stage.show();

    }

    public static void main(String[] args) {

        launch();
    }
    private double evaluateExpression(final String expressionInput) {
    final String expression = expressionInput.replace("×", "*").replace("÷", "/");

    return new Object() {
        int pos = -1, ch;

        void nextChar() {
            ch = (++pos < expression.length()) ? expression.charAt(pos) : -1;
        }

        boolean eat(int charToEat) {
            while (ch == ' ') nextChar();
            if (ch == charToEat) {
                nextChar();
                return true;
            }
            return false;
        }

        double parse() {
            nextChar();
            double x = parseExpression();
            if (pos < expression.length()) throw new RuntimeException("Unexpected: " + (char) ch);
            return x;
        }

        double parseExpression() {
            double x = parseTerm();
            for (;;) {
                if      (eat('+')) x += parseTerm();
                else if (eat('-')) x -= parseTerm();
                else return x;
            }
        }

        double parseTerm() {
            double x = parseFactor();
            for (;;) {
                if      (eat('*')) x *= parseFactor();
                else if (eat('/')) x /= parseFactor();
                else return x;
            }
        }

        double parseFactor() {
            if (eat('+')) return parseFactor();
            if (eat('-')) return -parseFactor();

            double x;
            int startPos = this.pos;
            if (eat('(')) {
                x = parseExpression();
                eat(')');
            } else if ((ch >= '0' && ch <= '9') || ch == '.') {
                while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                x = Double.parseDouble(expression.substring(startPos, this.pos));
            } else {
                throw new RuntimeException("Unexpected: " + (char) ch);
            }

            return x;
        }
    }.parse();
}
}
