package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.DBUserGoalInfo;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001a\u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ;\u0010\u001d\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\"\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010$¨\u0006&"}, d2 = {"Lcom/oplus/aiunit/vision/s9k;", "", "<init>", "()V", "", "ssoid", "", "type", "value", "", "e", "(Ljava/lang/String;ILjava/lang/String;)V", "Landroid/content/Context;", "context", "", "typeList", "Ljava/util/concurrent/ConcurrentHashMap;", "b", "(Ljava/lang/String;Landroid/content/Context;Ljava/util/List;)Ljava/util/concurrent/ConcurrentHashMap;", "f", "(ILjava/lang/String;)V", "key", "defaultValue", "g", "(Ljava/lang/String;Ljava/lang/String;I)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/util/List;)Z", "map", "d", "(Ljava/lang/String;Ljava/util/concurrent/ConcurrentHashMap;Ljava/util/List;)V", "Lcom/heytap/databaseengineservice/db/table/DBUserGoalInfo;", "dbUserGoalInfo", "typeDefaultGoal", "c", "(Lcom/heytap/databaseengineservice/db/table/DBUserGoalInfo;Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class s9k {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, String> cache;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/s9k$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/s9k;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/s9k;", "instance", "", "TAG", "Ljava/lang/String;", "PROVIDER_STEP_GOAL_KEY", "PROVIDER_CAL_GOAL_KEY", "PROVIDER_ACT_GOAL_KEY", "PROVIDER_TIME_GOAL_KEY", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.s9k$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final s9k a() {
            return b.a.a();
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/s9k$b;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/s9k;", "b", "Lcom/oplus/aiunit/vision/s9k;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/s9k;", "instance", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        @NotNull
        public static final b a = new b();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public static final s9k instance = new s9k(null);

        @NotNull
        public final s9k a() {
            return instance;
        }
    }

    public /* synthetic */ s9k(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean a(String ssoid, List<Integer> typeList) {
        Iterator<Integer> it = typeList.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            if (!this.cache.keySet().contains(ssoid + "_" + iIntValue)) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final ConcurrentHashMap<String, String> b(@Nullable String ssoid, @NotNull Context context, @NotNull List<Integer> typeList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(typeList, "typeList");
        if (typeList.isEmpty() || a(ssoid, typeList)) {
            return this.cache;
        }
        List<DBUserGoalInfo> listD = AppDatabase.M(context.getApplicationContext()).g1().d(ssoid, typeList);
        wm4.c("SportGoalCache", "get goal from db:" + listD);
        d(ssoid, this.cache, typeList);
        for (DBUserGoalInfo dBUserGoalInfo : listD) {
            String str = ssoid + "_" + dBUserGoalInfo.getType();
            zx4.f(dBUserGoalInfo, 2);
            int type = dBUserGoalInfo.getType();
            if (type != 0) {
                switch (type) {
                    case 5:
                        this.cache.put(str, c(dBUserGoalInfo, UserGoalInfo.CONSUMPTION_GOAL_DEFAULT));
                        break;
                    case 6:
                    case 7:
                    case 8:
                        this.cache.put(str, c(dBUserGoalInfo, "0"));
                        break;
                    case 9:
                        this.cache.put(str, c(dBUserGoalInfo, UserGoalInfo.WORKOUT_GOAL_DEFAULT));
                        break;
                    case 10:
                        this.cache.put(str, c(dBUserGoalInfo, UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT));
                        break;
                }
            } else {
                this.cache.put(str, c(dBUserGoalInfo, UserGoalInfo.STEPS_GOAL_DEFAULT));
            }
        }
        return this.cache;
    }

    public final String c(DBUserGoalInfo dbUserGoalInfo, String typeDefaultGoal) {
        if (dbUserGoalInfo != null && dbUserGoalInfo.getValue() != null) {
            typeDefaultGoal = dbUserGoalInfo.getValue();
        }
        Intrinsics.checkNotNull(typeDefaultGoal);
        return typeDefaultGoal;
    }

    public final void d(String ssoid, ConcurrentHashMap<String, String> map, List<Integer> typeList) {
        Iterator<Integer> it = typeList.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            String str = ssoid + "_" + iIntValue;
            if (iIntValue != 0) {
                switch (iIntValue) {
                }
            }
            map.put(str, "0");
        }
    }

    public final void e(@Nullable String ssoid, int type, @NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.cache.put(ssoid + "_" + type, value);
        f(type, value);
    }

    public final void f(int type, String value) throws NumberFormatException {
        if (type == 0) {
            g(value, "stepGoal", cgl.y(UserGoalInfo.STEPS_GOAL_DEFAULT));
            return;
        }
        if (type == 5) {
            g(value, "calGoal", cgl.y(UserGoalInfo.CONSUMPTION_GOAL_DEFAULT));
        } else if (type == 9) {
            g(value, "timeGoal", cgl.y(UserGoalInfo.WORKOUT_GOAL_DEFAULT));
        } else {
            if (type != 10) {
                return;
            }
            g(value, "actGoal", cgl.y(UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT));
        }
    }

    public final void g(String value, String key, int defaultValue) throws NumberFormatException {
        try {
            defaultValue = Integer.parseInt(value);
        } catch (Exception unused) {
        }
        wm4.c("SportGoalCache", "update provider goal:" + defaultValue);
        ContentValues contentValues = new ContentValues();
        contentValues.put(key, Integer.valueOf(defaultValue));
        q42 q42Var = q42.a;
        q42Var.h().b(q42Var.b().c(), contentValues);
    }

    public s9k() {
        this.cache = new ConcurrentHashMap<>();
    }
}
