package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import java.time.LocalDate;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 \u00152\u00020\u0001:\u0001BB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010 J%\u0010%\u001a\u00020\b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\nJ\u001d\u0010.\u001a\u00020\b2\u0006\u0010,\u001a\u00020\r2\u0006\u0010-\u001a\u00020\r¢\u0006\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010!\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010-\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010:R\u0014\u0010A\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000e\u00105¨\u0006C"}, d2 = {"Lcom/oplus/aiunit/vision/x39;", "Lcom/heytap/health/base/view/calendar/a;", "Landroid/content/Context;", "context", "Landroid/graphics/RectF;", "padding", "<init>", "(Landroid/content/Context;Landroid/graphics/RectF;)V", "", "y", "()V", "", "dpValue", "", "u", "(F)I", "Landroid/graphics/Canvas;", "canvas", "circleX", "circleY", "radius", "v", "(Landroid/graphics/Canvas;FFF)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "x", "(Landroid/graphics/Canvas;FFFF)V", "centerX", "centerY", "w", "(Landroid/graphics/Canvas;FF)V", "percent", "Ljava/time/LocalDate;", "date", "targetDate", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(FLjava/time/LocalDate;Ljava/time/LocalDate;)V", "", "todayText", "B", "(Ljava/lang/String;)V", "c", "color", "textColor", "z", "(II)V", "Landroid/graphics/Paint;", "n", "Landroid/graphics/Paint;", "paint", "o", UserInfo.SEX_FEMALE, TtmlNode.TAG_P, "Ljava/time/LocalDate;", "localDate", "q", "I", "bgColor", "r", CmcdData.STREAMING_FORMAT_SS, "Ljava/lang/String;", "t", "bottomPointColor", "bottomPointRadius", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "heartrate_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class x39 extends com.heytap.health.base.view.calendar.a {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: o, reason: from kotlin metadata */
    public float percent;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public LocalDate localDate;

    /* renamed from: q, reason: from kotlin metadata */
    public int bgColor;

    /* renamed from: r, reason: from kotlin metadata */
    public int textColor;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public String todayText;

    /* renamed from: t, reason: from kotlin metadata */
    public int bottomPointColor;

    /* renamed from: u, reason: from kotlin metadata */
    public final float bottomPointRadius;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x39(@NotNull Context context, @NotNull RectF padding) {
        super(context, padding);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Paint paint = new Paint();
        this.paint = paint;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.localDate = localDateNow;
        int i = com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_bar;
        this.bgColor = context.getColor(i);
        this.textColor = context.getColor(com.heytap.health.base.R$color.lib_base_black_55alpha);
        this.todayText = "";
        this.bottomPointColor = context.getColor(i);
        this.bottomPointRadius = 4.0f;
        paint.setAntiAlias(true);
        y();
    }

    private final int u(float dpValue) {
        return oth.a(getContext(), dpValue);
    }

    private final void v(Canvas canvas, float circleX, float circleY, float radius) {
        this.paint.setColor(this.bgColor);
        this.paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(circleX, circleY, radius, this.paint);
    }

    private final void w(Canvas canvas, float centerX, float centerY) {
        if (getDate().isEqual(this.localDate)) {
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(this.bottomPointColor);
            canvas.drawCircle(centerX, centerY, u(4.0f), this.paint);
        }
    }

    private final void x(Canvas canvas, float left, float top, float right, float bottom) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.textColor);
        this.paint.setStrokeWidth(2.0f);
        this.paint.setTextSize(oth.n(getContext(), 16.0f));
        this.paint.setTextAlign(Paint.Align.CENTER);
        RectF rectF = new RectF(left, top, right, bottom);
        Paint.FontMetrics fontMetrics = this.paint.getFontMetrics();
        float f = fontMetrics.bottom;
        float fCenterY = rectF.centerY() + (((f - fontMetrics.top) / 2) - f);
        if (!Intrinsics.areEqual(this.todayText, "") && Intrinsics.areEqual(getDate(), LocalDate.now()) && Intrinsics.areEqual(bra.c(), Locale.CHINA.getLanguage())) {
            canvas.drawText(this.todayText, rectF.centerX(), fCenterY, this.paint);
        } else {
            canvas.drawText(c3d.h(getDate().getDayOfMonth()), rectF.centerX(), fCenterY, this.paint);
        }
    }

    private final void y() {
        float f = this.percent;
        if (f >= 1.0f) {
            this.bgColor = getContext().getColor(com.heytap.health.lib_chart.R$color.lib_core_charts_heart_rate_day_bar);
            this.textColor = getContext().getColor(com.heytap.health.base.R$color.lib_base_colorWhite);
        } else if (f == 0.0f) {
            this.bgColor = getContext().getColor(com.heytap.health.health_base.R$color.health_base_A000000);
            this.textColor = getContext().getColor(com.heytap.health.base.R$color.lib_base_black_55alpha);
        } else {
            this.bgColor = getContext().getColor(com.heytap.health.health_base.R$color.health_base_A000000);
            this.textColor = getContext().getColor(com.heytap.health.base.R$color.lib_base_colorBlack);
        }
    }

    public final void A(float percent, @NotNull LocalDate date, @NotNull LocalDate targetDate) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(targetDate, "targetDate");
        this.percent = percent;
        r(date);
        this.localDate = targetDate;
        y();
    }

    public final void B(@NotNull String todayText) {
        Intrinsics.checkNotNullParameter(todayText, "todayText");
        this.todayText = todayText;
    }

    @Override // com.heytap.health.base.view.calendar.a
    public void c() {
        if (getVisibility() == 4) {
            f2b.o("ConsumptionCircleView", "draw unvisible,date:" + getDate());
            return;
        }
        Canvas canvas = getCanvas();
        if (canvas != null) {
            float right = getRight() - getLeft();
            float bottom = getBottom() - getTop();
            float f = 2;
            float f2 = right / f;
            v(canvas, getLeft() + f2, getTop() + (bottom / f), ((right - getPadding().left) - getPadding().right) / f);
            x(canvas, getLeft() + getPadding().left, getTop() + getPadding().top, getRight() - getPadding().right, getBottom() - getPadding().bottom);
            w(canvas, getLeft() + f2, getTop() + bottom + u(4.0f) + u(this.bottomPointRadius));
        }
    }

    public final void z(int color, int textColor) {
        this.bgColor = color;
        this.textColor = textColor;
    }
}
