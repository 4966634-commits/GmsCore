package com.heytap.sports.track.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.sports.track.widget.TrackAniCurve;
import com.oplus.aiunit.vision.w0h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\u001fR\u0017\u0010%\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u0019R(\u00100\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b.\u0010)\"\u0004\b/\u0010\u0019R\"\u00107\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0017\u0010=\u001a\u0002088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010C\u001a\u00020>8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010F\u001a\u00020>8\u0006¢\u0006\f\n\u0004\bD\u0010@\u001a\u0004\bE\u0010BR\u0017\u0010I\u001a\u0002088\u0006¢\u0006\f\n\u0004\bG\u0010:\u001a\u0004\bH\u0010<R\u0017\u0010L\u001a\u00020>8\u0006¢\u0006\f\n\u0004\bJ\u0010@\u001a\u0004\bK\u0010BR\u0017\u0010O\u001a\u00020>8\u0006¢\u0006\f\n\u0004\bM\u0010@\u001a\u0004\bN\u0010BR$\u0010W\u001a\u0004\u0018\u00010P8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\"\u0010]\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010\u001d¨\u0006^"}, d2 = {"Lcom/heytap/sports/track/widget/TrackAniCurve;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "speeds", "setSpeedsData", "(Ljava/util/List;)V", "", "progress", "setProgress", "(F)V", "b", "()V", "d", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "getDp5", "()I", "dp5", "j", "Ljava/util/List;", "getSpeeds", "()Ljava/util/List;", "setSpeeds", "", "Landroid/graphics/PointF;", "k", "getCoordinates", "setCoordinates", "coordinates", CmcdData.STREAM_TYPE_LIVE, "Landroid/graphics/PointF;", "getCurrentPoint", "()Landroid/graphics/PointF;", "setCurrentPoint", "(Landroid/graphics/PointF;)V", "currentPoint", "Landroid/graphics/Path;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/graphics/Path;", "getPath", "()Landroid/graphics/Path;", "path", "Landroid/graphics/Paint;", "n", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "paint", "o", "getProgPaint", "progPaint", TtmlNode.TAG_P, "getProgShaderPath", "progShaderPath", "q", "getDotPaint", "dotPaint", "r", "getLinePaint", "linePaint", "Landroid/graphics/LinearGradient;", CmcdData.STREAMING_FORMAT_SS, "Landroid/graphics/LinearGradient;", "getProgressGradient", "()Landroid/graphics/LinearGradient;", "setProgressGradient", "(Landroid/graphics/LinearGradient;)V", "progressGradient", "t", UserInfo.SEX_FEMALE, "getProg", "()F", "setProg", "prog", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTrackAniCurve.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackAniCurve.kt\ncom/heytap/sports/track/widget/TrackAniCurve\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1999#2,14:202\n2423#2,14:216\n1878#2,3:230\n*S KotlinDebug\n*F\n+ 1 TrackAniCurve.kt\ncom/heytap/sports/track/widget/TrackAniCurve\n*L\n122#1:202,14\n125#1:216,14\n133#1:230,3\n*E\n"})
/* loaded from: classes7.dex */
public final class TrackAniCurve extends View {

    /* renamed from: i, reason: from kotlin metadata */
    public final int dp5;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public List<? extends TimeStampedData> speeds;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public List<PointF> coordinates;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public PointF currentPoint;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Path path;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Paint paint;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Paint progPaint;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Path progShaderPath;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Paint dotPaint;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Paint linePaint;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public LinearGradient progressGradient;

    /* renamed from: t, reason: from kotlin metadata */
    public float prog;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TrackAniCurve(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit c(TrackAniCurve trackAniCurve) {
        trackAniCurve.d();
        return Unit.INSTANCE;
    }

    public final void b() {
        if (this.speeds.isEmpty()) {
            return;
        }
        ThreadsKt.thread$default(false, false, null, null, 0, new Function0() { // from class: com.oplus.aiunit.vision.umn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniCurve.c(this.i);
            }
        }, 31, null);
    }

    public final void d() {
        Object next;
        if (this.speeds.isEmpty()) {
            return;
        }
        Iterator<T> it = this.speeds.iterator();
        Object next2 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float y = ((TimeStampedData) next).getY();
                do {
                    Object next3 = it.next();
                    float y2 = ((TimeStampedData) next3).getY();
                    if (Float.compare(y, y2) < 0) {
                        next = next3;
                        y = y2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        TimeStampedData timeStampedData = (TimeStampedData) next;
        Iterator<T> it2 = this.speeds.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                float y3 = ((TimeStampedData) next2).getY();
                do {
                    Object next4 = it2.next();
                    float y4 = ((TimeStampedData) next4).getY();
                    if (Float.compare(y3, y4) > 0) {
                        next2 = next4;
                        y3 = y4;
                    }
                } while (it2.hasNext());
            }
        }
        TimeStampedData timeStampedData2 = (TimeStampedData) next2;
        float width = getWidth() / this.speeds.size();
        float height = getHeight() - (this.dp5 * 2);
        Intrinsics.checkNotNull(timeStampedData);
        float y5 = timeStampedData.getY();
        Intrinsics.checkNotNull(timeStampedData2);
        float y6 = height / (y5 - timeStampedData2.getY());
        this.path.reset();
        this.coordinates.clear();
        int i = 0;
        for (Object obj : this.speeds) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PointF pointF = new PointF(i * width, ((timeStampedData.getY() - ((TimeStampedData) obj).getY()) * y6) + this.dp5);
            this.coordinates.add(pointF);
            if (this.path.isEmpty()) {
                this.path.moveTo(pointF.x, pointF.y);
            } else {
                this.path.lineTo(pointF.x, pointF.y);
            }
            i = i2;
        }
        if (this.coordinates.isEmpty()) {
            return;
        }
        this.progShaderPath.reset();
        this.progShaderPath.addPath(this.path);
        this.progShaderPath.lineTo(((PointF) CollectionsKt.last((List) this.coordinates)).x, getHeight());
        this.progShaderPath.lineTo(((PointF) CollectionsKt.first((List) this.coordinates)).x, getHeight());
        this.progShaderPath.close();
        postInvalidate();
    }

    @NotNull
    public final List<PointF> getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    public final PointF getCurrentPoint() {
        return this.currentPoint;
    }

    @NotNull
    public final Paint getDotPaint() {
        return this.dotPaint;
    }

    public final int getDp5() {
        return this.dp5;
    }

    @NotNull
    public final Paint getLinePaint() {
        return this.linePaint;
    }

    @NotNull
    public final Paint getPaint() {
        return this.paint;
    }

    @NotNull
    public final Path getPath() {
        return this.path;
    }

    public final float getProg() {
        return this.prog;
    }

    @NotNull
    public final Paint getProgPaint() {
        return this.progPaint;
    }

    @NotNull
    public final Path getProgShaderPath() {
        return this.progShaderPath;
    }

    @Nullable
    public final LinearGradient getProgressGradient() {
        return this.progressGradient;
    }

    @NotNull
    public final List<TimeStampedData> getSpeeds() {
        return this.speeds;
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawPath(this.path, this.paint);
        if (this.currentPoint.x > 0.0f) {
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, this.prog * getWidth(), getHeight());
            this.progPaint.setShader(this.progressGradient);
            this.progPaint.setStyle(Paint.Style.FILL);
            canvas.drawPath(this.progShaderPath, this.progPaint);
            this.progPaint.setShader(null);
            this.progPaint.setStyle(Paint.Style.STROKE);
            canvas.drawPath(this.path, this.progPaint);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, h, new int[]{Color.parseColor("#33FFFFFF"), 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.progressGradient = linearGradient;
        Paint paint = this.linePaint;
        Intrinsics.checkNotNull(linearGradient);
        paint.setShader(linearGradient);
        b();
    }

    public final void setCoordinates(@NotNull List<PointF> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.coordinates = list;
    }

    public final void setCurrentPoint(@NotNull PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "<set-?>");
        this.currentPoint = pointF;
    }

    public final void setProg(float f) {
        this.prog = f;
    }

    public final void setProgress(float progress) {
        if (this.coordinates.isEmpty()) {
            return;
        }
        this.prog = progress;
        this.currentPoint = this.coordinates.get((int) ((r0.size() - 1) * progress));
        postInvalidate();
    }

    public final void setProgressGradient(@Nullable LinearGradient linearGradient) {
        this.progressGradient = linearGradient;
    }

    public final void setSpeeds(@NotNull List<? extends TimeStampedData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.speeds = list;
    }

    public final void setSpeedsData(@NotNull List<? extends TimeStampedData> speeds) {
        Intrinsics.checkNotNullParameter(speeds, "speeds");
        this.speeds = speeds;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TrackAniCurve(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ TrackAniCurve(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TrackAniCurve(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dp5 = w0h.b(5.0f);
        this.speeds = new ArrayList();
        this.coordinates = new ArrayList();
        this.currentPoint = new PointF(0.0f, 0.0f);
        this.path = new Path();
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#33FFFFFF"));
        paint.setStrokeWidth(w0h.c(1.0f));
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setPathEffect(new CornerPathEffect(10.0f));
        this.paint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.parseColor("#B3FFFFFF"));
        paint2.setStrokeWidth(w0h.c(1.0f));
        paint2.setStrokeJoin(join);
        paint2.setStyle(style);
        paint2.setPathEffect(new CornerPathEffect(10.0f));
        this.progPaint = paint2;
        this.progShaderPath = new Path();
        Paint paint3 = new Paint(1);
        paint3.setColor(-1);
        paint3.setStrokeWidth(w0h.c(5.0f));
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        this.dotPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(-1);
        paint4.setStrokeWidth(w0h.c(1.0f));
        paint4.setStrokeCap(cap);
        this.linePaint = paint4;
    }
}
