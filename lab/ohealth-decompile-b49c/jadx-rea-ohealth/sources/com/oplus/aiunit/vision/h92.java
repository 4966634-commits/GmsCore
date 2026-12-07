package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RuntimeShader;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.vfxsdk.common.AbsAnimator;
import com.oplus.vfxsdk.common.COEParse;
import com.oplus.vfxsdk.common.a;
import com.oplus.vfxsdk.rsview.AnimatorEffectShader;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¥\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0007*\u0001q\b\u0016\u0018\u0000 u2\u00020\u00012\u00020\u0002:\u0001vB-\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ3\u0010\"\u001a\u00020\r\"\u0004\b\u0000\u0010\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0012\u0010!\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000 \"\u00028\u0000H\u0007¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\r2\u0006\u0010%\u001a\u00020$H\u0015¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0005¢\u0006\u0004\b(\u0010\u000fJ\u0017\u0010+\u001a\u00020\r2\u0006\u0010*\u001a\u00020)H\u0017¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020\u0016H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00102\u001a\u00020\r2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0016H\u0017¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0007H\u0016¢\u0006\u0004\b6\u00107R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b\b\u00107R\"\u0010?\u001a\u00020:8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b\u0019\u0010;\u001a\u0004\b<\u0010=\"\u0004\b8\u0010>R\u001a\u0010D\u001a\u00020@8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\"\u0010A\u001a\u0004\bB\u0010CR\"\u0010K\u001a\u00020E8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010N\u001a\u00020E8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010F\u001a\u0004\bL\u0010H\"\u0004\bM\u0010JR\"\u0010\u0017\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u00105\"\u0004\bR\u0010/R\"\u0010\u0018\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bS\u0010P\u001a\u0004\bT\u00105\"\u0004\bU\u0010/R\"\u0010Y\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bV\u0010P\u001a\u0004\bW\u00105\"\u0004\bX\u0010/R\"\u0010^\u001a\u00020\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bZ\u00109\u001a\u0004\b[\u00107\"\u0004\b\\\u0010]R\u001e\u0010b\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010_8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010j\u001a\u00020g8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010l\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u00109R\u0014\u0010p\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010t\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010s¨\u0006w"}, d2 = {"Lcom/oplus/aiunit/vision/h92;", "Landroid/graphics/drawable/Drawable;", "Lcom/oplus/vfxsdk/common/a;", "Landroid/content/Context;", "context", "", "cozFile", "", "isZip", "Lcom/oplus/aiunit/vision/deh;", "options", "<init>", "(Landroid/content/Context;Ljava/lang/String;ZLcom/oplus/aiunit/vision/deh;)V", "", "g", "()V", "Landroid/view/View;", "hostView", CmcdData.STREAM_TYPE_LIVE, "(Landroid/view/View;)Lcom/oplus/aiunit/vision/h92;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/h92;", "", "offsetx", "offsety", "j", "(II)Lcom/oplus/aiunit/vision/h92;", "Landroid/graphics/RuntimeShader;", "e", "()Landroid/graphics/RuntimeShader;", ExifInterface.GPS_DIRECTION_TRUE, "paraName", "", "value", "k", "(Ljava/lang/String;[Ljava/lang/Object;)V", "Landroid/graphics/Rect;", "bounds", "onBoundsChange", "(Landroid/graphics/Rect;)V", CmcdData.STREAMING_FORMAT_HLS, "Landroid/graphics/Canvas;", "canvas", "draw", "(Landroid/graphics/Canvas;)V", "alpha", "setAlpha", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "setColorFilter", "(Landroid/graphics/ColorFilter;)V", "getOpacity", "()I", "isProjected", "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "Lcom/oplus/vfxsdk/common/AbsAnimator;", "Lcom/oplus/vfxsdk/common/AbsAnimator;", "getAnimator", "()Lcom/oplus/vfxsdk/common/AbsAnimator;", "(Lcom/oplus/vfxsdk/common/AbsAnimator;)V", "animator", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "getMPaint", "()Landroid/graphics/Paint;", "mPaint", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "getMRect", "()Landroid/graphics/RectF;", "setMRect", "(Landroid/graphics/RectF;)V", "mRect", "getMResolution", "setMResolution", "mResolution", "n", "I", "getOffsetx", "setOffsetx", "o", "getOffsety", "setOffsety", TtmlNode.TAG_P, "getMOpacity", "setMOpacity", "mOpacity", "q", "getMIsProjected", "setMIsProjected", "(Z)V", "mIsProjected", "Ljava/lang/ref/WeakReference;", "r", "Ljava/lang/ref/WeakReference;", "weakHostView", "Landroid/view/View$OnAttachStateChangeListener;", CmcdData.STREAMING_FORMAT_SS, "Landroid/view/View$OnAttachStateChangeListener;", "onAttachStateChangeListener", "Lcom/oplus/aiunit/vision/v9o;", "t", "Lcom/oplus/aiunit/vision/v9o;", "utils", "u", "isPlaying", "Lcom/oplus/aiunit/vision/x58;", "v", "Lcom/oplus/aiunit/vision/x58;", "fpsControl", "com/oplus/aiunit/vision/h92$b", "w", "Lcom/oplus/aiunit/vision/h92$b;", "frameCallback", "x", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public class h92 extends Drawable implements com.oplus.vfxsdk.common.a {

    /* renamed from: i, reason: from kotlin metadata */
    public final boolean isZip;

    /* renamed from: j, reason: from kotlin metadata */
    public AbsAnimator animator;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Paint mPaint;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public RectF mRect;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public RectF mResolution;

    /* renamed from: n, reason: from kotlin metadata */
    public int offsetx;

    /* renamed from: o, reason: from kotlin metadata */
    public int offsety;

    /* renamed from: p, reason: from kotlin metadata */
    public int mOpacity;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean mIsProjected;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public WeakReference<View> weakHostView;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public View.OnAttachStateChangeListener onAttachStateChangeListener;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public v9o utils;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean isPlaying;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final x58 fpsControl;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final b frameCallback;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/oplus/aiunit/vision/h92$b", "Landroid/view/Choreographer$FrameCallback;", "", "frameTimeNanos", "", "doFrame", "(J)V", "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b implements Choreographer.FrameCallback {
        public b() {
        }

        @Override // android.view.Choreographer.FrameCallback
        @RequiresApi(33)
        public void doFrame(long frameTimeNanos) {
            View view;
            WeakReference weakReference = h92.this.weakHostView;
            if (weakReference == null || (view = (View) weakReference.get()) == null) {
                return;
            }
            h92 h92Var = h92.this;
            if (h92Var.fpsControl.a()) {
                view.invalidate();
            }
            if (h92Var.isPlaying) {
                Choreographer.getInstance().postFrameCallback(this);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/oplus/aiunit/vision/h92$c", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "v", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "rsview.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            Log.i("COE_LOGGER", "COE:ShadowDrawable=>Host onViewAttachedToWindow");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View v) {
            Intrinsics.checkNotNullParameter(v, "v");
            Log.i("COE_LOGGER", "COE:ShadowDrawable=>Host onViewDetachedFromWindow");
            h92.this.m();
        }
    }

    public /* synthetic */ h92(Context context, String str, boolean z, RuntimeShaderOptions runtimeShaderOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? true : z, (i & 8) != 0 ? new RuntimeShaderOptions(false, false, false, 7, null) : runtimeShaderOptions);
    }

    @Override // com.oplus.vfxsdk.common.a
    public void a(@NotNull String str, boolean z, @Nullable Function0<Unit> function0) {
        a.C0600a.c(this, str, z, function0);
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(33)
    public void draw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        h();
        canvas.drawRect(this.mResolution, this.mPaint);
    }

    @RequiresApi(33)
    @Nullable
    public final RuntimeShader e() {
        AbsAnimator animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.AnimatorEffectShader");
        return ((AnimatorEffectShader) animator).getMEffectShader();
    }

    public void f(@NotNull String str) {
        a.C0600a.e(this, str);
    }

    public final void g() {
        RectF rectF = this.mResolution;
        RectF rectF2 = this.mRect;
        float f = rectF2.left;
        int i = this.offsetx;
        rectF.left = f + i;
        float f2 = rectF2.top;
        int i2 = this.offsety;
        rectF.top = f2 + i2;
        rectF.right = rectF2.right - i;
        rectF.bottom = rectF2.bottom - i2;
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

    @Override // android.graphics.drawable.Drawable
    @Deprecated(message = "Deprecated in Java")
    public int getOpacity() {
        Log.i("COE_LOGGER", "COE:ShadowDrawable=>getOpacity: " + this.mOpacity);
        return this.mOpacity;
    }

    @RequiresApi(33)
    public final void h() {
        double dB = this.utils.b(System.currentTimeMillis() / 1000.0d);
        RuntimeShader runtimeShaderE = e();
        if (runtimeShaderE != null) {
            runtimeShaderE.setFloatUniform("u_time", (float) dB);
        }
        RuntimeShader runtimeShaderE2 = e();
        if (runtimeShaderE2 != null) {
            runtimeShaderE2.setFloatUniform("u_resolution", new float[]{this.mResolution.width(), this.mResolution.height()});
        }
        float[] fArr = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, this.offsetx * (-1.0f), this.offsety * (-1.0f), 1.0f};
        RuntimeShader runtimeShaderE3 = e();
        if (runtimeShaderE3 != null) {
            runtimeShaderE3.setFloatUniform("u_matResolution", fArr);
        }
        AbsAnimator animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.AnimatorEffectShader");
        ((AnimatorEffectShader) animator).A();
    }

    public void i(@NotNull AbsAnimator absAnimator) {
        Intrinsics.checkNotNullParameter(absAnimator, "<set-?>");
        this.animator = absAnimator;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        return this.mIsProjected;
    }

    @NotNull
    public final h92 j(int offsetx, int offsety) {
        this.offsetx = offsetx;
        this.offsety = offsety;
        g();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @RequiresApi(33)
    public final <T> void k(@Nullable String paraName, @NotNull T... value) {
        Intrinsics.checkNotNullParameter(value, "value");
        AbsAnimator animator = getAnimator();
        Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.AnimatorEffectShader");
        Intrinsics.checkNotNull(paraName);
        ((AnimatorEffectShader) animator).s(paraName, Arrays.copyOf(value, value.length));
    }

    @NotNull
    public final h92 l(@Nullable View hostView) {
        Log.i("COE_LOGGER", "COE:ShadowDrawable=>start");
        if (this.isPlaying) {
            return this;
        }
        this.isPlaying = true;
        this.weakHostView = new WeakReference<>(hostView);
        if (hostView != null) {
            c cVar = new c();
            this.onAttachStateChangeListener = cVar;
            Intrinsics.checkNotNull(cVar);
            hostView.addOnAttachStateChangeListener(cVar);
        }
        Choreographer.getInstance().postFrameCallback(this.frameCallback);
        return this;
    }

    @NotNull
    public final h92 m() {
        if (!this.isPlaying) {
            return this;
        }
        this.isPlaying = false;
        WeakReference<View> weakReference = this.weakHostView;
        View view = weakReference != null ? weakReference.get() : null;
        if (view != null) {
            view.removeOnAttachStateChangeListener(this.onAttachStateChangeListener);
        }
        this.weakHostView = null;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    @RequiresApi(33)
    public void onBoundsChange(@NotNull Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        Log.i("COE_LOGGER", "COE:ShadowDrawable=>bounds:" + bounds.width() + Consistents.SPLIT_DOS + bounds.height());
        this.mRect.set(bounds);
        g();
        RuntimeShader runtimeShaderE = e();
        if (runtimeShaderE != null) {
            runtimeShaderE.setFloatUniform("u_resolution", new float[]{this.mResolution.width(), this.mResolution.height()});
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        Log.i("COE_LOGGER", "COE:ShadowDrawable=>setAlpha: " + alpha);
        this.mPaint.setAlpha(alpha);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        Log.i("COE_LOGGER", "COE:ShadowDrawable=>setColorFilter: " + colorFilter);
        this.mPaint.setColorFilter(colorFilter);
    }

    @RequiresApi(33)
    public h92(@NotNull Context context, @NotNull String cozFile, boolean z, @NotNull RuntimeShaderOptions options) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cozFile, "cozFile");
        Intrinsics.checkNotNullParameter(options, "options");
        this.isZip = z;
        Paint paint = new Paint();
        this.mPaint = paint;
        this.mRect = new RectF();
        this.mResolution = new RectF();
        this.mOpacity = -3;
        this.mIsProjected = true;
        this.utils = new v9o();
        this.fpsControl = new x58();
        Log.i("COE_LOGGER", "COE:ShadowDrawable=>construct shadowDrawable");
        InputStream inputStreamOpen = context.getAssets().open(cozFile);
        try {
            COEParse cOEParse = new COEParse();
            Intrinsics.checkNotNull(inputStreamOpen);
            i(new AnimatorEffectShader(cOEParse.parse(ByteStreamsKt.readBytes(inputStreamOpen), z), 0, options, 2, null));
            inputStreamOpen.close();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(inputStreamOpen, null);
            AbsAnimator animator = getAnimator();
            Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type com.oplus.vfxsdk.rsview.AnimatorEffectShader");
            paint.setShader(((AnimatorEffectShader) animator).getMEffectShader());
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            this.utils = new v9o();
            this.frameCallback = new b();
        } finally {
        }
    }
}
