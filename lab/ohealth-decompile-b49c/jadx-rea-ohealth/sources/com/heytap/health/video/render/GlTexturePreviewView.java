package com.heytap.health.video.render;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Display;
import android.view.TextureView;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.video.render.GlTexturePreviewView;
import com.oplus.aiunit.vision.oe8;
import com.oplus.aiunit.vision.pe8;
import com.oplus.aiunit.vision.qe8;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00192\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014H\u0016¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010\u001fJ\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u001fJ\r\u0010$\u001a\u00020\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000eH\u0016¢\u0006\u0004\b&\u0010\u001fJ\r\u0010'\u001a\u00020\u000e¢\u0006\u0004\b'\u0010\u001fJ%\u0010(\u001a\u00020\u000e2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014¢\u0006\u0004\b(\u0010)R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010*R\u001a\u0010/\u001a\u00020+8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0017\u0010,\u001a\u0004\b-\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00101R*\u00107\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u0010!R\u0016\u0010;\u001a\u0004\u0018\u0001088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/heytap/health/video/render/GlTexturePreviewView;", "Landroid/widget/FrameLayout;", "Lcom/oplus/aiunit/vision/pe8;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "eglContextClientVersion", "renderMode", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/oplus/aiunit/vision/qe8;", "renderer", "", "setRenderer", "(Lcom/oplus/aiunit/vision/qe8;)V", "mode", "setRenderMode", "(I)V", "Lkotlin/Function0;", "block", "", "j", "(Lkotlin/jvm/functions/Function0;)Z", ExifInterface.GPS_DIRECTION_TRUE, "", "timeoutMs", TtmlNode.TAG_P, "(JLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function0;)V", "g", "f", "e", "()Z", CmcdData.STREAM_TYPE_LIVE, "k", CmcdData.OBJECT_TYPE_MANIFEST, "(JLkotlin/jvm/functions/Function0;)V", "I", "Lcom/oplus/aiunit/vision/oe8;", "Lcom/oplus/aiunit/vision/oe8;", "getEglThread", "()Lcom/oplus/aiunit/vision/oe8;", "eglThread", "Landroid/view/TextureView;", "Landroid/view/TextureView;", "textureView", "Lkotlin/jvm/functions/Function0;", "getOnSurfaceTextureReleased", "()Lkotlin/jvm/functions/Function0;", "setOnSurfaceTextureReleased", "onSurfaceTextureReleased", "Landroid/view/Display;", "getPreviewDisplay", "()Landroid/view/Display;", "previewDisplay", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGlTexturePreviewView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GlTexturePreviewView.kt\ncom/heytap/health/video/render/GlTexturePreviewView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
/* loaded from: classes10.dex */
public class GlTexturePreviewView extends FrameLayout implements pe8 {

    /* renamed from: i, reason: from kotlin metadata */
    public final int eglContextClientVersion;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final oe8 eglThread;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final TextureView textureView;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Function0<Unit> onSurfaceTextureReleased;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ'\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/heytap/health/video/render/GlTexturePreviewView$a", "Landroid/view/TextureView$SurfaceTextureListener;", "Landroid/graphics/SurfaceTexture;", "surface", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", "onSurfaceTextureAvailable", "(Landroid/graphics/SurfaceTexture;II)V", "onSurfaceTextureSizeChanged", "", "onSurfaceTextureDestroyed", "(Landroid/graphics/SurfaceTexture;)Z", "onSurfaceTextureUpdated", "(Landroid/graphics/SurfaceTexture;)V", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements TextureView.SurfaceTextureListener {
        public a() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            GlTexturePreviewView.this.getEglThread().y(surface, width, height);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            Function0<Unit> onSurfaceTextureReleased = GlTexturePreviewView.this.getOnSurfaceTextureReleased();
            if (onSurfaceTextureReleased != null) {
                onSurfaceTextureReleased.invoke();
            }
            return GlTexturePreviewView.this.getEglThread().A(surface);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
            Intrinsics.checkNotNullParameter(surface, "surface");
            GlTexturePreviewView.this.getEglThread().B(surface, width, height);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
            Intrinsics.checkNotNullParameter(surface, "surface");
        }
    }

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R$\u0010\b\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u0002\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"com/heytap/health/video/render/GlTexturePreviewView$b", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "d", "(Ljava/lang/Object;)V", "value", "", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "c", "(Ljava/lang/Throwable;)V", StravaActivity.ERROR, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public T value;

        /* renamed from: b, reason: from kotlin metadata */
        public Throwable error;

        /* renamed from: a, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        public final T b() {
            return this.value;
        }

        public final void c(Throwable th) {
            this.error = th;
        }

        public final void d(T t) {
            this.value = t;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GlTexturePreviewView(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void h(Function0 function0) {
        function0.invoke();
    }

    public static /* synthetic */ void n(GlTexturePreviewView glTexturePreviewView, long j, Function0 function0, int i, Object obj) throws InterruptedException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runOnGlThreadAwaiting");
        }
        if ((i & 1) != 0) {
            j = 100;
        }
        glTexturePreviewView.m(j, function0);
    }

    public static final Unit o(Function0 function0, CountDownLatch countDownLatch) {
        function0.invoke();
        countDownLatch.countDown();
        return Unit.INSTANCE;
    }

    public static final Unit q(GlTexturePreviewView glTexturePreviewView, b bVar, Function0 function0, CountDownLatch countDownLatch) {
        try {
            if (glTexturePreviewView.eglThread.s()) {
                bVar.d(function0.invoke());
            } else {
                bVar.c(new IllegalStateException("preview EGL not current"));
            }
        } finally {
            try {
                return Unit.INSTANCE;
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    public void a() {
        this.eglThread.J();
    }

    public final boolean e() {
        return this.eglThread.v();
    }

    public final void f() {
        this.eglThread.w();
    }

    public final void g() {
        this.eglThread.x();
    }

    @NotNull
    public final oe8 getEglThread() {
        return this.eglThread;
    }

    @Nullable
    public final Function0<Unit> getOnSurfaceTextureReleased() {
        return this.onSurfaceTextureReleased;
    }

    @Override // com.oplus.aiunit.vision.pe8
    @Nullable
    public Display getPreviewDisplay() {
        return getDisplay();
    }

    @Override // com.oplus.aiunit.vision.pe8
    public void i(@NotNull final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        post(new Runnable() { // from class: com.oplus.aiunit.vision.ue8
            @Override // java.lang.Runnable
            public final void run() {
                GlTexturePreviewView.h(block);
            }
        });
    }

    public final boolean j(@NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return this.eglThread.E(block);
    }

    public final void k() throws InterruptedException {
        l();
    }

    public void l() throws InterruptedException {
        this.eglThread.H(true);
    }

    public final void m(long timeoutMs, @NotNull final Function0<Unit> block) throws InterruptedException {
        Intrinsics.checkNotNullParameter(block, "block");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (j(new Function0() { // from class: com.oplus.aiunit.vision.te8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GlTexturePreviewView.o(block, countDownLatch);
            }
        })) {
            countDownLatch.await(timeoutMs, TimeUnit.MILLISECONDS);
        }
    }

    public final <T> T p(long timeoutMs, @NotNull final Function0<? extends T> block) throws Throwable {
        Intrinsics.checkNotNullParameter(block, "block");
        final b bVar = new b();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        j(new Function0() { // from class: com.oplus.aiunit.vision.se8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GlTexturePreviewView.q(this.i, bVar, block, countDownLatch);
            }
        });
        if (countDownLatch.await(timeoutMs, TimeUnit.MILLISECONDS)) {
            Throwable error = bVar.getError();
            if (error == null) {
                return (T) bVar.b();
            }
            throw error;
        }
        throw new IllegalStateException(("runOnPreviewGl timeout " + timeoutMs + "ms").toString());
    }

    public final void setOnSurfaceTextureReleased(@Nullable Function0<Unit> function0) {
        this.onSurfaceTextureReleased = function0;
    }

    public final void setRenderMode(int mode) {
        this.eglThread.L(mode);
    }

    public final void setRenderer(@NotNull qe8 renderer) {
        Intrinsics.checkNotNullParameter(renderer, "renderer");
        this.eglThread.N(renderer);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GlTexturePreviewView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GlTexturePreviewView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GlTexturePreviewView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 2 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GlTexturePreviewView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.eglContextClientVersion = i;
        oe8 oe8Var = new oe8(i, i2);
        this.eglThread = oe8Var;
        TextureView textureView = new TextureView(context);
        this.textureView = textureView;
        textureView.setOpaque(false);
        setBackgroundColor(0);
        addView(textureView, new FrameLayout.LayoutParams(-1, -1));
        oe8Var.P();
        textureView.setSurfaceTextureListener(new a());
    }
}
