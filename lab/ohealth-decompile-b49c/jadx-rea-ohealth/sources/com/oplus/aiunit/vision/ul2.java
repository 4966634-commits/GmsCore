package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.time.LocalDate;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u00112\u00020\u0001:\u0001;B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J7\u0010\u0017\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J7\u0010\u0019\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J'\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\nJ\u001d\u0010)\u001a\u00020\b2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&¢\u0006\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\u001e\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00100R\u0014\u00104\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0016\u0010(\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00103R\u0016\u0010:\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/ul2;", "Lcom/heytap/health/base/view/calendar/a;", "Landroid/content/Context;", "context", "Landroid/graphics/RectF;", "padding", "<init>", "(Landroid/content/Context;Landroid/graphics/RectF;)V", "", "x", "()V", "Landroid/graphics/Canvas;", "canvas", "", "circleX", "circleY", "radius", "u", "(Landroid/graphics/Canvas;FFF)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "w", "(Landroid/graphics/Canvas;FFFF)V", "v", "", "haveData", "Ljava/time/LocalDate;", "date", "showDot", "z", "(ZLjava/time/LocalDate;Z)V", "", "str", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)V", "c", "", "color", "textColor", "y", "(II)V", "Landroid/graphics/Paint;", "n", "Landroid/graphics/Paint;", "paint", "o", "Z", TtmlNode.TAG_P, "q", "I", "defaultBgColorId", "r", "bgColor", CmcdData.STREAMING_FORMAT_SS, "t", "Ljava/lang/String;", "todayText", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ul2 extends com.heytap.health.base.view.calendar.a {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean haveData;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean showDot;

    /* renamed from: q, reason: from kotlin metadata */
    public final int defaultBgColorId;

    /* renamed from: r, reason: from kotlin metadata */
    public int bgColor;

    /* renamed from: s, reason: from kotlin metadata */
    public int textColor;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public String todayText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ul2(@NotNull Context context, @NotNull RectF padding) {
        super(context, padding);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Paint paint = new Paint();
        this.paint = paint;
        int i = com.heytap.health.bloodoxygen.R$color.health_blood_oxygen_FF266BF5;
        this.defaultBgColorId = i;
        this.bgColor = context.getColor(i);
        this.textColor = context.getColor(com.heytap.health.health_base.R$color.health_base_black_55alpha);
        this.todayText = "";
        paint.setAntiAlias(true);
        x();
    }

    private final void u(Canvas canvas, float circleX, float circleY, float radius) {
        this.paint.setColor(this.bgColor);
        this.paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(circleX, circleY, radius, this.paint);
    }

    private final void v(Canvas canvas, float left, float top, float right, float bottom) {
        if (this.showDot) {
            this.paint.setStyle(Paint.Style.FILL);
            float fA = oth.a(getContext(), 8.0f);
            this.paint.setColor(getContext().getColor(this.defaultBgColorId));
            float f = left + right;
            float f2 = 2;
            canvas.drawCircle(f / f2, (top + bottom) / f2, fA / f2, this.paint);
        }
    }

    private final void w(Canvas canvas, float left, float top, float right, float bottom) {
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

    private final void x() {
        if (this.haveData) {
            this.bgColor = getContext().getColor(this.defaultBgColorId);
            this.textColor = getContext().getColor(com.heytap.health.base.R$color.lib_base_colorWhite);
        } else {
            this.bgColor = getContext().getColor(com.heytap.health.health_base.R$color.health_base_bubble_bg);
            this.textColor = getContext().getColor(com.heytap.health.health_base.R$color.health_base_black_8c00);
        }
    }

    public final void A(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.todayText = str;
    }

    @Override // com.heytap.health.base.view.calendar.a
    public void c() {
        if (getVisibility() == 4) {
            f2b.o("CircleView", "draw unvisible,date:" + getDate());
            return;
        }
        Canvas canvas = getCanvas();
        if (canvas != null) {
            float right = getRight() - getLeft();
            float f = 2;
            u(canvas, getLeft() + (right / f), getTop() + ((getBottom() - getTop()) / f), ((right - getPadding().left) - getPadding().right) / f);
            w(canvas, getLeft() + getPadding().left, getTop() + getPadding().top, getRight() - getPadding().right, getBottom() - getPadding().bottom);
            v(canvas, getLeft(), getBottom() - getPadding().bottom, getRight(), (getBottom() - getPadding().bottom) + oth.n(getContext(), 22.0f));
        }
    }

    public final void y(int color, int textColor) {
        this.bgColor = color;
        this.textColor = textColor;
    }

    public final void z(boolean haveData, @NotNull LocalDate date, boolean showDot) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.haveData = haveData;
        r(date);
        this.showDot = showDot;
        x();
    }
}
