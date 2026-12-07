package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.view.Surface;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.internal.export.ExportGl;
import com.heytap.health.video.render.VideoOrientation;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001:\u0001/B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u001b¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0010¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0010¢\u0006\u0004\b&\u0010%J\u0019\u0010)\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0010H\u0002¢\u0006\u0004\b/\u0010%J\u000f\u00100\u001a\u00020\u0010H\u0002¢\u0006\u0004\b0\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00102R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00102R\u0014\u00107\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00102R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010F\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010H\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u00102R\u0016\u0010J\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u00102R\u0016\u0010L\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u00102R\u0016\u0010N\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u00102R\u0016\u0010P\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u00102R\u0016\u0010R\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u00102R\u0016\u0010T\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u00102R\u0016\u0010V\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u00102R\u0016\u0010X\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u00102R\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010^\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010[¨\u0006_"}, d2 = {"Lcom/oplus/aiunit/vision/tfi;", "Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;", "Landroid/content/Context;", "context", "", "outWidth", "outHeight", "singleWidth", "singleHeight", "leftRotationDegrees", "rightRotationDegrees", "<init>", "(Landroid/content/Context;IIIIII)V", "Landroid/net/Uri;", "leftUri", "rightUri", "", "f", "(Landroid/net/Uri;Landroid/net/Uri;)V", "Landroid/view/Surface;", "inputSurface", "Landroid/opengl/EGLSurface;", "b", "(Landroid/view/Surface;)Landroid/opengl/EGLSurface;", "surface", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/opengl/EGLSurface;)V", "", "exportPtsUs", "", "c", "(J)Z", "encoderSurface", "ptsUs", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/opengl/EGLSurface;J)V", "d", "()V", "g", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "onFrameAvailable", "(Landroid/graphics/SurfaceTexture;)V", "Lcom/oplus/aiunit/vision/tfi$a;", "slot", "e", "(Lcom/oplus/aiunit/vision/tfi$a;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "j", "Landroid/content/Context;", "I", "k", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "halfWidth", "Lcom/oplus/aiunit/vision/wa7;", "o", "Lcom/oplus/aiunit/vision/wa7;", "egl", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/tfi$a;", "leftSlot", "q", "rightSlot", "Lcom/oplus/aiunit/vision/qb3;", "r", "Lcom/oplus/aiunit/vision/qb3;", "leftDecoder", CmcdData.STREAMING_FORMAT_SS, "rightDecoder", "t", "program", "u", "posHandle", "v", "uvHandle", "w", "texHandle", "x", "texMatrixHandle", "y", "visibleHandle", "z", "panHandle", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "rotationHandle", "B", "colorTransferHandle", "Ljava/nio/FloatBuffer;", "C", "Ljava/nio/FloatBuffer;", "vertexBuffer", "D", "uvBuffer", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSideBySideExportEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SideBySideExportEngine.kt\ncom/heytap/health/video/internal/export/SideBySideGlPipeline\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,409:1\n1#2:410\n*E\n"})
/* loaded from: classes10.dex */
public final class tfi implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: A, reason: from kotlin metadata */
    public int rotationHandle;

    /* renamed from: B, reason: from kotlin metadata */
    public int colorTransferHandle;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer uvBuffer;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: j, reason: from kotlin metadata */
    public final int outWidth;

    /* renamed from: k, reason: from kotlin metadata */
    public final int outHeight;

    /* renamed from: l, reason: from kotlin metadata */
    public final int singleWidth;

    /* renamed from: m, reason: from kotlin metadata */
    public final int singleHeight;

    /* renamed from: n, reason: from kotlin metadata */
    public final int halfWidth;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final wa7 egl;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final a leftSlot;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final a rightSlot;

    /* renamed from: r, reason: from kotlin metadata */
    public qb3 leftDecoder;

    /* renamed from: s, reason: from kotlin metadata */
    public qb3 rightDecoder;

    /* renamed from: t, reason: from kotlin metadata */
    public int program;

    /* renamed from: u, reason: from kotlin metadata */
    public int posHandle;

    /* renamed from: v, reason: from kotlin metadata */
    public int uvHandle;

    /* renamed from: w, reason: from kotlin metadata */
    public int texHandle;

    /* renamed from: x, reason: from kotlin metadata */
    public int texMatrixHandle;

    /* renamed from: y, reason: from kotlin metadata */
    public int visibleHandle;

    /* renamed from: z, reason: from kotlin metadata */
    public int panHandle;

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R$\u0010 \u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR$\u0010%\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020!8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$R$\u0010)\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020&8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u001f\u0010'\u001a\u0004\b\u001c\u0010(R\u0017\u0010-\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b\"\u0010,R\u0014\u00100\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010/R\u001c\u00105\u001a\n 2*\u0004\u0018\u000101018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010\u0019¨\u00068"}, d2 = {"Lcom/oplus/aiunit/vision/tfi$a;", "", "", "label", "", "rotationDegrees", "bufferWidth", "bufferHeight", "<init>", "(Ljava/lang/String;III)V", "Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;", "listener", "", "initTexture", "(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;)V", CmcdData.STREAMING_FORMAT_HLS, "()V", "", "maxWaitMs", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "b", "I", "c", "()I", "d", "value", "e", "g", "textureId", "Landroid/graphics/SurfaceTexture;", "f", "Landroid/graphics/SurfaceTexture;", "()Landroid/graphics/SurfaceTexture;", "surfaceTexture", "Landroid/view/Surface;", "Landroid/view/Surface;", "()Landroid/view/Surface;", "surface", "", "[F", "()[F", "texMatrix", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "frameLock", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "j", "Ljava/util/concurrent/locks/Condition;", "frameReady", "k", "pendingFrames", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata */
        public final int rotationDegrees;

        /* renamed from: c, reason: from kotlin metadata */
        public final int bufferWidth;

        /* renamed from: d, reason: from kotlin metadata */
        public final int bufferHeight;

        /* renamed from: e, reason: from kotlin metadata */
        public int textureId;

        /* renamed from: f, reason: from kotlin metadata */
        public SurfaceTexture surfaceTexture;

        /* renamed from: g, reason: from kotlin metadata */
        public Surface surface;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final float[] texMatrix;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final ReentrantLock frameLock;

        /* renamed from: j, reason: from kotlin metadata */
        public final Condition frameReady;

        /* renamed from: k, reason: from kotlin metadata */
        public int pendingFrames;

        public a(@NotNull String label, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.rotationDegrees = i;
            this.bufferWidth = i2;
            this.bufferHeight = i3;
            this.texMatrix = new float[16];
            ReentrantLock reentrantLock = new ReentrantLock();
            this.frameLock = reentrantLock;
            this.frameReady = reentrantLock.newCondition();
        }

        public static /* synthetic */ boolean b(a aVar, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = 800;
            }
            return aVar.a(j);
        }

        public final boolean a(long maxWaitMs) {
            ReentrantLock reentrantLock = this.frameLock;
            reentrantLock.lock();
            try {
                if (this.pendingFrames <= 0) {
                    this.frameReady.awaitNanos(RangesKt.coerceAtLeast(maxWaitMs, 1L) * 1000000);
                }
                if (this.pendingFrames > 0) {
                    this.pendingFrames = 0;
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                    e().updateTexImage();
                    e().getTransformMatrix(this.texMatrix);
                    return true;
                }
                tho.e("SideBySideGlPipeline", this.label + " awaitFrame timeout");
                reentrantLock.unlock();
                return false;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        /* renamed from: c, reason: from getter */
        public final int getRotationDegrees() {
            return this.rotationDegrees;
        }

        @NotNull
        public final Surface d() {
            Surface surface = this.surface;
            if (surface != null) {
                return surface;
            }
            Intrinsics.throwUninitializedPropertyAccessException("surface");
            return null;
        }

        @NotNull
        public final SurfaceTexture e() {
            SurfaceTexture surfaceTexture = this.surfaceTexture;
            if (surfaceTexture != null) {
                return surfaceTexture;
            }
            Intrinsics.throwUninitializedPropertyAccessException("surfaceTexture");
            return null;
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final float[] getTexMatrix() {
            return this.texMatrix;
        }

        /* renamed from: g, reason: from getter */
        public final int getTextureId() {
            return this.textureId;
        }

        public final void h() {
            ReentrantLock reentrantLock = this.frameLock;
            reentrantLock.lock();
            try {
                this.pendingFrames++;
                this.frameReady.signalAll();
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        public final void i() {
            d().release();
            e().release();
            int i = this.textureId;
            if (i != 0) {
                GLES20.glDeleteTextures(1, new int[]{i}, 0);
                this.textureId = 0;
            }
        }

        public final void initTexture(@NotNull SurfaceTexture.OnFrameAvailableListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.textureId = na7.a.b();
            SurfaceTexture surfaceTexture = new SurfaceTexture(this.textureId);
            surfaceTexture.setDefaultBufferSize(RangesKt.coerceAtLeast(this.bufferWidth, 1), RangesKt.coerceAtLeast(this.bufferHeight, 1));
            Handler handlerF = ExportGl.a.f();
            if (handlerF != null) {
                surfaceTexture.setOnFrameAvailableListener(listener, handlerF);
            } else {
                surfaceTexture.setOnFrameAvailableListener(listener);
            }
            surfaceTexture.getTransformMatrix(this.texMatrix);
            this.surfaceTexture = surfaceTexture;
            this.surface = new Surface(e());
        }
    }

    public tfi(@NotNull Context context, int i, int i2, int i3, int i4, int i5, int i6) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.outWidth = i;
        this.outHeight = i2;
        this.singleWidth = i3;
        this.singleHeight = i4;
        this.halfWidth = i / 2;
        wa7 wa7Var = new wa7(i, i2, iho.a.i(), null, 8, null);
        this.egl = wa7Var;
        VideoOrientation videoOrientation = VideoOrientation.a;
        a aVar = new a(TtmlNode.LEFT, videoOrientation.f(i5), i3, i4);
        this.leftSlot = aVar;
        a aVar2 = new a(TtmlNode.RIGHT, videoOrientation.f(i6), i3, i4);
        this.rightSlot = aVar2;
        this.posHandle = -1;
        this.uvHandle = -1;
        this.texHandle = -1;
        this.texMatrixHandle = -1;
        this.visibleHandle = -1;
        this.panHandle = -1;
        this.rotationHandle = -1;
        this.colorTransferHandle = -1;
        na7 na7Var = na7.a;
        this.vertexBuffer = na7Var.c(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        this.uvBuffer = na7Var.c(new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        wa7Var.b();
        int iF = na7.f(na7Var, "\n            attribute vec4 aPosition;\n            attribute vec4 aTexCoord;\n            varying vec2 vDisplayCoord;\n            void main() {\n                gl_Position = aPosition;\n                vDisplayCoord = aTexCoord.xy;\n            }\n        ", ql5.a.g(), null, 4, null);
        this.program = iF;
        this.posHandle = GLES20.glGetAttribLocation(iF, "aPosition");
        this.uvHandle = GLES20.glGetAttribLocation(this.program, "aTexCoord");
        this.texHandle = GLES20.glGetUniformLocation(this.program, "uTexture");
        this.texMatrixHandle = GLES20.glGetUniformLocation(this.program, "uTexMatrix");
        this.visibleHandle = GLES20.glGetUniformLocation(this.program, "uVisible");
        this.panHandle = GLES20.glGetUniformLocation(this.program, "uPan");
        this.rotationHandle = GLES20.glGetUniformLocation(this.program, "uRotation");
        this.colorTransferHandle = GLES20.glGetUniformLocation(this.program, "uColorTransfer");
        aVar.initTexture(this);
        aVar2.initTexture(this);
        this.leftDecoder = new qb3(aVar.d(), 0L, 64, 2, null);
        this.rightDecoder = new qb3(aVar2.d(), 0L, 64, 2, null);
        wa7Var.a();
    }

    public final void a() {
        this.vertexBuffer.position(0);
        GLES20.glEnableVertexAttribArray(this.posHandle);
        GLES20.glVertexAttribPointer(this.posHandle, 2, 5126, false, 0, (Buffer) this.vertexBuffer);
        this.uvBuffer.position(0);
        GLES20.glEnableVertexAttribArray(this.uvHandle);
        GLES20.glVertexAttribPointer(this.uvHandle, 2, 5126, false, 0, (Buffer) this.uvBuffer);
    }

    @NotNull
    public final EGLSurface b(@NotNull Surface inputSurface) {
        Intrinsics.checkNotNullParameter(inputSurface, "inputSurface");
        this.egl.b();
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.egl.getDisplay(), this.egl.getCom.heytap.databaseengineservice.db.table.DBTableConstants.BreathRateTable.CONFIG java.lang.String(), inputSurface, new int[]{12344}, 0);
        if (Intrinsics.areEqual(eGLSurfaceEglCreateWindowSurface, EGL14.EGL_NO_SURFACE)) {
            throw new IllegalArgumentException("eglCreateWindowSurface failed");
        }
        Intrinsics.checkNotNull(eGLSurfaceEglCreateWindowSurface);
        return eGLSurfaceEglCreateWindowSurface;
    }

    public final boolean c(long exportPtsUs) {
        qb3 qb3Var = this.leftDecoder;
        if (qb3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftDecoder");
            qb3Var = null;
        }
        boolean z = qb3Var.d(exportPtsUs) && a.b(this.leftSlot, 0L, 1, null);
        qb3 qb3Var2 = this.rightDecoder;
        if (qb3Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightDecoder");
            qb3Var2 = null;
        }
        return z && (qb3Var2.d(exportPtsUs) && a.b(this.rightSlot, 0L, 1, null));
    }

    public final void d() {
        this.egl.a();
    }

    public final void e(a slot) {
        int i = this.program;
        if (i == 0) {
            return;
        }
        GLES20.glUseProgram(i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, slot.getTextureId());
        GLES20.glUniform1i(this.texHandle, 0);
        GLES20.glUniformMatrix4fv(this.texMatrixHandle, 1, false, slot.getTexMatrix(), 0);
        GLES20.glUniform2f(this.visibleHandle, 1.0f, 1.0f);
        GLES20.glUniform2f(this.panHandle, 0.0f, 0.0f);
        GLES20.glUniform1i(this.rotationHandle, slot.getRotationDegrees());
        GLES20.glUniform1i(this.colorTransferHandle, 3);
        a();
        GLES20.glDrawArrays(5, 0, 4);
        j();
        GLES20.glBindTexture(36197, 0);
    }

    public final void f(@NotNull Uri leftUri, @NotNull Uri rightUri) {
        Intrinsics.checkNotNullParameter(leftUri, "leftUri");
        Intrinsics.checkNotNullParameter(rightUri, "rightUri");
        qb3 qb3Var = this.leftDecoder;
        qb3 qb3Var2 = null;
        if (qb3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftDecoder");
            qb3Var = null;
        }
        qb3Var.i(this.context, leftUri);
        qb3 qb3Var3 = this.rightDecoder;
        if (qb3Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightDecoder");
        } else {
            qb3Var2 = qb3Var3;
        }
        qb3Var2.i(this.context, rightUri);
    }

    public final void g() {
        this.egl.b();
        qb3 qb3Var = this.leftDecoder;
        qb3 qb3Var2 = null;
        if (qb3Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftDecoder");
            qb3Var = null;
        }
        qb3Var.l();
        qb3 qb3Var3 = this.rightDecoder;
        if (qb3Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightDecoder");
        } else {
            qb3Var2 = qb3Var3;
        }
        qb3Var2.l();
        this.leftSlot.i();
        this.rightSlot.i();
        int i = this.program;
        if (i != 0) {
            GLES20.glDeleteProgram(i);
            this.program = 0;
        }
        this.egl.i();
    }

    public final void h(@Nullable EGLSurface surface) {
        if (surface == null || Intrinsics.areEqual(surface, EGL14.EGL_NO_SURFACE)) {
            return;
        }
        this.egl.b();
        EGL14.eglDestroySurface(this.egl.getDisplay(), surface);
    }

    public final void i(@NotNull EGLSurface encoderSurface, long ptsUs) {
        Intrinsics.checkNotNullParameter(encoderSurface, "encoderSurface");
        this.egl.b();
        if (!EGL14.eglMakeCurrent(this.egl.getDisplay(), encoderSurface, encoderSurface, this.egl.getContext())) {
            throw new IllegalArgumentException("eglMakeCurrent encoder failed");
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        GLES20.glViewport(0, 0, this.halfWidth, this.outHeight);
        e(this.leftSlot);
        int i = this.halfWidth;
        GLES20.glViewport(i, 0, i, this.outHeight);
        e(this.rightSlot);
        EGLExt.eglPresentationTimeANDROID(this.egl.getDisplay(), encoderSurface, ptsUs * 1000);
        if (!EGL14.eglSwapBuffers(this.egl.getDisplay(), encoderSurface)) {
            throw new IllegalArgumentException("eglSwapBuffers failed");
        }
        if (!EGL14.eglMakeCurrent(this.egl.getDisplay(), this.egl.getSurface(), this.egl.getSurface(), this.egl.getContext())) {
            throw new IllegalArgumentException("eglMakeCurrent pbuffer restore failed");
        }
    }

    public final void j() {
        GLES20.glDisableVertexAttribArray(this.posHandle);
        GLES20.glDisableVertexAttribArray(this.uvHandle);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(@Nullable SurfaceTexture surfaceTexture) {
        if (Intrinsics.areEqual(surfaceTexture, this.leftSlot.e())) {
            this.leftSlot.h();
        } else if (Intrinsics.areEqual(surfaceTexture, this.rightSlot.e())) {
            this.rightSlot.h();
        }
    }
}
