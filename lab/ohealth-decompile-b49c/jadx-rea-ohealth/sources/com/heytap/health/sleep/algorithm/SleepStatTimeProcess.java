package com.heytap.health.sleep.algorithm;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.wv8;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002\u0013\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/sleep/algorithm/SleepStatTimeProcess;", "", "<init>", "()V", "", "Lcom/heytap/health/sleep/algorithm/SleepStatTimeProcess$SleepNeedSyncTime;", "sleepNeedSyncTimeList", "", "d", "(Ljava/util/List;)V", "", "startTime", "endTime", "", "c", "(JJ)Ljava/util/List;", "b", "()Ljava/util/List;", "sleepDayTimeList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)Ljava/util/List;", "timeStart", "", "e", "(J)Z", "SleepNeedSyncTime", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepStatTimeProcess.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepStatTimeProcess.kt\ncom/heytap/health/sleep/algorithm/SleepStatTimeProcess\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1056#2:122\n1869#2,2:123\n1869#2,2:125\n*S KotlinDebug\n*F\n+ 1 SleepStatTimeProcess.kt\ncom/heytap/health/sleep/algorithm/SleepStatTimeProcess\n*L\n27#1:122\n89#1:123,2\n96#1:125,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepStatTimeProcess {

    @StabilityInferred(parameters = 1)
    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/sleep/algorithm/SleepStatTimeProcess$SleepNeedSyncTime;", "", "startDayTime", "", "endDayTime", "<init>", "(JJ)V", "getStartDayTime", "()J", "getEndDayTime", "component1", "component2", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SleepNeedSyncTime {
        public static final int $stable = 0;
        private final long endDayTime;
        private final long startDayTime;

        public SleepNeedSyncTime(long j, long j2) {
            this.startDayTime = j;
            this.endDayTime = j2;
        }

        public static /* synthetic */ SleepNeedSyncTime copy$default(SleepNeedSyncTime sleepNeedSyncTime, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = sleepNeedSyncTime.startDayTime;
            }
            if ((i & 2) != 0) {
                j2 = sleepNeedSyncTime.endDayTime;
            }
            return sleepNeedSyncTime.copy(j, j2);
        }

        /* renamed from: component1, reason: from getter */
        public final long getStartDayTime() {
            return this.startDayTime;
        }

        /* renamed from: component2, reason: from getter */
        public final long getEndDayTime() {
            return this.endDayTime;
        }

        @NotNull
        public final SleepNeedSyncTime copy(long startDayTime, long endDayTime) {
            return new SleepNeedSyncTime(startDayTime, endDayTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SleepNeedSyncTime)) {
                return false;
            }
            SleepNeedSyncTime sleepNeedSyncTime = (SleepNeedSyncTime) other;
            return this.startDayTime == sleepNeedSyncTime.startDayTime && this.endDayTime == sleepNeedSyncTime.endDayTime;
        }

        public final long getEndDayTime() {
            return this.endDayTime;
        }

        public final long getStartDayTime() {
            return this.startDayTime;
        }

        public int hashCode() {
            return (Long.hashCode(this.startDayTime) * 31) + Long.hashCode(this.endDayTime);
        }

        @NotNull
        public String toString() {
            return "SleepNeedSyncTime(startDayTime=" + this.startDayTime + ", endDayTime=" + this.endDayTime + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 SleepStatTimeProcess.kt\ncom/heytap/health/sleep/algorithm/SleepStatTimeProcess\n*L\n1#1,328:1\n27#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((SleepNeedSyncTime) t).getStartDayTime()), Long.valueOf(((SleepNeedSyncTime) t2).getStartDayTime()));
        }
    }

    public final List<SleepNeedSyncTime> a(List<SleepNeedSyncTime> sleepDayTimeList) {
        ArrayList arrayList = new ArrayList();
        if (!sleepDayTimeList.isEmpty()) {
            HashMap map = new HashMap();
            for (SleepNeedSyncTime sleepNeedSyncTime : sleepDayTimeList) {
                if (e(sleepNeedSyncTime.getStartDayTime())) {
                    map.put(Long.valueOf(sleepNeedSyncTime.getStartDayTime()), sleepNeedSyncTime);
                }
            }
            for (SleepNeedSyncTime sleepNeedSyncTime2 : b()) {
                if (!map.containsKey(Long.valueOf(sleepNeedSyncTime2.getStartDayTime())) && e(sleepNeedSyncTime2.getStartDayTime())) {
                    map.put(Long.valueOf(sleepNeedSyncTime2.getStartDayTime()), sleepNeedSyncTime2);
                }
            }
            Collection<? extends SleepNeedSyncTime> collectionValues = map.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            arrayList.addAll(collectionValues);
            d(arrayList);
        }
        return arrayList;
    }

    public final List<SleepNeedSyncTime> b() {
        try {
            String strT = hnh.m("health_sleep_share_preference").t("sleep_day_calculate");
            f2b.o("SleepStatProcessTime", "getSleepSyncTimeFromSp:" + strT);
            if (strT != null && strT.length() != 0) {
                Object objFromJson = new Gson().fromJson(strT, new TypeToken<List<? extends SleepNeedSyncTime>>() { // from class: com.heytap.health.sleep.algorithm.SleepStatTimeProcess$getSleepSyncTimeFromSp$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                return (List) objFromJson;
            }
            return new ArrayList();
        } catch (Exception e) {
            f2b.o("SleepStatProcessTime", "getSleepSyncTimeFromSp error:" + e.getMessage());
            return new ArrayList();
        }
    }

    @NotNull
    public final List<SleepNeedSyncTime> c(long startTime, long endTime) {
        wv8 wv8Var = wv8.a;
        f2b.o("SleepStatProcessTime", "processTimeRange: ,startTime: " + wv8Var.x(startTime, "yyyy/MM/dd HH:mm:ss") + ",endTime: " + wv8Var.x(endTime, "yyyy/MM/dd HH:mm:ss"));
        long jO = wv8Var.o(startTime);
        long jM = wv8Var.m(jO, wv8Var.n(endTime));
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(jO), zoneIdSystemDefault);
        ArrayList arrayList = new ArrayList();
        long j = 0;
        while (j < jM) {
            long epochMilli = localDateTimeOfInstant.plusDays(j).withHour(20).withMinute(0).withSecond(0).withNano(0).atZone(zoneIdSystemDefault).toInstant().toEpochMilli();
            j++;
            arrayList.add(new SleepNeedSyncTime(epochMilli, localDateTimeOfInstant.plusDays(j).withHour(20).withMinute(0).withSecond(0).withNano(0).atZone(zoneIdSystemDefault).toInstant().toEpochMilli()));
        }
        return a(arrayList);
    }

    public final void d(@NotNull List<SleepNeedSyncTime> sleepNeedSyncTimeList) {
        Intrinsics.checkNotNullParameter(sleepNeedSyncTimeList, "sleepNeedSyncTimeList");
        try {
            String json = "";
            if (!sleepNeedSyncTimeList.isEmpty()) {
                CollectionsKt.sortedWith(sleepNeedSyncTimeList, new b());
                json = new Gson().toJson(sleepNeedSyncTimeList);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            }
            f2b.o("SleepStatProcessTime", "saveSleepSetOutTimeToSp:" + json);
            hnh.m("health_sleep_share_preference").B("sleep_day_calculate", json);
        } catch (Exception e) {
            f2b.o("SleepStatProcessTime", "saveSleepSetOutTimeToSp error:" + e.getMessage());
        }
    }

    public final boolean e(long timeStart) {
        return timeStart > System.currentTimeMillis() - 2592000000L;
    }
}
