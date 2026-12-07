package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.HeartRate;
import com.heytap.databaseengine.model.bloodoxygensaturation.BloodOxygenSaturation;
import com.heytap.health.core.widget.charts.data.SleepUnitData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.oplus.aiunit.vision.kui;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.GlobalBean;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J9\u0010\u0019\u001a\u00020\u00182\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ?\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082D¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/nui;", "", "<init>", "()V", "", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "sleepDayList", "Lcom/heytap/databaseengine/model/bloodoxygensaturation/BloodOxygenSaturation;", "spo2List", "Lcom/heytap/databaseengine/model/HeartRate;", "heartRateList", "Lcom/oplus/aiunit/vision/kui;", "c", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/oplus/aiunit/vision/kui;", "sleepDayData", "Ljava/util/ArrayList;", "Lcom/oplus/aiunit/vision/kui$a;", "g", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)Ljava/util/ArrayList;", "Lcom/heytap/health/core/widget/charts/data/SleepUnitData;", "sleepUnitDataList", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "spo2TimeStampedDataList", "hrTimeStampedDataList", "", "f", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "sleepIntervalTimeList", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;Ljava/util/ArrayList;)Ljava/util/ArrayList;", "d", "(Ljava/util/List;Ljava/util/List;Ljava/util/ArrayList;)Ljava/util/ArrayList;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "TAG", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepAssembleTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepAssembleTransform.kt\ncom/heytap/health/sleep/day/model/SleepAssembleTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,237:1\n1869#2,2:238\n*S KotlinDebug\n*F\n+ 1 SleepAssembleTransform.kt\ncom/heytap/health/sleep/day/model/SleepAssembleTransform\n*L\n118#1:238,2\n*E\n"})
/* loaded from: classes11.dex */
public final class nui {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SleepAssembleTransform";

    public static final int e(TimeStampedData timeStampedData, TimeStampedData timeStampedData2) {
        long timestamp = timeStampedData.getTimestamp() - timeStampedData2.getTimestamp();
        if (timestamp > 0) {
            return 1;
        }
        return timestamp < 0 ? -1 : 0;
    }

    public static final int i(TimeStampedData timeStampedData, TimeStampedData timeStampedData2) {
        long timestamp = timeStampedData.getTimestamp() - timeStampedData2.getTimestamp();
        if (timestamp > 0) {
            return 1;
        }
        return timestamp < 0 ? -1 : 0;
    }

    @NotNull
    public final kui c(@NotNull List<? extends SleepDayBean> sleepDayList, @NotNull List<? extends BloodOxygenSaturation> spo2List, @NotNull List<? extends HeartRate> heartRateList) {
        Intrinsics.checkNotNullParameter(sleepDayList, "sleepDayList");
        Intrinsics.checkNotNullParameter(spo2List, "spo2List");
        Intrinsics.checkNotNullParameter(heartRateList, "heartRateList");
        kui kuiVar = new kui();
        if (!sleepDayList.isEmpty()) {
            SleepDayBean sleepDayBean = sleepDayList.get(0);
            kuiVar.f(sleepDayBean);
            List<SleepUnitData> sleepUnitDataList = sleepDayBean.getSleepUnitDataList();
            if (!bwa.a(sleepUnitDataList)) {
                kuiVar.b().clear();
                kuiVar.b().addAll(sleepUnitDataList);
                ArrayList<kui.SleepIntervalTimeBean> arrayListG = g(sleepDayBean);
                kuiVar.d().clear();
                kuiVar.d().addAll(arrayListG);
                kuiVar.e().clear();
                kuiVar.e().addAll(h(spo2List, arrayListG));
                kuiVar.a().clear();
                ArrayList<TimeStampedData> arrayListA = kuiVar.a();
                Intrinsics.checkNotNull(sleepUnitDataList);
                arrayListA.addAll(d(heartRateList, sleepUnitDataList, arrayListG));
                f(kuiVar.b(), kuiVar.e(), kuiVar.a());
                return kuiVar;
            }
        }
        return kuiVar;
    }

    public final ArrayList<TimeStampedData> d(List<? extends HeartRate> heartRateList, List<? extends SleepUnitData> sleepUnitDataList, ArrayList<kui.SleepIntervalTimeBean> sleepIntervalTimeList) {
        f2b.o(this.TAG, "transformHeartRate start:" + heartRateList.size());
        ArrayList<TimeStampedData> arrayList = new ArrayList<>();
        long timestamp = sleepUnitDataList.get(0).getTimestamp();
        long timestamp2 = sleepUnitDataList.get(sleepUnitDataList.size() - 1).getTimestamp() + sleepUnitDataList.get(sleepUnitDataList.size() - 1).getDuration();
        long timestamp3 = 0;
        for (HeartRate heartRate : heartRateList) {
            if (heartRate.getDataCreatedTimestamp() >= timestamp && heartRate.getDataCreatedTimestamp() <= timestamp2 && heartRate.getHeartRateType() != 1 && heartRate.getHeartRateType() != 4 && heartRate.getHeartRateType() != 5) {
                Iterator<kui.SleepIntervalTimeBean> it = sleepIntervalTimeList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (true) {
                    if (it.hasNext()) {
                        kui.SleepIntervalTimeBean next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        kui.SleepIntervalTimeBean sleepIntervalTimeBean = next;
                        if (heartRate.getDataCreatedTimestamp() <= sleepIntervalTimeBean.getStartTime() || heartRate.getDataCreatedTimestamp() >= sleepIntervalTimeBean.getEndTime()) {
                        }
                    } else {
                        TimeStampedData timeStampedData = new TimeStampedData();
                        timeStampedData.setTimestamp(heartRate.getDataCreatedTimestamp());
                        timeStampedData.setY(heartRate.getHeartRateValue());
                        if (timestamp3 <= 0 || timeStampedData.getTimestamp() - timestamp3 >= a29.a) {
                            timeStampedData.setDisconnect(true);
                        }
                        arrayList.add(timeStampedData);
                        timestamp3 = timeStampedData.getTimestamp();
                    }
                }
            }
        }
        CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.lui
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return nui.e((TimeStampedData) obj, (TimeStampedData) obj2);
            }
        });
        f2b.o(this.TAG, "transformHeartRate result:" + arrayList.size());
        return arrayList;
    }

    public final void f(List<? extends SleepUnitData> sleepUnitDataList, List<? extends TimeStampedData> spo2TimeStampedDataList, List<? extends TimeStampedData> hrTimeStampedDataList) {
        for (SleepUnitData sleepUnitData : sleepUnitDataList) {
            if (sleepUnitData.getDuration() > 0) {
                long timestamp = sleepUnitData.getTimestamp();
                long timestamp2 = sleepUnitData.getTimestamp() + sleepUnitData.getDuration();
                float y = 0.0f;
                float y2 = 0.0f;
                for (TimeStampedData timeStampedData : spo2TimeStampedDataList) {
                    long timestamp3 = timeStampedData.getTimestamp();
                    if (timestamp <= timestamp3 && timestamp3 <= timestamp2) {
                        if (y > timeStampedData.getY() || y == 0.0f) {
                            y = timeStampedData.getY();
                        }
                        if (y2 < timeStampedData.getY()) {
                            y2 = timeStampedData.getY();
                        }
                    }
                }
                sleepUnitData.setSpo2LowY(y);
                sleepUnitData.setSpo2HeightY(y2);
                float y3 = 0.0f;
                float y4 = 0.0f;
                for (TimeStampedData timeStampedData2 : hrTimeStampedDataList) {
                    long timestamp4 = timeStampedData2.getTimestamp();
                    if (timestamp <= timestamp4 && timestamp4 <= timestamp2) {
                        if (y3 > timeStampedData2.getY() || y3 == 0.0f) {
                            y3 = timeStampedData2.getY();
                        }
                        if (y4 < timeStampedData2.getY()) {
                            y4 = timeStampedData2.getY();
                        }
                    }
                }
                sleepUnitData.setHeartRateLowY(y3);
                sleepUnitData.setHeartRateHeightY(y4);
            }
        }
    }

    public final ArrayList<kui.SleepIntervalTimeBean> g(SleepDayBean sleepDayData) {
        ArrayList<kui.SleepIntervalTimeBean> arrayList = new ArrayList<>();
        List<r3j> sleepFrgBeanList = sleepDayData.getSleepFrgBeanList();
        if (sleepFrgBeanList.size() >= 2) {
            r3j r3jVar = sleepFrgBeanList.get(0);
            int size = sleepFrgBeanList.size();
            int i = 1;
            while (i < size) {
                r3j r3jVar2 = sleepFrgBeanList.get(i);
                kui.SleepIntervalTimeBean sleepIntervalTimeBean = new kui.SleepIntervalTimeBean(r3jVar.d(), r3jVar2.j());
                f2b.o(this.TAG, "sleepIntervalTime:" + h55.t(sleepIntervalTimeBean.getStartTime(), "yyy-MMM-dd HH:mm") + "/end: " + h55.t(sleepIntervalTimeBean.getEndTime(), "yyy-MMM-dd HH:mm"));
                arrayList.add(sleepIntervalTimeBean);
                i++;
                r3jVar = r3jVar2;
            }
        }
        return arrayList;
    }

    public final ArrayList<TimeStampedData> h(List<? extends BloodOxygenSaturation> spo2List, ArrayList<kui.SleepIntervalTimeBean> sleepIntervalTimeList) {
        ArrayList<TimeStampedData> arrayList = new ArrayList<>();
        TimeStampedData timeStampedData = null;
        for (BloodOxygenSaturation bloodOxygenSaturation : spo2List) {
            Iterator<kui.SleepIntervalTimeBean> it = sleepIntervalTimeList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (true) {
                if (it.hasNext()) {
                    kui.SleepIntervalTimeBean next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    kui.SleepIntervalTimeBean sleepIntervalTimeBean = next;
                    if (bloodOxygenSaturation.getDataCreatedTimestamp() <= sleepIntervalTimeBean.getStartTime() || bloodOxygenSaturation.getDataCreatedTimestamp() >= sleepIntervalTimeBean.getEndTime()) {
                    }
                } else {
                    TimeStampedData timeStampedData2 = new TimeStampedData();
                    timeStampedData2.setTimestamp(bloodOxygenSaturation.getDataCreatedTimestamp());
                    timeStampedData2.setY(bloodOxygenSaturation.getBloodOxygenSaturationValue());
                    arrayList.add(timeStampedData2);
                    if (timeStampedData != null) {
                        long timestamp = timeStampedData2.getTimestamp() - timeStampedData.getTimestamp();
                        if (timestamp > 1440000 && timestamp <= GlobalBean.ACCOUNT_INTERVAL_TIME) {
                            timeStampedData2.setBloodOxDottedFlag(true);
                            timeStampedData.setBloodOxDottedFlag(true);
                        }
                    }
                    timeStampedData = timeStampedData2;
                }
            }
        }
        CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.mui
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return nui.i((TimeStampedData) obj, (TimeStampedData) obj2);
            }
        });
        return arrayList;
    }
}
