package com.oplus.aiunit.vision;

import android.content.res.Resources;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.record.details.widget.SegmentTableColumnType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R.\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010&\u001a\u0004\b\u001b\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/oplus/aiunit/vision/ryh;", "", "Lcom/heytap/sports/record/details/widget/SegmentTableColumnType;", "columnType", "", "isBest", "", "value", "Lkotlin/Function1;", "Landroid/content/res/Resources;", "", "text", "<init>", "(Lcom/heytap/sports/record/details/widget/SegmentTableColumnType;ZDLkotlin/jvm/functions/Function1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/record/details/widget/SegmentTableColumnType;", "()Lcom/heytap/sports/record/details/widget/SegmentTableColumnType;", "setColumnType", "(Lcom/heytap/sports/record/details/widget/SegmentTableColumnType;)V", "b", "Z", "d", "()Z", "setBest", "(Z)V", "c", "D", "()D", "f", "(D)V", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "e", "(Lkotlin/jvm/functions/Function1;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.ryh, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SegmentItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public SegmentTableColumnType columnType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public boolean isBest;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public double value;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public Function1<? super Resources, String> text;

    public SegmentItem(@NotNull SegmentTableColumnType columnType, boolean z, double d, @NotNull Function1<? super Resources, String> text) {
        Intrinsics.checkNotNullParameter(columnType, "columnType");
        Intrinsics.checkNotNullParameter(text, "text");
        this.columnType = columnType;
        this.isBest = z;
        this.value = d;
        this.text = text;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SegmentTableColumnType getColumnType() {
        return this.columnType;
    }

    @NotNull
    public final Function1<Resources, String> b() {
        return this.text;
    }

    /* renamed from: c, reason: from getter */
    public final double getValue() {
        return this.value;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsBest() {
        return this.isBest;
    }

    public final void e(@NotNull Function1<? super Resources, String> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.text = function1;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SegmentItem)) {
            return false;
        }
        SegmentItem segmentItem = (SegmentItem) other;
        return this.columnType == segmentItem.columnType && this.isBest == segmentItem.isBest && Double.compare(this.value, segmentItem.value) == 0 && Intrinsics.areEqual(this.text, segmentItem.text);
    }

    public final void f(double d) {
        this.value = d;
    }

    public int hashCode() {
        return (((((this.columnType.hashCode() * 31) + Boolean.hashCode(this.isBest)) * 31) + Double.hashCode(this.value)) * 31) + this.text.hashCode();
    }

    @NotNull
    public String toString() {
        return "SegmentItem(columnType=" + this.columnType + ", isBest=" + this.isBest + ", value=" + this.value + ", text=" + this.text + ")";
    }

    public /* synthetic */ SegmentItem(SegmentTableColumnType segmentTableColumnType, boolean z, double d, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(segmentTableColumnType, (i & 2) != 0 ? false : z, (i & 4) != 0 ? AudioStats.AUDIO_AMPLITUDE_NONE : d, function1);
    }
}
