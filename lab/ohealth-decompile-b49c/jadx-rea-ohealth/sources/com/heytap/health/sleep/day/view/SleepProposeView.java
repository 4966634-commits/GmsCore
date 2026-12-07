package com.heytap.health.sleep.day.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.utils.UIUtil;
import com.heytap.health.lib_chart.R$color;
import com.heytap.health.sleep.R$styleable;
import com.oplus.aiunit.vision.clo;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.wv8;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\t\b\u0007\u0018\u0000 \\2\u00020\u0001:\u0002#\u0019B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0019\u0010\bJ/\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010,\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u0010.\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010'R\u0016\u00101\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00106\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R\u0016\u0010=\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00105R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u00105R\u0016\u0010E\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u00105R\u0016\u0010G\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00105R\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010O\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00150P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010W\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Y\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u00108R\u0016\u0010[\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u00105¨\u0006]"}, d2 = {"Lcom/heytap/health/sleep/day/view/SleepProposeView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Lcom/heytap/health/sleep/day/view/SleepProposeView$b;", "realData", "setData", "(Lcom/heytap/health/sleep/day/view/SleepProposeView$b;)V", "b", "", "drawAreaY", "drawAreaYHalf", "xLabelTextHeight", "c", "(Landroid/graphics/Canvas;FFI)V", "", "time", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)Ljava/lang/String;", "Landroid/graphics/Paint;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Paint;", "mPaint", "j", "mPaint2", "k", "mPaint3", CmcdData.STREAM_TYPE_LIVE, "mTextPaint", CmcdData.OBJECT_TYPE_MANIFEST, "J", "minTime", "n", "maxTime", "o", UserInfo.SEX_FEMALE, "gridLineWidth", TtmlNode.TAG_P, "I", "gridLineColor", "q", "labelTextColor", "r", "xHeight", "Landroid/graphics/DashPathEffect;", CmcdData.STREAMING_FORMAT_SS, "Landroid/graphics/DashPathEffect;", "effect", "t", "labelTextSize", "u", "labelTextMarginTop", "v", "chartRectPaddingVertical", "Landroid/graphics/Rect;", "w", "Landroid/graphics/Rect;", "textRect", "Landroid/graphics/RectF;", "x", "Landroid/graphics/RectF;", "chartRect", "", "y", "Ljava/util/List;", "dataList", "", "z", "[I", "rectColorArray", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "chartColor", "B", "desiredHeight", "C", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepProposeView extends View {
    public static final int D = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public int chartColor;

    /* renamed from: B, reason: from kotlin metadata */
    public float desiredHeight;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Paint mPaint;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Paint mPaint2;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Paint mPaint3;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public Paint mTextPaint;

    /* renamed from: m, reason: from kotlin metadata */
    public long minTime;

    /* renamed from: n, reason: from kotlin metadata */
    public long maxTime;

    /* renamed from: o, reason: from kotlin metadata */
    public float gridLineWidth;

    /* renamed from: p, reason: from kotlin metadata */
    public int gridLineColor;

    /* renamed from: q, reason: from kotlin metadata */
    public int labelTextColor;

    /* renamed from: r, reason: from kotlin metadata */
    public float xHeight;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public DashPathEffect effect;

    /* renamed from: t, reason: from kotlin metadata */
    public float labelTextSize;

    /* renamed from: u, reason: from kotlin metadata */
    public float labelTextMarginTop;

    /* renamed from: v, reason: from kotlin metadata */
    public float chartRectPaddingVertical;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public Rect textRect;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public RectF chartRect;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final List<TimeStampedData> dataList;

    /* renamed from: z, reason: from kotlin metadata */
    public int[] rectColorArray;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014\"\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/sleep/day/view/SleepProposeView$b;", "", "", "startTime", "endTime", "<init>", "(JJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "b", "()J", "setStartTime", "(J)V", "setEndTime", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sleep.day.view.SleepProposeView$b, reason: from toString */
    public static final /* data */ class TimeStampedData {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public long startTime;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public long endTime;

        public TimeStampedData() {
            this(0L, 0L, 3, null);
        }

        /* renamed from: a, reason: from getter */
        public final long getEndTime() {
            return this.endTime;
        }

        /* renamed from: b, reason: from getter */
        public final long getStartTime() {
            return this.startTime;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeStampedData)) {
                return false;
            }
            TimeStampedData timeStampedData = (TimeStampedData) other;
            return this.startTime == timeStampedData.startTime && this.endTime == timeStampedData.endTime;
        }

        public int hashCode() {
            return (Long.hashCode(this.startTime) * 31) + Long.hashCode(this.endTime);
        }

        @NotNull
        public String toString() {
            return "TimeStampedData(startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
        }

        public TimeStampedData(long j, long j2) {
            this.startTime = j;
            this.endTime = j2;
        }

        public /* synthetic */ TimeStampedData(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepProposeView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mPaint = new Paint();
        this.mPaint2 = new Paint();
        this.mPaint3 = new Paint();
        this.mTextPaint = new Paint();
        this.gridLineWidth = 0.7f;
        this.xHeight = 0.7f;
        this.textRect = new Rect();
        this.chartRect = new RectF();
        this.dataList = new ArrayList();
        b(context, null);
    }

    public final String a(long time) {
        return wv8.a.x(time, "HH:mm");
    }

    @SuppressLint({"CustomViewStyleable"})
    public final void b(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.Health_SleepProposeView);
        this.xHeight = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_SleepProposeView_health_xHeight, 112.0f);
        this.labelTextSize = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_SleepProposeView_health_labelTextSize, 14.0f);
        this.labelTextMarginTop = typedArrayObtainStyledAttributes.getDimension(R$styleable.Health_SleepProposeView_health_labelTextMarginTop, 2.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.desiredHeight = UIUtil.dip(context, 73.0f);
        this.gridLineWidth = UIUtil.dip(context, 0.7f);
        this.gridLineColor = ContextCompat.getColor(context, R$color.lib_core_charts_grid_line);
        this.labelTextColor = ContextCompat.getColor(context, com.heytap.health.health_base.R$color.health_base_black_30alpha);
        this.effect = new DashPathEffect(new float[]{UIUtil.dip(context, 3.67f), UIUtil.dip(context, 3.67f)}, 0.0f);
        this.chartRectPaddingVertical = UIUtil.dip(context, 8.0f);
        this.rectColorArray = new int[]{ContextCompat.getColor(context, com.heytap.health.sleep.R$color.health_sleep_propose_color1), ContextCompat.getColor(context, com.heytap.health.sleep.R$color.health_sleep_propose_color2), ContextCompat.getColor(context, com.heytap.health.sleep.R$color.health_sleep_propose_color3), ContextCompat.getColor(context, com.heytap.health.sleep.R$color.health_sleep_propose_color4)};
        this.chartColor = ContextCompat.getColor(context, com.heytap.health.sleep.R$color.health_sleep_propose_color5);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setStyle(Paint.Style.STROKE);
        Paint paint = this.mPaint2;
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        this.mPaint3.setStyle(style);
        this.mTextPaint.setAntiAlias(true);
        this.mTextPaint.setColor(this.labelTextColor);
        this.mTextPaint.setTextSize(this.labelTextSize);
        this.mTextPaint.setStyle(Paint.Style.FILL);
        this.mTextPaint.setTextAlign(Paint.Align.CENTER);
    }

    public final void c(Canvas canvas, float drawAreaY, float drawAreaYHalf, int xLabelTextHeight) {
        int[] iArr;
        Canvas canvas2 = canvas;
        long j = 60000;
        float width = ((this.maxTime - this.minTime) / j) / getWidth();
        f2b.c("SleepProposeView", "minTime:" + this.minTime + " ,maxTime:" + this.maxTime + " ,xUnit:" + width);
        int size = this.dataList.size();
        for (int i = 0; i < size; i++) {
            TimeStampedData timeStampedData = this.dataList.get(i);
            float startTime = ((timeStampedData.getStartTime() - this.minTime) / j) / width;
            float endTime = ((timeStampedData.getEndTime() - this.minTime) / j) / width;
            if (i == 0) {
                RectF rectF = this.chartRect;
                rectF.left = startTime;
                float f = this.chartRectPaddingVertical;
                rectF.top = drawAreaYHalf + f;
                rectF.right = endTime;
                rectF.bottom = drawAreaY - f;
                RectF rectF2 = this.chartRect;
                float f2 = rectF2.left;
                float f3 = rectF2.top;
                float f4 = rectF2.right;
                int[] iArr2 = this.rectColorArray;
                if (iArr2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rectColorArray");
                    iArr = null;
                } else {
                    iArr = iArr2;
                }
                this.mPaint2.setShader(new LinearGradient(f2, f3, f4, f3, iArr, (float[]) null, Shader.TileMode.MIRROR));
                canvas2.drawRect(this.chartRect, this.mPaint2);
                float fA = clo.a(this.mTextPaint, (getHeight() - (xLabelTextHeight / 2.0f)) - this.labelTextMarginTop);
                this.mTextPaint.setTextAlign(Paint.Align.LEFT);
                canvas2.drawText(a(timeStampedData.getStartTime()), this.chartRect.left, fA, this.mTextPaint);
                this.mTextPaint.setTextAlign(Paint.Align.RIGHT);
                canvas2.drawText(a(timeStampedData.getEndTime()), this.chartRect.right, fA, this.mTextPaint);
            } else {
                RectF rectF3 = this.chartRect;
                rectF3.left = startTime;
                float f5 = this.chartRectPaddingVertical;
                rectF3.top = f5;
                rectF3.right = endTime;
                rectF3.bottom = drawAreaYHalf - f5;
                this.mPaint3.setShader(null);
                this.mPaint3.setColor(this.chartColor);
                canvas2.drawRect(this.chartRect, this.mPaint3);
                float fA2 = clo.a(this.mTextPaint, drawAreaY + (xLabelTextHeight / 2.0f) + this.labelTextMarginTop);
                this.mTextPaint.setTextAlign(Paint.Align.LEFT);
                canvas2.drawText(a(timeStampedData.getStartTime()), this.chartRect.left, fA2, this.mTextPaint);
                this.mTextPaint.setTextAlign(Paint.Align.RIGHT);
                canvas2.drawText(a(timeStampedData.getEndTime()), this.chartRect.right, fA2, this.mTextPaint);
            }
            f2b.c("SleepProposeView", "chartRect:" + this.chartRect);
            RectF rectF4 = this.chartRect;
            float f6 = rectF4.left;
            canvas2.drawLine(f6, rectF4.top, f6, drawAreaY, this.mPaint);
            RectF rectF5 = this.chartRect;
            float f7 = rectF5.right;
            canvas2 = canvas;
            canvas2.drawLine(f7, rectF5.top, f7, drawAreaY, this.mPaint);
        }
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        f2b.c("SleepProposeView", "onDraw width:" + getWidth() + " ,height:" + getHeight());
        int iB = clo.b(this.mTextPaint, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, this.textRect);
        float height = ((float) getHeight()) - (((float) (iB * 2)) + (this.labelTextMarginTop * ((float) 3)));
        float f = height / 2.0f;
        this.mPaint.setColor(this.gridLineColor);
        this.mPaint.setStrokeWidth(this.gridLineWidth);
        canvas.drawLine(0.0f, 0.0f, 0.0f, height, this.mPaint);
        canvas.drawLine(getWidth(), 0.0f, getWidth(), height, this.mPaint);
        this.mPaint.setPathEffect(this.effect);
        canvas.drawLine(0.0f, 0.0f, getWidth(), 0.0f, this.mPaint);
        canvas.drawLine(0.0f, height, getWidth(), height, this.mPaint);
        if (this.dataList.size() != 2) {
            c(canvas, height, 0.0f, iB);
        } else {
            canvas.drawLine(0.0f, f, getWidth(), f, this.mPaint);
            c(canvas, height, f, iB);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        f2b.c("SleepProposeView", "onMeasure");
        setMeasuredDimension(View.MeasureSpec.getSize(widthMeasureSpec), (int) (this.desiredHeight * this.dataList.size()));
    }

    public final void setData(@NotNull TimeStampedData realData) {
        Intrinsics.checkNotNullParameter(realData, "realData");
        this.minTime = realData.getStartTime();
        this.maxTime = realData.getEndTime();
        this.dataList.clear();
        this.dataList.add(realData);
        requestLayout();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepProposeView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mPaint = new Paint();
        this.mPaint2 = new Paint();
        this.mPaint3 = new Paint();
        this.mTextPaint = new Paint();
        this.gridLineWidth = 0.7f;
        this.xHeight = 0.7f;
        this.textRect = new Rect();
        this.chartRect = new RectF();
        this.dataList = new ArrayList();
        b(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepProposeView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mPaint = new Paint();
        this.mPaint2 = new Paint();
        this.mPaint3 = new Paint();
        this.mTextPaint = new Paint();
        this.gridLineWidth = 0.7f;
        this.xHeight = 0.7f;
        this.textRect = new Rect();
        this.chartRect = new RectF();
        this.dataList = new ArrayList();
        b(context, attributeSet);
    }
}
