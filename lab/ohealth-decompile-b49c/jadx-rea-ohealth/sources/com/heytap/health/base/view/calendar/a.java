package com.heytap.health.base.view.calendar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.o96;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\b&\u0018\u00002\u00020\u0001:\u0003\u0014!\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0012\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010 J-\u0010!\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010\u000e\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u00101\u001a\u0004\b6\u00103\"\u0004\b7\u00105R\"\u0010\u000f\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u00101\u001a\u0004\b8\u00103\"\u0004\b9\u00105R\"\u0010\u0010\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00101\u001a\u0004\b0\u00103\"\u0004\b;\u00105R\"\u0010B\u001a\u00020<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010I\u001a\u00020C8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\b:\u0010F\"\u0004\bG\u0010HR$\u0010O\u001a\u0004\u0018\u00010J8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010K\u001a\u0004\bD\u0010L\"\u0004\bM\u0010NR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bP\u0010R\"\u0004\bS\u0010TR\u0017\u0010V\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b8\u0010=\u001a\u0004\bU\u0010?R\"\u0010\\\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bW\u0010Y\"\u0004\bZ\u0010[¨\u0006]"}, d2 = {"Lcom/heytap/health/base/view/calendar/a;", "", "Landroid/content/Context;", "context", "Landroid/graphics/RectF;", "padding", "<init>", "(Landroid/content/Context;Landroid/graphics/RectF;)V", "Landroid/graphics/Canvas;", "canvas", "Landroid/view/View;", "parentView", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "", TtmlNode.TAG_P, "(Landroid/graphics/Canvas;Landroid/view/View;FFFF)V", "c", "()V", "Lcom/heytap/health/base/view/calendar/a$a;", "circleAttr", "Lcom/heytap/health/base/view/calendar/a$b;", "drawRect", "b", "(Landroid/graphics/Canvas;Lcom/heytap/health/base/view/calendar/a$a;Lcom/heytap/health/base/view/calendar/a$b;)V", "x", "y", "", "q", "(FF)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(FFFF)Lcom/heytap/health/base/view/calendar/a$a;", "Landroid/content/Context;", "f", "()Landroid/content/Context;", "Landroid/graphics/RectF;", "j", "()Landroid/graphics/RectF;", "setPadding", "(Landroid/graphics/RectF;)V", "Landroid/graphics/Canvas;", "e", "()Landroid/graphics/Canvas;", "setCanvas", "(Landroid/graphics/Canvas;)V", "d", UserInfo.SEX_FEMALE, CmcdData.STREAMING_FORMAT_HLS, "()F", "setLeft", "(F)V", "n", "setTop", CmcdData.STREAM_TYPE_LIVE, "setRight", "g", "setBottom", "", "I", "o", "()I", "t", "(I)V", "visibility", "Ljava/time/LocalDate;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/time/LocalDate;", "()Ljava/time/LocalDate;", "r", "(Ljava/time/LocalDate;)V", "date", "Lcom/heytap/health/base/view/calendar/a$c;", "Lcom/heytap/health/base/view/calendar/a$c;", "()Lcom/heytap/health/base/view/calendar/a$c;", "setOnClickDayListener", "(Lcom/heytap/health/base/view/calendar/a$c;)V", "onClickDayListener", "k", "Landroid/view/View;", "()Landroid/view/View;", "setParentView", "(Landroid/view/View;)V", "getSuggestedRadius", "suggestedRadius", CmcdData.OBJECT_TYPE_MANIFEST, "Z", "()Z", CmcdData.STREAMING_FORMAT_SS, "(Z)V", "selected", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public RectF padding;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Canvas canvas;

    /* renamed from: d, reason: from kotlin metadata */
    public float left;

    /* renamed from: e, reason: from kotlin metadata */
    public float top;

    /* renamed from: f, reason: from kotlin metadata */
    public float right;

    /* renamed from: g, reason: from kotlin metadata */
    public float bottom;

    /* renamed from: h, reason: from kotlin metadata */
    public int visibility;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public LocalDate date;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public c onClickDayListener;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public View parentView;

    /* renamed from: l, reason: from kotlin metadata */
    public final int suggestedRadius;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean selected;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/base/view/calendar/a$a;", "", "", "centerX", "centerY", "radius", "<init>", "(FFF)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "()F", "b", "c", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.base.view.calendar.a$a, reason: collision with other inner class name and from toString */
    public static final /* data */ class CircleAttr {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final float centerX;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float centerY;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float radius;

        public CircleAttr(float f, float f2, float f3) {
            this.centerX = f;
            this.centerY = f2;
            this.radius = f3;
        }

        /* renamed from: a, reason: from getter */
        public final float getCenterX() {
            return this.centerX;
        }

        /* renamed from: b, reason: from getter */
        public final float getCenterY() {
            return this.centerY;
        }

        /* renamed from: c, reason: from getter */
        public final float getRadius() {
            return this.radius;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CircleAttr)) {
                return false;
            }
            CircleAttr circleAttr = (CircleAttr) other;
            return Float.compare(this.centerX, circleAttr.centerX) == 0 && Float.compare(this.centerY, circleAttr.centerY) == 0 && Float.compare(this.radius, circleAttr.radius) == 0;
        }

        public int hashCode() {
            return (((Float.hashCode(this.centerX) * 31) + Float.hashCode(this.centerY)) * 31) + Float.hashCode(this.radius);
        }

        @NotNull
        public String toString() {
            return "CircleAttr(centerX=" + this.centerX + ", centerY=" + this.centerY + ", radius=" + this.radius + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u001c\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/base/view/calendar/a$b;", "", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "<init>", "(FFFF)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()F", "b", "c", "d", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", UserInfo.SEX_FEMALE, "getLeft", "getTop", "getRight", "getBottom", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.base.view.calendar.a$b, reason: from toString */
    public static final /* data */ class DrawRect {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final float left;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final float top;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final float right;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final float bottom;

        public DrawRect(float f, float f2, float f3, float f4) {
            this.left = f;
            this.top = f2;
            this.right = f3;
            this.bottom = f4;
        }

        /* renamed from: a, reason: from getter */
        public final float getLeft() {
            return this.left;
        }

        /* renamed from: b, reason: from getter */
        public final float getTop() {
            return this.top;
        }

        /* renamed from: c, reason: from getter */
        public final float getRight() {
            return this.right;
        }

        /* renamed from: d, reason: from getter */
        public final float getBottom() {
            return this.bottom;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DrawRect)) {
                return false;
            }
            DrawRect drawRect = (DrawRect) other;
            return Float.compare(this.left, drawRect.left) == 0 && Float.compare(this.top, drawRect.top) == 0 && Float.compare(this.right, drawRect.right) == 0 && Float.compare(this.bottom, drawRect.bottom) == 0;
        }

        public int hashCode() {
            return (((((Float.hashCode(this.left) * 31) + Float.hashCode(this.top)) * 31) + Float.hashCode(this.right)) * 31) + Float.hashCode(this.bottom);
        }

        @NotNull
        public String toString() {
            return "DrawRect(left=" + this.left + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/health/base/view/calendar/a$c;", "", "Ljava/time/LocalDate;", "date", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;)V", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {
        default void a(@NotNull LocalDate date) {
            Intrinsics.checkNotNullParameter(date, "date");
        }
    }

    public a(@NotNull Context context, @NotNull RectF padding) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.context = context;
        this.padding = padding;
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        this.date = localDateNow;
        this.suggestedRadius = o96.a(33.0f);
    }

    @NotNull
    public final CircleAttr a(float left, float top, float right, float bottom) {
        float f = 2;
        return new CircleAttr((right + left) / f, (top + bottom) / f, RangesKt.coerceAtMost(Math.abs(right - left), Math.abs(bottom - top)) / f);
    }

    public void b(@NotNull Canvas canvas, @NotNull CircleAttr circleAttr, @NotNull DrawRect drawRect) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(circleAttr, "circleAttr");
        Intrinsics.checkNotNullParameter(drawRect, "drawRect");
    }

    public void c() {
        Canvas canvas;
        if (this.visibility == 4 || (canvas = this.canvas) == null) {
            return;
        }
        float f = this.left;
        RectF rectF = this.padding;
        float f2 = f + rectF.left;
        float f3 = this.right - rectF.right;
        float f4 = this.top + rectF.top;
        float f5 = this.bottom - rectF.bottom;
        b(canvas, a(f2, f4, f3, f5), new DrawRect(f2, f4, f3, f5));
    }

    /* renamed from: d, reason: from getter */
    public final float getBottom() {
        return this.bottom;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final Canvas getCanvas() {
        return this.canvas;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    /* renamed from: h, reason: from getter */
    public final float getLeft() {
        return this.left;
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final c getOnClickDayListener() {
        return this.onClickDayListener;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final RectF getPadding() {
        return this.padding;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final View getParentView() {
        return this.parentView;
    }

    /* renamed from: l, reason: from getter */
    public final float getRight() {
        return this.right;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* renamed from: n, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    /* renamed from: o, reason: from getter */
    public final int getVisibility() {
        return this.visibility;
    }

    public final void p(@Nullable Canvas canvas, @NotNull View parentView, float left, float top, float right, float bottom) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.canvas = canvas;
        this.left = left;
        this.right = right;
        this.top = top;
        this.bottom = bottom;
        this.parentView = parentView;
        float f = ((right - left) - this.suggestedRadius) / 2;
        this.padding = new RectF(f, 0.0f, f, 0.0f);
    }

    public final boolean q(float x, float y) {
        float f = this.left;
        if (x > this.right || f > x) {
            return false;
        }
        return y <= this.bottom && this.top <= y;
    }

    public final void r(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "<set-?>");
        this.date = localDate;
    }

    public final void s(boolean z) {
        this.selected = z;
    }

    public final void setOnClickDayListener(@Nullable c cVar) {
        this.onClickDayListener = cVar;
    }

    public final void t(int i) {
        this.visibility = i;
    }
}
