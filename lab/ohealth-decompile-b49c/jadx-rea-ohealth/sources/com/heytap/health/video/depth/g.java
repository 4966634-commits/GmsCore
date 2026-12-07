package com.heytap.health.video.depth;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import androidx.media3.common.C;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.Data;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.depth.g;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\n!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\t¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/heytap/health/video/depth/g;", "", "<init>", "()V", "", "values", "Ljava/nio/FloatBuffer;", "g", "([F)Ljava/nio/FloatBuffer;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "", "vertex", "fragment", "c", "(Ljava/lang/String;Ljava/lang/String;)I", "program", "positionHandle", "texCoordHandle", "vertexBuffer", "texCoordBuffer", "", "f", "(IIILjava/nio/FloatBuffer;Ljava/nio/FloatBuffer;)V", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_HLS, "(II)Landroid/graphics/Bitmap;", "e", "(II)I", "colorTexId", "b", "(I)I", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOffscreenOverlayGl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OffscreenOverlayGl.kt\ncom/heytap/health/video/depth/OffscreenOverlayGl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,299:1\n1#2:300\n*E\n"})
/* loaded from: classes10.dex */
public final class g {

    @NotNull
    public static final g a = new g();

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u0003J\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0003J\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\rR\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006 "}, d2 = {"Lcom/heytap/health/video/depth/g$a;", "", "<init>", "()V", "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Landroid/opengl/EGLContext;", "shareContext", "", "c", "(IILandroid/opengl/EGLContext;)V", "b", "(II)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "f", "e", "Landroid/opengl/EGLDisplay;", "Landroid/opengl/EGLDisplay;", "display", "Landroid/opengl/EGLContext;", "context", "Landroid/opengl/EGLSurface;", "Landroid/opengl/EGLSurface;", "surface", "Landroid/opengl/EGLConfig;", "d", "Landroid/opengl/EGLConfig;", DBTableConstants.BreathRateTable.CONFIG, "I", "surfaceWidth", "surfaceHeight", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public EGLDisplay display;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public EGLContext context;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public EGLSurface surface;

        /* renamed from: d, reason: from kotlin metadata */
        @Nullable
        public EGLConfig config;

        /* renamed from: e, reason: from kotlin metadata */
        public int surfaceWidth;

        /* renamed from: f, reason: from kotlin metadata */
        public int surfaceHeight;

        public a() {
            EGLDisplay EGL_NO_DISPLAY = EGL14.EGL_NO_DISPLAY;
            Intrinsics.checkNotNullExpressionValue(EGL_NO_DISPLAY, "EGL_NO_DISPLAY");
            this.display = EGL_NO_DISPLAY;
            EGLContext EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
            Intrinsics.checkNotNullExpressionValue(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
            this.context = EGL_NO_CONTEXT;
            EGLSurface EGL_NO_SURFACE = EGL14.EGL_NO_SURFACE;
            Intrinsics.checkNotNullExpressionValue(EGL_NO_SURFACE, "EGL_NO_SURFACE");
            this.surface = EGL_NO_SURFACE;
        }

        public static /* synthetic */ void d(a aVar, int i, int i2, EGLContext EGL_NO_CONTEXT, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                EGL_NO_CONTEXT = EGL14.EGL_NO_CONTEXT;
                Intrinsics.checkNotNullExpressionValue(EGL_NO_CONTEXT, "EGL_NO_CONTEXT");
            }
            aVar.c(i, i2, EGL_NO_CONTEXT);
        }

        public final void a() {
            EGLDisplay eGLDisplay = this.display;
            EGLSurface eGLSurface = this.surface;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.context);
        }

        public final void b(int width, int height) {
            if (width == this.surfaceWidth && height == this.surfaceHeight) {
                return;
            }
            if (!Intrinsics.areEqual(this.surface, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.display, this.surface);
            }
            e(width, height);
        }

        public final void c(int width, int height, @NotNull EGLContext shareContext) {
            EGLContext shareContext2 = shareContext;
            Intrinsics.checkNotNullParameter(shareContext2, "shareContext");
            EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
            Intrinsics.checkNotNullExpressionValue(eGLDisplayEglGetDisplay, "eglGetDisplay(...)");
            this.display = eGLDisplayEglGetDisplay;
            EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[2], 0, new int[2], 1);
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            EGL14.eglChooseConfig(this.display, new int[]{12352, 4, 12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
            this.config = eGLConfigArr[0];
            if (Intrinsics.areEqual(shareContext2, EGL14.EGL_NO_CONTEXT)) {
                shareContext2 = EGL14.EGL_NO_CONTEXT;
            }
            EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.display, this.config, shareContext2, new int[]{12440, 2, 12344}, 0);
            Intrinsics.checkNotNullExpressionValue(eGLContextEglCreateContext, "eglCreateContext(...)");
            this.context = eGLContextEglCreateContext;
            if (eGLContextEglCreateContext != null && !Intrinsics.areEqual(eGLContextEglCreateContext, EGL14.EGL_NO_CONTEXT)) {
                e(RangesKt.coerceAtLeast(width, 1), RangesKt.coerceAtLeast(height, 1));
                return;
            }
            throw new IllegalStateException(("PbufferEgl eglCreateContext failed share=" + (!Intrinsics.areEqual(shareContext2, EGL14.EGL_NO_CONTEXT)) + " err=" + EGL14.eglGetError()).toString());
        }

        public final void e(int width, int height) {
            this.surfaceWidth = width;
            this.surfaceHeight = height;
            EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(this.display, this.config, new int[]{12375, width, 12374, height, 12344}, 0);
            Intrinsics.checkNotNullExpressionValue(eGLSurfaceEglCreatePbufferSurface, "eglCreatePbufferSurface(...)");
            this.surface = eGLSurfaceEglCreatePbufferSurface;
            a();
        }

        public final void f() {
            EGLDisplay eGLDisplay = this.display;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            if (!Intrinsics.areEqual(this.surface, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.display, this.surface);
            }
            EGL14.eglDestroyContext(this.display, this.context);
            EGL14.eglTerminate(this.display);
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/video/depth/g$b;", "", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "<init>", "(Landroid/graphics/SurfaceTexture;)V", "", "maxWaitMs", "", "c", "(J)Z", "", "e", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/SurfaceTexture;", "Ljava/util/concurrent/locks/ReentrantLock;", "b", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/locks/Condition;", "frameReady", "", "d", "I", "pendingFrames", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOffscreenOverlayGl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OffscreenOverlayGl.kt\ncom/heytap/health/video/depth/OffscreenOverlayGl$SurfaceTextureFrameGate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,299:1\n1#2:300\n*E\n"})
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final SurfaceTexture surfaceTexture;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final ReentrantLock lock;

        /* renamed from: c, reason: from kotlin metadata */
        public final Condition frameReady;

        /* renamed from: d, reason: from kotlin metadata */
        public int pendingFrames;

        public b(@NotNull SurfaceTexture surfaceTexture) {
            Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
            this.surfaceTexture = surfaceTexture;
            ReentrantLock reentrantLock = new ReentrantLock();
            this.lock = reentrantLock;
            this.frameReady = reentrantLock.newCondition();
            surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.oplus.aiunit.vision.oed
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    g.b.b(this.i, surfaceTexture2);
                }
            });
        }

        public static final void b(b bVar, SurfaceTexture surfaceTexture) {
            ReentrantLock reentrantLock = bVar.lock;
            reentrantLock.lock();
            try {
                bVar.pendingFrames++;
                bVar.frameReady.signalAll();
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }

        public static /* synthetic */ boolean d(b bVar, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = 800;
            }
            return bVar.c(j);
        }

        public final boolean c(long maxWaitMs) {
            Object objM4889constructorimpl;
            ReentrantLock reentrantLock = this.lock;
            reentrantLock.lock();
            try {
                if (this.pendingFrames <= 0) {
                    this.frameReady.awaitNanos(RangesKt.coerceAtLeast(maxWaitMs, 1L) * 1000000);
                }
                if (this.pendingFrames <= 0) {
                    reentrantLock.unlock();
                    return false;
                }
                this.pendingFrames = 0;
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
                try {
                    Result.Companion companion = Result.INSTANCE;
                    this.surfaceTexture.updateTexImage();
                    objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                return Result.m4896isSuccessimpl(objM4889constructorimpl);
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }

        public final void e() {
            this.surfaceTexture.setOnFrameAvailableListener(null);
            ReentrantLock reentrantLock = this.lock;
            reentrantLock.lock();
            try {
                this.pendingFrames = 0;
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public static final int d(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        return iGlCreateShader;
    }

    public final int a() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        GLES20.glBindTexture(36197, iArr[0]);
        GLES20.glTexParameteri(36197, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(36197, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        return iArr[0];
    }

    public final int b(int colorTexId) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        int i = iArr[0];
        if (i == 0) {
            throw new IllegalStateException("glGenFramebuffers failed");
        }
        GLES20.glBindFramebuffer(36160, i);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, colorTexId, 0);
        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        GLES20.glBindFramebuffer(36160, 0);
        if (iGlCheckFramebufferStatus == 36053) {
            return i;
        }
        throw new IllegalStateException(("framebuffer incomplete status=0x" + Integer.toHexString(iGlCheckFramebufferStatus)).toString());
    }

    public final int c(@NotNull String vertex, @NotNull String fragment) {
        Intrinsics.checkNotNullParameter(vertex, "vertex");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        int iD = d(35633, vertex);
        int iD2 = d(35632, fragment);
        int iGlCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(iGlCreateProgram, iD);
        GLES20.glAttachShader(iGlCreateProgram, iD2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glDeleteShader(iD);
        GLES20.glDeleteShader(iD2);
        return iGlCreateProgram;
    }

    public final int e(int width, int height) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i = iArr[0];
        if (i == 0) {
            throw new IllegalStateException("glGenTextures failed for rgba output");
        }
        GLES20.glBindTexture(3553, i);
        GLES20.glTexParameteri(3553, 10241, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, Data.MAX_DATA_BYTES, C.TEXTURE_MIN_FILTER_LINEAR);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexImage2D(3553, 0, 6408, RangesKt.coerceAtLeast(width, 1), RangesKt.coerceAtLeast(height, 1), 0, 6408, 5121, null);
        GLES20.glBindTexture(3553, 0);
        return i;
    }

    public final void f(int program, int positionHandle, int texCoordHandle, @NotNull FloatBuffer vertexBuffer, @NotNull FloatBuffer texCoordBuffer) {
        Intrinsics.checkNotNullParameter(vertexBuffer, "vertexBuffer");
        Intrinsics.checkNotNullParameter(texCoordBuffer, "texCoordBuffer");
        vertexBuffer.position(0);
        GLES20.glEnableVertexAttribArray(positionHandle);
        GLES20.glVertexAttribPointer(positionHandle, 2, 5126, false, 0, (Buffer) vertexBuffer);
        texCoordBuffer.position(0);
        GLES20.glEnableVertexAttribArray(texCoordHandle);
        GLES20.glVertexAttribPointer(texCoordHandle, 2, 5126, false, 0, (Buffer) texCoordBuffer);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(positionHandle);
        GLES20.glDisableVertexAttribArray(texCoordHandle);
    }

    @NotNull
    public final FloatBuffer g(@NotNull float[] values) {
        Intrinsics.checkNotNullParameter(values, "values");
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(values.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(values);
        floatBufferAsFloatBuffer.position(0);
        Intrinsics.checkNotNullExpressionValue(floatBufferAsFloatBuffer, "apply(...)");
        return floatBufferAsFloatBuffer;
    }

    @NotNull
    public final Bitmap h(int width, int height) {
        int i = width * height;
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i * 4).order(ByteOrder.LITTLE_ENDIAN);
        GLES20.glReadPixels(0, 0, width, height, 6408, 5121, byteBufferOrder);
        int[] iArr = new int[i];
        byteBufferOrder.rewind();
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = ((byteBufferOrder.get() & 255) << 16) | ((byteBufferOrder.get() & 255) << 24) | ((byteBufferOrder.get() & 255) << 8) | (byteBufferOrder.get() & 255);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int[] iArr2 = new int[width];
        for (int i3 = 0; i3 < height; i3++) {
            System.arraycopy(iArr, i3 * width, iArr2, 0, width);
            bitmapCreateBitmap.setPixels(iArr2, 0, width, 0, (height - 1) - i3, width, 1);
        }
        return bitmapCreateBitmap;
    }
}
