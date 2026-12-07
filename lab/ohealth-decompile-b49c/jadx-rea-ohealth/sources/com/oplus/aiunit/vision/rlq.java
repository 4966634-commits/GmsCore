package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class rlq {
    public static final double c;
    public static final double d;
    public static final double e;
    public static final double f;
    public static final Set<String> g;
    public static final rlq h;
    public final Map<String, Map<String, lmq>> a;
    public final Map<String, lmq> b;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c = 10.0d / timeUnit.toNanos(1L);
        d = 1000.0d / timeUnit.toNanos(1L);
        e = 2000.0d / TimeUnit.HOURS.toNanos(1L);
        f = 100.0d / timeUnit.toNanos(1L);
        g = Collections.unmodifiableSet(new HashSet(Arrays.asList("altitude", "duration", "food_item", "meal_type", "repetitions", DBTableConstants.DBWeightBodyFatTable.RESISTANCE, "resistance_type")));
        h = new rlq();
    }

    public rlq() {
        HashMap map = new HashMap();
        map.put("latitude", new lmq(-90.0d, 90.0d));
        map.put("longitude", new lmq(-180.0d, 180.0d));
        map.put("accuracy", new lmq(AudioStats.AUDIO_AMPLITUDE_NONE, 10000.0d));
        map.put("bpm", new lmq(AudioStats.AUDIO_AMPLITUDE_NONE, 1000.0d));
        map.put("altitude", new lmq(-100000.0d, 100000.0d));
        map.put("percentage", new lmq(AudioStats.AUDIO_AMPLITUDE_NONE, 100.0d));
        map.put("confidence", new lmq(AudioStats.AUDIO_AMPLITUDE_NONE, 100.0d));
        map.put("duration", new lmq(AudioStats.AUDIO_AMPLITUDE_NONE, 9.223372036854776E18d));
        map.put(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, new lmq(AudioStats.AUDIO_AMPLITUDE_NONE, 3.0d));
        map.put("weight", new lmq(AudioStats.AUDIO_AMPLITUDE_NONE, 1000.0d));
        map.put(RecordCombinedLineChart.KEY_SPEED, new lmq(AudioStats.AUDIO_AMPLITUDE_NONE, 11000.0d));
        this.b = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("com.google.step_count.delta", b(DBTableConstants.DBSportDetailTable.STEPS, new lmq(AudioStats.AUDIO_AMPLITUDE_NONE, c)));
        map2.put("com.google.calories.consumed", b("calories", new lmq(AudioStats.AUDIO_AMPLITUDE_NONE, d)));
        map2.put("com.google.calories.expended", b("calories", new lmq(AudioStats.AUDIO_AMPLITUDE_NONE, e)));
        map2.put("com.google.distance.delta", b("distance", new lmq(AudioStats.AUDIO_AMPLITUDE_NONE, f)));
        this.a = Collections.unmodifiableMap(map2);
    }

    public static <K, V> Map<K, V> b(K k, V v) {
        HashMap map = new HashMap();
        map.put(k, v);
        return map;
    }

    public static rlq d() {
        return h;
    }

    @Nullable
    public final lmq a(String str, String str2) {
        Map<String, lmq> map = this.a.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    @Nullable
    public final lmq c(String str) {
        return this.b.get(str);
    }
}
