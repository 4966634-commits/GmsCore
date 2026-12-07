package com.heytap.health.core.provider.adapter;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.heytap.health.core.provider.SPContentAdapter;
import com.oplus.aiunit.vision.f2b;
import java.util.Calendar;
import java.util.TimeZone;

/* loaded from: classes10.dex */
public class SportDataAdapter extends SPContentAdapter<SportData> {
    private final String KEY_SPORT;
    private final String PREFERENCE_SPORT_PROVIDER;

    public static class SportData {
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
            return "timeStamp: " + this.timeStamp + ",step: " + this.step + ",distance: " + this.distance + ",calorie: " + this.calorie + ",stepGoal: " + this.stepGoal + ",duration: " + this.duration;
        }
    }

    public SportDataAdapter(ContentProvider contentProvider) {
        super(contentProvider);
        this.KEY_SPORT = "sport";
        this.PREFERENCE_SPORT_PROVIDER = "health_provider_preference";
    }

    private boolean checkDateValid(long j) {
        long startTimeOfDay = getStartTimeOfDay(j, TimeZone.getDefault());
        long startTimeOfDay2 = getStartTimeOfDay(System.currentTimeMillis(), TimeZone.getDefault());
        f2b.c(((SPContentAdapter) this).TAG, "checkDateValid---saveStartTime: " + startTimeOfDay + ",currStartTime: " + startTimeOfDay2);
        return startTimeOfDay == startTimeOfDay2;
    }

    private long getStartTimeOfDay(long j, TimeZone timeZone) {
        f2b.c(((SPContentAdapter) this).TAG, "getStartTimeOfDay---time: " + j);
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

    @Override // com.heytap.health.core.provider.ContentAdapter
    public int delete(@Nullable String str, @Nullable String[] strArr) {
        f2b.c(((SPContentAdapter) this).TAG, "delete");
        serialize(null, "health_provider_preference", "sport");
        return 1;
    }

    @Override // com.heytap.health.core.provider.ContentAdapter
    public boolean insert(@Nullable ContentValues contentValues) {
        f2b.c(((SPContentAdapter) this).TAG, "insert");
        if (contentValues == null) {
            return false;
        }
        SportData sportDataDeSerialize = deSerialize("health_provider_preference", "sport", SportData.class);
        if (sportDataDeSerialize == null) {
            sportDataDeSerialize = new SportData();
        }
        try {
            sportDataDeSerialize.timeStamp = System.currentTimeMillis();
            setContentValues(sportDataDeSerialize, contentValues);
            serialize(sportDataDeSerialize, "health_provider_preference", "sport");
            return true;
        } catch (Exception e) {
            f2b.g(((SPContentAdapter) this).TAG, e.getMessage());
            return false;
        }
    }

    @Override // com.heytap.health.core.provider.ContentAdapter
    public String permissions() {
        return "[{'packageName' : 'com.coloros.assistantscreen', 'sha1' : '57:A1:BC:09:A1:82:9E:6E:1C:63:A7:93:64:3A:C0:67:99:21:36:63', 'permission' : 1}]";
    }

    @Override // com.heytap.health.core.provider.ContentAdapter
    public Cursor query(@Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        SportData sportDataDeSerialize = deSerialize("health_provider_preference", "sport", SportData.class);
        f2b.c(((SPContentAdapter) this).TAG, "query---sportData: " + sportDataDeSerialize);
        if (sportDataDeSerialize == null) {
            return null;
        }
        if (!checkDateValid(sportDataDeSerialize.timeStamp)) {
            sportDataDeSerialize.reset();
            serialize(sportDataDeSerialize, "health_provider_preference", "sport");
        }
        return buildCursor(strArr, sportDataDeSerialize);
    }

    @Override // com.heytap.health.core.provider.ContentAdapter
    public int update(@Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        f2b.c(((SPContentAdapter) this).TAG, "update");
        if (contentValues == null) {
            return 0;
        }
        SportData sportDataDeSerialize = deSerialize("health_provider_preference", "sport", SportData.class);
        f2b.c(((SPContentAdapter) this).TAG, "sportData：" + sportDataDeSerialize);
        if (sportDataDeSerialize == null) {
            sportDataDeSerialize = new SportData();
        }
        try {
            sportDataDeSerialize.timeStamp = System.currentTimeMillis();
            setContentValues(sportDataDeSerialize, contentValues);
            serialize(sportDataDeSerialize, "health_provider_preference", "sport");
            return 1;
        } catch (Exception e) {
            f2b.g(((SPContentAdapter) this).TAG, e.getMessage());
            return 0;
        }
    }
}
