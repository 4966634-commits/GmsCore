package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.databaseengine.model.snore.OsaResultBean;
import com.heytap.databaseengine.model.snore.SnoreResultBean;
import com.heytap.health.core.widget.charts.data.SnoreLevelData;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/drj;", "", "<init>", "()V", "", "startTime", "endTime", "", "Lcom/heytap/databaseengine/model/snore/OsaResultBean;", "osaResultBeanList", "Lcom/oplus/aiunit/vision/zqj;", "b", "(JJLjava/util/List;)Lcom/oplus/aiunit/vision/zqj;", "", "leftIndex", "rightIndex", "Lcom/heytap/health/core/widget/charts/data/SnoreLevelData;", "dataList", "c", "(IILjava/util/List;)I", "e", "(JJLjava/util/List;)Ljava/util/List;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnoreWeekTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnoreWeekTransform.kt\ncom/heytap/health/sleep/snore/week/model/SnoreWeekTransform\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,165:1\n1869#2,2:166\n*S KotlinDebug\n*F\n+ 1 SnoreWeekTransform.kt\ncom/heytap/health/sleep/snore/week/model/SnoreWeekTransform\n*L\n128#1:166,2\n*E\n"})
/* loaded from: classes11.dex */
public final class drj {
    public static final int d(Integer num, Integer num2) {
        int iIntValue = num.intValue();
        Intrinsics.checkNotNull(num2);
        int iIntValue2 = iIntValue - num2.intValue();
        if (iIntValue2 > 0) {
            return 1;
        }
        return iIntValue2 < 0 ? -1 : 0;
    }

    @NotNull
    public final zqj b(long startTime, long endTime, @NotNull List<OsaResultBean> osaResultBeanList) {
        Intrinsics.checkNotNullParameter(osaResultBeanList, "osaResultBeanList");
        zqj zqjVar = new zqj();
        zqjVar.c(true);
        int size = osaResultBeanList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (osaResultBeanList.get(i).getOsaLevel() >= 0) {
                zqjVar.c(false);
                break;
            }
            i++;
        }
        zqjVar.a().addAll(e(startTime, endTime, osaResultBeanList));
        return zqjVar;
    }

    public final int c(int leftIndex, int rightIndex, @NotNull List<SnoreLevelData> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ArrayList arrayList = new ArrayList();
        if (leftIndex <= rightIndex) {
            for (int i = leftIndex; i >= 0 && i < dataList.size(); i++) {
                SnoreLevelData snoreLevelData = dataList.get(i);
                if (snoreLevelData.getLevel() >= 0) {
                    arrayList.add(Integer.valueOf(snoreLevelData.getLevel()));
                }
                if (i != rightIndex) {
                }
            }
            return -1;
        }
        int iIntValue = 0;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            boolean z = true;
            while (it.hasNext()) {
                if (((Number) it.next()).intValue() != -3) {
                    z = false;
                }
            }
            if (z) {
                f2b.o("SnoreWeekTransform", "cur week osaLevel is all phone");
                return -3;
            }
        }
        if (arrayList.size() < 3) {
            return -1;
        }
        CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.oplus.aiunit.vision.crj
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return drj.d((Integer) obj, (Integer) obj2);
            }
        });
        int size = arrayList.size() - 1;
        int i2 = 0;
        for (int i3 = 1; i3 < size; i3++) {
            iIntValue += ((Number) arrayList.get(i3)).intValue();
            i2++;
        }
        int i4 = iIntValue / i2;
        f2b.o("SnoreWeekTransform", "calculateLevel leftIndex:" + leftIndex + "/rightIndex:" + rightIndex + "/averageLevel:" + i4);
        return i4;
    }

    public final List<SnoreLevelData> e(long startTime, long endTime, List<OsaResultBean> osaResultBeanList) {
        LocalDateTime localDateTimeAtStartOfDay = LocalDateTime.ofInstant(Instant.ofEpochMilli(startTime), ZoneId.systemDefault()).toLocalDate().atStartOfDay();
        long epochMilli = LocalDateTime.ofInstant(Instant.ofEpochMilli(endTime), ZoneId.systemDefault()).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
        long j = 86400000;
        int iCeil = ((int) Math.ceil(epochMilli / j)) + 1;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iCeil; i++) {
            long epochMilli2 = localDateTimeAtStartOfDay.plusDays(i).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli();
            SnoreLevelData snoreLevelData = new SnoreLevelData();
            snoreLevelData.setLevel(-10);
            snoreLevelData.setType(-10);
            snoreLevelData.setSnoreSumTime(0.0f);
            snoreLevelData.setSnoreSumNum(0.0f);
            snoreLevelData.setSnoreMeanDb(0.0f);
            snoreLevelData.setSnoreMaxDb(0.0f);
            snoreLevelData.setTimestamp(epochMilli2);
            arrayList.add(snoreLevelData);
        }
        List<OsaResultBean> list = osaResultBeanList;
        if (list != null && !list.isEmpty()) {
            for (OsaResultBean osaResultBean : osaResultBeanList) {
                long jA = h55.a(osaResultBean.getDate());
                int iCeil2 = (int) Math.ceil((LocalDateTime.ofInstant(Instant.ofEpochMilli(jA), ZoneId.systemDefault()).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli() - localDateTimeAtStartOfDay.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()) / j);
                SnoreLevelData snoreLevelData2 = new SnoreLevelData();
                snoreLevelData2.setLevel(osaResultBean.getOsaLevel());
                snoreLevelData2.setType(snoreLevelData2.getLevel());
                snoreLevelData2.setTimestamp(jA);
                SnoreResultBean snoreResultBean = osaResultBean.getSnoreResultBean();
                if (snoreResultBean != null) {
                    snoreLevelData2.setSnoreSumTime((snoreResultBean.getSnoreSumTimeMs() / 1000.0f) / 60.0f);
                    snoreLevelData2.setSnoreSumNum(snoreResultBean.getSnoreSumNum());
                    snoreLevelData2.setSnoreMeanDb(snoreResultBean.getSnoreMeanDb());
                    snoreLevelData2.setSnoreMaxDb(snoreResultBean.getSnoreMaxDb());
                } else {
                    snoreLevelData2.setSnoreSumTime(0.0f);
                    snoreLevelData2.setSnoreSumNum(0.0f);
                    snoreLevelData2.setSnoreMeanDb(0.0f);
                    snoreLevelData2.setSnoreMaxDb(0.0f);
                }
                arrayList.set(iCeil2, snoreLevelData2);
            }
        }
        return arrayList;
    }
}
