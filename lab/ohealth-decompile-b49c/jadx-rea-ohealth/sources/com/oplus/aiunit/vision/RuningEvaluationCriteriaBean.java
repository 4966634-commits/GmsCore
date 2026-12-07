package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001b\u0010\u001cR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001d\u001a\u0004\b\u0013\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/oplus/aiunit/vision/b9h;", "", "", "", "dataList", "", "colorIndex", "Landroidx/compose/ui/graphics/Color;", "color", "<init>", "(Ljava/util/List;IJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "c", "()Ljava/util/List;", "setDataList", "(Ljava/util/List;)V", "b", "I", "setColorIndex", "(I)V", "J", "()J", "setColor-8_81llA", "(J)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.b9h, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RuningEvaluationCriteriaBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public List<String> dataList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public int colorIndex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public long color;

    public /* synthetic */ RuningEvaluationCriteriaBean(List list, int i, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, i, j);
    }

    /* renamed from: a, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    /* renamed from: b, reason: from getter */
    public final int getColorIndex() {
        return this.colorIndex;
    }

    @NotNull
    public final List<String> c() {
        return this.dataList;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RuningEvaluationCriteriaBean)) {
            return false;
        }
        RuningEvaluationCriteriaBean runingEvaluationCriteriaBean = (RuningEvaluationCriteriaBean) other;
        return Intrinsics.areEqual(this.dataList, runingEvaluationCriteriaBean.dataList) && this.colorIndex == runingEvaluationCriteriaBean.colorIndex && Color.m2060equalsimpl0(this.color, runingEvaluationCriteriaBean.color);
    }

    public int hashCode() {
        return (((this.dataList.hashCode() * 31) + Integer.hashCode(this.colorIndex)) * 31) + Color.m2066hashCodeimpl(this.color);
    }

    @NotNull
    public String toString() {
        return "RuningEvaluationCriteriaBean(dataList=" + this.dataList + ", colorIndex=" + this.colorIndex + ", color=" + Color.m2067toStringimpl(this.color) + ")";
    }

    public RuningEvaluationCriteriaBean(List<String> dataList, int i, long j) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.dataList = dataList;
        this.colorIndex = i;
        this.color = j;
    }
}
