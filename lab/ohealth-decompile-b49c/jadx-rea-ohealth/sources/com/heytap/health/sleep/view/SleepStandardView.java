package com.heytap.health.sleep.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.heytap.health.sleep.R$styleable;
import com.oplus.aiunit.vision.clo;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.ml0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001e'B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0015\u001a\u00020\u000e2\u001c\u0010\u0014\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0017\u0010\bJA\u0010\u001e\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010\"\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010&JA\u0010'\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010(R\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020*0)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00105\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00100R\u0016\u00107\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00100R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010A\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010=R\u0016\u0010E\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010@R\u0016\u0010G\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010@R\u0016\u0010I\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010@R\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010O\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010=R\u0016\u0010Q\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010=R\u0016\u0010S\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010=R\u0016\u0010U\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010@R\u0016\u0010W\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010=R\u0016\u0010Y\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010@R\u0016\u0010]\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010_\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010@R,\u0010b\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006c"}, d2 = {"Lcom/heytap/health/sleep/view/SleepStandardView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "Lkotlin/Function2;", "", "", "f", "setXLabelFormat", "(Lkotlin/jvm/functions/Function2;)V", "e", "", "startX", "drawRightX", "startY", "drawBottomY", "xLabelTextHeight", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Canvas;FFFFI)V", "labelTextHeight", "drawYHalf", "c", "(Landroid/graphics/Canvas;FFF)V", "minuteValue", "d", "(I)Ljava/lang/String;", "b", "(Landroid/graphics/Canvas;FFFFF)V", "", "Lcom/heytap/health/sleep/view/SleepStandardView$a;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "dataList", "Landroid/graphics/Paint;", "j", "Landroid/graphics/Paint;", "gridLinePaint", "k", "mTextPaint", CmcdData.STREAM_TYPE_LIVE, "barPaint", CmcdData.OBJECT_TYPE_MANIFEST, "barPaint2", "Landroid/graphics/DashPathEffect;", "n", "Landroid/graphics/DashPathEffect;", "effect", "o", "I", "gridLineColor", TtmlNode.TAG_P, UserInfo.SEX_FEMALE, "gridLineWidth", "q", "labelTextColor", "r", "labelTextSize", CmcdData.STREAMING_FORMAT_SS, "xLabelTextMarginTop", "t", "yLabelTextMargin", "Landroid/graphics/Rect;", "u", "Landroid/graphics/Rect;", "textRect", "v", "yAxisMinimum", "w", "yAxisMaximum", "x", "barColor", "y", "barWidthScale", "z", "barColor2", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "barWidthScale2", "Landroid/graphics/Path;", "B", "Landroid/graphics/Path;", "mPath", "C", "radius", "D", "Lkotlin/jvm/functions/Function2;", "mXLabelFormat", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepStandardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepStandardView.kt\ncom/heytap/health/sleep/view/SleepStandardView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,260:1\n1#2:261\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepStandardView extends View {

    /* renamed from: A, reason: from kotlin metadata */
    public float barWidthScale2;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public Path mPath;

    /* renamed from: C, reason: from kotlin metadata */
    public float radius;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Integer, ? super Long, String> mXLabelFormat;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public List<Data> dataList;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Paint gridLinePaint;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Paint mTextPaint;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public Paint barPaint;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public Paint barPaint2;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public DashPathEffect effect;

    /* renamed from: o, reason: from kotlin metadata */
    public int gridLineColor;

    /* renamed from: p, reason: from kotlin metadata */
    public float gridLineWidth;

    /* renamed from: q, reason: from kotlin metadata */
    public int labelTextColor;

    /* renamed from: r, reason: from kotlin metadata */
    public float labelTextSize;

    /* renamed from: s, reason: from kotlin metadata */
    public float xLabelTextMarginTop;

    /* renamed from: t, reason: from kotlin metadata */
    public float yLabelTextMargin;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public Rect textRect;

    /* renamed from: v, reason: from kotlin metadata */
    public int yAxisMinimum;

    /* renamed from: w, reason: from kotlin metadata */
    public int yAxisMaximum;

    /* renamed from: x, reason: from kotlin metadata */
    public int barColor;

    /* renamed from: y, reason: from kotlin metadata */
    public float barWidthScale;

    /* renamed from: z, reason: from kotlin metadata */
    public int barColor2;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/sleep/view/SleepStandardView$a;", "", "", "xTimestamp", "Lcom/heytap/health/sleep/view/SleepStandardView$b;", "item1", "item2", "<init>", "(JLcom/heytap/health/sleep/view/SleepStandardView$b;Lcom/heytap/health/sleep/view/SleepStandardView$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "c", "()J", "setXTimestamp", "(J)V", "Lcom/heytap/health/sleep/view/SleepStandardView$b;", "()Lcom/heytap/health/sleep/view/SleepStandardView$b;", "setItem1", "(Lcom/heytap/health/sleep/view/SleepStandardView$b;)V", "b", "setItem2", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sleep.view.SleepStandardView$a, reason: from toString */
    public static final /* data */ class Data {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public long xTimestamp;

        public Data() {
            this(0L, null, null, 7, null);
        }

        @Nullable
        public final b a() {
            return null;
        }

        @Nullable
        public final b b() {
            return null;
        }

        /* renamed from: c, reason: from getter */
        public final long getXTimestamp() {
            return this.xTimestamp;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && this.xTimestamp == ((Data) other).xTimestamp && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null);
        }

        public int hashCode() {
            return Long.hashCode(this.xTimestamp) * 961;
        }

        @NotNull
        public String toString() {
            return "Data(xTimestamp=" + this.xTimestamp + ", item1=" + ((Object) null) + ", item2=" + ((Object) null) + ")";
        }

        public Data(long j, @Nullable b bVar, @Nullable b bVar2) {
            this.xTimestamp = j;
        }

        public /* synthetic */ Data(long j, b bVar, b bVar2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : bVar, (i & 4) != 0 ? null : bVar2);
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/heytap/health/sleep/view/SleepStandardView$b;", "", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class b {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepStandardView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataList = new ArrayList();
        this.gridLinePaint = new Paint();
        this.mTextPaint = new Paint();
        this.barPaint = new Paint();
        this.barPaint2 = new Paint();
        this.gridLineWidth = 0.7f;
        this.textRect = new Rect();
        this.barWidthScale = 0.52f;
        this.barWidthScale2 = 0.368f;
        this.mPath = new Path();
        e(context, null);
    }

    public final void a(Canvas canvas, float startX, float drawRightX, float startY, float drawBottomY, int xLabelTextHeight) {
        String strValueOf;
        float size = (drawRightX - startX) / this.dataList.size();
        float f = size / 2.0f;
        float height = getHeight() - (xLabelTextHeight / 2.0f);
        int size2 = this.dataList.size();
        for (int i = 0; i < size2; i++) {
            float f2 = (i * size) + f;
            Data data = this.dataList.get(i);
            data.a();
            data.b();
            Function2<? super Integer, ? super Long, String> function2 = this.mXLabelFormat;
            if (function2 == null) {
                strValueOf = String.valueOf(i);
            } else if (function2 == null || (strValueOf = function2.invoke(Integer.valueOf(i), Long.valueOf(data.getXTimestamp()))) == null) {
                strValueOf = "";
            }
            this.mTextPaint.setTextAlign(Paint.Align.CENTER);
            if (canvas != null) {
                canvas.drawText(strValueOf, f2, height, this.mTextPaint);
            }
        }
    }

    public final void b(Canvas canvas, float drawBottomY, float drawRightX, float drawYHalf, float startX, float startY) {
        this.gridLinePaint.setColor(this.gridLineColor);
        this.gridLinePaint.setStrokeWidth(this.gridLineWidth);
        if (canvas != null) {
            canvas.drawLine(startX, startY, startX, drawBottomY, this.gridLinePaint);
        }
        if (canvas != null) {
            canvas.drawLine(drawRightX, startY, drawRightX, drawBottomY, this.gridLinePaint);
        }
        if (canvas != null) {
            canvas.drawLine(startX, startY, getWidth(), startY, this.gridLinePaint);
        }
        if (canvas != null) {
            canvas.drawLine(startX, drawBottomY, getWidth(), drawBottomY, this.gridLinePaint);
        }
        if (canvas != null) {
            canvas.drawLine(startX, drawYHalf, drawRightX, drawYHalf, this.gridLinePaint);
        }
    }

    public final void c(Canvas canvas, float labelTextHeight, float drawYHalf, float drawBottomY) {
        this.mTextPaint.setTextAlign(Paint.Align.RIGHT);
        int i = this.yAxisMaximum;
        int i2 = this.yAxisMinimum;
        int i3 = ((i - i2) / 2) + i2;
        if (canvas != null) {
            canvas.drawText(d(i2), getWidth(), this.yLabelTextMargin + labelTextHeight, this.mTextPaint);
        }
        if (canvas != null) {
            canvas.drawText(d(i3), getWidth(), drawYHalf + (labelTextHeight / 2), this.mTextPaint);
        }
        if (canvas != null) {
            canvas.drawText(d(this.yAxisMaximum), getWidth(), drawBottomY - this.yLabelTextMargin, this.mTextPaint);
        }
    }

    public final String d(int minuteValue) {
        int i = minuteValue + zzfjm.zzo;
        if (i >= 1440) {
            i = minuteValue - 240;
        }
        String strC = d3d.c(i / 60, i % 60);
        Intrinsics.checkNotNullExpressionValue(strC, "formatHourMinute(...)");
        return strC;
    }

    @SuppressLint({"CustomViewStyleable"})
    public final void e(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.Health_StandardView);
        this.labelTextSize = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_StandardView_health_textSize, this.labelTextSize);
        this.xLabelTextMarginTop = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_StandardView_health_xLabelTextMarginTop, 8.0f);
        this.yLabelTextMargin = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_StandardView_health_yLabelTextMargin, 4.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.effect = new DashPathEffect(new float[]{UIUtil.dip(context, 3.67f), UIUtil.dip(context, 3.67f)}, 0.0f);
        this.gridLineWidth = UIUtil.dip(context, 0.7f);
        this.radius = UIUtil.dip(context, 2.0f);
        if (ml0.o(getContext())) {
            this.gridLineColor = ContextCompat.getColor(context, R$color.lib_core_charts_grid_line_night);
            this.labelTextColor = ContextCompat.getColor(context, R$color.lib_core_charts_axis_label_night);
        } else {
            this.gridLineColor = ContextCompat.getColor(context, R$color.lib_core_charts_grid_line);
            this.labelTextColor = ContextCompat.getColor(context, R$color.lib_core_charts_axis_label);
        }
        this.barColor = ContextCompat.getColor(context, com.heytap.health.sleep.R$color.health_sleep_color_c7c2ff);
        this.barColor2 = ContextCompat.getColor(context, com.heytap.health.sleep.R$color.health_sleep_color_7366ff);
        this.gridLinePaint.setAntiAlias(true);
        Paint paint = this.gridLinePaint;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = this.gridLinePaint;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.gridLinePaint.setPathEffect(this.effect);
        this.mTextPaint.setAntiAlias(true);
        this.mTextPaint.setColor(this.labelTextColor);
        this.mTextPaint.setTextSize(this.labelTextSize);
        Paint paint3 = this.mTextPaint;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        this.barPaint.setAntiAlias(true);
        this.barPaint.setStrokeCap(cap);
        this.barPaint.setStyle(style);
        this.barPaint.setStrokeWidth(this.gridLineWidth);
        this.barPaint.setPathEffect(this.effect);
        this.barPaint.setColor(this.barColor2);
        this.barPaint2.setAntiAlias(true);
        this.barPaint2.setStrokeCap(cap);
        this.barPaint2.setStyle(style2);
        this.barPaint2.setColor(this.barColor);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iB = clo.b(this.mTextPaint, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, this.textRect);
        int iC = clo.c(this.mTextPaint, "00:00", this.textRect);
        float f = iB;
        float f2 = 2;
        float height = getHeight() - ((this.xLabelTextMarginTop * f2) + f);
        float f3 = height / 2.0f;
        float width = (getWidth() - iC) - (this.yLabelTextMargin * f2);
        float f4 = this.gridLineWidth;
        float f5 = f4 / f2;
        float f6 = f4 / f2;
        b(canvas, height, width, f3, f5, f6);
        c(canvas, f, f3, height);
        a(canvas, f5, width, f6, height, iB);
    }

    public final void setXLabelFormat(@Nullable Function2<? super Integer, ? super Long, String> f) {
        this.mXLabelFormat = f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepStandardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataList = new ArrayList();
        this.gridLinePaint = new Paint();
        this.mTextPaint = new Paint();
        this.barPaint = new Paint();
        this.barPaint2 = new Paint();
        this.gridLineWidth = 0.7f;
        this.textRect = new Rect();
        this.barWidthScale = 0.52f;
        this.barWidthScale2 = 0.368f;
        this.mPath = new Path();
        e(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepStandardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataList = new ArrayList();
        this.gridLinePaint = new Paint();
        this.mTextPaint = new Paint();
        this.barPaint = new Paint();
        this.barPaint2 = new Paint();
        this.gridLineWidth = 0.7f;
        this.textRect = new Rect();
        this.barWidthScale = 0.52f;
        this.barWidthScale2 = 0.368f;
        this.mPath = new Path();
        e(context, attributeSet);
    }
}
