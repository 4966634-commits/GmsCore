package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/fyi;", "", "<init>", "()V", "", "curDayStartTime", "curDayEndTime", "", "Lcom/oplus/aiunit/vision/r3j;", "sleepFrgBeanList", "Lcom/oplus/aiunit/vision/y6j;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(JJLjava/util/List;)Lcom/oplus/aiunit/vision/y6j;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepDayBuild.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepDayBuild.kt\ncom/heytap/health/sleep/day/model/SleepDayBuild\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,72:1\n1869#2:73\n1869#2,2:74\n1870#2:76\n1869#2,2:77\n*S KotlinDebug\n*F\n+ 1 SleepDayBuild.kt\ncom/heytap/health/sleep/day/model/SleepDayBuild\n*L\n48#1:73\n50#1:74,2\n48#1:76\n60#1:77,2\n*E\n"})
/* loaded from: classes11.dex */
public final class fyi {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    @Nullable
    public final SleepMainBean a(long curDayStartTime, long curDayEndTime, @NotNull List<? extends r3j> sleepFrgBeanList) {
        Intrinsics.checkNotNullParameter(sleepFrgBeanList, "sleepFrgBeanList");
        if (sleepFrgBeanList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iN = 0;
        if (sleepFrgBeanList.size() == 1) {
            arrayList.add(sleepFrgBeanList.get(0));
        } else {
            ArrayList<??> arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(sleepFrgBeanList.get(0));
            int size = sleepFrgBeanList.size();
            for (int i = 1; i < size; i++) {
                r3j r3jVar = sleepFrgBeanList.get(i);
                if (r3jVar.j() - sleepFrgBeanList.get(i - 1).d() < 3600000) {
                    arrayList3.add(r3jVar);
                } else {
                    arrayList2.add(arrayList3);
                    arrayList3 = new ArrayList();
                    arrayList3.add(r3jVar);
                }
                if (i == sleepFrgBeanList.size() - 1) {
                    arrayList2.add(arrayList3);
                }
            }
            int i2 = 0;
            for (?? r4 : arrayList2) {
                Iterator it = ((Iterable) r4).iterator();
                int iN2 = 0;
                while (it.hasNext()) {
                    iN2 += ((r3j) it.next()).n();
                }
                if (iN2 > i2) {
                    arrayList = r4;
                    i2 = iN2;
                }
            }
        }
        ArrayList arrayList4 = arrayList;
        Iterator it2 = arrayList4.iterator();
        while (it2.hasNext()) {
            iN += ((r3j) it2.next()).n();
        }
        if (iN < 120) {
            return null;
        }
        SleepMainBean sleepMainBean = new SleepMainBean(curDayStartTime, curDayEndTime, arrayList4);
        f2b.c("SleepDayBuild", "mainSleep:" + sleepMainBean);
        v2b.e("SleepDayBuild", "mainSleep:" + sleepMainBean);
        return sleepMainBean;
    }
}
