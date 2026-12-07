package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.insight.HeartRate;
import com.heytap.health.insight.singledimen.DimenDataFetcher;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ski;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\u00102\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/lf4;", "", "Lcom/oplus/aiunit/vision/r51;", "", "Lcom/oplus/aiunit/vision/ski;", "eventList", "<init>", "(Ljava/util/List;)V", "cardList", "b", "(Ljava/util/List;)Ljava/util/List;", "", "e", "()I", "", "needNum", "", "d", "(Ljava/util/List;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomStrategy.kt\ncom/heytap/health/insight/singledimen/strategy/CustomStrategy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1068#2:71\n1869#2:72\n774#2:73\n865#2,2:74\n1870#2:76\n808#2,11:77\n1869#2,2:88\n*S KotlinDebug\n*F\n+ 1 CustomStrategy.kt\ncom/heytap/health/insight/singledimen/strategy/CustomStrategy\n*L\n38#1:71\n38#1:72\n40#1:73\n40#1:74,2\n38#1:76\n57#1:77,11\n67#1:88,2\n*E\n"})
/* loaded from: classes10.dex */
public final class lf4 {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<ski> eventList;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 CustomStrategy.kt\ncom/heytap/health/insight/singledimen/strategy/CustomStrategy\n*L\n1#1,328:1\n38#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((ski) t2).getPriority()), Integer.valueOf(((ski) t).getPriority()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public lf4(@NotNull List<? extends ski> eventList) {
        Intrinsics.checkNotNullParameter(eventList, "eventList");
        this.eventList = eventList;
    }

    public static final boolean c(List list, r51 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return list.contains(it);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public List<r51> b(@NotNull List<? extends r51> cardList) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        f2b.o("InsightCustomStrategy", "chooseCards " + this.eventList + Consistents.SPLIT_DOS + cardList);
        if (this.eventList.isEmpty()) {
            return cardList;
        }
        List<r51> mutableList = CollectionsKt.toMutableList((Collection) cardList);
        for (ski skiVar : CollectionsKt.sortedWith(this.eventList, new b())) {
            if (skiVar instanceof ski.b) {
                final ArrayList arrayList = new ArrayList();
                for (Object obj : cardList) {
                    r51 r51Var = (r51) obj;
                    if (r51Var.getFinalVisibleType() == HeartRate.HR_SLEEP_BASE_WEEK || r51Var.getFinalVisibleType() == HeartRate.HR_SLEEP_BASE_MONTH) {
                        arrayList.add(obj);
                    }
                }
                if (!arrayList.isEmpty()) {
                    f2b.o("InsightCustomStrategy", "chooseCards RemoveSleepHr " + arrayList);
                    CollectionsKt.removeAll((List) mutableList, new Function1() { // from class: com.oplus.aiunit.vision.kf4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(lf4.c(arrayList, (r51) obj2));
                        }
                    });
                }
            }
            if (skiVar instanceof ski.a) {
                f2b.o("InsightCustomStrategy", "chooseCards LimitCardNum " + Integer.parseInt(skiVar.getParam()));
                d(mutableList, Integer.parseInt(skiVar.getParam()));
            }
        }
        f2b.o("InsightCustomStrategy", "finalCardList:" + DimenDataFetcher.INSTANCE.a(mutableList));
        return mutableList;
    }

    public final void d(List<r51> cardList, int needNum) {
        if (cardList.size() > needNum) {
            Iterator<Integer> it = RangesKt.until(0, cardList.size() - needNum).iterator();
            while (it.hasNext()) {
                ((IntIterator) it).nextInt();
                cardList.remove(cardList.size() - 1);
            }
        }
    }

    public final int e() {
        List<ski> list = this.eventList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ski.a) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return 4;
        }
        return Integer.parseInt(((ski.a) CollectionsKt.first((List) arrayList)).getParam());
    }
}
