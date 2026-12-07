package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b3\b\u0087\b\u0018\u00002\u00020\u0001B¡\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010'\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010'\u001a\u0004\b0\u0010)\"\u0004\b1\u0010+R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010!\u001a\u0004\b3\u0010#\"\u0004\b4\u0010%R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b/\u00107\"\u0004\b8\u00109R\"\u0010\f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010!\u001a\u0004\b:\u0010#\"\u0004\b;\u0010%R.\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b(\u0010A\u001a\u0004\b5\u0010BR0\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010<\u001a\u0004\b,\u0010>\"\u0004\bC\u0010@R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010I\u001a\u0004\b2\u0010J\"\u0004\bK\u0010L¨\u0006M"}, d2 = {"Lcom/oplus/aiunit/vision/a53;", "", "", "lineColor", "", "lineWidthDp", "pointRadiusDp", "pointBorderWidthDp", "pointBorderColor", "", "Lcom/oplus/aiunit/vision/d53;", "data", "lineBreakInterval", "Lkotlin/Pair;", "minMax", "Lkotlin/Function1;", "", "labelFormat", "dashIntervalsDp", "", "useBezierCurve", "labelColor", "<init>", "(JFFFJLjava/util/List;JLkotlin/Pair;Lkotlin/jvm/functions/Function1;Lkotlin/Pair;ZLjava/lang/Long;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", CmcdData.STREAMING_FORMAT_HLS, "()J", "setLineColor", "(J)V", "b", UserInfo.SEX_FEMALE, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()F", "setLineWidthDp", "(F)V", "c", CmcdData.OBJECT_TYPE_MANIFEST, "setPointRadiusDp", "d", CmcdData.STREAM_TYPE_LIVE, "setPointBorderWidthDp", "e", "k", "setPointBorderColor", "f", "Ljava/util/List;", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "g", "setLineBreakInterval", "Lkotlin/Pair;", "j", "()Lkotlin/Pair;", "setMinMax", "(Lkotlin/Pair;)V", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "setDashIntervalsDp", "Z", "n", "()Z", "setUseBezierCurve", "(Z)V", "Ljava/lang/Long;", "()Ljava/lang/Long;", "setLabelColor", "(Ljava/lang/Long;)V", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChartCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChartCompose.kt\ncom/heytap/sporthealth/blib/compose/chart/ChartDrawableData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1394:1\n1869#2,2:1395\n*S KotlinDebug\n*F\n+ 1 ChartCompose.kt\ncom/heytap/sporthealth/blib/compose/chart/ChartDrawableData\n*L\n124#1:1395,2\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.a53, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ChartDrawableData {
    public static final int m = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public long lineColor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public float lineWidthDp;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public float pointRadiusDp;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public float pointBorderWidthDp;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public long pointBorderColor;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public List<ChartXY> data;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public long lineBreakInterval;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public Pair<Float, Float> minMax;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Float, String> labelFormat;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public Pair<Float, Float> dashIntervalsDp;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public boolean useBezierCurve;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public Long labelColor;

    /* JADX WARN: Multi-variable type inference failed */
    public ChartDrawableData(long j, float f, float f2, float f3, long j2, @NotNull List<ChartXY> data, long j3, @NotNull Pair<Float, Float> minMax, @NotNull Function1<? super Float, String> labelFormat, @Nullable Pair<Float, Float> pair, boolean z, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(minMax, "minMax");
        Intrinsics.checkNotNullParameter(labelFormat, "labelFormat");
        this.lineColor = j;
        this.lineWidthDp = f;
        this.pointRadiusDp = f2;
        this.pointBorderWidthDp = f3;
        this.pointBorderColor = j2;
        this.data = data;
        this.lineBreakInterval = j3;
        this.minMax = minMax;
        this.labelFormat = labelFormat;
        this.dashIntervalsDp = pair;
        this.useBezierCurve = z;
        this.labelColor = l;
    }

    public static final String b(float f) {
        return String.valueOf((int) f);
    }

    @Nullable
    public final Pair<Float, Float> c() {
        return this.dashIntervalsDp;
    }

    @NotNull
    public final List<ChartXY> d() {
        return this.data;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final Long getLabelColor() {
        return this.labelColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChartDrawableData)) {
            return false;
        }
        ChartDrawableData chartDrawableData = (ChartDrawableData) other;
        return this.lineColor == chartDrawableData.lineColor && Float.compare(this.lineWidthDp, chartDrawableData.lineWidthDp) == 0 && Float.compare(this.pointRadiusDp, chartDrawableData.pointRadiusDp) == 0 && Float.compare(this.pointBorderWidthDp, chartDrawableData.pointBorderWidthDp) == 0 && this.pointBorderColor == chartDrawableData.pointBorderColor && Intrinsics.areEqual(this.data, chartDrawableData.data) && this.lineBreakInterval == chartDrawableData.lineBreakInterval && Intrinsics.areEqual(this.minMax, chartDrawableData.minMax) && Intrinsics.areEqual(this.labelFormat, chartDrawableData.labelFormat) && Intrinsics.areEqual(this.dashIntervalsDp, chartDrawableData.dashIntervalsDp) && this.useBezierCurve == chartDrawableData.useBezierCurve && Intrinsics.areEqual(this.labelColor, chartDrawableData.labelColor);
    }

    @NotNull
    public final Function1<Float, String> f() {
        return this.labelFormat;
    }

    /* renamed from: g, reason: from getter */
    public final long getLineBreakInterval() {
        return this.lineBreakInterval;
    }

    /* renamed from: h, reason: from getter */
    public final long getLineColor() {
        return this.lineColor;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((Long.hashCode(this.lineColor) * 31) + Float.hashCode(this.lineWidthDp)) * 31) + Float.hashCode(this.pointRadiusDp)) * 31) + Float.hashCode(this.pointBorderWidthDp)) * 31) + Long.hashCode(this.pointBorderColor)) * 31) + this.data.hashCode()) * 31) + Long.hashCode(this.lineBreakInterval)) * 31) + this.minMax.hashCode()) * 31) + this.labelFormat.hashCode()) * 31;
        Pair<Float, Float> pair = this.dashIntervalsDp;
        int iHashCode2 = (((iHashCode + (pair == null ? 0 : pair.hashCode())) * 31) + Boolean.hashCode(this.useBezierCurve)) * 31;
        Long l = this.labelColor;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final float getLineWidthDp() {
        return this.lineWidthDp;
    }

    @NotNull
    public final Pair<Float, Float> j() {
        return this.minMax;
    }

    /* renamed from: k, reason: from getter */
    public final long getPointBorderColor() {
        return this.pointBorderColor;
    }

    /* renamed from: l, reason: from getter */
    public final float getPointBorderWidthDp() {
        return this.pointBorderWidthDp;
    }

    /* renamed from: m, reason: from getter */
    public final float getPointRadiusDp() {
        return this.pointRadiusDp;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getUseBezierCurve() {
        return this.useBezierCurve;
    }

    @NotNull
    public String toString() {
        return "ChartDrawableData(lineColor=" + this.lineColor + ", lineWidthDp=" + this.lineWidthDp + ", pointRadiusDp=" + this.pointRadiusDp + ", pointBorderWidthDp=" + this.pointBorderWidthDp + ", pointBorderColor=" + this.pointBorderColor + ", data=" + this.data + ", lineBreakInterval=" + this.lineBreakInterval + ", minMax=" + this.minMax + ", labelFormat=" + this.labelFormat + ", dashIntervalsDp=" + this.dashIntervalsDp + ", useBezierCurve=" + this.useBezierCurve + ", labelColor=" + this.labelColor + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ChartDrawableData(long j, float f, float f2, float f3, long j2, List list, long j3, Pair pair, Function1 function1, Pair pair2, boolean z, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Pair pair3;
        Pair pair4;
        long j4 = (i & 64) != 0 ? 0L : j3;
        if ((i & 128) != 0) {
            if (list.isEmpty()) {
                pair4 = TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(100.0f));
            } else {
                Iterator it = list.iterator();
                float f4 = Float.MAX_VALUE;
                float f5 = -3.4028235E38f;
                while (it.hasNext()) {
                    Float y = ((ChartXY) it.next()).getY();
                    if (y != null) {
                        float fFloatValue = y.floatValue();
                        f5 = fFloatValue > f5 ? fFloatValue : f5;
                        if (fFloatValue < f4) {
                            f4 = fFloatValue;
                        }
                    }
                }
                float f6 = 0.1f * f5;
                float f7 = f4 - f6;
                float f8 = 10;
                float fFloor = f7 % f8 < 0.001f ? ((int) r3) * 10.0f : ((float) Math.floor(f7 / f8)) * f8;
                float f9 = f5 + f6;
                pair4 = TuplesKt.to(Float.valueOf(fFloor >= 0.0f ? fFloor : 0.0f), Float.valueOf(f9 % f8 < 0.001f ? ((int) r4) * 10.0f : ((float) Math.ceil(f9 / f8)) * f8));
            }
            pair3 = pair4;
        } else {
            pair3 = pair;
        }
        this(j, f, f2, f3, j2, list, j4, pair3, (i & 256) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.z43
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChartDrawableData.b(((Float) obj).floatValue());
            }
        } : function1, (i & 512) != 0 ? null : pair2, (i & 1024) != 0 ? true : z, (i & 2048) != 0 ? null : l);
    }
}
