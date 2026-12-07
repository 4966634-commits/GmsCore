package com.heytap.health.core.provider.adapter.open;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.camera.video.AudioStats;
import com.heytap.health.core.provider.ProviderConstant;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.ov8;
import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: classes10.dex */
public class SportDataAdapter {
    public static final String CALORIE_KEY = "calorie";
    public static final String DISTANCE_KEY = "distance";
    public static final String DURATION_KEY = "duration";
    private static final String KEY_SPORT = "sport";
    private static final String PREFERENCE_SPORT_PROVIDER = "health_provider_preference";
    public static final String READ_SCOPE = "READ_SPORT_DATA";
    public static final String STEP_KEY = "step";
    private static final String TAG = "SportDataAdapter";

    @Keep
    public static class SportData {
        public long calGoal;
        public double calorie;
        public double distance;
        public double duration;
        public long step;
        public long stepGoal;
        public long timeStamp = System.currentTimeMillis();

        public void reset() {
            this.timeStamp = System.currentTimeMillis();
            this.step = 0L;
            this.distance = AudioStats.AUDIO_AMPLITUDE_NONE;
            this.calorie = AudioStats.AUDIO_AMPLITUDE_NONE;
            this.duration = AudioStats.AUDIO_AMPLITUDE_NONE;
        }

        public String toString() {
            return "timeStamp: " + this.timeStamp + ",step: " + this.step + ",distance: " + this.distance + ",calorie: " + this.calorie + ",stepGoal: " + this.stepGoal + ",calGoal: " + this.calGoal + ",duration: " + this.duration;
        }
    }

    private static boolean checkDateValid(long j) {
        long startTimeOfDay = getStartTimeOfDay(j, TimeZone.getDefault());
        long startTimeOfDay2 = getStartTimeOfDay(System.currentTimeMillis(), TimeZone.getDefault());
        f2b.c(TAG, "checkDateValid---saveStartTime: " + startTimeOfDay + ",currStartTime: " + startTimeOfDay2);
        return startTimeOfDay == startTimeOfDay2;
    }

    private static long getStartTimeOfDay(long j, TimeZone timeZone) {
        f2b.c(TAG, "getStartTimeOfDay---time: " + j);
        if (timeZone == null) {
            timeZone = TimeZone.getDefault();
        }
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static Bundle querySportData(Context context) {
        f2b.c("SportHealthProvider", "querySportData");
        return queryTodaySportData();
    }

    private static Bundle queryTodaySportData() {
        Bundle bundle = new Bundle();
        SportData sportData = (SportData) nk8.a(hnh.m(PREFERENCE_SPORT_PROVIDER).t(KEY_SPORT), SportData.class);
        f2b.c(TAG, "queryTodaySportData---sportData: " + sportData);
        if (sportData == null) {
            sportData = new SportData();
        }
        if (!checkDateValid(sportData.timeStamp)) {
            sportData.reset();
            String strG = nk8.g(sportData);
            if (!TextUtils.isEmpty(strG)) {
                hnh.m(PREFERENCE_SPORT_PROVIDER).B(KEY_SPORT, strG);
            }
        }
        bundle.putLong("step", sportData.step);
        bundle.putDouble("distance", sportData.distance);
        bundle.putDouble("calorie", sportData.calorie);
        bundle.putDouble("duration", sportData.duration);
        long j = sportData.stepGoal;
        if (j == 0) {
            j = ov8.a;
        }
        bundle.putLong("stepGoal", j);
        long j2 = sportData.calGoal;
        if (j2 == 0) {
            j2 = ov8.b;
        }
        bundle.putLong("calGoal", j2);
        bundle.putLong("timeStamp", sportData.timeStamp);
        return bundle;
    }

    public static void updateSportData(Context context, ContentValues contentValues) {
        if (context != null) {
            f2b.c("SportHealthProvider", "updateSportProvider---ContentValues: " + contentValues.toString());
            try {
                context.getApplicationContext().getContentResolver().update(Uri.parse(ProviderConstant.SPORT_URI), contentValues, null, null);
            } catch (Exception unused) {
            }
        }
    }
}
