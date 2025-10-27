package com.example.xcircle;
import android.os.SystemClock;
import android.util.Log;

public class ThreadExtra extends Thread{

    private boolean flag = true;
    @Override
    public void run() {
        super.run();
        int i = 0;
        while (flag) {
            i++;
            SystemClock.sleep(1000);
            Log.d("TIMER", "run: i = "+i);
        }
    }

    public void changeFlag() {
        flag = false;
    }
}