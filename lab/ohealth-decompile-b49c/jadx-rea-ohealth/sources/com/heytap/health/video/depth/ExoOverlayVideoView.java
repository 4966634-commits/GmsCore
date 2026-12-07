package com.heytap.health.video.depth;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.depth.ExoOverlayVideoView;
import com.oplus.aiunit.vision.il5;
import com.oplus.aiunit.vision.tyd;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0010\u0018\u0000 \u001b2\u00020\u0001:\u0001PB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0018J\u0018\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020\u001f¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u000e¢\u0006\u0004\b(\u0010\u0018J\r\u0010)\u001a\u00020\u000e¢\u0006\u0004\b)\u0010\u0018J\r\u0010*\u001a\u00020\u000e¢\u0006\u0004\b*\u0010\u0018J\r\u0010+\u001a\u00020\u000e¢\u0006\u0004\b+\u0010\u0018J\r\u0010,\u001a\u00020\f¢\u0006\u0004\b,\u0010\u001aJ\u0011\u0010.\u001a\u0004\u0018\u00010-H\u0004¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R(\u00109\u001a\u0004\u0018\u00010\u00112\b\u00104\u001a\u0004\u0018\u00010\u00118\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R(\u0010>\u001a\u0004\u0018\u00010#2\b\u00104\u001a\u0004\u0018\u00010#8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R$\u0010C\u001a\u00020\u001f2\u0006\u00104\u001a\u00020\u001f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0016\u0010E\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010DR\u001e\u0010H\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010GR\u0016\u0010K\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010JR$\u0010N\u001a\u00020\f2\u0006\u00104\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010J\u001a\u0004\bM\u0010\u001aR\u0016\u0010O\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010J¨\u0006Q"}, d2 = {"Lcom/heytap/health/video/depth/ExoOverlayVideoView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "renderKind", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/heytap/health/video/depth/GlOverlayVideoKind;)V", "", "targetMs", "", "awaitRenderedFrame", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "u", "(Landroidx/media3/exoplayer/ExoPlayer;J)Z", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroidx/media3/exoplayer/ExoPlayer;J)J", "B", "()V", "r", "()Z", CmcdData.STREAMING_FORMAT_SS, "n", "z", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "degrees", "setVideoRotationDegrees", "(I)V", "Landroid/net/Uri;", "uri", "rotationDegrees", "v", "(Landroid/net/Uri;I)V", "w", "q", "C", "x", "y", "Lcom/heytap/health/video/depth/DepthCompositePlayerView;", TtmlNode.TAG_P, "()Lcom/heytap/health/video/depth/DepthCompositePlayerView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "getRenderKind", "()Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "value", "j", "Landroidx/media3/exoplayer/ExoPlayer;", "getPreviewPlayer$lib_video_release", "()Landroidx/media3/exoplayer/ExoPlayer;", "previewPlayer", "k", "Landroid/net/Uri;", "getExportVideoUri", "()Landroid/net/Uri;", "exportVideoUri", CmcdData.STREAM_TYPE_LIVE, "I", "getExportVideoRotationDegrees", "()I", "exportVideoRotationDegrees", "J", "exportSeekTargetMs", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlinx/coroutines/CancellableContinuation;", "exportSeekContinuation", "o", "Z", "exportSeekAwaitRenderedFrame", "exportSeekFirstFrameRendered", "getPreviewFirstFrameRendered", "previewFirstFrameRendered", "singleLoopRestartPosted", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExoOverlayVideoView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExoOverlayVideoView.kt\ncom/heytap/health/video/depth/ExoOverlayVideoView\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,313:1\n351#2,11:314\n*S KotlinDebug\n*F\n+ 1 ExoOverlayVideoView.kt\ncom/heytap/health/video/depth/ExoOverlayVideoView\n*L\n86#1:314,11\n*E\n"})
/* loaded from: classes10.dex */
public class ExoOverlayVideoView extends FrameLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final GlOverlayVideoKind renderKind;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public ExoPlayer previewPlayer;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public Uri exportVideoUri;

    /* renamed from: l, reason: from kotlin metadata */
    public int exportVideoRotationDegrees;

    /* renamed from: m, reason: from kotlin metadata */
    public long exportSeekTargetMs;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public CancellableContinuation<? super Unit> exportSeekContinuation;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean exportSeekAwaitRenderedFrame;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean exportSeekFirstFrameRendered;

    /* renamed from: q, reason: from kotlin metadata */
    public volatile boolean previewFirstFrameRendered;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean singleLoopRestartPosted;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1<Throwable, Unit> {
        public final /* synthetic */ CancellableContinuation<Unit> j;
        public final /* synthetic */ ExoPlayer k;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CancellableContinuation<? super Unit> cancellableContinuation, ExoPlayer exoPlayer) {
            this.j = cancellableContinuation;
            this.k = exoPlayer;
        }

        public final void a(Throwable th) {
            if (ExoOverlayVideoView.this.exportSeekContinuation == this.j) {
                ExoOverlayVideoView.this.exportSeekContinuation = null;
                this.k.setPlayWhenReady(false);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            a(th);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExoOverlayVideoView(@NotNull Context context) {
        this(context, null, null, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit o(final ExoOverlayVideoView exoOverlayVideoView, Player build) {
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.setVolume(0.0f);
        build.setRepeatMode(0);
        build.addListener(new Player.Listener() { // from class: com.heytap.health.video.depth.ExoOverlayVideoView$ensurePlayer$1$1
            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                if (playbackState == 4) {
                    this.i.s();
                    return;
                }
                if (playbackState != 3) {
                    return;
                }
                this.i.singleLoopRestartPosted = false;
                DepthCompositePlayerView depthCompositePlayerViewP = this.i.p();
                if (depthCompositePlayerViewP == null) {
                    return;
                }
                if (depthCompositePlayerViewP.A2() || this.i.exportSeekContinuation != null) {
                    this.i.B();
                    depthCompositePlayerViewP.t3();
                } else {
                    if (!depthCompositePlayerViewP.q2()) {
                        depthCompositePlayerViewP.S2(this.i);
                        depthCompositePlayerViewP.u3();
                        return;
                    }
                    depthCompositePlayerViewP.S2(this.i);
                    if (depthCompositePlayerViewP.getColdStartHoldPlayAuthorized()) {
                        depthCompositePlayerViewP.u3();
                    } else {
                        depthCompositePlayerViewP.t3();
                    }
                }
            }

            @Override // androidx.media3.common.Player.Listener
            public void onRenderedFirstFrame() {
                this.i.exportSeekFirstFrameRendered = true;
                this.i.previewFirstFrameRendered = true;
                if (this.i.r() || this.i.exportSeekContinuation != null) {
                    this.i.B();
                    DepthCompositePlayerView depthCompositePlayerViewP = this.i.p();
                    if (depthCompositePlayerViewP != null) {
                        depthCompositePlayerViewP.t3();
                        return;
                    }
                    return;
                }
                DepthCompositePlayerView depthCompositePlayerViewP2 = this.i.p();
                if (depthCompositePlayerViewP2 != null) {
                    depthCompositePlayerViewP2.t3();
                }
                DepthCompositePlayerView depthCompositePlayerViewP3 = this.i.p();
                if (depthCompositePlayerViewP3 != null) {
                    depthCompositePlayerViewP3.S2(this.i);
                }
            }

            @Override // androidx.media3.common.Player.Listener
            public void onVideoSizeChanged(VideoSize videoSize) {
                Intrinsics.checkNotNullParameter(videoSize, "videoSize");
                DepthCompositePlayerView depthCompositePlayerViewP = this.i.p();
                if (depthCompositePlayerViewP != null) {
                    depthCompositePlayerViewP.x3(this.i, videoSize);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static final void t(ExoOverlayVideoView exoOverlayVideoView) {
        ExoPlayer exoPlayer = exoOverlayVideoView.previewPlayer;
        DepthCompositePlayerView depthCompositePlayerViewP = exoOverlayVideoView.p();
        if (exoPlayer == null || depthCompositePlayerViewP == null || exoPlayer.getPlaybackState() != 4 || !exoPlayer.getPlayWhenReady() || exoOverlayVideoView.r() || exoOverlayVideoView.exportSeekContinuation != null || depthCompositePlayerViewP.B2()) {
            exoOverlayVideoView.singleLoopRestartPosted = false;
        } else {
            exoPlayer.seekTo(0L);
            exoPlayer.play();
        }
    }

    public final Object A(long j, boolean z, Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        ExoPlayer previewPlayer = getPreviewPlayer();
        if (previewPlayer == null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
        } else {
            this.exportSeekTargetMs = j;
            this.exportSeekAwaitRenderedFrame = z;
            this.exportSeekFirstFrameRendered = false;
            CancellableContinuation cancellableContinuation = this.exportSeekContinuation;
            if (cancellableContinuation != null) {
                Boxing.boxBoolean(CancellableContinuation.DefaultImpls.cancel$default(cancellableContinuation, null, 1, null));
            }
            this.exportSeekContinuation = cancellableContinuationImpl;
            cancellableContinuationImpl.invokeOnCancellation(new b(cancellableContinuationImpl, previewPlayer));
            previewPlayer.setPlayWhenReady(true);
            previewPlayer.seekTo(j);
            B();
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public final void B() {
        ExoPlayer exoPlayer;
        CancellableContinuation<? super Unit> cancellableContinuation = this.exportSeekContinuation;
        if (cancellableContinuation != null && (exoPlayer = this.previewPlayer) != null && exoPlayer.getPlaybackState() == 3 && Math.abs(exoPlayer.getCurrentPosition() - this.exportSeekTargetMs) <= 80) {
            if (!this.exportSeekAwaitRenderedFrame || this.exportSeekFirstFrameRendered) {
                this.exportSeekContinuation = null;
                exoPlayer.setPlayWhenReady(false);
                if (cancellableContinuation.isActive()) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
                }
            }
        }
    }

    public final void C() {
        ExoPlayer exoPlayer = this.previewPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(true);
        }
    }

    public final int getExportVideoRotationDegrees() {
        return this.exportVideoRotationDegrees;
    }

    @Nullable
    public final Uri getExportVideoUri() {
        return this.exportVideoUri;
    }

    public final boolean getPreviewFirstFrameRendered() {
        return this.previewFirstFrameRendered;
    }

    @Nullable
    /* renamed from: getPreviewPlayer$lib_video_release, reason: from getter */
    public final ExoPlayer getPreviewPlayer() {
        return this.previewPlayer;
    }

    @NotNull
    public final GlOverlayVideoKind getRenderKind() {
        return this.renderKind;
    }

    public final long m(ExoPlayer player, long targetMs) {
        long jCoerceAtMost = RangesKt.coerceAtMost(targetMs + 33, player.getDuration() - 1);
        return jCoerceAtMost != targetMs ? jCoerceAtMost : RangesKt.coerceAtLeast(targetMs - 33, 0L);
    }

    public final void n() {
        if (this.previewPlayer != null) {
            return;
        }
        tyd tydVar = tyd.a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.previewPlayer = tydVar.a(context, new Function1() { // from class: com.oplus.aiunit.vision.t77
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ExoOverlayVideoView.o(this.i, (Player) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.heytap.health.video.depth.ExoOverlayVideoView] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Nullable
    public final DepthCompositePlayerView p() {
        while (this != 0) {
            if (this instanceof DepthCompositePlayerView) {
                return (DepthCompositePlayerView) this;
            }
            Object parent = this.getParent();
            this = parent instanceof View ? (View) parent : 0;
        }
        return null;
    }

    public final void q() {
        ExoPlayer exoPlayer = this.previewPlayer;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        }
    }

    public final boolean r() {
        DepthCompositePlayerView depthCompositePlayerViewP = p();
        return depthCompositePlayerViewP != null && depthCompositePlayerViewP.A2();
    }

    public final void s() {
        DepthCompositePlayerView depthCompositePlayerViewP;
        ExoPlayer exoPlayer;
        if (this.singleLoopRestartPosted || r() || this.exportSeekContinuation != null || (depthCompositePlayerViewP = p()) == null || depthCompositePlayerViewP.B2() || (exoPlayer = this.previewPlayer) == null || !exoPlayer.getPlayWhenReady()) {
            return;
        }
        this.singleLoopRestartPosted = true;
        post(new Runnable() { // from class: com.oplus.aiunit.vision.s77
            @Override // java.lang.Runnable
            public final void run() {
                ExoOverlayVideoView.t(this.i);
            }
        });
    }

    public final void setVideoRotationDegrees(int degrees) {
        this.exportVideoRotationDegrees = il5.a.h(degrees);
        DepthCompositePlayerView depthCompositePlayerViewP = p();
        if (depthCompositePlayerViewP != null) {
            depthCompositePlayerViewP.r3();
        }
    }

    public final boolean u(ExoPlayer player, long targetMs) {
        return player.getDuration() > 1 && Math.abs(player.getCurrentPosition() - targetMs) <= 80;
    }

    public final void v(@NotNull Uri uri, int rotationDegrees) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.exportVideoUri = uri;
        this.exportVideoRotationDegrees = rotationDegrees;
        this.previewFirstFrameRendered = false;
        setVideoRotationDegrees(rotationDegrees);
        n();
        ExoPlayer exoPlayer = this.previewPlayer;
        if (exoPlayer != null) {
            exoPlayer.setMediaItem(MediaItem.fromUri(uri));
        }
        ExoPlayer exoPlayer2 = this.previewPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.prepare();
        }
        DepthCompositePlayerView depthCompositePlayerViewP = p();
        if (depthCompositePlayerViewP != null) {
            depthCompositePlayerViewP.S2(this);
        }
    }

    public final void w() {
        DepthCompositePlayerView depthCompositePlayerViewP = p();
        if (depthCompositePlayerViewP != null) {
            depthCompositePlayerViewP.S2(this);
        }
    }

    public final void x() {
        ExoPlayer exoPlayer = this.previewPlayer;
        this.previewPlayer = null;
        if (exoPlayer != null) {
            exoPlayer.release();
        }
        DepthCompositePlayerView depthCompositePlayerViewP = p();
        if (depthCompositePlayerViewP != null) {
            depthCompositePlayerViewP.j2(this);
        }
    }

    public final boolean y() {
        Uri uri = this.exportVideoUri;
        if (uri == null || this.previewPlayer != null) {
            return false;
        }
        v(uri, this.exportVideoRotationDegrees);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008b, code lost:
    
        if (A(r5, true, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(long j, @NotNull Continuation<? super Unit> continuation) {
        ExoOverlayVideoView$seekForExport$1 exoOverlayVideoView$seekForExport$1;
        ExoPlayer exoPlayer;
        long jCoerceAtLeast;
        if (continuation instanceof ExoOverlayVideoView$seekForExport$1) {
            exoOverlayVideoView$seekForExport$1 = (ExoOverlayVideoView$seekForExport$1) continuation;
            int i = exoOverlayVideoView$seekForExport$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                exoOverlayVideoView$seekForExport$1.label = i - Integer.MIN_VALUE;
            } else {
                exoOverlayVideoView$seekForExport$1 = new ExoOverlayVideoView$seekForExport$1(this, continuation);
            }
        }
        Object obj = exoOverlayVideoView$seekForExport$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = exoOverlayVideoView$seekForExport$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            exoPlayer = this.previewPlayer;
            if (exoPlayer == null) {
                return Unit.INSTANCE;
            }
            jCoerceAtLeast = RangesKt.coerceAtLeast(j, 0L);
            if (u(exoPlayer, jCoerceAtLeast)) {
                long jM = m(exoPlayer, jCoerceAtLeast);
                if (jM != jCoerceAtLeast) {
                    exoOverlayVideoView$seekForExport$1.L$0 = SpillingKt.nullOutSpilledVariable(exoPlayer);
                    exoOverlayVideoView$seekForExport$1.J$0 = j;
                    exoOverlayVideoView$seekForExport$1.J$1 = jCoerceAtLeast;
                    exoOverlayVideoView$seekForExport$1.J$2 = jM;
                    exoOverlayVideoView$seekForExport$1.label = 1;
                    if (A(jM, false, exoOverlayVideoView$seekForExport$1) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            long j2 = exoOverlayVideoView$seekForExport$1.J$1;
            long j3 = exoOverlayVideoView$seekForExport$1.J$0;
            exoPlayer = (ExoPlayer) exoOverlayVideoView$seekForExport$1.L$0;
            ResultKt.throwOnFailure(obj);
            jCoerceAtLeast = j2;
            j = j3;
        }
        exoOverlayVideoView$seekForExport$1.L$0 = SpillingKt.nullOutSpilledVariable(exoPlayer);
        exoOverlayVideoView$seekForExport$1.J$0 = j;
        exoOverlayVideoView$seekForExport$1.J$1 = jCoerceAtLeast;
        exoOverlayVideoView$seekForExport$1.label = 2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExoOverlayVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ExoOverlayVideoView(Context context, AttributeSet attributeSet, GlOverlayVideoKind glOverlayVideoKind, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet, (i & 4) != 0 ? GlOverlayVideoKind.PLAIN : glOverlayVideoKind);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExoOverlayVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull GlOverlayVideoKind renderKind) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderKind, "renderKind");
        this.renderKind = renderKind;
        this.exportSeekTargetMs = -1L;
        this.exportSeekAwaitRenderedFrame = true;
        setClipChildren(true);
        setClipToPadding(true);
        setMinimumWidth(1);
        setMinimumHeight(1);
    }
}
