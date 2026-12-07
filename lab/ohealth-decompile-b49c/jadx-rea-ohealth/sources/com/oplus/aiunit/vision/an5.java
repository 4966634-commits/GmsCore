package com.oplus.aiunit.vision;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.depth.h;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0010\t\n\u0002\bE\b\u0000\u0018\u0000 \u0096\u00012\u00020\u0001:\u00013B\u0095\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u001e\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\u000b\u0012$\u0010\u0010\u001a \u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\u000f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u001cJ\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0007¢\u0006\u0004\b%\u0010\u001cJ\r\u0010&\u001a\u00020\u0007¢\u0006\u0004\b&\u0010\u001cJ\r\u0010'\u001a\u00020\r¢\u0006\u0004\b'\u0010$J\r\u0010(\u001a\u00020\u0007¢\u0006\u0004\b(\u0010\u001cJ=\u0010,\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\r¢\u0006\u0004\b,\u0010-J\u0015\u0010.\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b.\u0010\u001aJ\u001d\u0010/\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\f¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0007¢\u0006\u0004\b1\u0010\u001cJ\r\u00102\u001a\u00020\r¢\u0006\u0004\b2\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u00105R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00106R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u00106R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00106R,\u0010\u000e\u001a\u001a\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00107R2\u0010\u0010\u001a \u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00108R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00106R\"\u0010>\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010B\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00109\u001a\u0004\b@\u0010;\"\u0004\bA\u0010=R\"\u0010F\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u00109\u001a\u0004\bD\u0010;\"\u0004\bE\u0010=R\"\u0010I\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u00109\u001a\u0004\bG\u0010;\"\u0004\bH\u0010=R\"\u0010N\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010J\u001a\u0004\bK\u0010$\"\u0004\bL\u0010MR\"\u0010Q\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u00109\u001a\u0004\bO\u0010;\"\u0004\bP\u0010=R\"\u0010X\u001a\u00020R8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010\\\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010J\u001a\u0004\bZ\u0010$\"\u0004\b[\u0010MR\"\u0010`\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010J\u001a\u0004\b^\u0010$\"\u0004\b_\u0010MR$\u0010g\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010j\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010b\u001a\u0004\bh\u0010d\"\u0004\bi\u0010fR\"\u0010m\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010J\u001a\u0004\bk\u0010$\"\u0004\bl\u0010MR\"\u0010p\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u00109\u001a\u0004\bn\u0010;\"\u0004\bo\u0010=R\"\u0010s\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u00109\u001a\u0004\bq\u0010;\"\u0004\br\u0010=R\"\u0010v\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00109\u001a\u0004\bt\u0010;\"\u0004\bu\u0010=R\"\u0010z\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010J\u001a\u0004\bx\u0010$\"\u0004\by\u0010MR\"\u0010~\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u00109\u001a\u0004\b|\u0010;\"\u0004\b}\u0010=R%\u0010\u0082\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u00109\u001a\u0005\b\u0080\u0001\u0010;\"\u0005\b\u0081\u0001\u0010=R&\u0010\u0086\u0001\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010J\u001a\u0005\b\u0084\u0001\u0010$\"\u0005\b\u0085\u0001\u0010MR&\u0010\u008a\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0087\u0001\u00109\u001a\u0005\b\u0088\u0001\u0010;\"\u0005\b\u0089\u0001\u0010=R%\u0010\u008d\u0001\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0005\b\u008b\u0001\u0010J\u001a\u0004\ba\u0010$\"\u0005\b\u008c\u0001\u0010MR,\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u008e\u0001\u00106\u001a\u0005\bY\u0010\u008f\u0001\"\u0005\bw\u0010\u0090\u0001RD\u0010\u0095\u0001\u001a \u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000f8\u0006@\u0006X\u0086.¢\u0006\u0015\n\u0005\b\u0092\u0001\u00108\u001a\u0005\b]\u0010\u0093\u0001\"\u0005\b{\u0010\u0094\u0001¨\u0006\u0097\u0001"}, d2 = {"Lcom/oplus/aiunit/vision/an5;", "", "Lcom/oplus/aiunit/vision/sm5;", "state", "Lcom/heytap/health/video/depth/h$b;", "host", "Lkotlin/Function0;", "", "syncDepthOverlayStackPolicy", "recomputeContentAspectFromFrameLayout", "resetStagePanZoom", "Lkotlin/Function3;", "", "", "setVideoSurfaceBufferSize", "Lkotlin/Function4;", "setVideoFrameLayoutForSource", "discardPendingVideoFrame", "<init>", "(Lcom/oplus/aiunit/vision/sm5;Lcom/heytap/health/video/depth/h$b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function0;)V", "Landroid/graphics/SurfaceTexture;", CmcdConfiguration.KEY_STREAM_TYPE, "logPresent", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/graphics/SurfaceTexture;Z)Z", "n", "(Landroid/graphics/SurfaceTexture;)Z", CmcdData.STREAMING_FORMAT_HLS, "()V", "depthEffectEnabled", "splitSampling", "resetPanZoom", "c", "(ZZZ)V", "g", "u", "()Z", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "d", "e", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "rotationDegrees", "b", "(ZZIIIZ)V", "v", "o", "(II)V", "w", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/sm5;", "Lcom/heytap/health/video/depth/h$b;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function4;", "I", CmcdData.STREAMING_FORMAT_SS, "()I", "setHoldFboTexId", "(I)V", "holdFboTexId", "j", "getHoldFboId", "setHoldFboId", "holdFboId", "k", "getHoldFboWidthPx", "setHoldFboWidthPx", "holdFboWidthPx", "getHoldFboHeightPx", "setHoldFboHeightPx", "holdFboHeightPx", "Z", "t", "setMainTrackTransitionHoldActive", "(Z)V", "mainTrackTransitionHoldActive", "getMainTrackHoldFrameCount", "setMainTrackHoldFrameCount", "mainTrackHoldFrameCount", "", "J", "getMainTrackHoldStartNs", "()J", "setMainTrackHoldStartNs", "(J)V", "mainTrackHoldStartNs", TtmlNode.TAG_P, "getTransitionFrameSignaled", "setTransitionFrameSignaled", "transitionFrameSignaled", "q", "getMainTrackPendingGlAppliedDuringHold", "setMainTrackPendingGlAppliedDuringHold", "mainTrackPendingGlAppliedDuringHold", "r", "Ljava/lang/Boolean;", "getPendingDepthEffectEnabled", "()Ljava/lang/Boolean;", "setPendingDepthEffectEnabled", "(Ljava/lang/Boolean;)V", "pendingDepthEffectEnabled", "getPendingUseSplitVideoSampling", "setPendingUseSplitVideoSampling", "pendingUseSplitVideoSampling", "getPendingResetPanZoomAfterHold", "setPendingResetPanZoomAfterHold", "pendingResetPanZoomAfterHold", "getPendingStageBufferWidth", "setPendingStageBufferWidth", "pendingStageBufferWidth", "getPendingStageBufferHeight", "setPendingStageBufferHeight", "pendingStageBufferHeight", "getPendingStageRotationDegrees", "setPendingStageRotationDegrees", "pendingStageRotationDegrees", "x", "getPendingStagePortraitSource", "setPendingStagePortraitSource", "pendingStagePortraitSource", "y", "getDeferLivePresentExpectedBufferWidth", "setDeferLivePresentExpectedBufferWidth", "deferLivePresentExpectedBufferWidth", "z", "getDeferLivePresentExpectedBufferHeight", "setDeferLivePresentExpectedBufferHeight", "deferLivePresentExpectedBufferHeight", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getMainTrackNewFrameDrainedDuringHold", "setMainTrackNewFrameDrainedDuringHold", "mainTrackNewFrameDrainedDuringHold", "B", "getMainTrackHoldSignalAtFrameCount", "setMainTrackHoldSignalAtFrameCount", "mainTrackHoldSignalAtFrameCount", "C", "setDeferLivePresentUntilFrameAfterHold", "deferLivePresentUntilFrameAfterHold", "D", "()Lkotlin/jvm/functions/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "blitHoldFrameToScreen", ExifInterface.LONGITUDE_EAST, "()Lkotlin/jvm/functions/Function4;", "(Lkotlin/jvm/functions/Function4;)V", "copyTextureToFbo", UserInfo.SEX_FEMALE, "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class an5 {

    /* renamed from: A, reason: from kotlin metadata */
    public boolean mainTrackNewFrameDrainedDuringHold;

    /* renamed from: B, reason: from kotlin metadata */
    public int mainTrackHoldSignalAtFrameCount;

    /* renamed from: C, reason: from kotlin metadata */
    public boolean deferLivePresentUntilFrameAfterHold;

    /* renamed from: D, reason: from kotlin metadata */
    public Function0<Unit> blitHoldFrameToScreen;

    /* renamed from: E, reason: from kotlin metadata */
    public Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> copyTextureToFbo;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final sm5 state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final h.b host;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> syncDepthOverlayStackPolicy;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> recomputeContentAspectFromFrameLayout;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> resetStagePanZoom;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Function3<Integer, Integer, Boolean, Unit> setVideoSurfaceBufferSize;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function4<Integer, Integer, Integer, Boolean, Unit> setVideoFrameLayoutForSource;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> discardPendingVideoFrame;

    /* renamed from: i, reason: from kotlin metadata */
    public int holdFboTexId;

    /* renamed from: j, reason: from kotlin metadata */
    public int holdFboId;

    /* renamed from: k, reason: from kotlin metadata */
    public int holdFboWidthPx;

    /* renamed from: l, reason: from kotlin metadata */
    public int holdFboHeightPx;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean mainTrackTransitionHoldActive;

    /* renamed from: n, reason: from kotlin metadata */
    public int mainTrackHoldFrameCount;

    /* renamed from: o, reason: from kotlin metadata */
    public long mainTrackHoldStartNs;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean transitionFrameSignaled;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean mainTrackPendingGlAppliedDuringHold;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public Boolean pendingDepthEffectEnabled;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public Boolean pendingUseSplitVideoSampling;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean pendingResetPanZoomAfterHold;

    /* renamed from: u, reason: from kotlin metadata */
    public int pendingStageBufferWidth;

    /* renamed from: v, reason: from kotlin metadata */
    public int pendingStageBufferHeight;

    /* renamed from: w, reason: from kotlin metadata */
    public int pendingStageRotationDegrees;

    /* renamed from: x, reason: from kotlin metadata */
    public boolean pendingStagePortraitSource;

    /* renamed from: y, reason: from kotlin metadata */
    public int deferLivePresentExpectedBufferWidth;

    /* renamed from: z, reason: from kotlin metadata */
    public int deferLivePresentExpectedBufferHeight;

    /* JADX WARN: Multi-variable type inference failed */
    public an5(@NotNull sm5 state, @NotNull h.b host, @NotNull Function0<Unit> syncDepthOverlayStackPolicy, @NotNull Function0<Unit> recomputeContentAspectFromFrameLayout, @NotNull Function0<Unit> resetStagePanZoom, @NotNull Function3<? super Integer, ? super Integer, ? super Boolean, Unit> setVideoSurfaceBufferSize, @NotNull Function4<? super Integer, ? super Integer, ? super Integer, ? super Boolean, Unit> setVideoFrameLayoutForSource, @NotNull Function0<Unit> discardPendingVideoFrame) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(syncDepthOverlayStackPolicy, "syncDepthOverlayStackPolicy");
        Intrinsics.checkNotNullParameter(recomputeContentAspectFromFrameLayout, "recomputeContentAspectFromFrameLayout");
        Intrinsics.checkNotNullParameter(resetStagePanZoom, "resetStagePanZoom");
        Intrinsics.checkNotNullParameter(setVideoSurfaceBufferSize, "setVideoSurfaceBufferSize");
        Intrinsics.checkNotNullParameter(setVideoFrameLayoutForSource, "setVideoFrameLayoutForSource");
        Intrinsics.checkNotNullParameter(discardPendingVideoFrame, "discardPendingVideoFrame");
        this.state = state;
        this.host = host;
        this.syncDepthOverlayStackPolicy = syncDepthOverlayStackPolicy;
        this.recomputeContentAspectFromFrameLayout = recomputeContentAspectFromFrameLayout;
        this.resetStagePanZoom = resetStagePanZoom;
        this.setVideoSurfaceBufferSize = setVideoSurfaceBufferSize;
        this.setVideoFrameLayoutForSource = setVideoFrameLayoutForSource;
        this.discardPendingVideoFrame = discardPendingVideoFrame;
        this.mainTrackHoldSignalAtFrameCount = -1;
    }

    public static /* synthetic */ boolean j(an5 an5Var, SurfaceTexture surfaceTexture, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return an5Var.i(surfaceTexture, z);
    }

    public static final CharSequence k(float f) {
        String str = String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void b(boolean depthEffectEnabled, boolean splitSampling, int width, int height, int rotationDegrees, boolean resetPanZoom) {
        boolean z = splitSampling || ((this.state.getFusedLeftHalfBgMode() || this.host.o()) && depthEffectEnabled) || (this.state.getOutlineEffectEnabled() && !depthEffectEnabled && ((this.host.h() || this.state.getIsFusedStage()) && !this.state.getUseStaticBgFgImages()));
        boolean z2 = splitSampling != this.state.getUseSplitVideoSampling() || (width > 0 && height > 0 && !(width == this.state.getVideoBufferWidth() && height == this.state.getVideoBufferHeight()));
        if (!this.mainTrackTransitionHoldActive) {
            if (width > 0 && height > 0) {
                this.setVideoSurfaceBufferSize.invoke(Integer.valueOf(width), Integer.valueOf(height), Boolean.valueOf(z2));
                this.setVideoFrameLayoutForSource.invoke(Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(rotationDegrees), Boolean.valueOf(z));
            }
            c(depthEffectEnabled, splitSampling, resetPanZoom);
            this.discardPendingVideoFrame.invoke();
            return;
        }
        if (width > 0 && height > 0) {
            this.pendingStageBufferWidth = width;
            this.pendingStageBufferHeight = height;
            this.pendingStageRotationDegrees = rotationDegrees;
            this.pendingStagePortraitSource = z;
            this.setVideoFrameLayoutForSource.invoke(Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(rotationDegrees), Boolean.valueOf(z));
        }
        this.pendingDepthEffectEnabled = Boolean.valueOf(depthEffectEnabled);
        this.pendingUseSplitVideoSampling = Boolean.valueOf(splitSampling);
        this.pendingResetPanZoomAfterHold = this.pendingResetPanZoomAfterHold || resetPanZoom;
        this.mainTrackPendingGlAppliedDuringHold = true;
        this.discardPendingVideoFrame.invoke();
    }

    public final void c(boolean depthEffectEnabled, boolean splitSampling, boolean resetPanZoom) {
        this.state.x1(depthEffectEnabled);
        this.state.n1(true);
        this.syncDepthOverlayStackPolicy.invoke();
        this.state.F2(splitSampling);
        this.recomputeContentAspectFromFrameLayout.invoke();
        if (resetPanZoom) {
            this.resetStagePanZoom.invoke();
        }
    }

    public final boolean d() {
        if (!this.state.getHasPresentedStageFrame() || this.state.getComposeFboTexId() == 0 || this.state.getComposeFboId() == 0) {
            return false;
        }
        g();
        o(this.state.getViewWidthPx(), this.state.getViewHeightPx());
        q().invoke(Integer.valueOf(this.state.getComposeFboTexId()), Integer.valueOf(this.holdFboId), Integer.valueOf(this.state.getViewWidthPx()), Integer.valueOf(this.state.getViewHeightPx()));
        this.mainTrackTransitionHoldActive = true;
        this.transitionFrameSignaled = false;
        this.mainTrackHoldSignalAtFrameCount = -1;
        this.state.getFrameAvailable().set(false);
        this.mainTrackHoldFrameCount = 0;
        this.mainTrackHoldStartNs = System.nanoTime();
        return true;
    }

    public final void e() {
        g();
        this.mainTrackTransitionHoldActive = false;
        this.transitionFrameSignaled = false;
        this.mainTrackHoldSignalAtFrameCount = -1;
        this.deferLivePresentUntilFrameAfterHold = false;
        this.deferLivePresentExpectedBufferWidth = 0;
        this.deferLivePresentExpectedBufferHeight = 0;
        this.mainTrackHoldFrameCount = 0;
        this.mainTrackHoldStartNs = 0L;
    }

    public final boolean f() {
        if (!this.deferLivePresentUntilFrameAfterHold) {
            return false;
        }
        if (this.deferLivePresentExpectedBufferWidth > 0 && (this.state.getVideoBufferWidth() != this.deferLivePresentExpectedBufferWidth || this.state.getVideoBufferHeight() != this.deferLivePresentExpectedBufferHeight)) {
            return false;
        }
        this.deferLivePresentUntilFrameAfterHold = false;
        this.deferLivePresentExpectedBufferWidth = 0;
        this.deferLivePresentExpectedBufferHeight = 0;
        tho.a("SingleVideoDepthGlRenderer", "mainTrackTransitionHold defer gate cleared after overlay sync");
        return true;
    }

    public final void g() {
        this.mainTrackPendingGlAppliedDuringHold = false;
        this.pendingDepthEffectEnabled = null;
        this.pendingUseSplitVideoSampling = null;
        this.pendingResetPanZoomAfterHold = false;
        this.pendingStageBufferWidth = 0;
        this.pendingStageBufferHeight = 0;
        this.pendingStageRotationDegrees = 0;
        this.pendingStagePortraitSource = false;
    }

    public final void h() {
        Boolean bool = this.pendingDepthEffectEnabled;
        Boolean bool2 = this.pendingUseSplitVideoSampling;
        boolean z = bool2 != null;
        if (bool != null || bool2 != null) {
            if (bool != null) {
                this.state.x1(bool.booleanValue());
                this.syncDepthOverlayStackPolicy.invoke();
            }
            if (bool2 != null) {
                this.state.F2(bool2.booleanValue());
                if (!this.state.getFusedLeftHalfBgMode() && this.host.o()) {
                    this.state.A1(true);
                }
            }
            if (this.pendingResetPanZoomAfterHold) {
                this.resetStagePanZoom.invoke();
            }
        }
        int i = this.pendingStageBufferWidth;
        if (i <= 0 || this.pendingStageBufferHeight <= 0) {
            this.deferLivePresentExpectedBufferWidth = 0;
            this.deferLivePresentExpectedBufferHeight = 0;
        } else {
            this.setVideoSurfaceBufferSize.invoke(Integer.valueOf(i), Integer.valueOf(this.pendingStageBufferHeight), Boolean.TRUE);
            this.setVideoFrameLayoutForSource.invoke(Integer.valueOf(this.pendingStageBufferWidth), Integer.valueOf(this.pendingStageBufferHeight), Integer.valueOf(this.pendingStageRotationDegrees), Boolean.valueOf(this.pendingStagePortraitSource));
            this.deferLivePresentExpectedBufferWidth = this.pendingStageBufferWidth;
            this.deferLivePresentExpectedBufferHeight = this.pendingStageBufferHeight;
        }
        if (z) {
            this.recomputeContentAspectFromFrameLayout.invoke();
        }
        g();
    }

    public final boolean i(SurfaceTexture st, boolean logPresent) {
        if (q4h.a.c(this.state)) {
            if (this.state.getFrameAvailable().compareAndSet(true, false)) {
                st.updateTexImage();
                st.getTransformMatrix(this.state.getTexMatrix());
            }
            return false;
        }
        if (!this.state.getFrameAvailable().compareAndSet(true, false)) {
            return false;
        }
        st.updateTexImage();
        st.getTransformMatrix(this.state.getTexMatrix());
        this.state.D1(true);
        if (logPresent && this.state.getDebugFrameCount() < 3) {
            sm5 sm5Var = this.state;
            sm5Var.t1(sm5Var.getDebugFrameCount() + 1);
            tho.d("SingleVideoDepthGlRenderer", "depth texMatrix[" + this.state.getDebugFrameCount() + "]=" + ArraysKt.joinToString$default(this.state.getTexMatrix(), (CharSequence) null, (CharSequence) "[", (CharSequence) "]", 0, (CharSequence) null, new Function1() { // from class: com.oplus.aiunit.vision.zm5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return an5.k(((Float) obj).floatValue());
                }
            }, 25, (Object) null) + " rotation=" + this.state.getVideoRotationDegrees() + " visible=(" + this.state.getVisibleWidth() + Consistents.CONTACT_DOS + this.state.getVisibleHeight() + ") pan=(" + this.state.getPanX() + Consistents.CONTACT_DOS + this.state.getPanY() + ")");
        }
        return true;
    }

    public final void l() {
        this.state.getFrameAvailable().set(false);
        this.transitionFrameSignaled = false;
    }

    public final void m() {
        this.discardPendingVideoFrame.invoke();
        SurfaceTexture surfaceTexture = this.state.getSurfaceTexture();
        if (surfaceTexture == null) {
            return;
        }
        for (int i = 0; i < 32 && this.state.getFrameAvailable().compareAndSet(true, false); i++) {
            try {
                surfaceTexture.updateTexImage();
            } catch (Throwable th) {
                tho.f("SingleVideoDepthGlRenderer", "discardStaleSurfaceTextureFrames failed after " + i + " frames", th);
                return;
            }
        }
    }

    public final boolean n(SurfaceTexture st) {
        if (!this.state.getFrameAvailable().compareAndSet(true, false)) {
            return false;
        }
        st.updateTexImage();
        st.getTransformMatrix(this.state.getTexMatrix());
        if (this.host.p()) {
            this.transitionFrameSignaled = true;
            if (this.mainTrackHoldSignalAtFrameCount < 0) {
                this.mainTrackHoldSignalAtFrameCount = this.mainTrackHoldFrameCount;
            }
            this.mainTrackNewFrameDrainedDuringHold = true;
        }
        return true;
    }

    public final void o(int width, int height) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(width, 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(height, 1);
        if (this.holdFboTexId != 0 && this.holdFboWidthPx == iCoerceAtLeast && this.holdFboHeightPx == iCoerceAtLeast2) {
            return;
        }
        w();
        wm5 wm5Var = wm5.a;
        int iH = wm5Var.h(iCoerceAtLeast, iCoerceAtLeast2);
        this.holdFboTexId = iH;
        this.holdFboId = wm5Var.d(iH);
        this.holdFboWidthPx = iCoerceAtLeast;
        this.holdFboHeightPx = iCoerceAtLeast2;
    }

    @NotNull
    public final Function0<Unit> p() {
        Function0<Unit> function0 = this.blitHoldFrameToScreen;
        if (function0 != null) {
            return function0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("blitHoldFrameToScreen");
        return null;
    }

    @NotNull
    public final Function4<Integer, Integer, Integer, Integer, Unit> q() {
        Function4 function4 = this.copyTextureToFbo;
        if (function4 != null) {
            return function4;
        }
        Intrinsics.throwUninitializedPropertyAccessException("copyTextureToFbo");
        return null;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getDeferLivePresentUntilFrameAfterHold() {
        return this.deferLivePresentUntilFrameAfterHold;
    }

    /* renamed from: s, reason: from getter */
    public final int getHoldFboTexId() {
        return this.holdFboTexId;
    }

    /* renamed from: t, reason: from getter */
    public final boolean getMainTrackTransitionHoldActive() {
        return this.mainTrackTransitionHoldActive;
    }

    public final boolean u() {
        return this.mainTrackTransitionHoldActive;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean v(@NotNull SurfaceTexture st) {
        boolean z;
        boolean z2;
        boolean zK;
        boolean z3;
        int i;
        Intrinsics.checkNotNullParameter(st, "st");
        if (this.deferLivePresentUntilFrameAfterHold && !this.mainTrackTransitionHoldActive) {
            if (this.deferLivePresentExpectedBufferWidth > 0 && (this.state.getVideoBufferWidth() != this.deferLivePresentExpectedBufferWidth || this.state.getVideoBufferHeight() != this.deferLivePresentExpectedBufferHeight)) {
                if (this.state.getFrameAvailable().compareAndSet(true, false)) {
                    st.updateTexImage();
                    tho.a("SingleVideoDepthGlRenderer", "mainTrackTransitionHold defer present drain stale buf=" + this.state.getVideoBufferWidth() + "x" + this.state.getVideoBufferHeight() + " expected=" + this.deferLivePresentExpectedBufferWidth + "x" + this.deferLivePresentExpectedBufferHeight);
                }
                p().invoke();
                return false;
            }
            if (!i(st, false)) {
                p().invoke();
                return false;
            }
            this.deferLivePresentUntilFrameAfterHold = false;
            this.deferLivePresentExpectedBufferWidth = 0;
            this.deferLivePresentExpectedBufferHeight = 0;
            tho.d("SingleVideoDepthGlRenderer", "mainTrackTransitionHold live frame after commit: depth=" + this.state.getDepthEffectEnabled() + " split=" + this.state.getUseSplitVideoSampling() + " buf=" + this.state.getVideoBufferWidth() + "x" + this.state.getVideoBufferHeight());
        }
        if (this.mainTrackTransitionHoldActive) {
            this.mainTrackHoldFrameCount++;
            this.mainTrackNewFrameDrainedDuringHold = false;
            boolean zM = this.host.m();
            if (!this.mainTrackPendingGlAppliedDuringHold && zM) {
                this.host.j();
            }
            n(st);
            boolean z4 = (this.mainTrackHoldStartNs > 0 && System.nanoTime() - this.mainTrackHoldStartNs > 2000000000) || this.mainTrackHoldFrameCount > 540;
            boolean z5 = this.mainTrackHoldFrameCount >= 2;
            if (!this.mainTrackPendingGlAppliedDuringHold && zM && z5 && this.host.j()) {
                tho.a("SingleVideoDepthGlRenderer", "mainTrackTransitionHold defer apply on grace: frames=" + this.mainTrackHoldFrameCount + " pendingReady=true signaled=" + this.transitionFrameSignaled);
            }
            boolean z6 = this.transitionFrameSignaled;
            if (z6 && (i = this.mainTrackHoldSignalAtFrameCount) >= 0 && this.mainTrackHoldFrameCount > i && (zM || this.mainTrackPendingGlAppliedDuringHold)) {
                if (!this.mainTrackPendingGlAppliedDuringHold) {
                    this.host.j();
                }
                z2 = true;
                z = false;
            } else if (z4) {
                tho.e("SingleVideoDepthGlRenderer", "mainTrackTransitionHold timeout frames=" + this.mainTrackHoldFrameCount + " signaled=" + z6 + " pendingReady=" + zM + " deferred=" + this.mainTrackPendingGlAppliedDuringHold);
                boolean z7 = this.transitionFrameSignaled || this.mainTrackNewFrameDrainedDuringHold;
                if (this.mainTrackPendingGlAppliedDuringHold) {
                    zK = !z7 ? this.host.k() : false;
                    z = !((this.transitionFrameSignaled && this.mainTrackPendingGlAppliedDuringHold) || zK);
                    z2 = true;
                } else {
                    if (z7) {
                        zK = this.host.k();
                    }
                    if (this.transitionFrameSignaled) {
                        z = !((this.transitionFrameSignaled && this.mainTrackPendingGlAppliedDuringHold) || zK);
                        z2 = true;
                    } else {
                        z = !((this.transitionFrameSignaled && this.mainTrackPendingGlAppliedDuringHold) || zK);
                        z2 = true;
                    }
                }
            } else {
                z = false;
                z2 = false;
            }
            if (!z2) {
                p().invoke();
                return false;
            }
            boolean z8 = this.mainTrackNewFrameDrainedDuringHold;
            boolean z9 = this.mainTrackPendingGlAppliedDuringHold;
            if (!z8 && !z9) {
                g();
            } else if (!z || this.transitionFrameSignaled || this.host.m()) {
                h();
                if (i4l.a.a(z, this.transitionFrameSignaled, this.mainTrackNewFrameDrainedDuringHold, z9)) {
                    this.deferLivePresentUntilFrameAfterHold = true;
                } else if (!q4h.a.c(this.state)) {
                    this.state.D1(true);
                }
                z3 = true;
                this.transitionFrameSignaled = false;
                this.mainTrackTransitionHoldActive = false;
                this.mainTrackHoldSignalAtFrameCount = -1;
                this.mainTrackHoldFrameCount = 0;
                this.mainTrackHoldStartNs = 0L;
                if (!z3) {
                    if (this.mainTrackNewFrameDrainedDuringHold) {
                        if (!q4h.a.c(this.state)) {
                            this.state.D1(true);
                        }
                    } else if (!j(this, st, false, 2, null) && !z8 && !i4l.a.b(this.mainTrackNewFrameDrainedDuringHold, false, z)) {
                        this.state.D1(false);
                    }
                }
                if (!z3 && !z) {
                    this.host.n();
                } else if (!z9 && !z8) {
                    this.host.n();
                } else if (z3 && z && !this.transitionFrameSignaled) {
                    this.host.n();
                }
                this.host.l(z);
                if (z3) {
                    tho.d("SingleVideoDepthGlRenderer", "mainTrackTransitionHold committed depth=" + this.state.getDepthEffectEnabled() + " split=" + this.state.getUseSplitVideoSampling() + " deferLivePresent=true signaled=" + z8);
                    p().invoke();
                    return false;
                }
            } else {
                g();
            }
            z3 = false;
            this.transitionFrameSignaled = false;
            this.mainTrackTransitionHoldActive = false;
            this.mainTrackHoldSignalAtFrameCount = -1;
            this.mainTrackHoldFrameCount = 0;
            this.mainTrackHoldStartNs = 0L;
            if (!z3) {
            }
            if (!z3) {
                if (!z9) {
                    if (z3) {
                        this.host.n();
                    }
                    this.host.l(z);
                    if (z3) {
                    }
                }
            }
        } else {
            j(this, st, false, 2, null);
        }
        return true;
    }

    public final void w() {
        g();
        this.mainTrackTransitionHoldActive = false;
        this.transitionFrameSignaled = false;
        this.deferLivePresentUntilFrameAfterHold = false;
        this.deferLivePresentExpectedBufferWidth = 0;
        this.deferLivePresentExpectedBufferHeight = 0;
        int i = this.holdFboId;
        if (i != 0) {
            GLES20.glDeleteFramebuffers(1, new int[]{i}, 0);
            this.holdFboId = 0;
        }
        int i2 = this.holdFboTexId;
        if (i2 != 0) {
            GLES20.glDeleteTextures(1, new int[]{i2}, 0);
            this.holdFboTexId = 0;
        }
        this.holdFboWidthPx = 0;
        this.holdFboHeightPx = 0;
    }

    public final void x(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.blitHoldFrameToScreen = function0;
    }

    public final void y(@NotNull Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> function4) {
        Intrinsics.checkNotNullParameter(function4, "<set-?>");
        this.copyTextureToFbo = function4;
    }
}
