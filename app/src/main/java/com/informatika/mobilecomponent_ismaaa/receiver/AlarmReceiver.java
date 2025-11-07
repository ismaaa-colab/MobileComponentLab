package com.informatika.mobilecomponent_ismaaa.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.informatika.mobilecomponent_ismaaa.util.NotificationHelper;

public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        // Ambil data dari intent (kalau dikirim dari AddTaskActivity)
        String title = intent.getStringExtra("title");
        if (title == null) {
            title = "Tugas";
        }

        // Tampilkan notifikasi lewat NotificationHelper
        NotificationHelper.showNotification(context, title, "Waktunya menyelesaikan tugas!");
    }
}
