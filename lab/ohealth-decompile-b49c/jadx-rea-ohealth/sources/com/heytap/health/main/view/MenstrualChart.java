package com.heytap.health.main.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.health.impl.R$color;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0010J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0014\u0010*\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010%R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010%R\u0016\u00102\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010%R\u0014\u00104\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010%R\u0016\u00106\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010%R\u0016\u00108\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010%R\u0016\u0010:\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010%R\u0016\u0010<\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010%R\u0016\u0010>\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010%R\u0018\u0010A\u001a\u00020\u0015*\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/heytap/health/main/view/MenstrualChart;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "c", "()V", "e", "d", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(F)F", "Landroid/graphics/Paint;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Paint;", "paint", "", "Lcom/heytap/health/main/view/MenstrualChartType;", "j", "Ljava/util/List;", "typeList", "k", "I", "currentIndex", CmcdData.STREAM_TYPE_LIVE, UserInfo.SEX_FEMALE, "indicatorWidth", CmcdData.OBJECT_TYPE_MANIFEST, "indicatorHeight", "n", "indicatorMarginBottom", "Lcom/heytap/health/main/view/MenstrualIndicatorType;", "o", "Lcom/heytap/health/main/view/MenstrualIndicatorType;", "indicatorType", TtmlNode.TAG_P, "barHeight", "q", "barWidth", "r", "barMaxWidth", CmcdData.STREAMING_FORMAT_SS, "gap", "t", "contentWidth", "u", "contentHeight", "v", "contentX0", "w", "contentY0", "b", "(I)F", "dp", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MenstrualChart extends View {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<MenstrualChartType> typeList;

    /* renamed from: k, reason: from kotlin metadata */
    public int currentIndex;

    /* renamed from: l, reason: from kotlin metadata */
    public final float indicatorWidth;

    /* renamed from: m, reason: from kotlin metadata */
    public final float indicatorHeight;

    /* renamed from: n, reason: from kotlin metadata */
    public final float indicatorMarginBottom;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public MenstrualIndicatorType indicatorType;

    /* renamed from: p, reason: from kotlin metadata */
    public final float barHeight;

    /* renamed from: q, reason: from kotlin metadata */
    public float barWidth;

    /* renamed from: r, reason: from kotlin metadata */
    public final float barMaxWidth;

    /* renamed from: s, reason: from kotlin metadata */
    public float gap;

    /* renamed from: t, reason: from kotlin metadata */
    public float contentWidth;

    /* renamed from: u, reason: from kotlin metadata */
    public float contentHeight;

    /* renamed from: v, reason: from kotlin metadata */
    public float contentX0;

    /* renamed from: w, reason: from kotlin metadata */
    public float contentY0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MenstrualChartType.values().length];
            try {
                iArr[MenstrualChartType.MENSTRUATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MenstrualChartType.PREDICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MenstrualChartType.OVULATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MenstrualChartType.OVULATION_DAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MenstrualChartType.EMPTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualChart(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.paint = new Paint();
        this.typeList = new ArrayList();
        this.indicatorWidth = b(10);
        this.indicatorHeight = b(7);
        this.indicatorMarginBottom = b(3);
        this.indicatorType = MenstrualIndicatorType.EMPTY;
        this.barHeight = b(30);
        this.barWidth = b(10);
        this.barMaxWidth = b(10);
        this.gap = b(6);
        c();
    }

    public final float a(float f) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
            Intrinsics.checkNotNull(resources);
        } else {
            resources = context.getResources();
            Intrinsics.checkNotNull(resources);
        }
        return TypedValue.applyDimension(1, f, resources.getDisplayMetrics());
    }

    public final float b(int i) {
        return a(i);
    }

    public final void c() {
        this.paint.setAntiAlias(true);
        this.paint.setPathEffect(new CornerPathEffect(b(12)));
        this.paint.setStyle(Paint.Style.FILL);
    }

    public final void d(Canvas canvas) {
        char c;
        int size = this.typeList.size();
        float f = 2;
        this.paint.setPathEffect(new CornerPathEffect(this.barWidth / f));
        Path path = new Path();
        float f2 = this.contentX0 + (((this.contentWidth - (this.barWidth * size)) - (this.gap * (size - 1))) / f);
        float f3 = this.contentY0 + this.indicatorHeight + this.indicatorMarginBottom;
        int color = getContext().getColor(R$color.health_menstrual_cycle);
        int color2 = getContext().getColor(R$color.health_menstrual_predict);
        int color3 = getContext().getColor(R$color.health_menstrual_ovulation);
        int color4 = getContext().getColor(R$color.health_menstrual_ovulation_day);
        int color5 = getContext().getColor(R$color.health_0000001F);
        int size2 = this.typeList.size();
        for (int i = 0; i < size2; i++) {
            canvas.save();
            path.reset();
            path.addRect(new RectF(f2, f3, this.barWidth + f2, this.barHeight + f3), Path.Direction.CW);
            int i2 = a.$EnumSwitchMapping$0[this.typeList.get(i).ordinal()];
            if (i2 != 1) {
                c = 2;
                if (i2 == 2) {
                    this.paint.setColor(color2);
                    canvas.drawPath(path, this.paint);
                } else if (i2 == 3) {
                    this.paint.setColor(color3);
                    canvas.drawPath(path, this.paint);
                } else if (i2 == 4) {
                    this.paint.setColor(color4);
                    canvas.drawPath(path, this.paint);
                } else {
                    if (i2 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.paint.setColor(color5);
                    canvas.drawPath(path, this.paint);
                }
            } else {
                c = 2;
                this.paint.setColor(color);
                canvas.drawPath(path, this.paint);
            }
            canvas.restore();
            f2 += this.barWidth + this.gap;
        }
    }

    public final void e(Canvas canvas) {
        Drawable drawable = AppCompatResources.getDrawable(getContext(), this.indicatorType.getResId());
        if (drawable == null) {
            return;
        }
        int size = this.typeList.size();
        float f = this.contentX0;
        float f2 = this.contentWidth;
        float f3 = this.barWidth;
        float f4 = this.gap;
        float f5 = (f2 - (size * f3)) - ((size - 1) * f4);
        float f6 = 2;
        float f7 = (((f + (f5 / f6)) + (this.currentIndex * (f4 + f3))) + (f3 / f6)) - (this.indicatorWidth / f6);
        float f8 = this.contentY0;
        drawable.setBounds(new Rect((int) f7, (int) f8, (int) (f7 + this.indicatorWidth), (int) (f8 + this.indicatorHeight)));
        drawable.draw(canvas);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.contentX0 = getPaddingStart();
        this.contentY0 = getPaddingTop();
        this.contentWidth = (canvas.getWidth() - getPaddingStart()) - getPaddingEnd();
        this.contentHeight = (canvas.getHeight() - getPaddingTop()) - getPaddingBottom();
        float size = (this.contentWidth - (this.gap * (this.typeList.size() - 1))) / this.typeList.size();
        this.barWidth = size;
        float f = this.barMaxWidth;
        if (size > f) {
            this.barWidth = f;
        }
        e(canvas);
        d(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualChart(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.paint = new Paint();
        this.typeList = new ArrayList();
        this.indicatorWidth = b(10);
        this.indicatorHeight = b(7);
        this.indicatorMarginBottom = b(3);
        this.indicatorType = MenstrualIndicatorType.EMPTY;
        this.barHeight = b(30);
        this.barWidth = b(10);
        this.barMaxWidth = b(10);
        this.gap = b(6);
        c();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualChart(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.paint = new Paint();
        this.typeList = new ArrayList();
        this.indicatorWidth = b(10);
        this.indicatorHeight = b(7);
        this.indicatorMarginBottom = b(3);
        this.indicatorType = MenstrualIndicatorType.EMPTY;
        this.barHeight = b(30);
        this.barWidth = b(10);
        this.barMaxWidth = b(10);
        this.gap = b(6);
        c();
    }
}
