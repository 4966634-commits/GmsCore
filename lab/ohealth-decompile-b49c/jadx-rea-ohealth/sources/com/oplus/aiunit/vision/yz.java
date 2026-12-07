package com.oplus.aiunit.vision;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.app.AlarmManagerCompat;

/* loaded from: classes8.dex */
public class yz {
    public static boolean a(@NonNull AlarmManager alarmManager, int i, long j, @NonNull PendingIntent pendingIntent) {
        if (Build.VERSION.SDK_INT < 31 || !alarmManager.canScheduleExactAlarms()) {
            AlarmManagerCompat.setAndAllowWhileIdle(alarmManager, i, j, pendingIntent);
            return false;
        }
        AlarmManagerCompat.setExactAndAllowWhileIdle(alarmManager, i, j, pendingIntent);
        return true;
    }
}
