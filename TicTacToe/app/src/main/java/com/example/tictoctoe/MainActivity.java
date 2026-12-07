package com.example.tictoctoe;

import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private TicTacToe ticTacToe;
    private ButtonGridAndTextView view;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        ticTacToe = new TicTacToe();
        Point size = new Point();
        getWindowManager().getDefaultDisplay().getSize(size);
        int w = size.x / TicTacToe.SIDE;

        ButtonHandler bh = new ButtonHandler();
        view = new ButtonGridAndTextView(this, w, TicTacToe.SIDE, bh);
        view.setStatusText(ticTacToe.result());
        // Đẩy giao diện xuống dưới Camera trước và thanh trạng thái
        ViewCompat.setOnApplyWindowInsetsListener(view, (v, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout()
            );
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        setContentView(view);
    }



    public void update(int row, int col) {
        int play = ticTacToe.play(row, col);
        if (play == 1) {
            view.setButtonText(row, col, Color.parseColor("#2980B9"), "X");
        } else if (play == 2) {
            view.setButtonText(row, col, Color.parseColor("#E67E22"), "O");
        }
        if (ticTacToe.isGameOver()) {
            view.setStatusBackgroundColor(Color.RED);
            view.enableButtons(false);
            view.setStatusText(ticTacToe.result());
            showNewGameDialog();
        }
    }

    public void showNewGameDialog(){
        AlertDialog.Builder alert = new AlertDialog.Builder(this);
        alert.setTitle("This is fun");
        alert.setMessage("Play again?");
        PlayDialog playDialog = new PlayDialog();
        alert.setPositiveButton("YES", playDialog);
        alert.setNegativeButton("NO", playDialog);
        alert.show();
    }

    private class ButtonHandler implements View.OnClickListener {
        @Override
        public void onClick(View v) {
            for (int row = 0; row < TicTacToe.SIDE; row++) {
                for (int col = 0; col < TicTacToe.SIDE; col++) {
                    // Ép kiểu View v về (Button) để truyền vào hàm isButton
                    if (view.isButton((Button) v, row, col)) {
                        update(row, col);
                    }
                }
            }
        }
    }

     private class PlayDialog implements DialogInterface.OnClickListener{
        @Override
        public void onClick(DialogInterface dialog, int id) {
            if(id == -1){ // Yes button
                ticTacToe.resetGame();
                view.enableButtons(true);
                view.resetButtons();
                view.setBackgroundColor(Color.GREEN);
                view.setStatusText(ticTacToe.result());
            } else if (id == -2) {
                MainActivity.this.finish();
            }
        }
    }
}