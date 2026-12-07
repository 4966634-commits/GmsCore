package com.oplus.aiunit.vision;

import android.text.format.DateFormat;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SleepDataStat;
import com.heytap.databaseengine.model.SleepIndex;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreDbBuff;
import com.heytap.databaseengine.model.snore.SnoreDbFileInfo;
import com.heytap.databaseengine.model.snore.TypicalFragmentBean;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.sleep.bean.SleepBloodDayBean;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalBean;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJw\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u0018¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/pij;", "", "<init>", "()V", "", "time", "Lcom/oplus/aiunit/vision/tij;", "b", "(J)Lcom/oplus/aiunit/vision/tij;", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturation;", "spo2List", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "osaResultBeanList", "Lcom/heytap/databaseengine/model/snore/SnoreDbBuff;", "snoreDbBuffsList", "Lcom/heytap/databaseengine/model/snore/SnoreDbFileInfo;", "snoreDbFileInfoList", "Lcom/heytap/databaseengine/model/SleepIndex;", "sleepIndexList", "Lcom/heytap/databaseengine/model/SleepDataStat;", "sleepDataStatList", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "bList", "Lcom/heytap/health/sleep/bean/SleepBloodDayBean;", "c", "(Ljava/util/List;)Lcom/heytap/health/sleep/bean/SleepBloodDayBean;", "", "Ljava/lang/String;", "TAG", "Lcom/oplus/aiunit/vision/omj;", "Lcom/oplus/aiunit/vision/omj;", "snoreFrgDataTransform", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class pij {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SnoreDataTransform";

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final omj snoreFrgDataTransform = new omj();

    /* JADX WARN: Removed duplicated region for block: B:31:0x0240  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<tij> a(long startTime, long endTime, @NotNull List<BloodOxygenSaturation> spo2List, @NotNull List<OsaResultBean> osaResultBeanList, @NotNull List<SnoreDbBuff> snoreDbBuffsList, @NotNull List<SnoreDbFileInfo> snoreDbFileInfoList, @NotNull List<SleepIndex> sleepIndexList, @NotNull List<SleepDataStat> sleepDataStatList) {
        long j;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(spo2List, "spo2List");
        Intrinsics.checkNotNullParameter(osaResultBeanList, "osaResultBeanList");
        Intrinsics.checkNotNullParameter(snoreDbBuffsList, "snoreDbBuffsList");
        Intrinsics.checkNotNullParameter(snoreDbFileInfoList, "snoreDbFileInfoList");
        Intrinsics.checkNotNullParameter(sleepIndexList, "sleepIndexList");
        Intrinsics.checkNotNullParameter(sleepDataStatList, "sleepDataStatList");
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault());
        int i3 = 20;
        LocalDateTime localDateTimeWithNano = localDateTimeOfInstant.getHour() >= 20 ? LocalDateTime.of(localDateTimeOfInstant.toLocalDate(), LocalTime.MIN).withHour(20).withMinute(0).withSecond(0).withNano(0) : LocalDateTime.of(localDateTimeOfInstant.toLocalDate().minusDays(1L), LocalTime.MIN).withHour(20).withMinute(0).withSecond(0).withNano(0);
        long epochDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).toLocalDate().atStartOfDay().toLocalDate().toEpochDay() - localDateTimeWithNano.toLocalDate().toEpochDay();
        f2b.c(this.TAG, "buildSnoreDayList daysNum:" + epochDay + "/spo2List size:" + spo2List.size() + "/osaResultBeanList size:" + osaResultBeanList.size());
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        while (j2 < epochDay) {
            long j3 = epochDay;
            long epochMilli = localDateTimeWithNano.plusDays(j2).withHour(i3).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            long j4 = j2 + 1;
            long epochMilli2 = localDateTimeWithNano.plusDays(j4).withHour(20).withMinute(0).withSecond(0).withNano(0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            LocalDateTime localDateTimeOfInstant2 = LocalDateTime.ofInstant(Instant.ofEpochMilli(epochMilli2), ZoneId.systemDefault());
            LocalDateTime localDateTime = localDateTimeWithNano;
            long epochMilli3 = LocalDateTime.of(localDateTimeOfInstant2.toLocalDate(), LocalTime.MIN).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            long epochMilli4 = LocalDateTime.of(localDateTimeOfInstant2.toLocalDate(), LocalTime.MAX).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            f2b.c(this.TAG, "buildSnoreDayList for item:" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(epochMilli))) + "/" + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", new Date(epochMilli2))));
            tij tijVar = new tij(epochMilli, epochMilli2);
            int size = osaResultBeanList.size();
            for (int i4 = 0; i4 < size; i4++) {
                OsaResultBean osaResultBean = osaResultBeanList.get(i4);
                long jA = h55.a(osaResultBean.getDate());
                if (epochMilli > jA || jA >= epochMilli2) {
                    break;
                }
                tijVar.i(osaResultBean);
            }
            ArrayList arrayList2 = new ArrayList();
            int size2 = spo2List.size();
            for (int i5 = 0; i5 < size2; i5++) {
                BloodOxygenSaturation bloodOxygenSaturation = spo2List.get(i5);
                long dataCreatedTimestamp = bloodOxygenSaturation.getDataCreatedTimestamp();
                if (epochMilli > dataCreatedTimestamp || dataCreatedTimestamp >= epochMilli2) {
                    break;
                }
                arrayList2.add(bloodOxygenSaturation);
            }
            tijVar.j(c(arrayList2));
            if (tijVar.getOsaResultBean() != null) {
                OsaResultBean osaResultBean2 = tijVar.getOsaResultBean();
                Intrinsics.checkNotNull(osaResultBean2);
                List<TypicalFragmentBean> typicalFragmentBeanList = osaResultBean2.getTypicalFragmentBeanList();
                List<TypicalFragmentBean> list = typicalFragmentBeanList;
                if (list == null || list.isEmpty()) {
                    j = j3;
                    i = 0;
                    i2 = 20;
                } else {
                    omj omjVar = this.snoreFrgDataTransform;
                    OsaResultBean osaResultBean3 = tijVar.getOsaResultBean();
                    Intrinsics.checkNotNull(osaResultBean3);
                    j = j3;
                    i = 0;
                    i2 = 20;
                    List<ykj> listA = omjVar.a(osaResultBean3.getFirstSpo2Time(), typicalFragmentBeanList, new ArrayList(), snoreDbBuffsList, snoreDbFileInfoList);
                    List<ykj> listG = tijVar.g();
                    Intrinsics.checkNotNull(listA);
                    listG.addAll(listA);
                }
            }
            int size3 = sleepIndexList.size();
            for (int i6 = i; i6 < size3; i6++) {
                SleepIndex sleepIndex = sleepIndexList.get(i6);
                long dataTimestamp = sleepIndex.getDataTimestamp();
                if (epochMilli3 <= dataTimestamp && dataTimestamp < epochMilli4) {
                    tijVar.k(sleepIndex);
                }
            }
            int size4 = sleepDataStatList.size();
            for (int i7 = i; i7 < size4; i7++) {
                SleepDataStat sleepDataStat = sleepDataStatList.get(i7);
                long jF = wv8.a.f(sleepDataStat.getDate());
                if (epochMilli3 <= jF && jF < epochMilli4) {
                    tijVar.l((int) sleepDataStat.getTotalSleepTime());
                }
            }
            arrayList.add(tijVar);
            epochDay = j;
            i3 = i2;
            localDateTimeWithNano = localDateTime;
            j2 = j4;
        }
        f2b.c(this.TAG, "buildSnoreDayList result:" + arrayList.size());
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [java.time.ZonedDateTime] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.time.ZonedDateTime] */
    @NotNull
    public final tij b(long time) {
        LocalDate localDate = LocalDateTime.ofInstant(Instant.ofEpochMilli(time), ZoneId.systemDefault()).toLocalDate();
        return new tij(localDate.atStartOfDay().atZone(ZoneId.systemDefault()).minusDays(1L).withHour(20).withMinute(0).withSecond(0).withNano(0).toInstant().toEpochMilli(), localDate.atStartOfDay().atZone(ZoneId.systemDefault()).withHour(20).withMinute(0).withSecond(0).withNano(0).toInstant().toEpochMilli());
    }

    @NotNull
    public final SleepBloodDayBean c(@NotNull List<? extends BloodOxygenSaturation> bList) {
        Intrinsics.checkNotNullParameter(bList, "bList");
        ArrayList<TimeStampedData> arrayList = new ArrayList();
        for (BloodOxygenSaturation bloodOxygenSaturation : bList) {
            TimeStampedData timeStampedData = new TimeStampedData();
            timeStampedData.setTimestamp(bloodOxygenSaturation.getDataCreatedTimestamp());
            timeStampedData.setY(bloodOxygenSaturation.getBloodOxygenSaturationValue());
            arrayList.add(timeStampedData);
        }
        SleepBloodDayBean sleepBloodDayBean = new SleepBloodDayBean();
        int size = 0;
        TimeStampedData timeStampedData2 = null;
        float y = 0.0f;
        float y2 = 0.0f;
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        for (TimeStampedData timeStampedData3 : arrayList) {
            if (y == 0.0f || timeStampedData3.getY() < y) {
                y = timeStampedData3.getY();
            }
            y2 += timeStampedData3.getY();
            if (timeStampedData2 != null) {
                long timestamp = timeStampedData3.getTimestamp() - timeStampedData2.getTimestamp();
                if (timestamp > 1440000 && timestamp <= GlobalBean.ACCOUNT_INTERVAL_TIME) {
                    timeStampedData2.setBloodOxDottedFlag(true);
                    timeStampedData3.setBloodOxDottedFlag(true);
                    i2++;
                    z = true;
                }
            }
            if (z2 && timeStampedData3.getY() <= 85.0f) {
                i++;
            }
            z2 = timeStampedData3.getY() > 85.0f;
            if (timeStampedData3.getBloodOxDottedFlag()) {
                timeStampedData2 = timeStampedData3;
                z = true;
            } else {
                timeStampedData2 = timeStampedData3;
            }
        }
        sleepBloodDayBean.setMinBlood((int) y);
        if (arrayList.size() != 0 && y2 != 0.0f) {
            size = (int) (y2 / arrayList.size());
        }
        sleepBloodDayBean.setAverageBlood(size);
        sleepBloodDayBean.setBloodOxDataList(arrayList);
        sleepBloodDayBean.setBelow85Count(i);
        sleepBloodDayBean.setHasDotBloodLine(z);
        sleepBloodDayBean.setNoDataFor24MinutesCount(i2);
        return sleepBloodDayBean;
    }
}
