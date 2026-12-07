package com.oplus.vfxsdk.rsview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RuntimeShader;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.d92;
import com.oplus.aiunit.vision.e92;
import com.oplus.aiunit.vision.skc;
import com.oplus.aiunit.vision.v9o;
import com.oplus.aiunit.vision.x58;
import com.oplus.vfxsdk.common.AbsAnimator;
import com.oplus.vfxsdk.common.Animator;
import com.oplus.vfxsdk.common.PassParams;
import com.oplus.vfxsdk.common.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@RequiresApi(33)
@Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0007*\u0001P\b\u0017\u0018\u0000 T2\u00020\u00012\u00020\u0002:\u0001UB\u0013\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001d\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB%\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00140\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\r¢\u0006\u0004\b \u0010\u000fJ/\u0010%\u001a\u00020\r2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0015¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020'H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\rH\u0014¢\u0006\u0004\b+\u0010\u000fJ\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0007¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\r2\b\u00100\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010E\u001a\u00020B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010G\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010@R\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010@R\u0016\u0010O\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010@R\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006V"}, d2 = {"Lcom/oplus/vfxsdk/rsview/COERuntimeShaderView;", "Landroid/view/View;", "Lcom/oplus/vfxsdk/common/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "f", "()V", "Lcom/oplus/aiunit/vision/d92;", "listener", "setRuntimeShaderListener", "(Lcom/oplus/aiunit/vision/d92;)V", "Landroid/graphics/RuntimeShader;", "getShader", "()Landroid/graphics/RuntimeShader;", "passId", "c", "(I)Landroid/graphics/RuntimeShader;", "", "getShaders", "()Ljava/util/List;", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "e", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "onDetachedFromWindow", "", "frameTimeNanos", "d", "(J)V", "fps", "setFPS", "(Ljava/lang/Integer;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/graphics/Paint;", "shaderPaint", "Lcom/oplus/vfxsdk/common/AbsAnimator;", "j", "Lcom/oplus/vfxsdk/common/AbsAnimator;", "getAnimator", "()Lcom/oplus/vfxsdk/common/AbsAnimator;", "setAnimator", "(Lcom/oplus/vfxsdk/common/AbsAnimator;)V", "animator", "", "k", "Z", "playing", "Lcom/oplus/aiunit/vision/v9o;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/v9o;", "utils", CmcdData.OBJECT_TYPE_MANIFEST, "drawOnceDirty", "Lcom/oplus/aiunit/vision/x58;", "n", "Lcom/oplus/aiunit/vision/x58;", "fpsControl", "o", "hasLoaded", TtmlNode.TAG_P, "mFirstDrawed", "com/oplus/vfxsdk/rsview/COERuntimeShaderView$b", "q", "Lcom/oplus/vfxsdk/rsview/COERuntimeShaderView$b;", "frameCallback", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOERuntimeShaderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COERuntimeShaderView.kt\ncom/oplus/vfxsdk/rsview/COERuntimeShaderView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,237:1\n1855#2,2:238\n1855#2,2:242\n215#3,2:240\n*S KotlinDebug\n*F\n+ 1 COERuntimeShaderView.kt\ncom/oplus/vfxsdk/rsview/COERuntimeShaderView\n*L\n163#1:238,2\n194#1:242,2\n181#1:240,2\n*E\n"})
/* loaded from: classes12.dex */
public class COERuntimeShaderView extends View implements a {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Paint shaderPaint;

    /* renamed from: j, reason: from kotlin metadata */
    public AbsAnimator animator;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean playing;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public v9o utils;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean drawOnceDirty;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final x58 fpsControl;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean hasLoaded;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean mFirstDrawed;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final b frameCallback;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/vfxsdk/rsview/COERuntimeShaderView$b", "Landroid/view/Choreographer$FrameCallback;", "", "frameTimeNanos", "", "doFrame", "(J)V", "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b implements Choreographer.FrameCallback {
        public b() {
        }

        @Override // android.view.Choreographer.FrameCallback
        @RequiresApi(33)
        public void doFrame(long frameTimeNanos) {
            COERuntimeShaderView.this.d(frameTimeNanos);
            if (COERuntimeShaderView.this.playing) {
                Choreographer.getInstance().postFrameCallback(this);
            }
        }
    }

    public COERuntimeShaderView(@Nullable Context context) {
        super(context);
        Paint paint = new Paint();
        this.shaderPaint = paint;
        this.utils = new v9o();
        this.fpsControl = new x58();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.frameCallback = new b();
    }

    @Override // com.oplus.vfxsdk.common.a
    public void a(@NotNull String str, boolean z, @Nullable Function0<Unit> function0) {
        a.C0600a.c(this, str, z, function0);
    }

    @RequiresApi(33)
    @Nullable
    public final RuntimeShader c(int passId) {
        AbsAnimator animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.MultiPassShader");
        return ((skc) animator).y(passId);
    }

    @RequiresApi(33)
    public final void d(long frameTimeNanos) {
        Iterator<T> it = getShaders().iterator();
        while (it.hasNext()) {
            e92.a(it.next()).setFloatUniform("u_time", (float) this.utils.b(frameTimeNanos / 1.0E9d));
        }
        AbsAnimator animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.MultiPassShader");
        ((skc) animator).B();
        f();
        if (this.fpsControl.a()) {
            invalidate();
        }
        if (!this.mFirstDrawed) {
            this.mFirstDrawed = true;
        }
        if (this.drawOnceDirty) {
            e();
            this.drawOnceDirty = false;
        }
    }

    public final void e() {
        if (this.playing) {
            this.playing = false;
        }
    }

    public final void f() {
        AbsAnimator animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.MultiPassShader");
        if (((skc) animator).A()) {
            AbsAnimator animator2 = getAnimator();
            Intrinsics.checkNotNull(animator2, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.MultiPassShader");
            setRenderEffect(((skc) animator2).x(getWidth(), getHeight()));
        }
    }

    @Nullable
    public HashMap<String, PassParams[]> getAllTrigers() {
        return a.C0600a.a(this);
    }

    @Override // com.oplus.vfxsdk.common.a
    @NotNull
    public AbsAnimator getAnimator() {
        AbsAnimator absAnimator = this.animator;
        if (absAnimator != null) {
            return absAnimator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("animator");
        return null;
    }

    @Nullable
    public HashMap<String, Animator> getAnimators() {
        return a.C0600a.b(this);
    }

    @NotNull
    /* renamed from: getPaint, reason: from getter */
    public final Paint getShaderPaint() {
        return this.shaderPaint;
    }

    @RequiresApi(33)
    @Nullable
    public final RuntimeShader getShader() {
        return c(0);
    }

    @RequiresApi(33)
    @NotNull
    public final List<RuntimeShader> getShaders() {
        AbsAnimator animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.MultiPassShader");
        return ((skc) animator).z();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Log.i("COE_LOGGER", "COERuntimeShader=>onDetachedFromWindow");
        e();
        Choreographer.getInstance().removeFrameCallback(this.frameCallback);
        if (this.hasLoaded) {
            HashMap<String, Animator> animators = getAnimators();
            if (animators != null) {
                Iterator<Map.Entry<String, Animator>> it = animators.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().stop();
                }
            }
            HashMap<String, Animator> animators2 = getAnimators();
            if (animators2 != null) {
                animators2.clear();
            }
        }
        this.shaderPaint.setShader(null);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawPaint(this.shaderPaint);
    }

    @Override // android.view.View
    @RequiresApi(33)
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        if (this.hasLoaded) {
            Iterator<T> it = getShaders().iterator();
            while (it.hasNext()) {
                e92.a(it.next()).setFloatUniform("u_resolution", getWidth(), getHeight());
            }
            f();
        }
    }

    public void setAnimator(@NotNull AbsAnimator absAnimator) {
        Intrinsics.checkNotNullParameter(absAnimator, "<set-?>");
        this.animator = absAnimator;
    }

    public final void setFPS(@Nullable Integer fps) {
        this.fpsControl.b(fps);
    }

    public final void setRuntimeShaderListener(@NotNull d92 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public COERuntimeShaderView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.shaderPaint = paint;
        this.utils = new v9o();
        this.fpsControl = new x58();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.frameCallback = new b();
    }

    public COERuntimeShaderView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.shaderPaint = paint;
        this.utils = new v9o();
        this.fpsControl = new x58();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        this.frameCallback = new b();
    }
}
