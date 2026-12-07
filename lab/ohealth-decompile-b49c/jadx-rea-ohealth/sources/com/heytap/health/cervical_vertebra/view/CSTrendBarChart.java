package com.heytap.health.cervical_vertebra.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.cervical_vertebra.view.CSTrendBarChart;
import com.heytap.health.core.widget.charts.utils.AnimatorUtil;
import com.heytap.health.core.widget.charts.utils.UIExtensionKt;
import com.heytap.health.lib_chart.R$color;
import com.heytap.sports.R$string;
import com.oplus.aiunit.vision.ej2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xt7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 H2\u00020\u0001:\u0004x0\u001b=B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"J\u000f\u0010\r\u001a\u00020#H\u0002¢\u0006\u0004\b\r\u0010$J7\u0010)\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001dH\u0002¢\u0006\u0004\b)\u0010*J7\u0010+\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b+\u0010,J=\u00100\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001dH\u0002¢\u0006\u0004\b0\u00101J?\u00104\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u00103\u001a\u0002022\u0006\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\u001dH\u0002¢\u0006\u0004\b4\u00105J/\u0010;\u001a\u0002062\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u001dH\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\tH\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010?\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u001dH\u0002¢\u0006\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010D\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010BR\u0014\u0010E\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010BR\u0016\u0010\u0018\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010FR\u0014\u0010I\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010HR\u0014\u0010M\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010HR\u0014\u0010O\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010HR\u0014\u0010Q\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010HR\u0014\u0010S\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\bR\u0010HR\u0016\u00108\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010BR\u0016\u00109\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010BR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010HR\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010e\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u0014\u0010g\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010dR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u001b\u0010o\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010\"R\u0014\u0010q\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010BR\u0014\u0010t\u001a\u0002028\u0002X\u0082D¢\u0006\u0006\n\u0004\br\u0010sR\u001c\u0010w\u001a\n u*\u0004\u0018\u000102028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010s¨\u0006y"}, d2 = {"Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart$d;", "trendBarData", "j", "(Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart$d;)V", "b", "()V", "", "phaseY", "setPhaseY", "(F)V", "getPhaseY", "()F", "", "()Z", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "g", "(Landroid/graphics/Canvas;FFFF)V", "f", "(FFFFLandroid/graphics/Canvas;)V", "", "Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart$c;", "singleEntryList", "d", "(Landroid/graphics/Canvas;Ljava/util/List;FFF)V", "", "text", "e", "(Landroid/graphics/Canvas;Ljava/lang/String;FFFF)V", "Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart$b;", "chartData", "yMax", "yMin", "chartHeight", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart$b;IIF)Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart$b;", "c", "()I", "k", "(Landroid/graphics/Canvas;F)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "chartLineColor", "rightTextColor", "bottomTextColor", "Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart$d;", CmcdData.OBJECT_TYPE_MANIFEST, UserInfo.SEX_FEMALE, "bottomOffset", "n", "rightOffset", "o", "leftOffset", TtmlNode.TAG_P, "topOffset", "q", "boundary", "r", "chartLineWidth", CmcdData.STREAMING_FORMAT_SS, "t", "Landroid/graphics/Paint;", "u", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Path;", "v", "Landroid/graphics/Path;", "path", "Landroid/graphics/DashPathEffect;", "x", "Landroid/graphics/DashPathEffect;", "mDashPathEffect", "", "y", "[F", "mChartDashLineBuffer", "z", "mChartRightTextBuffer", "Landroid/graphics/RectF;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/graphics/RectF;", "mChartRightTextBufferRectF", "B", "Lkotlin/Lazy;", "getMTexttHeight", "mTexttHeight", "C", "mHourUnit", "D", "Ljava/lang/String;", "mHourUnitStr", "kotlin.jvm.PlatformType", ExifInterface.LONGITUDE_EAST, "mDayUnitStr", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCSTrendBarChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSTrendBarChart.kt\ncom/heytap/health/cervical_vertebra/view/CSTrendBarChart\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,395:1\n1563#2:396\n1634#2,3:397\n1869#2,2:400\n1878#2,3:402\n1563#2:405\n1634#2,3:406\n1869#2:409\n1869#2,2:410\n1870#2:412\n13537#3,3:413\n*S KotlinDebug\n*F\n+ 1 CSTrendBarChart.kt\ncom/heytap/health/cervical_vertebra/view/CSTrendBarChart\n*L\n119#1:396\n119#1:397,3\n126#1:400,2\n209#1:402,3\n271#1:405\n271#1:406,3\n281#1:409\n282#1:410,2\n281#1:412\n377#1:413,3\n*E\n"})
/* loaded from: classes8.dex */
public final class CSTrendBarChart extends View {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final RectF mChartRightTextBufferRectF;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Lazy mTexttHeight;

    /* renamed from: C, reason: from kotlin metadata */
    public final int mHourUnit;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final String mHourUnitStr;

    /* renamed from: E, reason: from kotlin metadata */
    public final String mDayUnitStr;

    /* renamed from: i, reason: from kotlin metadata */
    public final int chartLineColor;

    /* renamed from: j, reason: from kotlin metadata */
    public final int rightTextColor;

    /* renamed from: k, reason: from kotlin metadata */
    public final int bottomTextColor;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public TrendBarData trendBarData;

    /* renamed from: m, reason: from kotlin metadata */
    public final float bottomOffset;

    /* renamed from: n, reason: from kotlin metadata */
    public final float rightOffset;

    /* renamed from: o, reason: from kotlin metadata */
    public final float leftOffset;

    /* renamed from: p, reason: from kotlin metadata */
    public final float topOffset;

    /* renamed from: q, reason: from kotlin metadata */
    public final float boundary;

    /* renamed from: r, reason: from kotlin metadata */
    public final float chartLineWidth;

    /* renamed from: s, reason: from kotlin metadata */
    public int yMax;

    /* renamed from: t, reason: from kotlin metadata */
    public int yMin;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Path path;

    /* renamed from: w, reason: from kotlin metadata */
    public float phaseY;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final DashPathEffect mDashPathEffect;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final float[] mChartDashLineBuffer;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final float[] mChartRightTextBuffer;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart$b;", "", "", "chartTitle", "", "color", "", "Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart$c;", "data", "<init>", "(Ljava/lang/String;ILjava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "I", "c", "Ljava/util/List;", "()Ljava/util/List;", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cervical_vertebra.view.CSTrendBarChart$b, reason: from toString */
    public static final /* data */ class SingleChartData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String chartTitle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int color;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<SingleEntry> data;

        public SingleChartData(@NotNull String chartTitle, int i, @NotNull List<SingleEntry> data) {
            Intrinsics.checkNotNullParameter(chartTitle, "chartTitle");
            Intrinsics.checkNotNullParameter(data, "data");
            this.chartTitle = chartTitle;
            this.color = i;
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getChartTitle() {
            return this.chartTitle;
        }

        /* renamed from: b, reason: from getter */
        public final int getColor() {
            return this.color;
        }

        @NotNull
        public final List<SingleEntry> c() {
            return this.data;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SingleChartData)) {
                return false;
            }
            SingleChartData singleChartData = (SingleChartData) other;
            return Intrinsics.areEqual(this.chartTitle, singleChartData.chartTitle) && this.color == singleChartData.color && Intrinsics.areEqual(this.data, singleChartData.data);
        }

        public int hashCode() {
            return (((this.chartTitle.hashCode() * 31) + Integer.hashCode(this.color)) * 31) + this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "SingleChartData(chartTitle=" + this.chartTitle + ", color=" + this.color + ", data=" + this.data + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart$c;", "", "", "barValue", "", "barColor", "", "barTopStr", "<init>", "(FILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "c", "()F", "b", "I", "Ljava/lang/String;", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cervical_vertebra.view.CSTrendBarChart$c, reason: from toString */
    public static final /* data */ class SingleEntry {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final float barValue;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int barColor;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String barTopStr;

        public SingleEntry(float f, int i, @NotNull String barTopStr) {
            Intrinsics.checkNotNullParameter(barTopStr, "barTopStr");
            this.barValue = f;
            this.barColor = i;
            this.barTopStr = barTopStr;
        }

        /* renamed from: a, reason: from getter */
        public final int getBarColor() {
            return this.barColor;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getBarTopStr() {
            return this.barTopStr;
        }

        /* renamed from: c, reason: from getter */
        public final float getBarValue() {
            return this.barValue;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SingleEntry)) {
                return false;
            }
            SingleEntry singleEntry = (SingleEntry) other;
            return Float.compare(this.barValue, singleEntry.barValue) == 0 && this.barColor == singleEntry.barColor && Intrinsics.areEqual(this.barTopStr, singleEntry.barTopStr);
        }

        public int hashCode() {
            return (((Float.hashCode(this.barValue) * 31) + Integer.hashCode(this.barColor)) * 31) + this.barTopStr.hashCode();
        }

        @NotNull
        public String toString() {
            return "SingleEntry(barValue=" + this.barValue + ", barColor=" + this.barColor + ", barTopStr=" + this.barTopStr + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart$d;", "", "", "Lcom/heytap/health/cervical_vertebra/view/CSTrendBarChart$b;", "chartDataList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.cervical_vertebra.view.CSTrendBarChart$d, reason: from toString */
    public static final /* data */ class TrendBarData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<SingleChartData> chartDataList;

        public TrendBarData(@NotNull List<SingleChartData> chartDataList) {
            Intrinsics.checkNotNullParameter(chartDataList, "chartDataList");
            this.chartDataList = chartDataList;
        }

        @NotNull
        public final List<SingleChartData> a() {
            return this.chartDataList;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TrendBarData) && Intrinsics.areEqual(this.chartDataList, ((TrendBarData) other).chartDataList);
        }

        public int hashCode() {
            return this.chartDataList.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrendBarData(chartDataList=" + this.chartDataList + ")";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSTrendBarChart(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.chartLineColor = getContext().getColor(R$color.lib_core_charts_black_10alpha);
        Context context2 = getContext();
        int i = R$color.lib_core_charts_black_30alpha;
        this.rightTextColor = context2.getColor(i);
        this.bottomTextColor = getContext().getColor(i);
        this.trendBarData = new TrendBarData(CollectionsKt.emptyList());
        this.bottomOffset = UIExtensionKt.getPx(18.0f);
        this.rightOffset = UIExtensionKt.getPx(32.0f);
        this.leftOffset = UIExtensionKt.getPx(0.0f);
        this.topOffset = UIExtensionKt.getPx(10.0f);
        this.boundary = UIExtensionKt.getPx(0.0f);
        this.chartLineWidth = 1.0f;
        this.yMax = 7;
        this.yMin = 1;
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.phaseY = 1.0f;
        this.mDashPathEffect = new DashPathEffect(new float[]{UIExtensionKt.getPx(3.67f), UIExtensionKt.getPx(3.67f)}, 0.0f);
        this.mChartDashLineBuffer = new float[20];
        this.mChartRightTextBuffer = new float[12];
        this.mChartRightTextBufferRectF = new RectF();
        this.mTexttHeight = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sj2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(CSTrendBarChart.i(this.i));
            }
        });
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.mHourUnit = 3600;
        this.mHourUnitStr = "H";
        this.mDayUnitStr = xt7.f(R$string.sports_stat_time_unit_day);
    }

    private final float getMTexttHeight() {
        return ((Number) this.mTexttHeight.getValue()).floatValue();
    }

    public static final float i(CSTrendBarChart cSTrendBarChart) {
        cSTrendBarChart.paint.setTextSize(UIExtensionKt.getPx(10.0f));
        return cSTrendBarChart.paint.getFontMetrics().bottom - cSTrendBarChart.paint.getFontMetrics().top;
    }

    public final void b() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "phaseY", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(466L);
        objectAnimatorOfFloat.start();
    }

    public final int c() {
        int i;
        Iterator<T> it = this.trendBarData.a().iterator();
        float fCoerceAtLeast = 0.0f;
        while (it.hasNext()) {
            for (SingleEntry singleEntry : ((SingleChartData) it.next()).c()) {
                fCoerceAtLeast = RangesKt.coerceAtLeast(singleEntry.getBarValue(), RangesKt.coerceAtLeast(singleEntry.getBarValue(), fCoerceAtLeast));
                if (singleEntry.getBarValue() > 0.0f && ((i = this.yMin) == 0 || i > singleEntry.getBarValue())) {
                    this.yMin = (int) singleEntry.getBarValue();
                }
            }
        }
        return (int) fCoerceAtLeast;
    }

    public final void d(Canvas canvas, List<SingleEntry> singleEntryList, float left, float right, float bottom) {
        boolean z = true;
        float f = 0.0f;
        this.path.reset();
        this.paint.setStyle(Paint.Style.FILL);
        int size = singleEntryList.size();
        float f2 = right - left;
        float f3 = 2;
        float f4 = (f2 - (this.boundary * f3)) / (size * 2);
        float f5 = left + ((f2 - (size * f4)) / f3);
        int i = 0;
        for (Object obj : singleEntryList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SingleEntry singleEntry = (SingleEntry) obj;
            float f6 = f5 + (i * f4);
            float f7 = f6 + f4;
            this.paint.setColor(singleEntry.getBarColor());
            Path path = this.path;
            RectF animatedRectFByPhaseY = AnimatorUtil.INSTANCE.getAnimatedRectFByPhaseY(this.phaseY, f6, bottom - singleEntry.getBarValue(), f7, bottom);
            float px = UIExtensionKt.getPx(1.0f);
            float px2 = UIExtensionKt.getPx(1.0f);
            float px3 = UIExtensionKt.getPx(1.0f);
            float px4 = UIExtensionKt.getPx(1.0f);
            boolean z2 = z;
            float[] fArr = new float[8];
            fArr[0] = px;
            fArr[z2 ? 1 : 0] = px2;
            fArr[2] = px3;
            fArr[3] = px4;
            fArr[4] = f;
            fArr[5] = f;
            fArr[6] = f;
            fArr[7] = f;
            path.addRoundRect(animatedRectFByPhaseY, fArr, Path.Direction.CW);
            canvas.drawPath(this.path, this.paint);
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setStrokeWidth(1.0f);
            this.paint.setTextSize(UIExtensionKt.getPx(10.0f));
            this.paint.setTextAlign(Paint.Align.CENTER);
            this.mChartRightTextBufferRectF.set(f6, (bottom - singleEntry.getBarValue()) + getMTexttHeight(), f7, bottom - singleEntry.getBarValue());
            canvas.drawText(singleEntry.getBarTopStr(), this.mChartRightTextBufferRectF.centerX(), this.mChartRightTextBufferRectF.bottom - this.paint.getFontMetrics().descent, this.paint);
            this.path.reset();
            i = i2;
            z = z2 ? 1 : 0;
            f = 0.0f;
        }
    }

    public final void e(Canvas canvas, String text, float left, float top, float right, float bottom) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.bottomTextColor);
        this.paint.setStrokeWidth(2.0f);
        this.paint.setTextSize(UIExtensionKt.getPx(10.0f));
        this.paint.setTextAlign(Paint.Align.CENTER);
        RectF rectF = new RectF(left, top, right, bottom);
        canvas.drawText(text, rectF.centerX(), bottom - this.paint.getFontMetrics().descent, this.paint);
    }

    public final void f(float right, float left, float bottom, float top, Canvas canvas) {
        this.paint.setStrokeWidth(this.chartLineWidth);
        this.paint.setPathEffect(this.mDashPathEffect);
        this.paint.setColor(this.chartLineColor);
        float f = (right - left) / 3;
        for (int i = 0; i < 4; i++) {
            float[] fArr = this.mChartDashLineBuffer;
            int i2 = i * 4;
            float f2 = (i * f) + left;
            fArr[i2] = f2;
            fArr[i2 + 1] = bottom;
            fArr[i2 + 2] = f2;
            fArr[i2 + 3] = top;
        }
        float[] fArr2 = this.mChartDashLineBuffer;
        fArr2[16] = left;
        float f3 = top + ((bottom - top) / 2);
        fArr2[17] = f3;
        fArr2[18] = right;
        fArr2[19] = f3;
        canvas.drawLines(fArr2, this.paint);
        this.paint.setPathEffect(null);
    }

    public final void g(Canvas canvas, float left, float top, float right, float bottom) {
        f2b.c("CSTrendBarChart", "left:" + left + "top:" + top + "right:" + right + "bottom:" + bottom);
        this.path.reset();
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.chartLineColor);
        this.paint.setStrokeWidth(this.chartLineWidth);
        canvas.drawLine(left, top, right, top, this.paint);
        canvas.drawLine(left, bottom, right, bottom, this.paint);
        this.path.reset();
    }

    public final float getPhaseY() {
        return this.phaseY;
    }

    public final boolean h() {
        return !this.trendBarData.a().isEmpty();
    }

    public final void j(@NotNull TrendBarData trendBarData) {
        Intrinsics.checkNotNullParameter(trendBarData, "trendBarData");
        this.trendBarData = trendBarData;
        invalidate();
        b();
    }

    public final void k(Canvas canvas, float right) {
        float[] fArr;
        String[] strArr;
        int i = this.mHourUnit;
        float f = i * 24.0f;
        float f2 = this.yMax;
        int i2 = 0;
        if (f2 <= i) {
            fArr = new float[]{0.0f, i * 0.5f, i * 1.0f};
        } else {
            float f3 = i * 1.0f;
            if (f2 > i * 2.0f || f3 > f2) {
                float f4 = i * 2.0f;
                if (f2 > i * 3.0f || f4 > f2) {
                    float f5 = i * 3.0f;
                    if (f2 > i * 4.0f || f5 > f2) {
                        float f6 = i * 4.0f;
                        if (f2 > i * 8.0f || f6 > f2) {
                            float f7 = i * 8.0f;
                            if (f2 > i * 12.0f || f7 > f2) {
                                float f8 = i * 12.0f;
                                if (f2 > i * 18.0f || f8 > f2) {
                                    float f9 = i * 18.0f;
                                    if (f2 > i * 24.0f || f9 > f2) {
                                        float fCeil = (float) Math.ceil((f2 * 1.2f) / f);
                                        fArr = new float[]{0.0f, (fCeil / 2) * f, fCeil * f};
                                    } else {
                                        fArr = new float[]{0.0f, i * 12.0f, i * 24.0f};
                                    }
                                } else {
                                    fArr = new float[]{0.0f, i * 9.0f, i * 18.0f};
                                }
                            } else {
                                fArr = new float[]{0.0f, i * 6.0f, i * 12.0f};
                            }
                        } else {
                            fArr = new float[]{0.0f, i * 4.0f, i * 8.0f};
                        }
                    } else {
                        fArr = new float[]{0.0f, i * 2.0f, i * 4.0f};
                    }
                } else {
                    fArr = new float[]{0.0f, i * 1.5f, i * 3.0f};
                }
            } else {
                fArr = new float[]{0.0f, i * 1.0f, i * 2.0f};
            }
        }
        this.yMax = (int) ArraysKt.last(fArr);
        if (fArr[2] > f) {
            strArr = new String[]{ej2.i().format(Float.valueOf(fArr[0] / f)) + this.mDayUnitStr, ej2.i().format(Float.valueOf(fArr[1] / f)) + this.mDayUnitStr, ej2.i().format(Float.valueOf(fArr[2] / f)) + this.mDayUnitStr};
        } else {
            strArr = new String[]{ej2.i().format(Float.valueOf(fArr[0] / this.mHourUnit)) + this.mHourUnitStr, ej2.i().format(Float.valueOf(fArr[1] / this.mHourUnit)) + this.mHourUnitStr, ej2.i().format(Float.valueOf(fArr[2] / this.mHourUnit)) + this.mHourUnitStr};
        }
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setStrokeWidth(2.0f);
        this.paint.setTextAlign(Paint.Align.RIGHT);
        this.paint.setColor(this.rightTextColor);
        this.paint.setTextSize(UIExtensionKt.getPx(10.0f));
        int length = strArr.length;
        int i3 = 0;
        while (i2 < length) {
            String str = strArr[i2];
            int i4 = i3 + 1;
            RectF rectF = this.mChartRightTextBufferRectF;
            float[] fArr2 = this.mChartRightTextBuffer;
            int i5 = i3 * 4;
            rectF.set(fArr2[i5], fArr2[i5 + 1], fArr2[i5 + 2], fArr2[i5 + 3]);
            Paint.FontMetrics fontMetrics = this.paint.getFontMetrics();
            canvas.drawText(str, this.mChartRightTextBufferRectF.right, this.mChartRightTextBufferRectF.centerY() + (Math.abs(fontMetrics.descent + fontMetrics.ascent) / 2), this.paint);
            i2++;
            i3 = i4;
        }
    }

    public final SingleChartData l(SingleChartData chartData, int yMax, int yMin, float chartHeight) {
        String chartTitle = chartData.getChartTitle();
        int color = chartData.getColor();
        List<SingleEntry> listC = chartData.c();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listC, 10));
        for (SingleEntry singleEntry : listC) {
            arrayList.add(new SingleEntry(((singleEntry.getBarValue() - yMin) / (yMax - yMin)) * chartHeight, singleEntry.getBarColor(), singleEntry.getBarTopStr()));
        }
        return new SingleChartData(chartTitle, color, arrayList);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.path.reset();
        float f = this.topOffset;
        float height = getHeight() - this.bottomOffset;
        float f2 = this.leftOffset;
        float width = getWidth() - this.rightOffset;
        if (!h()) {
            return;
        }
        CSTrendBarChart cSTrendBarChart = this;
        cSTrendBarChart.f(width, f2, height, f, canvas);
        float f3 = height;
        cSTrendBarChart.g(canvas, f2, f, cSTrendBarChart.getWidth(), f3);
        cSTrendBarChart.yMax = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(cSTrendBarChart.c(), cSTrendBarChart.c()), 1);
        cSTrendBarChart.k(canvas, cSTrendBarChart.getWidth());
        f2b.o("CSTrendBarChart", "final YMax:" + cSTrendBarChart.yMax + ",YMin:" + cSTrendBarChart.yMin);
        List<SingleChartData> listA = cSTrendBarChart.trendBarData.a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
        Iterator<T> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(cSTrendBarChart.l((SingleChartData) it.next(), cSTrendBarChart.yMax, cSTrendBarChart.yMin, f3 - f));
        }
        float size = (width - f2) / arrayList.size();
        float f4 = f2 + size;
        Iterator it2 = arrayList.iterator();
        float f5 = f2;
        while (true) {
            float f6 = f4;
            if (!it2.hasNext()) {
                return;
            }
            SingleChartData singleChartData = (SingleChartData) it2.next();
            float f7 = f3;
            CSTrendBarChart cSTrendBarChart2 = cSTrendBarChart;
            cSTrendBarChart2.d(canvas, singleChartData.c(), f5, f6, f7);
            f3 = f7;
            cSTrendBarChart = cSTrendBarChart2;
            cSTrendBarChart2.e(canvas, singleChartData.getChartTitle(), f5, f3, f6, cSTrendBarChart.getHeight());
            f4 = f6 + size;
            f5 = f6;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        float[] fArr = this.mChartRightTextBuffer;
        float f = w;
        fArr[8] = f - this.rightOffset;
        float f2 = this.topOffset;
        fArr[9] = f2;
        fArr[10] = f;
        fArr[11] = f2 + getMTexttHeight();
        float f3 = h - this.bottomOffset;
        float[] fArr2 = this.mChartRightTextBuffer;
        fArr2[4] = f - this.rightOffset;
        float f4 = 2;
        fArr2[5] = ((f3 - this.topOffset) - getMTexttHeight()) / f4;
        float[] fArr3 = this.mChartRightTextBuffer;
        fArr3[6] = f;
        fArr3[7] = (((f3 - this.topOffset) - getMTexttHeight()) / f4) + getMTexttHeight();
        float[] fArr4 = this.mChartRightTextBuffer;
        fArr4[0] = f - this.rightOffset;
        fArr4[1] = f3 - getMTexttHeight();
        float[] fArr5 = this.mChartRightTextBuffer;
        fArr5[2] = f;
        fArr5[3] = f3;
    }

    public final void setPhaseY(float phaseY) {
        this.phaseY = phaseY;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSTrendBarChart(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.chartLineColor = getContext().getColor(R$color.lib_core_charts_black_10alpha);
        Context context2 = getContext();
        int i = R$color.lib_core_charts_black_30alpha;
        this.rightTextColor = context2.getColor(i);
        this.bottomTextColor = getContext().getColor(i);
        this.trendBarData = new TrendBarData(CollectionsKt.emptyList());
        this.bottomOffset = UIExtensionKt.getPx(18.0f);
        this.rightOffset = UIExtensionKt.getPx(32.0f);
        this.leftOffset = UIExtensionKt.getPx(0.0f);
        this.topOffset = UIExtensionKt.getPx(10.0f);
        this.boundary = UIExtensionKt.getPx(0.0f);
        this.chartLineWidth = 1.0f;
        this.yMax = 7;
        this.yMin = 1;
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.phaseY = 1.0f;
        this.mDashPathEffect = new DashPathEffect(new float[]{UIExtensionKt.getPx(3.67f), UIExtensionKt.getPx(3.67f)}, 0.0f);
        this.mChartDashLineBuffer = new float[20];
        this.mChartRightTextBuffer = new float[12];
        this.mChartRightTextBufferRectF = new RectF();
        this.mTexttHeight = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sj2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(CSTrendBarChart.i(this.i));
            }
        });
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.mHourUnit = 3600;
        this.mHourUnitStr = "H";
        this.mDayUnitStr = xt7.f(R$string.sports_stat_time_unit_day);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSTrendBarChart(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.chartLineColor = getContext().getColor(R$color.lib_core_charts_black_10alpha);
        Context context2 = getContext();
        int i2 = R$color.lib_core_charts_black_30alpha;
        this.rightTextColor = context2.getColor(i2);
        this.bottomTextColor = getContext().getColor(i2);
        this.trendBarData = new TrendBarData(CollectionsKt.emptyList());
        this.bottomOffset = UIExtensionKt.getPx(18.0f);
        this.rightOffset = UIExtensionKt.getPx(32.0f);
        this.leftOffset = UIExtensionKt.getPx(0.0f);
        this.topOffset = UIExtensionKt.getPx(10.0f);
        this.boundary = UIExtensionKt.getPx(0.0f);
        this.chartLineWidth = 1.0f;
        this.yMax = 7;
        this.yMin = 1;
        Paint paint = new Paint();
        this.paint = paint;
        this.path = new Path();
        this.phaseY = 1.0f;
        this.mDashPathEffect = new DashPathEffect(new float[]{UIExtensionKt.getPx(3.67f), UIExtensionKt.getPx(3.67f)}, 0.0f);
        this.mChartDashLineBuffer = new float[20];
        this.mChartRightTextBuffer = new float[12];
        this.mChartRightTextBufferRectF = new RectF();
        this.mTexttHeight = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.sj2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(CSTrendBarChart.i(this.i));
            }
        });
        paint.setAntiAlias(true);
        if (Build.VERSION.SDK_INT > 29) {
            setForceDarkAllowed(false);
        }
        this.mHourUnit = 3600;
        this.mHourUnitStr = "H";
        this.mDayUnitStr = xt7.f(R$string.sports_stat_time_unit_day);
    }
}
