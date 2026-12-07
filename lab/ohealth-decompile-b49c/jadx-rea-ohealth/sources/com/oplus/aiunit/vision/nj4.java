package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.menstrual.data.DateType;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.health.menstrual_period.datahandler.CycleDataHandler;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001aR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001f¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/nj4;", "", "<init>", "()V", "Ljava/time/LocalDate;", "date", "", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "", "isTwoLines", "", "d", "(Ljava/time/LocalDate;Ljava/util/List;Z)Ljava/lang/String;", DBHealthReviewPlan.DESC, "b", "(Ljava/lang/String;Z)Ljava/lang/String;", "c", "(Ljava/time/LocalDate;)Ljava/lang/String;", "curCycle", "nextCycle", "f", "(Lcom/oplus/aiunit/vision/xh4;Lcom/oplus/aiunit/vision/xh4;Ljava/time/LocalDate;)Ljava/lang/String;", "cycle", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/xh4;Ljava/time/LocalDate;)I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "g", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "cycleDataHandler", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCycleDescHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CycleDescHelper.kt\ncom/heytap/health/menstrual_period/datahandler/CycleDescHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,297:1\n774#2:298\n865#2,2:299\n*S KotlinDebug\n*F\n+ 1 CycleDescHelper.kt\ncom/heytap/health/menstrual_period/datahandler/CycleDescHelper\n*L\n86#1:298\n86#1:299,2\n*E\n"})
/* loaded from: classes10.dex */
public final class nj4 {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CycleDataHandler cycleDataHandler = new CycleDataHandler();

    public static /* synthetic */ String e(nj4 nj4Var, LocalDate localDate, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return nj4Var.d(localDate, list, z);
    }

    public final int a(Cycle cycle, LocalDate date) {
        Period period = (Period) CollectionsKt.lastOrNull((List) cycle.e());
        if (period == null) {
            return -1;
        }
        zzd ovulation = cycle.getOvulation();
        LocalDate localDateT = y45.t(period.getEndDate(), 1);
        if (ovulation == null) {
            long jY = y45.y(date);
            Intrinsics.checkNotNull(localDateT);
            if (y45.m(jY, y45.y(localDateT), y45.x(cycle.getEndDate()))) {
                return y45.e(y45.y(localDateT), y45.y(date));
            }
            return -1;
        }
        long jY2 = y45.y(date);
        Intrinsics.checkNotNull(localDateT);
        long jY3 = y45.y(localDateT);
        LocalDate localDateR = y45.r(y45.x(ovulation.getStartDate()), 1);
        Intrinsics.checkNotNullExpressionValue(localDateR, "minusDays(...)");
        if (y45.m(jY2, jY3, y45.y(localDateR))) {
            return y45.e(y45.y(localDateT), y45.y(date));
        }
        return -1;
    }

    public final String b(String desc, boolean isTwoLines) {
        return isTwoLines ? desc : StringsKt.replace$default(desc, "\n", "", false, 4, (Object) null);
    }

    public final String c(LocalDate date) {
        LocalDate localDateN = y45.N(date);
        return y45.l(localDateN) ? y45.H(localDateN) : y45.M(localDateN);
    }

    @NotNull
    public final String d(@Nullable LocalDate date, @Nullable List<Cycle> cycleList, boolean isTwoLines) {
        List<Period> listE;
        f2b.o("CycleDescHelper", "getDayDesc " + date + ", isTwoLines=" + isTwoLines);
        if (date == null) {
            f2b.o("CycleDescHelper", "getDayDesc date == null");
            return w0h.j(com.heytap.health.menstrual_period.R$string.menstrual_null_str);
        }
        if (this.cycleDataHandler.F(cycleList)) {
            return w0h.j(com.heytap.health.menstrual_period.R$string.menstrual_no_cycle_record);
        }
        List<DateType> listS = this.cycleDataHandler.s(date, cycleList);
        Cycle cycleU = this.cycleDataHandler.u(cycleList, date);
        if (cycleU == null) {
            return c(date);
        }
        Period period = null;
        if (listS.contains(DateType.PERIOD) || listS.contains(DateType.PREDICT_PERIOD)) {
            List<Period> listE2 = cycleU.e();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listE2) {
                Period period2 = (Period) obj;
                if (y45.n(date, y45.A(period2.getStartDate(), null, 1, null), y45.A(period2.getEndDate(), null, 1, null))) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                return b(listS.contains(DateType.PERIOD) ? w0h.h(com.heytap.health.menstrual_period.R$plurals.menstrual_period_n_day1, y45.e(((Period) CollectionsKt.first((List) arrayList)).getStartDate(), y45.E(date, null, 1, null))) : w0h.h(com.heytap.health.menstrual_period.R$plurals.menstrual_predict_n_day1, y45.e(((Period) CollectionsKt.first((List) arrayList)).getStartDate(), y45.E(date, null, 1, null))), isTwoLines);
            }
        }
        if (listS.contains(DateType.OVULATION) && cycleU.getOvulation() != null) {
            int i = com.heytap.health.menstrual_period.R$plurals.menstrual_ovulation_n1;
            zzd ovulation = cycleU.getOvulation();
            Intrinsics.checkNotNull(ovulation);
            return b(w0h.h(i, y45.f(y45.A(ovulation.getStartDate(), null, 1, null), date)), isTwoLines);
        }
        int iH = h(cycleU, date);
        if (iH != -1) {
            String strH = (cycleU.getOvulation() != null && iH <= 3) ? w0h.h(com.heytap.health.menstrual_period.R$plurals.menstrual_range_ovualtion2, iH) : w0h.h(com.heytap.health.menstrual_period.R$plurals.health_menstrual_period_follicular_phase_n_day, a(cycleU, date));
            return b(strH, isTwoLines);
        }
        int iG = g(cycleU, date);
        CycleDataHandler cycleDataHandler = this.cycleDataHandler;
        LocalDate localDateT = y45.t(cycleU.getEndDate(), 1);
        Intrinsics.checkNotNullExpressionValue(localDateT, "plusDays(...)");
        Cycle cycleU2 = cycleDataHandler.u(cycleList, localDateT);
        if (cycleU2 != null && (listE = cycleU2.e()) != null) {
            period = (Period) CollectionsKt.firstOrNull((List) listE);
        }
        if (iG != -1 && period != null) {
            return b(iG > 3 ? w0h.h(com.heytap.health.menstrual_period.R$plurals.health_menstrual_period_luteal_phase_n_day, i(cycleU, date)) : period.getCloseStatus() == PeriodCloseStatus.PREDICT ? w0h.h(com.heytap.health.menstrual_period.R$plurals.menstrual_range_predict_period1, iG) : w0h.h(com.heytap.health.menstrual_period.R$plurals.menstrual_range_period1, iG), isTwoLines);
        }
        String strF = f(cycleU, cycleU2, date);
        return strF != null ? b(strF, isTwoLines) : c(date);
    }

    public final String f(Cycle curCycle, Cycle nextCycle, LocalDate date) {
        int iF;
        if (curCycle.e().size() <= 1) {
            return null;
        }
        int i = 0;
        for (Period period : curCycle.e()) {
            int i2 = i + 1;
            if (i >= curCycle.e().size() - 1) {
                break;
            }
            if (y45.n(date, y45.A(period.getEndDate(), null, 1, null), y45.A(curCycle.e().get(i2).getStartDate(), null, 1, null))) {
                iF = y45.f(y45.A(period.getEndDate(), null, 1, null), date);
                break;
            }
            i = i2;
        }
        iF = -1;
        if (iF != -1) {
            return w0h.h(com.heytap.health.menstrual_period.R$plurals.health_menstrual_period_follicular_phase_n_day, iF - 1);
        }
        LocalDate localDateA = y45.A(((Period) CollectionsKt.last((List) curCycle.e())).getEndDate(), null, 1, null);
        if (!date.isAfter(localDateA)) {
            return null;
        }
        int iF2 = y45.f(date, y45.A(curCycle.getEndDate(), null, 1, null));
        if (iF2 <= 3) {
            return (nextCycle == null || !nextCycle.getIsPredict()) ? w0h.h(com.heytap.health.menstrual_period.R$plurals.menstrual_range_period1, iF2) : w0h.h(com.heytap.health.menstrual_period.R$plurals.menstrual_range_predict_period1, iF2);
        }
        return w0h.h(com.heytap.health.menstrual_period.R$plurals.health_menstrual_period_follicular_phase_n_day, y45.f(localDateA, date) - 1);
    }

    public final int g(Cycle cycle, LocalDate date) {
        long endDate = cycle.getEndDate();
        zzd ovulation = cycle.getOvulation();
        if (ovulation == null) {
            return -1;
        }
        long jY = y45.y(date);
        LocalDate localDateT = y45.t(ovulation.getEndDate(), 1);
        Intrinsics.checkNotNullExpressionValue(localDateT, "plusDays(...)");
        if (y45.m(jY, y45.y(localDateT), y45.y(y45.A(endDate, null, 1, null)))) {
            return y45.e(y45.y(date), y45.x(endDate));
        }
        return -1;
    }

    public final int h(Cycle cycle, LocalDate date) {
        Period period = (Period) CollectionsKt.lastOrNull((List) cycle.e());
        if (period == null) {
            return -1;
        }
        zzd ovulation = cycle.getOvulation();
        if (ovulation == null) {
            long jY = y45.y(date);
            LocalDate localDateT = y45.t(period.getEndDate(), 1);
            Intrinsics.checkNotNullExpressionValue(localDateT, "plusDays(...)");
            return y45.m(jY, y45.y(localDateT), y45.x(cycle.getEndDate())) ? 1 : -1;
        }
        long jY2 = y45.y(date);
        LocalDate localDateT2 = y45.t(period.getEndDate(), 1);
        Intrinsics.checkNotNullExpressionValue(localDateT2, "plusDays(...)");
        long jY3 = y45.y(localDateT2);
        LocalDate localDateR = y45.r(y45.x(ovulation.getStartDate()), 1);
        Intrinsics.checkNotNullExpressionValue(localDateR, "minusDays(...)");
        if (y45.m(jY2, jY3, y45.y(localDateR))) {
            return y45.e(y45.y(date), y45.x(ovulation.getStartDate())) - 1;
        }
        return -1;
    }

    public final int i(Cycle cycle, LocalDate date) {
        zzd ovulation = cycle.getOvulation();
        if (ovulation == null) {
            return -1;
        }
        LocalDate localDateT = y45.t(ovulation.getEndDate(), 1);
        long jY = y45.y(date);
        Intrinsics.checkNotNull(localDateT);
        if (y45.m(jY, y45.y(localDateT), y45.x(cycle.getEndDate()))) {
            return y45.e(y45.y(localDateT), y45.y(date));
        }
        return -1;
    }
}
