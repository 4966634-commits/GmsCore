package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/u4o;", "", "<init>", "()V", "", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepMainData;", "dataList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJLjava/util/List;)Ljava/util/List;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUsageDataTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UsageDataTransform.kt\ncom/heytap/health/sleep/disturb/model/UsageDataTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1869#2,2:40\n*S KotlinDebug\n*F\n+ 1 UsageDataTransform.kt\ncom/heytap/health/sleep/disturb/model/UsageDataTransform\n*L\n31#1:40,2\n*E\n"})
/* loaded from: classes11.dex */
public final class u4o {
    @NotNull
    public final List<SleepMainData> a(long startTime, long endTime, @NotNull List<SleepMainData> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Instant instantOfEpochMilli = Instant.ofEpochMilli(startTime);
        wv8 wv8Var = wv8.a;
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(instantOfEpochMilli, wv8Var.c());
        long jM = wv8Var.m(endTime, startTime);
        jd6.a("UsageDataTransform", "daysNum:" + jM);
        ArrayList arrayList = new ArrayList();
        long j = 0;
        if (0 <= jM) {
            while (true) {
                LocalDateTime localDateTimePlusDays = localDateTimeOfInstant.plusDays(j);
                wv8 wv8Var2 = wv8.a;
                long epochMilli = localDateTimePlusDays.atZone(wv8Var2.c()).toInstant().toEpochMilli();
                SleepMainData sleepMainData = new SleepMainData();
                sleepMainData.setDate(wv8Var2.d(epochMilli));
                arrayList.add(sleepMainData);
                if (j == jM) {
                    break;
                }
                j++;
            }
        }
        for (SleepMainData sleepMainData2 : dataList) {
            wv8 wv8Var3 = wv8.a;
            arrayList.set((int) (LocalDateTime.ofInstant(Instant.ofEpochMilli(wv8Var3.f(sleepMainData2.getDate())), wv8Var3.c()).toLocalDate().toEpochDay() - localDateTimeOfInstant.toLocalDate().toEpochDay()), sleepMainData2);
        }
        return arrayList;
    }
}
