package com.heytap.health.sleep.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.sleep.R$styleable;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\n\b\u0007\u0018\u0000 r2\u00020\u0001:\u0002&)B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0011\u001a\u00020\n2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0014\u001a\u00020\n2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\n2\u0010\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u001c¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\n2\u0010\u0010\u001e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u001c2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010)\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010-R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00106\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010=\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00100R\u0016\u0010?\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u00100R\u0016\u0010A\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00100R\u0016\u0010C\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00100R\u0016\u0010E\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00100R\u0016\u0010G\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00105R\u0016\u0010I\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u00105R\u0016\u0010K\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u00105R\u0016\u0010M\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u00100R\u0016\u0010O\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u00100R\u0016\u0010Q\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00100R\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010W\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010TR\u0016\u0010Y\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010TR\u0016\u0010[\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010TR\u0016\u0010]\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010TR\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u00105R\u0016\u0010d\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00105R\u0016\u0010f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u00105R\u0016\u0010h\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u00105R\u001e\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010jR,\u0010n\u001a\u0018\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR&\u0010q\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010p¨\u0006s"}, d2 = {"Lcom/heytap/health/sleep/view/SleepRegularityChart;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "Lkotlin/Function2;", "", "", "f", "setXLabelFormat", "(Lkotlin/jvm/functions/Function2;)V", "Lkotlin/Function1;", "setYLabelFormat", "(Lkotlin/jvm/functions/Function1;)V", "minAvg", "maxAvg", "min", "max", "d", "(IIII)V", "", "Lcom/heytap/health/sleep/view/SleepRegularityChart$b;", "data", "setData", "(Ljava/util/List;)V", "", "duration", "e", "(Ljava/util/List;J)V", "Landroid/graphics/RectF;", "b", "(Landroid/graphics/Canvas;)Landroid/graphics/RectF;", "rect", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Canvas;Landroid/graphics/RectF;)V", "value", "c", "(I)Ljava/lang/String;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, UserInfo.SEX_FEMALE, "mBarWidth", "j", "mBaseLineWidth", "k", "I", "mBarColor", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "mBaseTopLabel", CmcdData.OBJECT_TYPE_MANIFEST, "mBaseBottomLabel", "n", "mYLabelTextSize", "o", "mYLabelValueTextSize", TtmlNode.TAG_P, "mBaseLineYLabelPadding", "q", "mYLabelPadding", "r", "mXLabelTextSize", CmcdData.STREAMING_FORMAT_SS, "mXLabelTextColor", "t", "mYLabelTextColor", "u", "mXLineColor", "v", "mXLabelTextPadding", "w", "mPaddingTop", "x", "mPaddingBottom", "Landroid/graphics/Paint;", "y", "Landroid/graphics/Paint;", "mPaint", "z", "mXLabelPaint", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "mYLabelPaint", "B", "mXLinePaint", "C", "mYLinePaint", "Landroid/graphics/Path;", "D", "Landroid/graphics/Path;", "mPath", ExifInterface.LONGITUDE_EAST, "mBaseMin", "mBaseMax", "G", "mBaseTopLine", "H", "mBaseBottomLine", "", "Ljava/util/List;", "mList", "L", "Lkotlin/jvm/functions/Function2;", "mXLabelFormat", "M", "Lkotlin/jvm/functions/Function1;", "mYLabelFormat", "Q", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepRegularityChart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepRegularityChart.kt\ncom/heytap/health/sleep/view/SleepRegularityChart\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n1#2:398\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepRegularityChart extends View {
    public static final int R = 8;

    @NotNull
    public static final CoroutineScope W = CoroutineScopeKt.CoroutineScope(new CoroutineName("SleepRegularityChart-io").plus(fw8.a.e()));

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public Paint mYLabelPaint;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public Paint mXLinePaint;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public Paint mYLinePaint;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public Path mPath;

    /* renamed from: E, reason: from kotlin metadata */
    public int mBaseMin;

    /* renamed from: F, reason: from kotlin metadata */
    public int mBaseMax;

    /* renamed from: G, reason: from kotlin metadata */
    public int mBaseTopLine;

    /* renamed from: H, reason: from kotlin metadata */
    public int mBaseBottomLine;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public List<b> mList;

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Integer, ? super Integer, String> mXLabelFormat;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Integer, String> mYLabelFormat;

    /* renamed from: i, reason: from kotlin metadata */
    public float mBarWidth;

    /* renamed from: j, reason: from kotlin metadata */
    public float mBaseLineWidth;

    /* renamed from: k, reason: from kotlin metadata */
    public int mBarColor;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public String mBaseTopLabel;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public String mBaseBottomLabel;

    /* renamed from: n, reason: from kotlin metadata */
    public float mYLabelTextSize;

    /* renamed from: o, reason: from kotlin metadata */
    public float mYLabelValueTextSize;

    /* renamed from: p, reason: from kotlin metadata */
    public float mBaseLineYLabelPadding;

    /* renamed from: q, reason: from kotlin metadata */
    public float mYLabelPadding;

    /* renamed from: r, reason: from kotlin metadata */
    public float mXLabelTextSize;

    /* renamed from: s, reason: from kotlin metadata */
    public int mXLabelTextColor;

    /* renamed from: t, reason: from kotlin metadata */
    public int mYLabelTextColor;

    /* renamed from: u, reason: from kotlin metadata */
    public int mXLineColor;

    /* renamed from: v, reason: from kotlin metadata */
    public float mXLabelTextPadding;

    /* renamed from: w, reason: from kotlin metadata */
    public float mPaddingTop;

    /* renamed from: x, reason: from kotlin metadata */
    public float mPaddingBottom;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public Paint mPaint;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public Paint mXLabelPaint;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/sleep/view/SleepRegularityChart$b;", "", "", "min", "max", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)Lcom/heytap/health/sleep/view/SleepRegularityChart$b;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "I", "d", "setMin", "(I)V", "b", "c", "e", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class b {

        /* renamed from: a, reason: from kotlin metadata */
        public int min;

        /* renamed from: b, reason: from kotlin metadata */
        public int max;

        /* JADX WARN: Illegal instructions before constructor call */
        public b() {
            int i = 0;
            this(i, i, 3, null);
        }

        public static /* synthetic */ b b(b bVar, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = bVar.min;
            }
            if ((i3 & 2) != 0) {
                i2 = bVar.max;
            }
            return bVar.a(i, i2);
        }

        @NotNull
        public final b a(int min, int max) {
            return new b(min, max);
        }

        /* renamed from: c, reason: from getter */
        public final int getMax() {
            return this.max;
        }

        /* renamed from: d, reason: from getter */
        public final int getMin() {
            return this.min;
        }

        public final void e(int i) {
            this.max = i;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return this.min == bVar.min && this.max == bVar.max;
        }

        public int hashCode() {
            return (Integer.hashCode(this.min) * 31) + Integer.hashCode(this.max);
        }

        @NotNull
        public String toString() {
            return "SleepRegularityChart.Data{top:" + this.min + " bottom:" + this.max + "}";
        }

        public b(int i, int i2) {
            this.min = i;
            this.max = i2;
        }

        public /* synthetic */ b(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
        }
    }

    public SleepRegularityChart(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet);
        this.mBarWidth = 28.0f;
        this.mBaseLineWidth = 5.0f;
        this.mBarColor = -9214209;
        this.mBaseTopLabel = "日均入睡";
        this.mBaseBottomLabel = "日均起床";
        this.mXLabelTextColor = -5460820;
        this.mYLabelTextColor = -5460820;
        this.mXLineColor = -5460820;
        this.mPaint = new Paint();
        this.mXLabelPaint = new Paint();
        this.mYLabelPaint = new Paint();
        this.mXLinePaint = new Paint();
        this.mYLinePaint = new Paint();
        this.mPath = new Path();
        this.mBaseMin = 1350;
        this.mBaseMax = 1980;
        this.mBaseTopLine = 1410;
        this.mBaseBottomLine = 1860;
        this.mList = new ArrayList();
        Paint paint = this.mPaint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.mPaint.setAntiAlias(true);
        this.mXLabelPaint.setStyle(style);
        this.mXLabelPaint.setAntiAlias(true);
        this.mYLabelPaint.setStyle(style);
        this.mYLabelPaint.setAntiAlias(true);
        Paint paint2 = this.mXLinePaint;
        Paint.Style style2 = Paint.Style.STROKE;
        paint2.setStyle(style2);
        this.mXLinePaint.setAntiAlias(true);
        this.mYLinePaint.setStyle(style2);
        this.mYLinePaint.setAntiAlias(true);
        this.mYLabelTextSize = TypedValue.applyDimension(2, 12.0f, getResources().getDisplayMetrics());
        this.mYLabelValueTextSize = TypedValue.applyDimension(2, 14.0f, getResources().getDisplayMetrics());
        this.mXLabelTextSize = TypedValue.applyDimension(2, 12.0f, getResources().getDisplayMetrics());
        this.mBaseLineYLabelPadding = TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics());
        this.mYLabelPadding = TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics());
        this.mXLabelTextPadding = TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics());
        this.mXLinePaint.setStrokeWidth(TypedValue.applyDimension(1, 0.66f, getResources().getDisplayMetrics()));
        if (context == null || (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.Health_SleepRegularityChart)) == null) {
            return;
        }
        this.mBarWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_SleepRegularityChart_health_barWidth, this.mBarWidth);
        this.mBarColor = typedArrayObtainStyledAttributes.getColor(R$styleable.Health_SleepRegularityChart_health_barColor, this.mBarColor);
        this.mBaseTopLine = typedArrayObtainStyledAttributes.getInt(R$styleable.Health_SleepRegularityChart_health_baseTopLine, this.mBaseTopLine);
        this.mBaseBottomLine = typedArrayObtainStyledAttributes.getInt(R$styleable.Health_SleepRegularityChart_health_baseBottomLine, this.mBaseBottomLine);
        this.mBaseLineWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_SleepRegularityChart_health_baseLineWidth, this.mBaseLineWidth);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.Health_SleepRegularityChart_health_baseTopLabel);
        if (string != null) {
            this.mBaseTopLabel = string;
        }
        String string2 = typedArrayObtainStyledAttributes.getString(R$styleable.Health_SleepRegularityChart_health_baseBottomLabel);
        if (string2 != null) {
            this.mBaseBottomLabel = string2;
        }
        this.mYLabelTextSize = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_SleepRegularityChart_health_baseYLabelTextSize, this.mYLabelTextSize);
        this.mYLabelValueTextSize = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_SleepRegularityChart_health_baseYLabelValueTextSize, this.mYLabelValueTextSize);
        this.mXLabelTextSize = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_SleepRegularityChart_health_xLabelTextSize, this.mXLabelTextSize);
        this.mXLabelTextColor = typedArrayObtainStyledAttributes.getColor(R$styleable.Health_SleepRegularityChart_health_xLabelTextColor, this.mXLabelTextColor);
        this.mYLabelTextColor = typedArrayObtainStyledAttributes.getColor(R$styleable.Health_SleepRegularityChart_health_yLabelTextColor, this.mYLabelTextColor);
        this.mBaseMin = typedArrayObtainStyledAttributes.getInt(R$styleable.Health_SleepRegularityChart_health_baseMin, this.mBaseMin);
        this.mBaseMax = typedArrayObtainStyledAttributes.getInt(R$styleable.Health_SleepRegularityChart_health_baseMax, this.mBaseMax);
        this.mXLineColor = typedArrayObtainStyledAttributes.getColor(R$styleable.Health_SleepRegularityChart_health_xLineColor, this.mXLineColor);
        this.mPaddingTop = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_SleepRegularityChart_health_paddingTop, this.mPaddingTop);
        this.mPaddingBottom = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_SleepRegularityChart_health_paddingBottom, this.mPaddingBottom);
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void a(Canvas canvas, RectF rect) {
        canvas.save();
        canvas.clipRect(rect);
        if (!this.mList.isEmpty() && this.mBaseBottomLine > this.mBaseTopLine) {
            float fWidth = rect.width();
            float fHeight = rect.height();
            int size = this.mList.size();
            float size2 = this.mList.size();
            float size3 = this.mBarWidth;
            if (fWidth < size2 * size3) {
                size3 = 0.8f * (fWidth / this.mList.size());
            }
            float f = fWidth / size;
            float f2 = 2;
            float paddingStart = getPaddingStart() + (f / f2);
            float f3 = fHeight / (this.mBaseMax - this.mBaseMin);
            int size4 = this.mList.size();
            for (int i = 0; i < size4; i++) {
                if (this.mList.get(i) != null) {
                    this.mPath.reset();
                    float f4 = ((i * f) + paddingStart) - (size3 / f2);
                    this.mPath.addRect(f4, rect.top + ((r9.getMin() - this.mBaseMin) * f3), f4 + size3, rect.top + ((r9.getMax() - this.mBaseMin) * f3), Path.Direction.CW);
                    canvas.drawPath(this.mPath, this.mPaint);
                }
            }
        }
        canvas.restore();
    }

    public final RectF b(Canvas canvas) {
        String strValueOf;
        this.mPaint.setColor(this.mBarColor);
        this.mXLinePaint.setColor(this.mXLineColor);
        this.mYLinePaint.setColor(this.mYLabelTextColor);
        this.mYLinePaint.setStrokeWidth(this.mBaseLineWidth);
        this.mXLabelPaint.setColor(this.mXLabelTextColor);
        this.mXLabelPaint.setTextSize(this.mXLabelTextSize);
        this.mYLabelPaint.setColor(this.mYLabelTextColor);
        float fMeasureText = this.mXLabelPaint.measureText("H");
        this.mYLabelPaint.setTextSize(this.mYLabelTextSize);
        float fMeasureText2 = this.mYLabelPaint.measureText(this.mBaseTopLabel);
        float fMeasureText3 = this.mYLabelPaint.measureText(this.mBaseBottomLabel);
        float fMeasureText4 = this.mYLabelPaint.measureText("H");
        String strC = c(this.mBaseTopLine);
        String strC2 = c(this.mBaseBottomLine);
        this.mYLabelPaint.setTextSize(this.mYLabelValueTextSize);
        float fMeasureText5 = this.mYLabelPaint.measureText("H");
        float fMeasureText6 = this.mYLabelPaint.measureText(strC);
        float fMeasureText7 = this.mYLabelPaint.measureText(strC2);
        f2b.o("SleepRegularityChart", "LabelValueStr: " + strC + " " + strC2 + " " + this.mBaseTopLine + " " + this.mBaseBottomLine + " " + this.mBaseMin + " " + this.mBaseMax + " ");
        float fMax = Math.max(Math.max(fMeasureText2, fMeasureText3), Math.max(fMeasureText6, fMeasureText7)) + this.mBaseLineYLabelPadding;
        canvas.drawLine((float) getPaddingStart(), (float) getPaddingTop(), ((float) (getWidth() - getPaddingEnd())) - fMax, (float) getPaddingTop(), this.mXLinePaint);
        canvas.drawLine((float) getPaddingStart(), ((((float) getHeight()) - ((float) getPaddingBottom())) - fMeasureText) - this.mXLabelTextPadding, ((float) (getWidth() - getPaddingEnd())) - fMax, ((((float) getHeight()) - ((float) getPaddingBottom())) - fMeasureText) - this.mXLabelTextPadding, this.mXLinePaint);
        RectF rectF = new RectF((float) getPaddingStart(), ((float) getPaddingTop()) + this.mPaddingTop, ((float) (getWidth() - getPaddingEnd())) - fMax, ((((float) (getHeight() - getPaddingBottom())) - fMeasureText) - this.mXLabelTextPadding) - this.mPaddingBottom);
        float f = rectF.top;
        if (this.mBaseMax != this.mBaseMin) {
            float fHeight = rectF.height();
            int i = this.mBaseTopLine;
            int i2 = this.mBaseMin;
            f += (fHeight * (i - i2)) / (this.mBaseMax - i2);
        }
        float f2 = f;
        canvas.drawLine(getPaddingStart(), f2, (getWidth() - getPaddingEnd()) - fMax, f2, this.mYLinePaint);
        float f3 = rectF.top;
        if (this.mBaseMax != this.mBaseMin) {
            float fHeight2 = rectF.height();
            int i3 = this.mBaseBottomLine;
            int i4 = this.mBaseMin;
            f3 += (fHeight2 * (i3 - i4)) / (this.mBaseMax - i4);
        }
        float f4 = f3;
        canvas.drawLine(getPaddingStart(), f4, (getWidth() - getPaddingEnd()) - fMax, f4, this.mYLinePaint);
        this.mYLabelPaint.setTextSize(this.mYLabelValueTextSize);
        float f5 = 2;
        float f6 = fMax / f5;
        float f7 = (fMeasureText4 + fMeasureText5) / f5;
        float f8 = f2 + f7;
        canvas.drawText(strC, (((getWidth() - getPaddingEnd()) - f6) - (fMeasureText6 / f5)) + this.mBaseLineYLabelPadding, (this.mYLabelPadding / f5) + f8, this.mYLabelPaint);
        float f9 = f4 + f7;
        canvas.drawText(strC2, (((getWidth() - getPaddingEnd()) - f6) - (fMeasureText7 / f5)) + this.mBaseLineYLabelPadding, (this.mYLabelPadding / f5) + f9, this.mYLabelPaint);
        this.mYLabelPaint.setTextSize(this.mYLabelTextSize);
        canvas.drawText(this.mBaseTopLabel, (((getWidth() - getPaddingEnd()) - f6) - (fMeasureText2 / f5)) + this.mBaseLineYLabelPadding, (f8 - fMeasureText5) - (this.mYLabelPadding / f5), this.mYLabelPaint);
        canvas.drawText(this.mBaseBottomLabel, (((getWidth() - getPaddingEnd()) - f6) - (fMeasureText3 / f5)) + this.mBaseLineYLabelPadding, (f9 - fMeasureText5) - (this.mYLabelPadding / f5), this.mYLabelPaint);
        float width = ((getWidth() - getPaddingEnd()) - getPaddingStart()) - fMax;
        if (!this.mList.isEmpty()) {
            this.mXLinePaint.setPathEffect(new DashPathEffect(new float[]{8.0f, 8.0f}, 4.0f));
            float size = width / this.mList.size();
            float paddingStart = getPaddingStart() + (size / f5);
            float height = getHeight() - getPaddingBottom();
            int size2 = this.mList.size();
            for (int i5 = 0; i5 < size2; i5++) {
                Function2<? super Integer, ? super Integer, String> function2 = this.mXLabelFormat;
                if (function2 == null) {
                    strValueOf = String.valueOf(i5);
                } else if (function2 == null || (strValueOf = function2.invoke(Integer.valueOf(i5), Integer.valueOf(this.mList.size()))) == null) {
                    strValueOf = "";
                }
                float f10 = i5;
                canvas.drawText(strValueOf, ((f10 * size) + paddingStart) - (this.mXLabelPaint.measureText(strValueOf) / f5), height, this.mXLabelPaint);
                if (i5 < this.mList.size() - 1) {
                    this.mPath.reset();
                    float f11 = ((f10 + 0.5f) * size) + paddingStart;
                    this.mPath.moveTo(f11, getPaddingTop());
                    this.mPath.lineTo(f11, ((getHeight() - getPaddingBottom()) - fMeasureText) - this.mXLabelTextPadding);
                    canvas.drawPath(this.mPath, this.mXLinePaint);
                }
            }
            canvas.drawPath(this.mPath, this.mXLinePaint);
            this.mXLinePaint.setPathEffect(null);
        }
        return rectF;
    }

    public final String c(int value) {
        String strInvoke;
        Function1<? super Integer, String> function1 = this.mYLabelFormat;
        if (function1 == null) {
            return (function1 == null || (strInvoke = function1.invoke(Integer.valueOf(value))) == null) ? "" : strInvoke;
        }
        int i = value / 60;
        if (i >= 24) {
            i -= 24;
        }
        String strC = d3d.c(i, value % 60);
        Intrinsics.checkNotNull(strC);
        return strC;
    }

    public final void d(int minAvg, int maxAvg, int min, int max) {
        this.mBaseTopLine = minAvg;
        this.mBaseBottomLine = maxAvg;
        this.mBaseMin = min;
        this.mBaseMax = max;
    }

    public final void e(@Nullable List<b> data, long duration) {
        List<b> list = data;
        if (list == null || list.isEmpty()) {
            setData(data);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        BuildersKt__Builders_commonKt.launch$default(W, null, null, new SleepRegularityChart$startAnimation$1(duration, arrayList, this, null), 3, null);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        a(canvas, b(canvas));
    }

    public final void setData(@Nullable List<b> data) {
        this.mList.clear();
        List<b> list = data;
        if (list != null && !list.isEmpty()) {
            this.mList.addAll(list);
        }
        invalidate();
    }

    public final void setXLabelFormat(@Nullable Function2<? super Integer, ? super Integer, String> f) {
        this.mXLabelFormat = f;
    }

    public final void setYLabelFormat(@Nullable Function1<? super Integer, String> f) {
        this.mYLabelFormat = f;
    }
}
