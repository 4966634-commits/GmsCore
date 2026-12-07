package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.res.ResourcesCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$font;
import com.heytap.health.base.view.calendar.a;
import com.heytap.health.menstrual_period.view.CircleStyle;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001KB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010#\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0014H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010)J'\u0010*\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0002¢\u0006\u0004\b*\u0010 R*\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u0010)R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006L"}, d2 = {"Lcom/oplus/aiunit/vision/d73;", "Lcom/heytap/health/base/view/calendar/a;", "Landroid/content/Context;", "context", "Lcom/heytap/health/menstrual_period/view/CircleStyle;", "circleStyle", "Landroid/graphics/RectF;", "padding", "<init>", "(Landroid/content/Context;Lcom/heytap/health/menstrual_period/view/CircleStyle;Landroid/graphics/RectF;)V", "", "dpValue", "", "u", "(F)I", "Landroid/graphics/Canvas;", "canvas", "circleX", "circleY", "radius", "", "v", "(Landroid/graphics/Canvas;FFF)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "y", "(Landroid/graphics/Canvas;FFFF)V", "centerX", "centerY", "w", "(Landroid/graphics/Canvas;FF)V", "Ljava/time/LocalDate;", "date", "C", "(Ljava/time/LocalDate;Lcom/heytap/health/menstrual_period/view/CircleStyle;)V", "c", "()V", "style", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/heytap/health/menstrual_period/view/CircleStyle;)V", "x", "value", "n", "Lcom/heytap/health/menstrual_period/view/CircleStyle;", "z", "()Lcom/heytap/health/menstrual_period/view/CircleStyle;", "B", "Landroid/graphics/Paint;", "o", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/drawable/Drawable;", TtmlNode.TAG_P, "Landroid/graphics/drawable/Drawable;", "bgDrawable", "q", "I", "textColor", "r", UserInfo.SEX_FEMALE, "bottomPointRadius", "", CmcdData.STREAMING_FORMAT_SS, "Z", "getShowBottomDot", "()Z", "D", "(Z)V", "showBottomDot", "", "t", "Ljava/lang/String;", "todayText", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class d73 extends com.heytap.health.base.view.calendar.a {
    public static final int v = 8;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public CircleStyle circleStyle;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public Drawable bgDrawable;

    /* renamed from: q, reason: from kotlin metadata */
    public int textColor;

    /* renamed from: r, reason: from kotlin metadata */
    public final float bottomPointRadius;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean showBottomDot;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public String todayText;

    public /* synthetic */ d73(Context context, CircleStyle circleStyle, RectF rectF, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? CircleStyle.NormalDay : circleStyle, (i & 4) != 0 ? new RectF(0.0f, 0.0f, 0.0f, 0.0f) : rectF);
    }

    private final int u(float dpValue) {
        return oth.a(getContext(), dpValue);
    }

    private final void v(Canvas canvas, float circleX, float circleY, float radius) {
        Drawable drawable = this.bgDrawable;
        if (drawable != null) {
            drawable.setBounds((int) (circleX - radius), (int) (circleY - radius), (int) (circleX + radius), (int) (circleY + radius));
            drawable.draw(canvas);
        }
    }

    private final void w(Canvas canvas, float centerX, float centerY) {
        if (this.showBottomDot) {
            int iU = u(this.bottomPointRadius);
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(w0h.e(this.circleStyle.getSelectedColor()));
            canvas.drawCircle(centerX, centerY, iU, this.paint);
        }
    }

    private final void y(Canvas canvas, float left, float top, float right, float bottom) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.textColor);
        this.paint.setTextSize(oth.n(getContext(), 16.0f));
        this.paint.setTextAlign(Paint.Align.CENTER);
        this.paint.setTypeface(ResourcesCompat.getFont(getContext(), R$font.opposans_en_os_medium));
        RectF rectF = new RectF(left, top, right, bottom);
        Paint.FontMetrics fontMetrics = this.paint.getFontMetrics();
        float f = fontMetrics.bottom;
        float fCenterY = rectF.centerY() + (((f - fontMetrics.top) / 2) - f);
        if (!Intrinsics.areEqual(this.todayText, "") && Intrinsics.areEqual(getDate(), LocalDate.now()) && kza.b()) {
            canvas.drawText(this.todayText, rectF.centerX(), fCenterY, this.paint);
        } else {
            canvas.drawText(c3d.h(getDate().getDayOfMonth()), rectF.centerX(), fCenterY, this.paint);
        }
    }

    public final void A(CircleStyle style) {
        this.bgDrawable = getContext().getDrawable(style.getCircleBgId());
        this.textColor = getContext().getColor(style.getTextColor());
    }

    public final void B(@NotNull CircleStyle value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.circleStyle = value;
        A(value);
        View parentView = getParentView();
        if (parentView != null) {
            parentView.invalidate();
        }
    }

    public final void C(@NotNull LocalDate date, @NotNull CircleStyle circleStyle) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(circleStyle, "circleStyle");
        B(circleStyle);
        r(date);
    }

    public final void D(boolean z) {
        this.showBottomDot = z;
    }

    @Override // com.heytap.health.base.view.calendar.a
    public void c() {
        Canvas canvas;
        if (getVisibility() == 4 || (canvas = getCanvas()) == null) {
            return;
        }
        float left = getLeft() + getPadding().left;
        float right = getRight() - getPadding().right;
        float top = getTop() + getPadding().top;
        float bottom = getBottom() - getPadding().bottom;
        a.CircleAttr circleAttrA = a(left, top, right, bottom);
        v(canvas, circleAttrA.getCenterX(), circleAttrA.getCenterY(), circleAttrA.getRadius());
        y(canvas, left, top, right, bottom);
        w(canvas, circleAttrA.getCenterX(), bottom + u(4.0f) + u(this.bottomPointRadius));
        x(canvas, circleAttrA.getCenterX(), circleAttrA.getCenterY());
    }

    public final void x(Canvas canvas, float centerX, float centerY) {
        if (getSelected()) {
            this.paint.setStyle(Paint.Style.STROKE);
            this.paint.setStrokeWidth(o96.a(2.0f));
            this.paint.setColor(w0h.e(this.circleStyle.getSelectedColor()));
            canvas.drawCircle(centerX, centerY, o96.a(22.0f), this.paint);
        }
    }

    @NotNull
    /* renamed from: z, reason: from getter */
    public final CircleStyle getCircleStyle() {
        return this.circleStyle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d73(@NotNull Context context, @NotNull CircleStyle circleStyle, @NotNull RectF padding) {
        super(context, padding);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(circleStyle, "circleStyle");
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.circleStyle = CircleStyle.NormalDay;
        B(circleStyle);
        Paint paint = new Paint();
        this.paint = paint;
        this.textColor = -1;
        this.bottomPointRadius = 4.0f;
        this.todayText = w0h.j(com.heytap.health.base.R$string.lib_base_today_short_text);
        paint.setAntiAlias(true);
        A(circleStyle);
    }
}
