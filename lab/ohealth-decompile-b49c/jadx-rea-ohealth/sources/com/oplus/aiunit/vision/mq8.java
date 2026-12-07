package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.Surface;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.heytap.health.video.internal.playback.HdrSdrGlSurfaceView;
import com.heytap.health.video.model.SeekMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001kB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\bJ\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\bJ\r\u0010+\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\bJ\u001f\u00100\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\bJ\u000f\u00103\u001a\u00020,H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u0010\bJ\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\bJ\u001f\u0010:\u001a\u00020\u00062\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u000207H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\u00062\u0006\u0010<\u001a\u000207H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\bJ\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\bJ\u000f\u0010D\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\bJ\u000f\u0010E\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010FR\u0014\u0010I\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010RR\u0018\u0010U\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010TR\u0016\u0010W\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010VR\u0016\u0010Y\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u0016\u0010[\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010ZR\u0016\u0010]\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010VR \u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060_0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010`R \u0010b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060_0^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010`R\u0016\u0010d\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010VR\u0016\u0010f\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010VR\u0016\u0010h\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010VR\u0016\u0010j\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010Z¨\u0006l"}, d2 = {"Lcom/oplus/aiunit/vision/mq8;", "Lcom/oplus/aiunit/vision/aio;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()V", "B", "", "startPaused", "C", "(Z)V", "Landroid/view/ViewGroup;", "parent", ExifInterface.LONGITUDE_EAST, "(Landroid/view/ViewGroup;)V", "Lcom/oplus/aiunit/vision/dpe;", "spec", "Lcom/oplus/aiunit/vision/cpe;", "listener", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/dpe;Lcom/oplus/aiunit/vision/cpe;)V", "Landroid/net/Uri;", "uri", "setVideoUri", "(Landroid/net/Uri;)V", "Lcom/oplus/aiunit/vision/hpe;", "setPresentationShape", "(Lcom/oplus/aiunit/vision/hpe;)V", "", "widthPx", "heightPx", "j", "(II)V", "y", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z", "isPlaying", "()Z", "t", CmcdData.STREAMING_FORMAT_SS, "K", "", "positionMs", "Lcom/heytap/health/video/model/SeekMode;", "mode", "q", "(JLcom/heytap/health/video/model/SeekMode;)V", "g", "getCurrentPositionMs", "()J", "play", "pause", "", "dxNormalized", "dyNormalized", "n", "(FF)V", "scaleFactor", "o", "(F)V", "Lcom/oplus/aiunit/vision/i9n;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/i9n;", "d", "b", "c", "release", "Landroid/content/Context;", "Lcom/heytap/health/video/internal/playback/HdrSdrGlSurfaceView;", "Lcom/heytap/health/video/internal/playback/HdrSdrGlSurfaceView;", "glView", "Landroid/view/Surface;", "k", "Landroid/view/Surface;", "previewSurface", "Lcom/oplus/aiunit/vision/ip8;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/ip8;", "decoderPlayer", "Landroid/net/Uri;", "videoUri", "Lcom/oplus/aiunit/vision/cpe;", "playbackListener", "Z", "prepared", TtmlNode.TAG_P, "preparedNotified", "J", "lastPositionNotifyUptimeMs", "r", "mainTrackVideoLayoutReady", "", "Lkotlinx/coroutines/CancellableContinuation;", "Ljava/util/List;", "previewSurfaceReadyWaiters", "mainTrackVideoLayoutWaiters", "u", "hostSuppressesPlayback", "v", "resumeMainWhenHostResumes", "w", "decoderReleasedForExport", "x", "savedPositionMs", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHdrSdrPlaybackEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrSdrPlaybackEngine.kt\ncom/heytap/health/video/internal/playback/HdrSdrPlaybackEngine\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,372:1\n351#2,11:373\n351#2,11:384\n1#3:395\n1869#4,2:396\n1869#4,2:398\n*S KotlinDebug\n*F\n+ 1 HdrSdrPlaybackEngine.kt\ncom/heytap/health/video/internal/playback/HdrSdrPlaybackEngine\n*L\n99#1:373,11\n115#1:384,11\n285#1:396,2\n293#1:398,2\n*E\n"})
/* loaded from: classes10.dex */
public final class mq8 implements aio {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context appContext;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final HdrSdrGlSurfaceView glView;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Surface previewSurface;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public ip8 decoderPlayer;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public Uri videoUri;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public cpe playbackListener;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean prepared;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean preparedNotified;

    /* renamed from: q, reason: from kotlin metadata */
    public long lastPositionNotifyUptimeMs;

    /* renamed from: r, reason: from kotlin metadata */
    public volatile boolean mainTrackVideoLayoutReady;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final List<CancellableContinuation<Unit>> previewSurfaceReadyWaiters;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final List<CancellableContinuation<Unit>> mainTrackVideoLayoutWaiters;

    /* renamed from: u, reason: from kotlin metadata */
    public boolean hostSuppressesPlayback;

    /* renamed from: v, reason: from kotlin metadata */
    public boolean resumeMainWhenHostResumes;

    /* renamed from: w, reason: from kotlin metadata */
    public volatile boolean decoderReleasedForExport;

    /* renamed from: x, reason: from kotlin metadata */
    public long savedPositionMs;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHdrSdrPlaybackEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrSdrPlaybackEngine.kt\ncom/heytap/health/video/internal/playback/HdrSdrPlaybackEngine$awaitPreviewSurfaceReady$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n1#2:373\n*E\n"})
    public static final class b implements Function1<Throwable, Unit> {
        public final /* synthetic */ CancellableContinuation<Unit> j;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CancellableContinuation<? super Unit> cancellableContinuation) {
            this.j = cancellableContinuation;
        }

        public final void a(Throwable th) {
            List list = mq8.this.previewSurfaceReadyWaiters;
            mq8 mq8Var = mq8.this;
            CancellableContinuation<Unit> cancellableContinuation = this.j;
            synchronized (list) {
                mq8Var.previewSurfaceReadyWaiters.remove(cancellableContinuation);
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHdrSdrPlaybackEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrSdrPlaybackEngine.kt\ncom/heytap/health/video/internal/playback/HdrSdrPlaybackEngine$awaitStageVideoLayoutReady$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n1#2:373\n*E\n"})
    public static final class c implements Function1<Throwable, Unit> {
        public final /* synthetic */ CancellableContinuation<Unit> j;

        /* JADX WARN: Multi-variable type inference failed */
        public c(CancellableContinuation<? super Unit> cancellableContinuation) {
            this.j = cancellableContinuation;
        }

        public final void a(Throwable th) {
            List list = mq8.this.mainTrackVideoLayoutWaiters;
            mq8 mq8Var = mq8.this;
            CancellableContinuation<Unit> cancellableContinuation = this.j;
            synchronized (list) {
                mq8Var.mainTrackVideoLayoutWaiters.remove(cancellableContinuation);
                Unit unit = Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mq8(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        HdrSdrGlSurfaceView hdrSdrGlSurfaceView = new HdrSdrGlSurfaceView(appContext, null, 2, 0 == true ? 1 : 0);
        this.glView = hdrSdrGlSurfaceView;
        this.previewSurfaceReadyWaiters = new ArrayList();
        this.mainTrackVideoLayoutWaiters = new ArrayList();
        hdrSdrGlSurfaceView.setOnSurfaceReadyListener(new Function1() { // from class: com.oplus.aiunit.vision.gq8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return mq8.r(this.i, (Surface) obj);
            }
        });
    }

    private final void A() {
        List<CancellableContinuation> list;
        synchronized (this.previewSurfaceReadyWaiters) {
            list = CollectionsKt.toList(this.previewSurfaceReadyWaiters);
            this.previewSurfaceReadyWaiters.clear();
        }
        for (CancellableContinuation cancellableContinuation : list) {
            if (cancellableContinuation.isActive()) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
            }
        }
    }

    public static /* synthetic */ void D(mq8 mq8Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        mq8Var.C(z);
    }

    public static final Unit F(mq8 mq8Var, long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (jUptimeMillis - mq8Var.lastPositionNotifyUptimeMs >= 50) {
            mq8Var.lastPositionNotifyUptimeMs = jUptimeMillis;
            cpe cpeVar = mq8Var.playbackListener;
            if (cpeVar != null) {
                cpeVar.b(j);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit G(mq8 mq8Var, Throwable cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        cpe cpeVar = mq8Var.playbackListener;
        if (cpeVar != null) {
            cpeVar.onError(cause);
        }
        return Unit.INSTANCE;
    }

    public static final Unit H(final mq8 mq8Var, final int i, final int i2, int i3, final int i4, final int i5, final int i6, final int i7, final float f) {
        final int i8 = ((i3 % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) + LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE) % LiveWatchFaceEditor.DEFAULT_PREVIEW_SIZE;
        final int i9 = (i8 == 90 || i8 == 270) ? i2 : i;
        final int i10 = (i8 == 90 || i8 == 270) ? i : i2;
        mq8Var.glView.post(new Runnable() { // from class: com.oplus.aiunit.vision.kq8
            @Override // java.lang.Runnable
            public final void run() {
                mq8.I(this.i, i9, i10, i, i2, i8, i4, i5, i6, i7, f);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void I(final mq8 mq8Var, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f) {
        mq8Var.glView.setVideoAspect(i / RangesKt.coerceAtLeast(i2, 1));
        mq8Var.glView.V(i3, i4);
        mq8Var.glView.setVideoRotation(i5);
        mq8Var.glView.setColorStandard(i6);
        mq8Var.glView.setColorTransfer(i7);
        mq8Var.glView.setColorRange(i8);
        mq8Var.glView.setBitDepth(i9);
        mq8Var.glView.setHdrPeakLuminance(f);
        mq8Var.glView.j(new Function0() { // from class: com.oplus.aiunit.vision.lq8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return mq8.J(this.i);
            }
        });
        if (mq8Var.preparedNotified) {
            return;
        }
        mq8Var.preparedNotified = true;
        cpe cpeVar = mq8Var.playbackListener;
        if (cpeVar != null) {
            ip8 ip8Var = mq8Var.decoderPlayer;
            cpeVar.a(ip8Var != null ? ip8Var.v() : 0L, i, i2);
        }
        tho.d("HdrSdrPlaybackEngine", "HDR->SDR preview decoder meta " + i + "x" + i2 + " rotation=" + i5 + " standard=" + i6 + " transfer=" + i7 + " range=" + i8 + " bitDepth=" + i9 + " hdrPeak=" + f);
    }

    public static final Unit J(mq8 mq8Var) {
        mq8Var.B();
        return Unit.INSTANCE;
    }

    public static final Unit r(mq8 mq8Var, Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        mq8Var.previewSurface = surface;
        mq8Var.A();
        D(mq8Var, false, 1, null);
        return Unit.INSTANCE;
    }

    public final void B() {
        List<CancellableContinuation> list;
        this.mainTrackVideoLayoutReady = true;
        synchronized (this.mainTrackVideoLayoutWaiters) {
            list = CollectionsKt.toList(this.mainTrackVideoLayoutWaiters);
            this.mainTrackVideoLayoutWaiters.clear();
        }
        for (CancellableContinuation cancellableContinuation : list) {
            if (cancellableContinuation.isActive()) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
            }
        }
    }

    public final void C(boolean startPaused) {
        Uri uri;
        Surface surface;
        if (this.decoderReleasedForExport || this.decoderPlayer != null || (uri = this.videoUri) == null || (surface = this.previewSurface) == null) {
            return;
        }
        gp8.a.g(this.appContext, "HdrSdrPlaybackEngine", uri);
        ip8 ip8Var = new ip8(this.appContext, uri, surface, new Function1() { // from class: com.oplus.aiunit.vision.hq8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return mq8.F(this.i, ((Long) obj).longValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.iq8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return mq8.G(this.i, (Throwable) obj);
            }
        }, new Function8() { // from class: com.oplus.aiunit.vision.jq8
            @Override // kotlin.jvm.functions.Function8
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
                return mq8.H(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), ((Integer) obj5).intValue(), ((Integer) obj6).intValue(), ((Integer) obj7).intValue(), ((Float) obj8).floatValue());
            }
        });
        if (startPaused) {
            ip8Var.j();
        }
        ip8Var.r();
        long j = this.savedPositionMs;
        if (j > 0) {
            ip8Var.C(j, 0L);
        }
        this.decoderPlayer = ip8Var;
    }

    @Override // com.oplus.aiunit.vision.aio
    public void E(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.glView.getParent() != null) {
            return;
        }
        parent.addView(this.glView, new ViewGroup.LayoutParams(-1, -1));
    }

    public final void K() {
        ip8 ip8Var = this.decoderPlayer;
        if (ip8Var == null) {
            return;
        }
        long jU = ip8Var.u();
        this.savedPositionMs = jU;
        tho.d("HdrSdrPlaybackEngine", "release playback decoder posMs=" + jU);
        ip8Var.k();
        this.decoderPlayer = null;
    }

    @Override // com.oplus.aiunit.vision.aio
    public void b() {
        if (this.hostSuppressesPlayback) {
            return;
        }
        this.hostSuppressesPlayback = true;
        ip8 ip8Var = this.decoderPlayer;
        this.resumeMainWhenHostResumes = ip8Var != null && ip8Var.h();
        K();
    }

    @Override // com.oplus.aiunit.vision.aio
    public void c() {
        ip8 ip8Var;
        if (this.hostSuppressesPlayback) {
            this.hostSuppressesPlayback = false;
            C(!this.resumeMainWhenHostResumes);
            if (!this.resumeMainWhenHostResumes || (ip8Var = this.decoderPlayer) == null) {
                return;
            }
            ip8Var.m();
        }
    }

    @Override // com.oplus.aiunit.vision.aio
    public void d() {
        ip8 ip8Var;
        this.glView.g();
        D(this, false, 1, null);
        if (!this.hostSuppressesPlayback || (ip8Var = this.decoderPlayer) == null) {
            return;
        }
        ip8Var.j();
    }

    @Override // com.oplus.aiunit.vision.aio, com.oplus.aiunit.vision.zho
    public void g() {
        ip8 ip8Var = this.decoderPlayer;
        if (ip8Var != null) {
            ip8Var.D(false);
        }
    }

    @Override // com.oplus.aiunit.vision.zho
    public long getCurrentPositionMs() {
        ip8 ip8Var = this.decoderPlayer;
        return ip8Var != null ? ip8Var.u() : this.savedPositionMs;
    }

    @Override // com.oplus.aiunit.vision.zho
    public void i(@NotNull PlaybackSpec spec, @NotNull cpe listener) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.playbackListener = listener;
        this.videoUri = spec.getUri();
        this.mainTrackVideoLayoutReady = false;
        this.preparedNotified = false;
        this.prepared = true;
        D(this, false, 1, null);
    }

    @Override // com.oplus.aiunit.vision.aio
    public boolean isPlaying() {
        ip8 ip8Var = this.decoderPlayer;
        return ip8Var != null && ip8Var.h();
    }

    @Override // com.oplus.aiunit.vision.aio
    public void j(int widthPx, int heightPx) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(widthPx, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(heightPx, 1);
        ViewGroup.LayoutParams layoutParams = this.glView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iCoerceAtLeast, iCoerceAtLeast2);
        }
        layoutParams.width = iCoerceAtLeast;
        layoutParams.height = iCoerceAtLeast2;
        this.glView.setLayoutParams(layoutParams);
        this.glView.requestLayout();
        this.glView.a();
    }

    @Override // com.oplus.aiunit.vision.aio
    @NotNull
    public TextureWindowState m() {
        return this.glView.F();
    }

    @Override // com.oplus.aiunit.vision.aio
    public void n(float dxNormalized, float dyNormalized) {
        this.glView.H(dxNormalized, dyNormalized);
    }

    @Override // com.oplus.aiunit.vision.aio
    public void o(float scaleFactor) {
        this.glView.L(scaleFactor);
    }

    @Override // com.oplus.aiunit.vision.zho
    public void pause() {
        ip8 ip8Var = this.decoderPlayer;
        if (ip8Var != null) {
            ip8Var.j();
        }
    }

    @Override // com.oplus.aiunit.vision.zho
    public void play() {
        this.decoderReleasedForExport = false;
        C(false);
        ip8 ip8Var = this.decoderPlayer;
        if (ip8Var != null) {
            ip8Var.m();
        }
    }

    @Override // com.oplus.aiunit.vision.zho
    public void q(long positionMs, @NotNull SeekMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        tho.d("HdrSdrPlaybackEngine", "player seek request positionMs=" + positionMs + " mode=" + mode);
        if (this.decoderReleasedForExport && this.decoderPlayer == null) {
            this.savedPositionMs = positionMs;
            return;
        }
        long j = mode == SeekMode.PREVIEW ? 1L : 0L;
        ip8 ip8Var = this.decoderPlayer;
        if (ip8Var != null) {
            ip8Var.C(positionMs, j);
        }
    }

    @Override // com.oplus.aiunit.vision.zho
    public void release() {
        this.hostSuppressesPlayback = false;
        this.resumeMainWhenHostResumes = false;
        this.decoderReleasedForExport = false;
        this.savedPositionMs = 0L;
        ip8 ip8Var = this.decoderPlayer;
        if (ip8Var != null) {
            ip8Var.k();
        }
        this.decoderPlayer = null;
        this.glView.J();
        this.playbackListener = null;
        this.prepared = false;
        this.preparedNotified = false;
        this.mainTrackVideoLayoutReady = false;
        synchronized (this.previewSurfaceReadyWaiters) {
            this.previewSurfaceReadyWaiters.clear();
            Unit unit = Unit.INSTANCE;
        }
        synchronized (this.mainTrackVideoLayoutWaiters) {
            this.mainTrackVideoLayoutWaiters.clear();
        }
    }

    @Override // com.oplus.aiunit.vision.aio
    public void s() {
        this.decoderReleasedForExport = false;
        C(true);
        tho.d("HdrSdrPlaybackEngine", "recreate main decoder after export posMs=" + this.savedPositionMs);
    }

    @Override // com.oplus.aiunit.vision.aio
    public void setPresentationShape(@NotNull PlayerPresentationShapeSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.glView.setPresentationShape(spec);
    }

    @Override // com.oplus.aiunit.vision.aio
    public void setVideoUri(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.videoUri = uri;
        this.mainTrackVideoLayoutReady = false;
        D(this, false, 1, null);
    }

    @Override // com.oplus.aiunit.vision.aio
    public void t() {
        ip8 ip8Var = this.decoderPlayer;
        if (ip8Var == null) {
            return;
        }
        this.savedPositionMs = ip8Var.u();
        this.decoderReleasedForExport = true;
        tho.d("HdrSdrPlaybackEngine", "release main decoder for export posMs=" + this.savedPositionMs);
        ip8Var.k();
        this.decoderPlayer = null;
    }

    @Nullable
    public final Object y(@NotNull Continuation<? super Unit> continuation) {
        if (this.previewSurface != null) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new b(cancellableContinuationImpl));
        synchronized (this.previewSurfaceReadyWaiters) {
            try {
                if (this.previewSurface != null) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
                } else {
                    Boxing.boxBoolean(this.previewSurfaceReadyWaiters.add(cancellableContinuationImpl));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    @Nullable
    public final Object z(@NotNull Continuation<? super Unit> continuation) {
        if (this.mainTrackVideoLayoutReady) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        cancellableContinuationImpl.invokeOnCancellation(new c(cancellableContinuationImpl));
        synchronized (this.mainTrackVideoLayoutWaiters) {
            try {
                if (this.mainTrackVideoLayoutReady) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
                } else {
                    Boxing.boxBoolean(this.mainTrackVideoLayoutWaiters.add(cancellableContinuationImpl));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }
}
