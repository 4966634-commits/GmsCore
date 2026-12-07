package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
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

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001GB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\nJ\u001d\u0010&\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u0019¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\rH\u0002¢\u0006\u0004\b)\u0010*J'\u0010-\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010.R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b3\u00104\u0012\u0004\b5\u0010\nR\u0016\u00107\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0016\u0010%\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00104R\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00104R\u0014\u0010?\u001a\u00020\r8\u0002X\u0082D¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010F\u001a\u00020@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/oplus/aiunit/vision/li2;", "Lcom/heytap/health/base/view/calendar/a;", "Landroid/content/Context;", "context", "Landroid/graphics/RectF;", "padding", "<init>", "(Landroid/content/Context;Landroid/graphics/RectF;)V", "", "y", "()V", "Landroid/graphics/Canvas;", "canvas", "", "circleX", "circleY", "radius", "v", "(Landroid/graphics/Canvas;FFF)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "x", "(Landroid/graphics/Canvas;FFFF)V", "", "csState", "Ljava/time/LocalDate;", "date", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(ILjava/time/LocalDate;)V", "", "todayText", "C", "(Ljava/lang/String;)V", "c", "color", "textColor", "z", "(II)V", "dpValue", "u", "(F)I", "centerX", "centerY", "w", "(Landroid/graphics/Canvas;FF)V", "Landroid/graphics/Paint;", "n", "Landroid/graphics/Paint;", "paint", "o", "I", "getCsState$annotations", TtmlNode.TAG_P, "bgColor", "q", "r", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_SS, "bottomPointColor", "t", UserInfo.SEX_FEMALE, "bottomPointRadius", "", "Z", "getShowBottomDot", "()Z", "B", "(Z)V", "showBottomDot", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class li2 extends com.heytap.health.base.view.calendar.a {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: o, reason: from kotlin metadata */
    public int csState;

    /* renamed from: p, reason: from kotlin metadata */
    public int bgColor;

    /* renamed from: q, reason: from kotlin metadata */
    public int textColor;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public String todayText;

    /* renamed from: s, reason: from kotlin metadata */
    public int bottomPointColor;

    /* renamed from: t, reason: from kotlin metadata */
    public final float bottomPointRadius;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean showBottomDot;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li2(@NotNull Context context, @NotNull RectF padding) {
        super(context, padding);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Paint paint = new Paint();
        this.paint = paint;
        int i = com.heytap.health.cervical_vertebra.R$color.health_cs_weight_good;
        this.bgColor = context.getColor(i);
        this.textColor = -1;
        this.todayText = "";
        this.bottomPointColor = context.getColor(i);
        this.bottomPointRadius = 4.0f;
        paint.setAntiAlias(true);
        y();
    }

    private final void v(Canvas canvas, float circleX, float circleY, float radius) {
        this.paint.setColor(this.bgColor);
        this.paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(circleX, circleY, radius, this.paint);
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
        if (this.todayText.length() > 0 && Intrinsics.areEqual(getDate(), LocalDate.now()) && Intrinsics.areEqual(bra.c(), Locale.CHINA.getLanguage())) {
            canvas.drawText(this.todayText, rectF.centerX(), fCenterY, this.paint);
        } else {
            canvas.drawText(c3d.h(getDate().getDayOfMonth()), rectF.centerX(), fCenterY, this.paint);
        }
    }

    private final void y() {
        if (this.csState == 0) {
            this.bgColor = Color.parseColor("#0A000000");
            this.textColor = getContext().getColor(com.heytap.health.base.R$color.lib_base_black_55alpha);
        } else {
            this.bgColor = getContext().getColor(com.heytap.health.cervical_vertebra.R$color.health_cs_weight_good);
            this.textColor = getContext().getColor(com.heytap.health.base.R$color.lib_base_colorWhite);
        }
    }

    public final void A(int csState, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.csState = csState;
        r(date);
        y();
    }

    public final void B(boolean z) {
        this.showBottomDot = z;
    }

    public final void C(@NotNull String todayText) {
        Intrinsics.checkNotNullParameter(todayText, "todayText");
        this.todayText = todayText;
    }

    @Override // com.heytap.health.base.view.calendar.a
    public void c() {
        if (getVisibility() == 4) {
            f2b.o("CSCircleView", "draw unvisible,date:" + getDate());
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

    public final int u(float dpValue) {
        return oth.a(getContext(), dpValue);
    }

    public final void w(Canvas canvas, float centerX, float centerY) {
        if (this.showBottomDot) {
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(this.bottomPointColor);
            canvas.drawCircle(centerX, centerY, u(4.0f), this.paint);
        }
    }

    public final void z(int color, int textColor) {
        this.bgColor = color;
        this.textColor = textColor;
    }
}
