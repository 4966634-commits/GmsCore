package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001e\u0010\u0019R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001f\u0010\u0019¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/mv;", "", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "hrList", "pcList", "Lcom/oplus/aiunit/vision/q5k;", "oriDisList", "oriHrList", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "setHrList", "(Ljava/util/List;)V", "b", "d", "setPcList", "c", "setOriDisList", "setOriHrList", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.mv, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class AdvancedPaceData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public List<? extends TimeStampedData> hrList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public List<? extends TimeStampedData> pcList;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public List<SportChartOriginData> oriDisList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public List<SportChartOriginData> oriHrList;

    public AdvancedPaceData(@NotNull List<? extends TimeStampedData> hrList, @NotNull List<? extends TimeStampedData> pcList, @NotNull List<SportChartOriginData> oriDisList, @NotNull List<SportChartOriginData> oriHrList) {
        Intrinsics.checkNotNullParameter(hrList, "hrList");
        Intrinsics.checkNotNullParameter(pcList, "pcList");
        Intrinsics.checkNotNullParameter(oriDisList, "oriDisList");
        Intrinsics.checkNotNullParameter(oriHrList, "oriHrList");
        this.hrList = hrList;
        this.pcList = pcList;
        this.oriDisList = oriDisList;
        this.oriHrList = oriHrList;
    }

    @NotNull
    public final List<TimeStampedData> a() {
        return this.hrList;
    }

    @NotNull
    public final List<SportChartOriginData> b() {
        return this.oriDisList;
    }

    @NotNull
    public final List<SportChartOriginData> c() {
        return this.oriHrList;
    }

    @NotNull
    public final List<TimeStampedData> d() {
        return this.pcList;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvancedPaceData)) {
            return false;
        }
        AdvancedPaceData advancedPaceData = (AdvancedPaceData) other;
        return Intrinsics.areEqual(this.hrList, advancedPaceData.hrList) && Intrinsics.areEqual(this.pcList, advancedPaceData.pcList) && Intrinsics.areEqual(this.oriDisList, advancedPaceData.oriDisList) && Intrinsics.areEqual(this.oriHrList, advancedPaceData.oriHrList);
    }

    public int hashCode() {
        return (((((this.hrList.hashCode() * 31) + this.pcList.hashCode()) * 31) + this.oriDisList.hashCode()) * 31) + this.oriHrList.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdvancedPaceData(hrList=" + this.hrList + ", pcList=" + this.pcList + ", oriDisList=" + this.oriDisList + ", oriHrList=" + this.oriHrList + ")";
    }
}
