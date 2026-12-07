package com.heytap.health.base.view.calendar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.core.graphics.ColorUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$string;
import com.heytap.health.base.view.calendar.a;
import com.oplus.aiunit.vision.bra;
import com.oplus.aiunit.vision.c3d;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.oth;
import java.time.LocalDate;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u001f2\u00020\u0001:\u00018B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J/\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 J7\u0010%\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010&J7\u0010'\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010&J7\u0010(\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\f2\u0006\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\u0010\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00100R\u0016\u00105\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010*R\u0016\u00107\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010*¨\u00069"}, d2 = {"Lcom/heytap/health/base/view/calendar/b;", "Lcom/heytap/health/base/view/calendar/a;", "Landroid/content/Context;", "context", "", "baseColor", "Landroid/graphics/RectF;", "padding", "<init>", "(Landroid/content/Context;ILandroid/graphics/RectF;)V", "", XmlReader.VALUE_DISABLE, "", "percent", "Ljava/time/LocalDate;", "date", "showDot", "", "z", "(ZFLjava/time/LocalDate;Z)V", "haveData", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(ZZLjava/time/LocalDate;Z)V", "c", "()V", "y", "Landroid/graphics/Canvas;", "canvas", "circleX", "circleY", "radius", "u", "(Landroid/graphics/Canvas;FFF)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "w", "(Landroid/graphics/Canvas;FFFF)V", "x", "v", "n", "I", "Landroid/graphics/Paint;", "o", "Landroid/graphics/Paint;", "paint", TtmlNode.TAG_P, "Z", "q", UserInfo.SEX_FEMALE, "r", CmcdData.STREAMING_FORMAT_SS, "bgColor", "t", "textColor", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class b extends a {

    /* renamed from: n, reason: from kotlin metadata */
    public final int baseColor;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean disable;

    /* renamed from: q, reason: from kotlin metadata */
    public float percent;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean showDot;

    /* renamed from: s, reason: from kotlin metadata */
    public int bgColor;

    /* renamed from: t, reason: from kotlin metadata */
    public int textColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Context context, int i, @NotNull RectF padding) {
        super(context, padding);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.baseColor = i;
        Paint paint = new Paint();
        this.paint = paint;
        this.bgColor = i;
        this.textColor = context.getColor(R$color.lib_base_black_55alpha);
        paint.setAntiAlias(true);
        y();
    }

    public final void A(boolean disable, boolean haveData, @NotNull LocalDate date, boolean showDot) {
        Intrinsics.checkNotNullParameter(date, "date");
        z(disable, haveData ? 1.0f : 0.0f, date, showDot);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a1  */
    @Override // com.heytap.health.base.view.calendar.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c() {
        b bVar;
        if (getVisibility() == 4) {
            f2b.o("CalendarDayCircleView", "draw unvisible,date:" + getDate());
            return;
        }
        Canvas canvas = getCanvas();
        if (canvas != null) {
            float right = getRight() - getLeft();
            float f = 2;
            u(canvas, getLeft() + (right / f), getTop() + ((getBottom() - getTop()) / f), ((right - getPadding().left) - getPadding().right) / f);
            if (!this.disable) {
                float f2 = this.percent;
                if (f2 <= 0.0f || f2 >= 1.0f) {
                    bVar = this;
                } else {
                    bVar = this;
                    bVar.w(canvas, getLeft() + getPadding().left, getTop() + getPadding().top, getRight() - getPadding().right, getBottom() - getPadding().bottom);
                }
            }
            bVar.x(canvas, bVar.getLeft() + bVar.getPadding().left, bVar.getTop() + bVar.getPadding().top, bVar.getRight() - bVar.getPadding().right, bVar.getBottom() - bVar.getPadding().bottom);
            bVar.v(canvas, bVar.getLeft(), bVar.getBottom() - bVar.getPadding().bottom, bVar.getRight(), (bVar.getBottom() - bVar.getPadding().bottom) + oth.n(bVar.getContext(), 22.0f));
        }
    }

    public final void u(Canvas canvas, float circleX, float circleY, float radius) {
        this.paint.setColor(this.bgColor);
        this.paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(circleX, circleY, radius, this.paint);
    }

    public final void v(Canvas canvas, float left, float top, float right, float bottom) {
        if (this.showDot) {
            this.paint.setStyle(Paint.Style.FILL);
            float fA = oth.a(getContext(), 8.0f);
            this.paint.setColor(this.baseColor);
            float f = left + right;
            float f2 = 2;
            canvas.drawCircle(f / f2, (top + bottom) / f2, fA / f2, this.paint);
        }
    }

    public final void w(Canvas canvas, float left, float top, float right, float bottom) {
        this.paint.setStyle(Paint.Style.STROKE);
        float fA = oth.a(getContext(), 3.0f);
        this.paint.setStrokeWidth(fA);
        this.paint.setColor(this.baseColor);
        this.paint.setStrokeCap(Paint.Cap.ROUND);
        a.CircleAttr circleAttrA = a(left, top, right, bottom);
        float f = fA / 2;
        canvas.drawArc(new RectF((circleAttrA.getCenterX() - circleAttrA.getRadius()) + f, (circleAttrA.getCenterY() - circleAttrA.getRadius()) + f, (circleAttrA.getCenterX() + circleAttrA.getRadius()) - f, (circleAttrA.getCenterY() + circleAttrA.getRadius()) - f), 270.0f, this.percent * 360.0f, false, this.paint);
    }

    public final void x(Canvas canvas, float left, float top, float right, float bottom) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.textColor);
        this.paint.setStrokeWidth(2.0f);
        this.paint.setTextSize(oth.n(getContext(), 16.0f));
        this.paint.setTextAlign(Paint.Align.CENTER);
        RectF rectF = new RectF(left, top, right, bottom);
        Paint.FontMetrics fontMetrics = this.paint.getFontMetrics();
        float f = fontMetrics.bottom;
        float fCenterY = rectF.centerY() + (((f - fontMetrics.top) / 2) - f);
        boolean zAreEqual = Intrinsics.areEqual(Locale.CHINA.getLanguage(), bra.c());
        if (Intrinsics.areEqual(getDate(), LocalDate.now()) && zAreEqual) {
            canvas.drawText(getContext().getString(R$string.lib_base_today_short_text), rectF.centerX(), fCenterY, this.paint);
        } else {
            canvas.drawText(c3d.h(getDate().getDayOfMonth()), rectF.centerX(), fCenterY, this.paint);
        }
    }

    public final void y() {
        Context context = getContext();
        int i = R$color.lib_base_colorBlack;
        int color = context.getColor(i);
        if (this.disable) {
            this.bgColor = ColorUtils.setAlphaComponent(color, 10);
            this.textColor = ColorUtils.setAlphaComponent(color, 38);
            return;
        }
        float f = this.percent;
        if (f >= 1.0f) {
            this.bgColor = this.baseColor;
            this.textColor = getContext().getColor(R$color.lib_base_colorWhite);
        } else if (f > 0.0f) {
            this.bgColor = ColorUtils.setAlphaComponent(color, 10);
            this.textColor = getContext().getColor(i);
        } else {
            this.bgColor = ColorUtils.setAlphaComponent(color, 10);
            this.textColor = ColorUtils.setAlphaComponent(color, 140);
        }
    }

    public final void z(boolean disable, float percent, @NotNull LocalDate date, boolean showDot) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.disable = disable;
        this.percent = percent;
        r(date);
        this.showDot = showDot;
        y();
    }
}
