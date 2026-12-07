package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/vy0;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/graphics/Path;", "path", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/graphics/Path;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Paint;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Paint;", "borderPaint", "j", "Landroid/graphics/Path;", "shapePath", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoEditFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/BRingBorderOverlay\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,1024:1\n470#2:1025\n*S KotlinDebug\n*F\n+ 1 VideoEditFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/video/BRingBorderOverlay\n*L\n999#1:1025\n*E\n"})
/* loaded from: classes2.dex */
public final class vy0 extends View {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Paint borderPaint;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public Path shapePath;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy0(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#333333"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(w0h.c(6.0f));
        this.borderPaint = paint;
        setWillNotDraw(false);
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
    }

    public final void a(@Nullable Path path) {
        this.shapePath = path;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Path path = this.shapePath;
        if (path == null) {
            return;
        }
        canvas.save();
        canvas.clipOutPath(path);
        canvas.drawPath(path, this.borderPaint);
        canvas.restore();
    }
}
