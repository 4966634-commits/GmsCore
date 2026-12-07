package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.wristtemperature.WristTemperature;
import com.heytap.databaseengine.model.wristtemperature.WristTemperatureStat;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\u0004\b\u000e\u0010\fJ1\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\u0004\b\u000f\u0010\fJ7\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/iwp;", "", "<init>", "()V", "", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperature;", "dataList", "Lcom/oplus/aiunit/vision/jwp;", "c", "(JJLjava/util/List;)Ljava/util/List;", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "e", "f", "", "Ljava/time/LocalDate;", "d", "(JJLjava/util/List;)Ljava/util/Map;", "timestamp", "Ljava/time/LocalDateTime;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(J)Ljava/time/LocalDateTime;", CmcdData.STREAMING_FORMAT_HLS, "(J)Ljava/time/LocalDate;", "wristTemperature", "", "g", "(Lcom/heytap/databaseengine/model/wristtemperature/WristTemperature;)F", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class iwp {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static int b = 1;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0018J)\u0010\u001f\u001a\u00020\u001e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\r2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001c¢\u0006\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\"R\u0014\u0010*\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\"R\u0014\u0010+\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\"R\u0014\u0010,\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010-¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/vision/iwp$a;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/jwp;", "wristDayBean", "g", "(Lcom/oplus/aiunit/vision/jwp;)Lcom/oplus/aiunit/vision/jwp;", "", "symptoms", DBWristTemperatureStat.ACTIONS, "Landroid/content/Context;", "context", "", "", "b", "(IILandroid/content/Context;)Ljava/util/List;", "", "value", "f", "(FLandroid/content/Context;)Ljava/lang/String;", "Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;", "wristTemperatureStat", "e", "(Lcom/heytap/databaseengine/model/wristtemperature/WristTemperatureStat;)F", "c", "d", "statList", "", "detailsList", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;Ljava/util/List;)V", "interval", "I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "TAG", "Ljava/lang/String;", "ONEDAY", "ONE_HOUR", "ONE_MINUTE", "INVALID_DATA", UserInfo.SEX_FEMALE, "ABNORMAL_DATA", "wrist_temperature_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.iwp$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return iwp.b;
        }

        @NotNull
        public final List<String> b(int symptoms, int actions, @Nullable Context context) {
            ArrayList arrayList = new ArrayList();
            if (context != null && actions != 255 && symptoms != 255) {
                List listListOf = CollectionsKt.listOf((Object[]) new String[]{context.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_symptoms_Im_fine), context.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_symptoms_have_fever), context.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_symptoms_have_cold), context.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_symptoms_weary), context.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_symptoms_chill), context.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_symptoms_hot)});
                List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{context.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_actions_drink_alcohol), context.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_actions_sport), context.getString(com.heytap.health.wrist_temperature.R$string.health_wrist_actions_stay_up_late)});
                for (int i = 0; i < 6; i++) {
                    int i2 = 1 << i;
                    boolean z = (symptoms & i2) == i2;
                    boolean z2 = (actions & i2) == i2;
                    if (z && i < listListOf.size()) {
                        arrayList.add(listListOf.get(i));
                    }
                    if (z2 && i < listListOf2.size()) {
                        arrayList.add(listListOf2.get(i));
                    }
                }
            }
            return arrayList;
        }

        public final float c(@NotNull WristTemperatureStat wristTemperatureStat) {
            Intrinsics.checkNotNullParameter(wristTemperatureStat, "wristTemperatureStat");
            if (wristTemperatureStat.getDayBaseLineWristTemperature() == 0) {
                return -10000.0f;
            }
            return a1o.a.a(wristTemperatureStat.getMax() / 100.0f);
        }

        public final float d(@NotNull WristTemperatureStat wristTemperatureStat) {
            Intrinsics.checkNotNullParameter(wristTemperatureStat, "wristTemperatureStat");
            if (wristTemperatureStat.getDayBaseLineWristTemperature() == 0) {
                return -10000.0f;
            }
            return a1o.a.a(wristTemperatureStat.getMin() / 100.0f);
        }

        public final float e(@NotNull WristTemperatureStat wristTemperatureStat) {
            Intrinsics.checkNotNullParameter(wristTemperatureStat, "wristTemperatureStat");
            if (wristTemperatureStat.getDayBaseLineWristTemperature() == 0) {
                return -10000.0f;
            }
            return a1o.a.c((wristTemperatureStat.getWristTemperature() - wristTemperatureStat.getDayBaseLineWristTemperature()) / 100.0f);
        }

        @NotNull
        public final String f(float value, @Nullable Context context) {
            float fA = a1o.a.a(value);
            String strB = d3d.b(Math.abs(fA), 1);
            if (fA > 0.0f) {
                return "\u202a+" + strB + "\u202c";
            }
            if (fA >= 0.0f) {
                Intrinsics.checkNotNull(strB);
                return strB;
            }
            return "\u202a-" + strB + "\u202c";
        }

        @NotNull
        public final jwp g(@NotNull jwp wristDayBean) {
            Intrinsics.checkNotNullParameter(wristDayBean, "wristDayBean");
            long endTimestamp = wristDayBean.getEndTimestamp() - wristDayBean.getStartTimestamp();
            List<WristValue> listC = wristDayBean.c();
            ArrayList arrayList = new ArrayList();
            List<WristValue> list = listC;
            if (list == null || list.isEmpty() || listC.size() == 1) {
                return wristDayBean;
            }
            int iA = 0;
            float value = listC.get(0).getValue();
            float value2 = listC.get(0).getValue();
            int size = listC.size();
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                if (value < listC.get(i3).getValue()) {
                    value = listC.get(i3).getValue();
                    i = i3;
                }
                if (value2 > listC.get(i3).getValue()) {
                    value2 = listC.get(i3).getValue();
                    i2 = i3;
                }
            }
            h(endTimestamp > 28800000 ? 6 : (endTimestamp <= 14400000 || endTimestamp > 28800000) ? (endTimestamp <= 3600000 || endTimestamp > 14400000) ? 1 : 2 : 4);
            while (iA <= listC.size() - 1) {
                arrayList.add(listC.get(iA));
                iA += a();
            }
            if (iA != listC.size() - 1) {
                arrayList.add(listC.get(listC.size() - 1));
            }
            arrayList.set(i / a(), listC.get(i));
            arrayList.set(i2 / a(), listC.get(i2));
            return new jwp(wristDayBean.getStartTimestamp(), wristDayBean.getEndTimestamp(), arrayList);
        }

        public final void h(int i) {
            iwp.b = i;
        }

        public final void i(@NotNull List<WristTemperatureStat> statList, @NotNull List<jwp> detailsList) {
            Intrinsics.checkNotNullParameter(statList, "statList");
            Intrinsics.checkNotNullParameter(detailsList, "detailsList");
            int size = detailsList.size();
            for (int i = 0; i < size; i++) {
                long endTimestamp = detailsList.get(i).getEndTimestamp();
                wv8 wv8Var = wv8.a;
                int iD = wv8Var.d(wv8Var.n(endTimestamp));
                int size2 = statList.size();
                boolean z = true;
                for (int i2 = 0; i2 < size2; i2++) {
                    if (iD == statList.get(i2).getDate()) {
                        z = false;
                    }
                }
                if (z) {
                    f2b.o("WristDataRegroup", "shield " + iD + " data");
                    jwp jwpVar = detailsList.get(i);
                    jwpVar.f(CollectionsKt.arrayListOf(new WristValue(-10000.0f, jwpVar.getStartTimestamp(), jwpVar.getEndTimestamp())));
                }
            }
        }

        public Companion() {
        }
    }

    @NotNull
    public final List<jwp> c(long startTime, long endTime, @NotNull List<WristTemperature> dataList) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ArrayList arrayList2 = new ArrayList();
        long j = 86400000;
        long j2 = (endTime - startTime) / j;
        long j3 = 0;
        while (j3 < j2) {
            long epochMilli = i(startTime).plusDays(j3).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            long epochMilli2 = i(startTime + j).plusDays(j3).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            jwp jwpVar = new jwp(0L, 0L, null, 7, null);
            ArrayList arrayList3 = new ArrayList();
            int size = dataList.size();
            long j4 = j2;
            for (int i = 0; i < size; i++) {
                if (dataList.get(i).getStartTimestamp() >= epochMilli && dataList.get(i).getEndTimestamp() <= epochMilli2) {
                    WristTemperature wristTemperature = dataList.get(i);
                    arrayList3.add(new WristValue(g(wristTemperature), wristTemperature.getStartTimestamp(), wristTemperature.getEndTimestamp()));
                }
            }
            if (arrayList3.isEmpty()) {
                arrayList = arrayList3;
                arrayList.add(new WristValue(-10000.0f, epochMilli, epochMilli2));
            } else {
                arrayList = arrayList3;
            }
            jwpVar.e(arrayList.get(0).getStartTimestamp());
            jwpVar.d(arrayList.get(arrayList.size() - 1).getEndTimestamp() - 60000);
            jwpVar.f(arrayList);
            arrayList2.add(jwpVar);
            j3++;
            j2 = j4;
        }
        return arrayList2;
    }

    @NotNull
    public final Map<LocalDate, WristTemperatureStat> d(long startTime, long endTime, @NotNull List<WristTemperatureStat> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long j = 1000;
        long jM = wv8.a.m(startTime, endTime + j);
        long j2 = 0;
        while (j2 < jM) {
            long epochMilli = i(startTime).plusDays(j2).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            j2++;
            long epochMilli2 = i(startTime).plusDays(j2).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - j;
            int size = dataList.size();
            long j3 = j;
            int i = 0;
            boolean z = false;
            while (i < size) {
                int i2 = size;
                long jF = wv8.a.f(dataList.get(i).getDate());
                if (epochMilli <= jF && jF <= epochMilli2) {
                    linkedHashMap.put(h(jF), dataList.get(i));
                    z = true;
                }
                i++;
                size = i2;
            }
            if (!z) {
                WristTemperatureStat wristTemperatureStat = new WristTemperatureStat();
                wristTemperatureStat.setDate(wv8.a.d(epochMilli2));
                wristTemperatureStat.setDayBaseLineWristTemperature(0);
                linkedHashMap.put(h(epochMilli2), wristTemperatureStat);
            }
            j = j3;
        }
        return linkedHashMap;
    }

    @NotNull
    public final List<WristTemperatureStat> e(long startTime, long endTime, @NotNull List<WristTemperatureStat> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ArrayList arrayList = new ArrayList();
        long j = 1000;
        long jM = wv8.a.m(startTime, endTime + j);
        long j2 = 0;
        while (j2 < jM) {
            long epochMilli = i(startTime).plusDays(j2).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            j2++;
            long epochMilli2 = i(startTime).plusDays(j2).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - j;
            int size = dataList.size();
            int i = 0;
            boolean z = false;
            while (i < size) {
                int i2 = size;
                long j3 = j;
                long jF = wv8.a.f(dataList.get(i).getDate());
                if (epochMilli <= jF && jF <= epochMilli2 && dataList.get(i).getConfidence() != 0) {
                    arrayList.add(dataList.get(i));
                    z = true;
                }
                i++;
                size = i2;
                j = j3;
            }
            long j4 = j;
            if (!z) {
                WristTemperatureStat wristTemperatureStat = new WristTemperatureStat();
                wristTemperatureStat.setDate(wv8.a.d(epochMilli2));
                wristTemperatureStat.setDayBaseLineWristTemperature(0);
                arrayList.add(wristTemperatureStat);
            }
            j = j4;
        }
        return arrayList;
    }

    @NotNull
    public final List<WristTemperatureStat> f(long startTime, long endTime, @NotNull List<WristTemperatureStat> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ArrayList arrayList = new ArrayList();
        wv8 wv8Var = wv8.a;
        int iE = wv8Var.e(wv8Var.i(startTime), wv8Var.i(endTime)) + 1;
        for (int i = 0; i < iE; i++) {
            long epochMilli = i(startTime).plusMonths(i).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            long jK = wv8.a.k(epochMilli);
            int size = dataList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    WristTemperatureStat wristTemperatureStat = new WristTemperatureStat();
                    wristTemperatureStat.setDate(wv8.a.d(epochMilli));
                    wristTemperatureStat.setDayBaseLineWristTemperature(0);
                    arrayList.add(wristTemperatureStat);
                    break;
                }
                long jF = wv8.a.f(dataList.get(i2).getDate());
                if (epochMilli <= jF && jF <= jK) {
                    arrayList.add(dataList.get(i2));
                    break;
                }
                i2++;
            }
        }
        return arrayList;
    }

    public final float g(WristTemperature wristTemperature) {
        if (wristTemperature.getConfidence() == 0) {
            return 10000.0f;
        }
        if (wristTemperature.getBaseLine() == 0) {
            return -10000.0f;
        }
        return a1o.a.c((wristTemperature.getValue() - wristTemperature.getBaseLine()) / 100.0f);
    }

    public final LocalDate h(long timestamp) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault()).toLocalDate();
        Intrinsics.checkNotNullExpressionValue(localDate, "toLocalDate(...)");
        return localDate;
    }

    public final LocalDateTime i(long timestamp) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
        return localDateTimeOfInstant;
    }
}
