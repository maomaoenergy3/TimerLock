package com.example.myapplication;

import android.app.admin.DevicePolicyManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class LockReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        Toast.makeText(context, "時間です。ロックします。", Toast.LENGTH_SHORT).show();


//        DevicePolicyManager dpm = (DevicePolicyManager) context.getSystemService(Context.DEVICE_POLICY_SERVICE);
//        if (dpm != null && dpm.isAdminActive(new android.content.ComponentName(context, LockReceiver.class))) {
//            dpm.lockNow(); // 画面をロック
//            Toast.makeText(context, "時間です。ロックします。", Toast.LENGTH_SHORT).show();
//        }
    }
}
