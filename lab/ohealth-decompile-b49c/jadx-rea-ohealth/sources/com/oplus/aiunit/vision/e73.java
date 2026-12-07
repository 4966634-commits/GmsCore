package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.view.calendar.a;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00152\u00020\u0001:\u0001LB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J7\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ'\u0010 \u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!J\u001d\u0010%\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J'\u0010/\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u001d\u00103\u001a\u00020\b2\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\r¢\u0006\u0004\b3\u00104R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\"\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u00102\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010B\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010<R\u0014\u0010D\u001a\u00020\u000b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bC\u0010:R\"\u0010K\u001a\u00020E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006M"}, d2 = {"Lcom/oplus/aiunit/vision/e73;", "Lcom/heytap/health/base/view/calendar/a;", "Landroid/content/Context;", "context", "Landroid/graphics/RectF;", "padding", "<init>", "(Landroid/content/Context;Landroid/graphics/RectF;)V", "", "z", "()V", "", "dpValue", "", "u", "(F)I", "Landroid/graphics/Canvas;", "canvas", "circleX", "circleY", "radius", "v", "(Landroid/graphics/Canvas;FFF)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "x", "(Landroid/graphics/Canvas;FFFF)V", "y", "centerX", "centerY", "w", "(Landroid/graphics/Canvas;FF)V", "percent", "Ljava/time/LocalDate;", "date", "B", "(FLjava/time/LocalDate;)V", "", "todayText", "D", "(Ljava/lang/String;)V", "Lcom/heytap/health/base/view/calendar/a$a;", "circleAttr", "Lcom/heytap/health/base/view/calendar/a$b;", "drawRect", "b", "(Landroid/graphics/Canvas;Lcom/heytap/health/base/view/calendar/a$a;Lcom/heytap/health/base/view/calendar/a$b;)V", "color", "textColor", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(II)V", "Landroid/graphics/Paint;", "n", "Landroid/graphics/Paint;", "paint", "o", UserInfo.SEX_FEMALE, TtmlNode.TAG_P, "I", "bgColor", "q", "r", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_SS, "bottomPointColor", "t", "bottomPointRadius", "", "Z", "getShowBottomDot", "()Z", "C", "(Z)V", "showBottomDot", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class e73 extends com.heytap.health.base.view.calendar.a {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: o, reason: from kotlin metadata */
    public float percent;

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

    public /* synthetic */ e73(Context context, RectF rectF, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? new RectF(0.0f, 0.0f, 0.0f, 0.0f) : rectF);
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
        if (this.showBottomDot) {
            this.paint.setStyle(Paint.Style.FILL);
            this.paint.setColor(this.bottomPointColor);
            canvas.drawCircle(centerX, centerY, u(4.0f), this.paint);
        }
    }

    private final void x(Canvas canvas, float left, float top, float right, float bottom) {
        if (this.percent > 0.0f) {
            this.paint.setStyle(Paint.Style.STROKE);
            float fA = oth.a(getContext(), 3.0f);
            this.paint.setStrokeWidth(fA);
            this.paint.setColor(getContext().getColor(com.heytap.health.step.R$color.step_FF29CD68));
            this.paint.setStrokeCap(Paint.Cap.ROUND);
            a.CircleAttr circleAttrA = a(left, top, right, bottom);
            float f = fA / 2;
            canvas.drawArc(new RectF((circleAttrA.getCenterX() - circleAttrA.getRadius()) + f, (circleAttrA.getCenterY() - circleAttrA.getRadius()) + f, (circleAttrA.getCenterX() + circleAttrA.getRadius()) - f, (circleAttrA.getCenterY() + circleAttrA.getRadius()) - f), 270.0f, this.percent * LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE, false, this.paint);
        }
    }

    private final void y(Canvas canvas, float left, float top, float right, float bottom) {
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.textColor);
        this.paint.setStrokeWidth(2.0f);
        this.paint.setTextSize(oth.n(getContext(), 16.0f));
        this.paint.setTextAlign(Paint.Align.CENTER);
        RectF rectF = new RectF(left, top, right, bottom);
        Paint.FontMetrics fontMetrics = this.paint.getFontMetrics();
        float f = fontMetrics.bottom;
        float fCenterY = rectF.centerY() + (((f - fontMetrics.top) / 2) - f);
        if (Intrinsics.areEqual(this.todayText, "") || !Intrinsics.areEqual(getDate(), LocalDate.now())) {
            canvas.drawText(c3d.h(getDate().getDayOfMonth()), rectF.centerX(), fCenterY, this.paint);
        } else {
            canvas.drawText(this.todayText, rectF.centerX(), fCenterY, this.paint);
        }
    }

    private final void z() {
        float f = this.percent;
        if (f >= 1.0f) {
            this.bgColor = getContext().getColor(com.heytap.health.step.R$color.step_FF29CD68);
            this.textColor = getContext().getColor(com.heytap.health.base.R$color.lib_base_colorWhite);
        } else if (f == 0.0f) {
            this.bgColor = getContext().getColor(com.heytap.health.step.R$color.step_0A000000);
            this.textColor = getContext().getColor(com.heytap.health.step.R$color.step_color_8C000000);
        } else {
            this.bgColor = getContext().getColor(com.heytap.health.step.R$color.step_0A000000);
            this.textColor = getContext().getColor(com.heytap.health.base.R$color.lib_base_colorBlack);
        }
    }

    public final void A(int color, int textColor) {
        this.bgColor = color;
        this.textColor = textColor;
    }

    public final void B(float percent, @NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        this.percent = percent;
        r(date);
        z();
    }

    public final void C(boolean z) {
        this.showBottomDot = z;
    }

    public final void D(@NotNull String todayText) {
        Intrinsics.checkNotNullParameter(todayText, "todayText");
        this.todayText = todayText;
    }

    @Override // com.heytap.health.base.view.calendar.a
    public void b(@NotNull Canvas canvas, @NotNull a.CircleAttr circleAttr, @NotNull a.DrawRect drawRect) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(circleAttr, "circleAttr");
        Intrinsics.checkNotNullParameter(drawRect, "drawRect");
        float left = drawRect.getLeft();
        float top = drawRect.getTop();
        float right = drawRect.getRight();
        float bottom = drawRect.getBottom();
        v(canvas, circleAttr.getCenterX(), circleAttr.getCenterY(), circleAttr.getRadius());
        x(canvas, left, top, right, bottom);
        y(canvas, left, top, right, bottom);
        w(canvas, circleAttr.getCenterX(), bottom + u(4.0f) + u(this.bottomPointRadius));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e73(@NotNull Context context, @NotNull RectF padding) {
        super(context, padding);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Paint paint = new Paint();
        this.paint = paint;
        int i = com.heytap.health.step.R$color.step_FF29CD68;
        this.bgColor = context.getColor(i);
        this.textColor = context.getColor(com.heytap.health.step.R$color.step_color_8C000000);
        this.todayText = "";
        this.bottomPointColor = context.getColor(i);
        this.bottomPointRadius = 4.0f;
        paint.setAntiAlias(true);
        z();
    }
}
