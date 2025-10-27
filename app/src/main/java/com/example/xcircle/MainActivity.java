package com.example.xcircle;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private XcircleGame game;
    private String player1;
    private String player2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        game = new XcircleGame();
        Intent i = getIntent();
        player1 = i.getStringExtra("Player1");
        player2 = i.getStringExtra("Player2");
        TextView view = findViewById(R.id.title1);
        String text = player1 + " Turn";
        view.setText(text);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        boolean game = true;
        Thread timer = new Thread(new Runnable() {
            @Override
            public void run(){
                //super.run();
                int counter = 0;
                Log.d("msg","TimerThread started.");
                while (game) {
                    counter++;
                    SystemClock.sleep(1000);
                    Log.d("TIMER", "run: i = " + counter);

                    int finalCounter = counter;
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            TextView textView = findViewById(R.id.textView5);
                            textView.setText("Timer: " + finalCounter);
                        }
                    });

                }
                Log.d("msg", "TimerThread finished.");
            }
        });
      timer.start();
    }


    public void restart(View view) {
        game.restartGame();
        ImageView image = findViewById(R.id.place00);
        image.setImageResource(R.drawable.blank);
        image = findViewById(R.id.place01);
        image.setImageResource(R.drawable.blank);
        image = findViewById(R.id.place02);
        image.setImageResource(R.drawable.blank);
        image = findViewById(R.id.place10);
        image.setImageResource(R.drawable.blank);
        image = findViewById(R.id.place11);
        image.setImageResource(R.drawable.blank);
        image = findViewById(R.id.place12);
        image.setImageResource(R.drawable.blank);
        image = findViewById(R.id.place20);
        image.setImageResource(R.drawable.blank);
        image = findViewById(R.id.place21);
        image.setImageResource(R.drawable.blank);
        image = findViewById(R.id.place22);
        image.setImageResource(R.drawable.blank);
    }
    public void move(View view) {
        String tag = (String)view.getTag();
        String winner;
        int row = tag.charAt(0) - '0';
        int col = tag.charAt(1) - '0';
        if (!game.isEmpty(row,col) || game.checkWin())
            return;

        int player = game.getCurrentPlayer();
        game.makeMove(row,col);

        TextView title = findViewById(R.id.title1);
        ImageView image = findViewById(view.getId());
        if (player == 1) {
            image.setImageResource(R.drawable.x);
            String text = player2 + " Turn";
            title.setText(text);
            winner = player1;
        }
        else {
            image.setImageResource(R.drawable.circle);
            String text = player1 + " Turn";
            title.setText(text);
            winner = player2;
        }
        if (game.checkWin())
        {
            Intent intent = new Intent(this, WinnerPOV.class);
            intent.putExtra("winner", winner);
            startActivity(intent);
        }
        else if (game.checkTie())
        {
            Intent intent = new Intent(this, ItsAtie.class);
            startActivity(intent);
        }
    }
}