package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.health.insight.HRV;
import com.heytap.health.health.insight.ModuleType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J)\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0019\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0011R$\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b\u001c\u0010\u000e\"\u0004\b\u001d\u0010\u001eR$\u0010&\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010,\u001a\u00020'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010(\u001a\u0004\b \u0010)\"\u0004\b*\u0010+R\"\u0010/\u001a\u00020'8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010(\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u00101\u001a\u0004\b6\u00103\"\u0004\b7\u00105R\"\u0010<\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00108\u001a\u0004\b9\u0010\u0011\"\u0004\b:\u0010;R\"\u0010?\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00108\u001a\u0004\b=\u0010\u0011\"\u0004\b>\u0010;¨\u0006@"}, d2 = {"Lcom/oplus/aiunit/vision/ni9;", "Lcom/oplus/aiunit/vision/r51;", "<init>", "()V", "Lcom/oplus/aiunit/vision/srg;", "monthDateRange", "weekDateRange", "Lcom/oplus/aiunit/vision/fj9;", "monthRangeStat", "weekRangeStat", "Lcom/oplus/aiunit/vision/z2b;", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/srg;Lcom/oplus/aiunit/vision/srg;Lcom/oplus/aiunit/vision/fj9;Lcom/oplus/aiunit/vision/fj9;)Lcom/oplus/aiunit/vision/z2b;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/z2b;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "g", "hrvRangeStat", "", "validDays", "isWeek", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/oplus/aiunit/vision/fj9;IZ)Z", "n", "o", "Lcom/oplus/aiunit/vision/z2b;", "f", "r", "(Lcom/oplus/aiunit/vision/z2b;)V", "finalVisibleType", "b", "Lcom/oplus/aiunit/vision/srg;", "c", "()Lcom/oplus/aiunit/vision/srg;", "q", "(Lcom/oplus/aiunit/vision/srg;)V", "finalDateRange", "", "Ljava/lang/String;", "()Ljava/lang/String;", "setDeviceTitle", "(Ljava/lang/String;)V", "deviceTitle", "d", "setDeviceContent", "deviceContent", "e", "Lcom/oplus/aiunit/vision/fj9;", "j", "()Lcom/oplus/aiunit/vision/fj9;", "setMonthRangeStat", "(Lcom/oplus/aiunit/vision/fj9;)V", CmcdData.STREAM_TYPE_LIVE, "setWeekRangeStat", "Z", "k", "setWeekIncrease", "(Z)V", "weekIncrease", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "setMonthIncrease", "monthIncrease", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvContentLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvContentLogic.kt\ncom/heytap/health/insight/singledimen/hrv/HrvContentLogic\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n774#2:119\n865#2,2:120\n774#2:122\n865#2,2:123\n*S KotlinDebug\n*F\n+ 1 HrvContentLogic.kt\ncom/heytap/health/insight/singledimen/hrv/HrvContentLogic\n*L\n68#1:119\n68#1:120,2\n71#1:122\n71#1:123,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ni9 implements r51 {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public z2b finalVisibleType;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public RelativeDateRange finalDateRange;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public String deviceTitle = "";

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public String deviceContent = "";

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public HrvDateRangeStat monthRangeStat;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public HrvDateRangeStat weekRangeStat;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean weekIncrease;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean monthIncrease;

    @Override // com.oplus.aiunit.vision.r51
    public boolean a() {
        return getFinalVisibleType() == HRV.HRV_MONTH;
    }

    @Override // com.oplus.aiunit.vision.r51
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getDeviceTitle() {
        return this.deviceTitle;
    }

    @Override // com.oplus.aiunit.vision.r51
    @Nullable
    /* renamed from: c, reason: from getter */
    public RelativeDateRange getFinalDateRange() {
        return this.finalDateRange;
    }

    @Override // com.oplus.aiunit.vision.r51
    @NotNull
    /* renamed from: d, reason: from getter */
    public String getDeviceContent() {
        return this.deviceContent;
    }

    @Override // com.oplus.aiunit.vision.r51
    @NotNull
    public p88 e() {
        return super.e();
    }

    @Override // com.oplus.aiunit.vision.r51
    @Nullable
    /* renamed from: f, reason: from getter */
    public z2b getFinalVisibleType() {
        return this.finalVisibleType;
    }

    @Override // com.oplus.aiunit.vision.r51
    public boolean g() {
        return getFinalVisibleType() == HRV.HRV_WEEK;
    }

    @Nullable
    public z2b h() {
        ArrayList arrayList = new ArrayList();
        if (n()) {
            arrayList.add(HRV.HRV_MONTH);
        }
        if (o()) {
            arrayList.add(HRV.HRV_WEEK);
        }
        r(e().f(ModuleType.HRV, arrayList));
        return getFinalVisibleType();
    }

    /* renamed from: i, reason: from getter */
    public final boolean getMonthIncrease() {
        return this.monthIncrease;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final HrvDateRangeStat getMonthRangeStat() {
        return this.monthRangeStat;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getWeekIncrease() {
        return this.weekIncrease;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final HrvDateRangeStat getWeekRangeStat() {
        return this.weekRangeStat;
    }

    public final boolean m(HrvDateRangeStat hrvRangeStat, int validDays, boolean isWeek) {
        if (hrvRangeStat == null) {
            return false;
        }
        List<HrvStat> listA = hrvRangeStat.a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((HrvStat) obj).getAvgStress() > 0) {
                arrayList.add(obj);
            }
        }
        List<HrvStat> listC = hrvRangeStat.c();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listC) {
            if (((HrvStat) obj2).getAvgStress() > 0) {
                arrayList2.add(obj2);
            }
        }
        boolean z = arrayList.size() >= validDays && arrayList2.size() >= validDays;
        int avgStress = arrayList.size() >= 2 ? ((HrvStat) CollectionsKt.last((List) arrayList)).getAvgStress() - ((HrvStat) arrayList.get(arrayList.size() - 2)).getAvgStress() : 0;
        boolean z2 = hrvRangeStat.getBeforeAvgStat().getAvgStress() != 0 && ((hrvRangeStat.getCurAvgStat().getAvgStress() - hrvRangeStat.getBeforeAvgStat().getAvgStress()) * 100) / hrvRangeStat.getBeforeAvgStat().getAvgStress() <= -20 && hrvRangeStat.getCurAvgStat().getAvgStress() < 50;
        boolean z3 = hrvRangeStat.getBeforeAvgStat().getAvgStress() != 0 && ((hrvRangeStat.getCurAvgStat().getAvgStress() - hrvRangeStat.getBeforeAvgStat().getAvgStress()) * 100) / hrvRangeStat.getBeforeAvgStat().getAvgStress() >= 20 && hrvRangeStat.getCurAvgStat().getAvgStress() >= 50;
        if (isWeek) {
            this.weekIncrease = z3;
        } else {
            this.monthIncrease = z3;
        }
        return (z && z2 && avgStress < 0) || (z && z3 && avgStress > 0);
    }

    public final boolean n() {
        return m(this.monthRangeStat, 20, false);
    }

    public final boolean o() {
        return m(this.weekRangeStat, 4, true);
    }

    @Nullable
    public final z2b p(@NotNull RelativeDateRange monthDateRange, @NotNull RelativeDateRange weekDateRange, @Nullable HrvDateRangeStat monthRangeStat, @Nullable HrvDateRangeStat weekRangeStat) {
        Intrinsics.checkNotNullParameter(monthDateRange, "monthDateRange");
        Intrinsics.checkNotNullParameter(weekDateRange, "weekDateRange");
        this.monthRangeStat = monthRangeStat;
        this.weekRangeStat = weekRangeStat;
        r(h());
        if (!a()) {
            monthDateRange = g() ? weekDateRange : null;
        }
        q(monthDateRange);
        return getFinalVisibleType();
    }

    public void q(@Nullable RelativeDateRange relativeDateRange) {
        this.finalDateRange = relativeDateRange;
    }

    public void r(@Nullable z2b z2bVar) {
        this.finalVisibleType = z2bVar;
    }
}
