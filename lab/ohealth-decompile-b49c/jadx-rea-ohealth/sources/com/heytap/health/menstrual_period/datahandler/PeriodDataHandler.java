package com.heytap.health.menstrual_period.datahandler;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.menstrualcycle.MenstrualCycle;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.bk4;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.fl4;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0015\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001f\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u001f\u0010\u001eJ\u001d\u0010#\u001a\u00020\"2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b%\u0010\u000bJ\u001d\u0010&\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b&\u0010\u001eJ%\u0010(\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010'\u001a\u00020\u0005H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010,\u001a\u00020\"2\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010$J-\u0010.\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010-\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/heytap/health/menstrual_period/datahandler/PeriodDataHandler;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/rbe;", "periodList", "", "defaultPeriodDays", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/util/List;I)V", "", "Lcom/heytap/databaseengine/model/menstrualcycle/MenstrualCycle;", "periodDbList", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;)Ljava/util/List;", "Lcom/heytap/health/menstrual/data/PeriodCloseStatus;", "closeStatus", "j", "(Lcom/heytap/health/menstrual/data/PeriodCloseStatus;)I", "stopType", "k", "(I)Lcom/heytap/health/menstrual/data/PeriodCloseStatus;", "", "inDataClient", "Lcom/heytap/databaseengine/model/SportHealthData;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "d", "(Ljava/util/List;)V", CmcdData.STREAMING_FORMAT_HLS, "firstPeriod", "secondPeriod", "", "g", "(Lcom/oplus/aiunit/vision/rbe;Lcom/oplus/aiunit/vision/rbe;)Z", "b", "e", "lastPeriod", "f", "(Ljava/util/List;Lcom/oplus/aiunit/vision/rbe;)V", "toInsertPeriod", "oriPeriod", "c", TypedValues.CycleType.S_WAVE_PERIOD, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;Lcom/oplus/aiunit/vision/rbe;I)V", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeriodDataHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeriodDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/PeriodDataHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,347:1\n1869#2,2:348\n774#2:350\n865#2,2:351\n1869#2,2:353\n1011#2,2:355\n774#2:357\n865#2,2:358\n1869#2,2:360\n1011#2,2:362\n1#3:364\n*S KotlinDebug\n*F\n+ 1 PeriodDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/PeriodDataHandler\n*L\n51#1:348,2\n83#1:350\n83#1:351,2\n83#1:353,2\n104#1:355,2\n162#1:357\n162#1:358,2\n164#1:360,2\n176#1:362,2\n*E\n"})
/* loaded from: classes10.dex */
public final class PeriodDataHandler {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 PeriodDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/PeriodDataHandler\n*L\n1#1,328:1\n104#2:329\n*E\n"})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((Period) t).getStartDate()), Long.valueOf(((Period) t2).getStartDate()));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 PeriodDataHandler.kt\ncom/heytap/health/menstrual_period/datahandler/PeriodDataHandler\n*L\n1#1,328:1\n176#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((Period) t).getStartDate()), Long.valueOf(((Period) t2).getStartDate()));
        }
    }

    public static /* synthetic */ List n(PeriodDataHandler periodDataHandler, List list, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = xim.k();
            Intrinsics.checkNotNullExpressionValue(str, "getDataClient(...)");
        }
        return periodDataHandler.m(list, str);
    }

    public final void a(List<Period> periodList, Period period, int defaultPeriodDays) {
        long jA = y45.a(period.getStartDate(), defaultPeriodDays);
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
        LocalDate localDateZ = y45.z(jA, zoneIdSystemDefault);
        long endDate = period.getEndDate();
        ZoneId zoneIdSystemDefault2 = ZoneId.systemDefault();
        Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault2, "systemDefault(...)");
        if (localDateZ.isAfter(y45.z(endDate, zoneIdSystemDefault2))) {
            long endDate2 = period.getEndDate();
            ZoneId zoneIdSystemDefault3 = ZoneId.systemDefault();
            Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault3, "systemDefault(...)");
            LocalDate localDatePlusDays = y45.z(endDate2, zoneIdSystemDefault3).plusDays(1L);
            Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
            periodList.add(new Period(y45.E(localDatePlusDays, null, 1, null), jA, System.currentTimeMillis(), PeriodCloseStatus.PREDICT, null, 16, null));
        }
    }

    public final void b(@NotNull List<Period> periodList, int defaultPeriodDays) {
        PeriodDataHandler periodDataHandler;
        Intrinsics.checkNotNullParameter(periodList, "periodList");
        if (periodList.isEmpty()) {
            return;
        }
        Period period = (Period) CollectionsKt.last((List) periodList);
        if (period.getCloseStatus() == null) {
            period.k(PeriodCloseStatus.PREDICT);
            return;
        }
        if (period.getCloseStatus() == PeriodCloseStatus.OPENING) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            long jE = y45.E(localDateNow, null, 1, null);
            Period periodB = Period.b(period, 0L, 0L, 0L, null, null, 31, null);
            fl4.Companion companion = fl4.INSTANCE;
            int iG = companion.g();
            if (iG <= 0) {
                periodB.i(jE);
            } else if (y45.e(periodB.getStartDate(), jE) > iG) {
                bk4.INSTANCE.b("MenstrualPeriod", "autoExtendLastPeriod curPeriod:" + period + ", autoEndDays:" + iG);
                periodB.i(y45.a(periodB.getStartDate(), companion.s()));
                periodB.k(PeriodCloseStatus.AUTO_CLOSE);
            } else {
                LocalDate localDateNow2 = LocalDate.now();
                Intrinsics.checkNotNullExpressionValue(localDateNow2, "now(...)");
                periodB.i(RangesKt.coerceAtLeast(y45.E(localDateNow2, null, 1, null), periodB.getEndDate()));
            }
            if (periodB.getEndDate() == period.getEndDate() && periodB.getCloseStatus() == period.getCloseStatus()) {
                periodDataHandler = this;
            } else {
                periodB.j(periodB.getModifiedTime() + 1);
                period.i(periodB.getEndDate());
                periodDataHandler = this;
                if (periodDataHandler.c(periodB, period)) {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.e()), null, null, new PeriodDataHandler$autoExtendLastPeriod$1(periodB, null), 3, null);
                }
            }
            periodDataHandler.f(periodList, period);
            periodDataHandler.a(periodList, period, defaultPeriodDays);
        }
    }

    public final boolean c(Period toInsertPeriod, Period oriPeriod) {
        bk4.INSTANCE.b("MenstrualPeriod", "checkIfNeedInsertPeriod toInsertPeriod:" + toInsertPeriod + ", oriPeriod:" + oriPeriod);
        if (toInsertPeriod.getEndDate() < oriPeriod.getEndDate() || toInsertPeriod.getModifiedTime() < oriPeriod.getModifiedTime()) {
            return false;
        }
        PeriodCloseStatus closeStatus = toInsertPeriod.getCloseStatus();
        int status = closeStatus != null ? closeStatus.getStatus() : 0;
        PeriodCloseStatus closeStatus2 = oriPeriod.getCloseStatus();
        return status >= (closeStatus2 != null ? closeStatus2.getStatus() : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(@NotNull List<Period> periodList) {
        boolean z;
        Intrinsics.checkNotNullParameter(periodList, "periodList");
        if (periodList.isEmpty()) {
            return;
        }
        if (periodList.size() > 1) {
            CollectionsKt.sortWith(periodList, new b());
        }
        if (periodList.listIterator().hasNext()) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            int i2 = 0;
            for (int i3 = 1; i3 < periodList.size(); i3++) {
                Period period = periodList.get(i2);
                Period period2 = periodList.get(i3);
                if (!y45.A(period2.getStartDate(), null, 1, null).isBefore(y45.A(period.getEndDate(), null, 1, null))) {
                    i2++;
                } else if (period.getCloseStatus() == null || period2.getCloseStatus() == null) {
                    z = false;
                    if (!z) {
                        if (period2.getModifiedTime() > period.getModifiedTime()) {
                            arrayList.add(Integer.valueOf(i2));
                            i2++;
                        } else {
                            arrayList.add(Integer.valueOf(i3));
                            i2 = i3;
                        }
                    }
                } else {
                    PeriodCloseStatus closeStatus = period2.getCloseStatus();
                    Intrinsics.checkNotNull(closeStatus);
                    PeriodCloseStatus closeStatus2 = period.getCloseStatus();
                    Intrinsics.checkNotNull(closeStatus2);
                    if (closeStatus.compareTo(closeStatus2) > 0) {
                        arrayList.add(Integer.valueOf(i2));
                        i2++;
                        z = true;
                    } else {
                        PeriodCloseStatus closeStatus3 = period2.getCloseStatus();
                        Intrinsics.checkNotNull(closeStatus3);
                        PeriodCloseStatus closeStatus4 = period.getCloseStatus();
                        Intrinsics.checkNotNull(closeStatus4);
                        if (closeStatus3.compareTo(closeStatus4) < 0) {
                            arrayList.add(Integer.valueOf(i3));
                            z = true;
                            i2 = i3;
                        }
                    }
                    if (!z) {
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            Iterator<Period> it = periodList.iterator();
            while (it.hasNext()) {
                it.next();
                if (arrayList.contains(Integer.valueOf(i))) {
                    it.remove();
                }
                i++;
            }
        }
    }

    public final void e(List<Period> periodList) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : periodList) {
            if (((Period) obj).getCloseStatus() == PeriodCloseStatus.OPENING) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = CollectionsKt.take(arrayList, arrayList.size() - 1).iterator();
        while (it.hasNext()) {
            ((Period) it.next()).k(PeriodCloseStatus.MANUAL_CLOSE);
        }
    }

    public final void f(List<Period> periodList, Period lastPeriod) {
        long startDate = lastPeriod.getStartDate();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
        if (y45.z(startDate, zoneIdSystemDefault).isAfter(LocalDate.now())) {
            periodList.remove(lastPeriod);
            return;
        }
        long endDate = lastPeriod.getEndDate();
        ZoneId zoneIdSystemDefault2 = ZoneId.systemDefault();
        Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault2, "systemDefault(...)");
        if (y45.z(endDate, zoneIdSystemDefault2).isAfter(LocalDate.now())) {
            LocalDate localDateNow = LocalDate.now();
            Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
            lastPeriod.i(y45.E(localDateNow, null, 1, null));
        }
    }

    public final boolean g(@NotNull Period firstPeriod, @NotNull Period secondPeriod) {
        Intrinsics.checkNotNullParameter(firstPeriod, "firstPeriod");
        Intrinsics.checkNotNullParameter(secondPeriod, "secondPeriod");
        return Intrinsics.areEqual(y45.A(firstPeriod.getEndDate(), null, 1, null).plusDays(1L), y45.A(secondPeriod.getStartDate(), null, 1, null));
    }

    public final void h(@NotNull List<Period> periodList) {
        Intrinsics.checkNotNullParameter(periodList, "periodList");
        if (periodList.size() > 1) {
            CollectionsKt.sortWith(periodList, new c());
        }
        ListIterator<Period> listIterator = periodList.listIterator();
        while (listIterator.hasNext()) {
            Period next = listIterator.next();
            if (next.getCloseStatus() == PeriodCloseStatus.PREDICT) {
                if (!listIterator.hasNext()) {
                    return;
                } else {
                    next = listIterator.next();
                }
            }
            while (true) {
                if (listIterator.hasNext()) {
                    Period next2 = listIterator.next();
                    if (!g(next, next2)) {
                        listIterator.previous();
                        break;
                    }
                    next.i(next2.getEndDate());
                    next.j(RangesKt.coerceAtLeast(next.getModifiedTime(), next2.getModifiedTime()));
                    next.k(next2.getCloseStatus());
                    listIterator.remove();
                }
            }
        }
    }

    public final void i(@NotNull List<Period> periodList, int defaultPeriodDays) {
        Intrinsics.checkNotNullParameter(periodList, "periodList");
        d(periodList);
        e(periodList);
        h(periodList);
        b(periodList, defaultPeriodDays);
    }

    public final int j(@Nullable PeriodCloseStatus closeStatus) {
        return closeStatus != null ? closeStatus.getStatus() : PeriodCloseStatus.OPENING.getStatus();
    }

    @Nullable
    public final PeriodCloseStatus k(int stopType) {
        PeriodCloseStatus periodCloseStatus = PeriodCloseStatus.MANUAL_CLOSE;
        if (stopType == periodCloseStatus.getStatus()) {
            return periodCloseStatus;
        }
        PeriodCloseStatus periodCloseStatus2 = PeriodCloseStatus.AUTO_CLOSE;
        if (stopType == periodCloseStatus2.getStatus()) {
            return periodCloseStatus2;
        }
        PeriodCloseStatus periodCloseStatus3 = PeriodCloseStatus.OPENING;
        if (stopType == periodCloseStatus3.getStatus()) {
            return periodCloseStatus3;
        }
        return null;
    }

    @NotNull
    public final List<Period> l(@NotNull List<MenstrualCycle> periodDbList) {
        Intrinsics.checkNotNullParameter(periodDbList, "periodDbList");
        ArrayList arrayList = new ArrayList();
        for (MenstrualCycle menstrualCycle : periodDbList) {
            arrayList.add(new Period(menstrualCycle.getStartTimestamp(), menstrualCycle.getEndTimestamp(), menstrualCycle.getUpdateTimestamp(), k(menstrualCycle.getStopType()), menstrualCycle.getDataClient()));
        }
        return arrayList;
    }

    @NotNull
    public final List<SportHealthData> m(@NotNull List<Period> periodList, @NotNull String inDataClient) {
        Intrinsics.checkNotNullParameter(periodList, "periodList");
        Intrinsics.checkNotNullParameter(inDataClient, "inDataClient");
        ArrayList arrayList = new ArrayList();
        ArrayList<Period> arrayList2 = new ArrayList();
        for (Object obj : periodList) {
            if (((Period) obj).getCloseStatus() != PeriodCloseStatus.PREDICT) {
                arrayList2.add(obj);
            }
        }
        for (Period period : arrayList2) {
            MenstrualCycle menstrualCycle = new MenstrualCycle();
            String ssoid = bm.a().getSsoid();
            Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
            menstrualCycle.setSsoid(ssoid);
            menstrualCycle.setStartTimestamp(period.getStartDate());
            menstrualCycle.setEndTimestamp(period.getEndDate());
            menstrualCycle.setDataClient(inDataClient);
            menstrualCycle.setUpdateTimestamp(period.getModifiedTime());
            menstrualCycle.setStopType(j(period.getCloseStatus()));
            arrayList.add(menstrualCycle);
        }
        return arrayList;
    }
}
