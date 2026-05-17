package com.example.myapplication;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity  implements View.OnClickListener{
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.empty_main);

        // 1. デバイス管理者権限の有効化確認（実際はボタン押下などで実行）
        ComponentName compName = new ComponentName(this, LockReceiver.class);
        DevicePolicyManager dpm = (DevicePolicyManager) getSystemService(Context.DEVICE_POLICY_SERVICE);
        if (!dpm.isAdminActive(compName)) {
            // 有効化のインテントを投げる（画面遷移）
            Intent intent = new Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN);
            intent.putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, compName);
            startActivity(intent);
        }


        Toast.makeText(this, "起動しました。60分後にロックします。", Toast.LENGTH_SHORT).show();

        // タイマー設定 (例: 5000ミリ秒 = 5秒)
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                // 5秒後に実行したい処理
                DevicePolicyManager dpm = (DevicePolicyManager) getSystemService(Context.DEVICE_POLICY_SERVICE);
                if (dpm != null ) {
                    dpm.lockNow(); // 画面をロック
                }
            }
        },
                4000000 //60分
//                2000000 //30分
//                5000 //30分
        );

//        findViewById(R.id.buttonstart).setOnClickListener(this);

        finish();

    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.buttonstart) {
            // 1. デバイス管理者権限の有効化確認（実際はボタン押下などで実行）
//            ComponentName compName = new ComponentName(this, LockReceiver.class);
//            DevicePolicyManager dpm = (DevicePolicyManager) getSystemService(Context.DEVICE_POLICY_SERVICE);
//            if (!dpm.isAdminActive(compName)) {
//                // 有効化のインテントを投げる（画面遷移）
//                Intent intent = new Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN);
//                intent.putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, compName);
//                startActivity(intent);
//            }


            // タイマー設定 (例: 5000ミリ秒 = 5秒)
//            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
//                @Override
//                public void run() {
//                    // 5秒後に実行したい処理
//                    Toast.makeText(null, "時間です。ロックします。", Toast.LENGTH_SHORT).show();
//
//                    DevicePolicyManager dpm = (DevicePolicyManager) getSystemService(Context.DEVICE_POLICY_SERVICE);
//                    if (dpm != null ) {
//                        dpm.lockNow(); // 画面をロック
//                    }
//                }
//            }, 5000);


            // 2. アラームの設定 (10秒後にロック)
//            AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
//            Intent intent = new Intent(this, LockReceiver.class);
//            PendingIntent pendingIntent = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_IMMUTABLE);
//            long triggerTime = System.currentTimeMillis() + 10000; // 10秒後
//            if (alarmManager != null) {
//                alarmManager.setExact(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent);
//            }
        }
    }
}