package com.oplus.aiunit.vision;

import android.text.format.DateUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.health.insight.HeartRate;
import com.heytap.health.health.insight.ModuleType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0016B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\u00020\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u001eR$\u0010$\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b \u0010\u0015\"\u0004\b\"\u0010#R$\u0010*\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00105\u001a\u00020+8V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010-\u001a\u0004\b3\u0010/\"\u0004\b4\u00101¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/uh9;", "Lcom/oplus/aiunit/vision/ph9;", "Lcom/oplus/aiunit/vision/srg;", "monthDateRange", "weekDateRange", "", "Lcom/oplus/aiunit/vision/q49;", "last2MonthDataList", "<init>", "(Lcom/oplus/aiunit/vision/srg;Lcom/oplus/aiunit/vision/srg;Ljava/util/List;)V", "", "x", "()I", "Lcom/oplus/aiunit/vision/qh9;", "rangeStat", "", "y", "(Lcom/oplus/aiunit/vision/qh9;)Z", "z", "Lcom/oplus/aiunit/vision/z2b;", "w", "()Lcom/oplus/aiunit/vision/z2b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "g", "", CmcdData.OBJECT_TYPE_MANIFEST, "()Ljava/lang/CharSequence;", "statList", "j", "(Ljava/util/List;)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "f", "Lcom/oplus/aiunit/vision/z2b;", "B", "(Lcom/oplus/aiunit/vision/z2b;)V", "finalVisibleType", "Lcom/oplus/aiunit/vision/srg;", "c", "()Lcom/oplus/aiunit/vision/srg;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/oplus/aiunit/vision/srg;)V", "finalDateRange", "", CmcdData.STREAMING_FORMAT_HLS, "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setDeviceTitle", "(Ljava/lang/String;)V", "deviceTitle", "d", "setDeviceContent", "deviceContent", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrSleepContentLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrSleepContentLogic.kt\ncom/heytap/health/insight/singledimen/heartrate/HrSleepContentLogic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,164:1\n774#2:165\n865#2,2:166\n774#2:168\n865#2,2:169\n774#2:171\n865#2,2:172\n774#2:174\n865#2,2:175\n1#3:177\n*S KotlinDebug\n*F\n+ 1 HrSleepContentLogic.kt\ncom/heytap/health/insight/singledimen/heartrate/HrSleepContentLogic\n*L\n83#1:165\n83#1:166,2\n115#1:168\n115#1:169,2\n157#1:171\n157#1:172,2\n161#1:174\n161#1:175,2\n*E\n"})
/* loaded from: classes10.dex */
public final class uh9 extends ph9 {
    public static final int k = 8;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public z2b finalVisibleType;

    /* renamed from: g, reason: from kotlin metadata */
    @Nullable
    public RelativeDateRange finalDateRange;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public String deviceTitle;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public String deviceContent;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uh9(@NotNull RelativeDateRange monthDateRange, @NotNull RelativeDateRange weekDateRange, @NotNull List<? extends q49> last2MonthDataList) {
        super(monthDateRange, weekDateRange, last2MonthDataList);
        Intrinsics.checkNotNullParameter(monthDateRange, "monthDateRange");
        Intrinsics.checkNotNullParameter(weekDateRange, "weekDateRange");
        Intrinsics.checkNotNullParameter(last2MonthDataList, "last2MonthDataList");
        this.deviceTitle = "";
        this.deviceContent = "";
    }

    private final int x() {
        return k().e().getAvgHeartRate() - k().g().getAvgHeartRate();
    }

    private final boolean y(HrDateRangeStat rangeStat) {
        HeartRateStat beforeStat = rangeStat.getBeforeStat();
        HeartRateStat afterStat = rangeStat.getAfterStat();
        List<q49> listC = rangeStat.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (((q49) obj).a() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() < 2) {
            return false;
        }
        q49 q49Var = (q49) CollectionsKt.last((List) listC);
        boolean z = beforeStat.getTotalValidDays() >= 20 && afterStat.getTotalValidDays() >= 20;
        boolean z2 = ((double) (afterStat.getAvgHeartRate() - beforeStat.getAvgHeartRate())) >= ((double) beforeStat.getAvgHeartRate()) * 0.2d && q49Var.a() > 0 && v(q49Var.o()) && q49Var.a() > ((q49) arrayList.get(CollectionsKt.getLastIndex(arrayList) - 1)).a();
        boolean z3 = ((double) (beforeStat.getAvgHeartRate() - afterStat.getAvgHeartRate())) >= ((double) beforeStat.getAvgHeartRate()) * 0.2d && q49Var.a() > 0 && v(q49Var.o()) && q49Var.a() < ((q49) arrayList.get(CollectionsKt.getLastIndex(arrayList) - 1)).a();
        f2b.o("HrSleepContentLogic", "needShowMonth validCondition=" + z + ", increaseCondition=" + z2 + ", decreaseCondition=" + z3);
        return z && (z2 || z3);
    }

    private final boolean z(HrDateRangeStat rangeStat) {
        HeartRateStat beforeStat = rangeStat.getBeforeStat();
        HeartRateStat afterStat = rangeStat.getAfterStat();
        List<q49> listC = rangeStat.c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (((q49) obj).a() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() < 2) {
            return false;
        }
        q49 q49Var = (q49) CollectionsKt.last((List) listC);
        boolean z = beforeStat.getTotalValidDays() >= 4 && afterStat.getTotalValidDays() >= 4;
        boolean z2 = ((double) (afterStat.getAvgHeartRate() - beforeStat.getAvgHeartRate())) >= ((double) beforeStat.getAvgHeartRate()) * 0.2d && q49Var.a() > 0 && DateUtils.isToday(q49Var.o()) && q49Var.a() > ((q49) arrayList.get(CollectionsKt.getLastIndex(arrayList) - 1)).a();
        boolean z3 = ((double) (beforeStat.getAvgHeartRate() - afterStat.getAvgHeartRate())) >= ((double) beforeStat.getAvgHeartRate()) * 0.2d && q49Var.a() > 0 && DateUtils.isToday(q49Var.o()) && q49Var.a() < ((q49) arrayList.get(CollectionsKt.getLastIndex(arrayList) - 1)).a();
        f2b.o("HrSleepContentLogic", "needShowWeek validCondition=" + z + ", increaseCondition=" + z2 + ", decreaseCondition=" + z3);
        return z && (z2 || z3);
    }

    public void A(@Nullable RelativeDateRange relativeDateRange) {
        this.finalDateRange = relativeDateRange;
    }

    public void B(@Nullable z2b z2bVar) {
        this.finalVisibleType = z2bVar;
    }

    @Override // com.oplus.aiunit.vision.r51
    public boolean a() {
        return getFinalVisibleType() == HeartRate.HR_SLEEP_BASE_MONTH;
    }

    @Override // com.oplus.aiunit.vision.r51
    @NotNull
    /* renamed from: b */
    public String getDeviceTitle() {
        String strD;
        return (getFinalVisibleType() == null || (strD = o().d(x())) == null) ? "" : strD;
    }

    @Override // com.oplus.aiunit.vision.r51
    @Nullable
    /* renamed from: c, reason: from getter */
    public RelativeDateRange getFinalDateRange() {
        return this.finalDateRange;
    }

    @Override // com.oplus.aiunit.vision.r51
    @NotNull
    /* renamed from: d */
    public String getDeviceContent() {
        if (getFinalVisibleType() != null) {
            int iX = x();
            String strC = a() ? o().c(iX, true) : g() ? o().c(iX, false) : "";
            if (strC != null) {
                return strC;
            }
        }
        return "";
    }

    @Override // com.oplus.aiunit.vision.r51
    @Nullable
    /* renamed from: f, reason: from getter */
    public z2b getFinalVisibleType() {
        return this.finalVisibleType;
    }

    @Override // com.oplus.aiunit.vision.r51
    public boolean g() {
        return getFinalVisibleType() == HeartRate.HR_SLEEP_BASE_WEEK;
    }

    @Override // com.oplus.aiunit.vision.ph9
    public int i(@NotNull List<? extends q49> statList) {
        Intrinsics.checkNotNullParameter(statList, "statList");
        List<? extends q49> list = statList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((q49) obj).a() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        Iterator<T> it = list.iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += ((q49) it.next()).a();
        }
        return iA / RangesKt.coerceAtLeast(size, 1);
    }

    @Override // com.oplus.aiunit.vision.ph9
    public int j(@NotNull List<? extends q49> statList) {
        Intrinsics.checkNotNullParameter(statList, "statList");
        ArrayList arrayList = new ArrayList();
        for (Object obj : statList) {
            if (((q49) obj).a() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    @Override // com.oplus.aiunit.vision.ph9
    @NotNull
    public CharSequence m() {
        int avgHeartRate = k().g().getAvgHeartRate() - k().e().getAvgHeartRate();
        if (avgHeartRate < 0) {
            String string = w0h.d().getString(com.heytap.health.heartrate.R$string.health_heart_rate_sleep_avg_increase, Integer.valueOf(Math.abs(avgHeartRate)));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return w0h.a(string, n());
        }
        String string2 = w0h.d().getString(com.heytap.health.heartrate.R$string.health_heart_rate_sleep_avg_descrease, Integer.valueOf(Math.abs(avgHeartRate)));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return w0h.a(string2, l());
    }

    @Nullable
    public z2b w() {
        ArrayList arrayList = new ArrayList();
        if (y(getMonthRangeStat())) {
            arrayList.add(HeartRate.HR_SLEEP_BASE_MONTH);
        }
        if (z(getWeekRangeStat())) {
            arrayList.add(HeartRate.HR_SLEEP_BASE_WEEK);
        }
        B(e().f(ModuleType.HEART_RATE, arrayList));
        A(a() ? getMonthDateRange() : g() ? getWeekDateRange() : null);
        return getFinalVisibleType();
    }
}
