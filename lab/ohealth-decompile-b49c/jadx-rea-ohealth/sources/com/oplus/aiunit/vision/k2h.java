package com.oplus.aiunit.vision;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/k2h;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/nsc;", "list", "", "c", "(Ljava/util/List;)Ljava/util/List;", "rest", "", "d", "(Lcom/oplus/aiunit/vision/nsc;)V", "one", Vo2MaxRecord.MeasurementMethod.OTHER, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/nsc;Lcom/oplus/aiunit/vision/nsc;)Z", "b", "(Lcom/oplus/aiunit/vision/nsc;Lcom/oplus/aiunit/vision/nsc;)Lcom/oplus/aiunit/vision/nsc;", "Ljava/util/List;", "resultList", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepRestRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepRestRepository.kt\ncom/heytap/device/sleep/RestMerger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,316:1\n1869#2,2:317\n*S KotlinDebug\n*F\n+ 1 SleepRestRepository.kt\ncom/heytap/device/sleep/RestMerger\n*L\n256#1:317,2\n*E\n"})
/* loaded from: classes8.dex */
public final class k2h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public List<NewSleepRest> resultList = new ArrayList();

    public final boolean a(NewSleepRest one, NewSleepRest other) {
        return one.k() >= other.m() && other.k() >= one.m();
    }

    public final NewSleepRest b(NewSleepRest one, NewSleepRest other) {
        int bedTime;
        int bedTimeDayOfWeek;
        int wakeUpTime;
        int wakeUpTimeDayOfWeek;
        if (one.m() < other.m()) {
            bedTime = one.getBedTime();
            bedTimeDayOfWeek = one.getBedTimeDayOfWeek();
        } else {
            bedTime = other.getBedTime();
            bedTimeDayOfWeek = other.getBedTimeDayOfWeek();
        }
        int i = bedTime;
        int i2 = bedTimeDayOfWeek;
        if (one.k() > other.k()) {
            wakeUpTime = one.getWakeUpTime();
            wakeUpTimeDayOfWeek = one.getWakeUpTimeDayOfWeek();
        } else {
            wakeUpTime = other.getWakeUpTime();
            wakeUpTimeDayOfWeek = other.getWakeUpTimeDayOfWeek();
        }
        return new NewSleepRest(i, wakeUpTime, i2, wakeUpTimeDayOfWeek, 0L, (one.q() || other.q()) ? 1 : 0, 16, null);
    }

    @NotNull
    public final List<NewSleepRest> c(@NotNull List<NewSleepRest> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            d((NewSleepRest) it.next());
        }
        return this.resultList;
    }

    public final void d(NewSleepRest rest) {
        boolean z;
        Iterator<NewSleepRest> it = this.resultList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            NewSleepRest next = it.next();
            if (a(next, rest)) {
                rest = b(rest, next);
                it.remove();
                z = true;
                break;
            }
        }
        if (z) {
            d(rest);
        } else {
            this.resultList.add(rest);
        }
    }
}
