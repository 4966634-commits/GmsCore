package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayFrgData;
import com.heytap.databaseengine.model.sleepdaystat.SleepDayStat;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.heytap.databaseengine.model.sleepdaystat.SleepPiece;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.heytap.health.sleep.bean.SleepDayBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/efj;", "", "<init>", "()V", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "sleepDayBean", "", "standardTime", "", "restInTime", "restOutTime", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;", "b", "(Lcom/heytap/health/sleep/bean/SleepDayBean;IJJ)Lcom/heytap/databaseengine/model/sleepdaystat/SleepDayStat;", "", "ssoId", "deviceUniqueId", "", "Lcom/heytap/health/core/widget/charts/data/SleepUnitData;", "sleepUnitDataList", "Lcom/heytap/databaseengine/model/sleepdaystat/SleepPiece;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "I", "source", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepStatTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepStatTransform.kt\ncom/heytap/health/sleep/algorithm/model/SleepStatTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1869#2,2:145\n1869#2,2:147\n*S KotlinDebug\n*F\n+ 1 SleepStatTransform.kt\ncom/heytap/health/sleep/algorithm/model/SleepStatTransform\n*L\n64#1:145,2\n117#1:147,2\n*E\n"})
/* loaded from: classes11.dex */
public final class efj {

    /* renamed from: a, reason: from kotlin metadata */
    public final int source = 1;

    public final List<SleepPiece> a(String ssoId, String deviceUniqueId, List<? extends SleepUnitData> sleepUnitDataList) {
        ArrayList arrayList = new ArrayList();
        if (!sleepUnitDataList.isEmpty()) {
            for (SleepUnitData sleepUnitData : sleepUnitDataList) {
                int type = sleepUnitData.getType();
                int i = 2;
                if (type != 1) {
                    if (type != 2) {
                        i = 3;
                        if (type != 3) {
                            i = 0;
                        }
                    } else {
                        i = 4;
                    }
                }
                arrayList.add(new SleepPiece(ssoId, "", sleepUnitData.getTimestamp(), sleepUnitData.getTimestamp() + sleepUnitData.getDuration(), i, sleepUnitData.isStageSleepEnd()));
            }
        }
        return arrayList;
    }

    @NotNull
    public final SleepDayStat b(@NotNull SleepDayBean sleepDayBean, int standardTime, long restInTime, long restOutTime) {
        SleepMainData sleepMainData;
        Intrinsics.checkNotNullParameter(sleepDayBean, "sleepDayBean");
        String ssoid = bm.a().getSsoid();
        String deviceUniqueId = sleepDayBean.getDeviceUniqueId();
        wv8 wv8Var = wv8.a;
        int iD = wv8Var.d(sleepDayBean.getCurDayEndTime());
        long jB = wv8Var.b(sleepDayBean.getCurDayStartTime());
        SleepMainBean mainSleep = sleepDayBean.getMainSleep();
        if (mainSleep != null) {
            long j = 1000;
            long j2 = 60;
            long sleepInTime = ((mainSleep.getSleepInTime() - jB) / j) / j2;
            long sleepOutTime = ((mainSleep.getSleepOutTime() - jB) / j) / j2;
            Intrinsics.checkNotNull(ssoid);
            Intrinsics.checkNotNull(deviceUniqueId);
            sleepMainData = new SleepMainData(ssoid, deviceUniqueId, iD, mainSleep.getSleep3HoursBeforeTime(), mainSleep.getSleepInTime(), mainSleep.getSleepOutTime(), sleepInTime, sleepOutTime, mainSleep.getTotalSleepTime(), mainSleep.getTotalDeepSleepTime(), mainSleep.getTotalLightlySleepTime(), mainSleep.getTotalREMSleepTime(), mainSleep.getTotalWakeTime(), mainSleep.getWakeCount(), a(ssoid, deviceUniqueId, mainSleep.h()), this.source);
        } else {
            sleepMainData = null;
        }
        SleepMainData sleepMainData2 = sleepMainData;
        ArrayList arrayList = new ArrayList();
        List<r3j> sleepFrgBeanList = sleepDayBean.getSleepFrgBeanList();
        Intrinsics.checkNotNullExpressionValue(sleepFrgBeanList, "getSleepFrgBeanList(...)");
        for (r3j r3jVar : sleepFrgBeanList) {
            arrayList.add(new SleepDayFrgData(ssoid, deviceUniqueId, iD, r3jVar.g(), r3jVar.h(), r3jVar.n(), r3jVar.k(), r3jVar.l(), r3jVar.m(), r3jVar.o(), r3jVar.p(), r3jVar.c(), new ArrayList(), this.source));
            sleepMainData2 = sleepMainData2;
        }
        return new SleepDayStat(ssoid, deviceUniqueId, iD, sleepDayBean.getStartSleepTime(), sleepDayBean.getEndSleepTime(), (int) sleepDayBean.getTotalSleepTime(), (int) sleepDayBean.getTotalDeepSleepTime(), (int) sleepDayBean.getTotalLightlySleepTime(), (int) sleepDayBean.getTotalREMSleepTime(), (int) sleepDayBean.getTotalWakeTime(), sleepDayBean.wakeCount, sleepDayBean.isCalibration(), sleepDayBean.getScore(), sleepMainData2, arrayList, sleepDayBean.getDataVersion(), this.source, standardTime < 0 ? 0 : standardTime, restInTime, restOutTime);
    }
}
