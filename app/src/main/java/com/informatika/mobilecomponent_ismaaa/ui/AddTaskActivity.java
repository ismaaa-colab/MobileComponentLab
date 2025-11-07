package com.informatika.mobilecomponent_ismaaa.ui;

import androidx.appcompat.app.AppCompatActivity;
import android.app.AlarmManager;
import android.app.DatePickerDialog;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.informatika.mobilecomponent_ismaaa.R;
import com.informatika.mobilecomponent_ismaaa.model.Task;
import com.informatika.mobilecomponent_ismaaa.model.TaskDatabase;
import com.informatika.mobilecomponent_ismaaa.receiver.AlarmReceiver;


import java.util.Calendar;
public class AddTaskActivity extends AppCompatActivity {


    private void setAlarm(Calendar calendar) {
        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
        Intent intent = new Intent(this, AlarmReceiver.class);
        intent.putExtra("title", "Tugas baru");

        PendingIntent pendingIntent = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_IMMUTABLE);

        if (alarmManager != null) {
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);
        }
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        EditText editTaskName = findViewById(R.id.editTaskName);
        Button btnSetAlarm = findViewById(R.id.btnSetAlarm);

        btnSetAlarm.setOnClickListener(v -> {
            // Buka TimePickerDialog buat pilih waktu alarm
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    AddTaskActivity.this,
                    (view, hourOfDay, minuteOfHour) -> {
                        // Setelah waktu dipilih, set alarm
                        Calendar alarmTime = Calendar.getInstance();
                        alarmTime.set(Calendar.HOUR_OF_DAY, hourOfDay);
                        alarmTime.set(Calendar.MINUTE, minuteOfHour);
                        alarmTime.set(Calendar.SECOND, 0);

                        setAlarm(alarmTime);
                        Toast.makeText(AddTaskActivity.this, "Alarm diatur!", Toast.LENGTH_SHORT).show();
                    },
                    hour,
                    minute,
                    true
            );

            timePickerDialog.show();
        });
    }
}