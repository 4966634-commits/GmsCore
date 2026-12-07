package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.common.Player;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.video.depth.DepthCompositePlayerView;
import com.heytap.health.video.depth.ExoOverlayVideoView;
import com.heytap.health.video.depth.GlOverlayVideoKind;
import com.heytap.health.video.depth.MaskedSlotOverlayVideoView;
import com.heytap.health.video.depth.SingleVideoDepthCompositeView;
import com.heytap.health.video.depth.SplitPortraitOverlayVideoView;
import com.oplus.aiunit.vision.ye8;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 52\u00020\u0001:\u0001;B}\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\n2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00150\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0015¢\u0006\u0004\b$\u0010\u0017J\u0015\u0010&\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\n¢\u0006\u0004\b&\u0010#JA\u0010.\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u000f2\u0010\u0010,\u001a\f\u0012\b\u0012\u00060*j\u0002`+0)2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00150\u0002H\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u0002022\u0006\u0010%\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u0002072\u0006\u0010%\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b8\u00109J3\u0010=\u001a\u00020\u000f2\u0010\u0010;\u001a\f\u0012\b\u0012\u00060*j\u0002`+0:2\u0010\u0010<\u001a\f\u0012\b\u0012\u00060*j\u0002`+0:H\u0002¢\u0006\u0004\b=\u0010>J)\u0010A\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020?2\u0006\u0010<\u001a\u00020?2\b\b\u0002\u0010@\u001a\u000207H\u0002¢\u0006\u0004\bA\u0010BJ'\u0010E\u001a\u00020?2\u0006\u0010C\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u000b2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\bE\u0010FJ!\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010%\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\bH\u0010IJ-\u0010J\u001a\u00020\u000f2\b\u0010;\u001a\u0004\u0018\u00010G2\b\u0010<\u001a\u0004\u0018\u00010G2\b\b\u0002\u0010@\u001a\u000207H\u0002¢\u0006\u0004\bJ\u0010KJ#\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030L2\u0006\u0010%\u001a\u00020\nH\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010O\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\bO\u0010PJ/\u0010R\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010Q\u0012\u0006\u0012\u0004\u0018\u00010Q0L2\u0006\u0010%\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\bR\u0010SJ+\u0010T\u001a\u000e\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u0002070L2\u0006\u0010%\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\bT\u0010SR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010UR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010UR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010WR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010UR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010UR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010UR \u0010_\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020^0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010ZR \u0010a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020`0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010ZR\"\u0010c\u001a\u000e\u0012\b\u0012\u00060*j\u0002`+\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010bR\u0014\u0010e\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010d¨\u0006f"}, d2 = {"Lcom/oplus/aiunit/vision/yl5;", "", "Lkotlin/Function0;", "", "hostWidth", "hostHeight", "Landroid/widget/FrameLayout;", "betweenHost", "topHost", "Ljava/util/IdentityHashMap;", "Landroid/view/View;", "Lcom/oplus/aiunit/vision/mm5;", "slotByView", "Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "glView", "", "isDepthEffectEnabled", "isOverlayExportSessionActive", "isOverlayCodecExportFeedActive", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;Ljava/util/IdentityHashMap;Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()V", "overlayRoot", "Lkotlin/Function1;", "Ljava/lang/Runnable;", "post", "v", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "Landroidx/media3/common/VideoSize;", "videoSize", "G", "(Landroid/view/View;Landroidx/media3/common/VideoSize;)V", CmcdData.STREAMING_FORMAT_SS, "(Landroid/view/View;)V", "u", "view", "y", "host", "abovePortrait", "", "Lcom/oplus/aiunit/vision/ye8$a;", "Lcom/heytap/health/video/depth/GlVideoOverlaySlotState;", "states", "onSkippedZeroSize", "g", "(Landroid/widget/FrameLayout;ZLjava/util/List;Lkotlin/jvm/functions/Function0;)V", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "kind", "Lcom/oplus/aiunit/vision/dxd;", "o", "(Landroid/view/View;Lcom/heytap/health/video/depth/GlOverlayVideoKind;)Lcom/oplus/aiunit/vision/dxd;", "n", "(Landroid/view/View;Lcom/heytap/health/video/depth/GlOverlayVideoKind;)Z", "", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/view/View;Lcom/heytap/health/video/depth/GlOverlayVideoKind;)F", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "z", "(Ljava/util/List;Ljava/util/List;)Z", "Landroid/graphics/Matrix;", "eps", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/graphics/Matrix;Landroid/graphics/Matrix;F)Z", "child", "slot", "k", "(Landroid/view/View;Lcom/oplus/aiunit/vision/mm5;Lcom/heytap/health/video/depth/GlOverlayVideoKind;)Landroid/graphics/Matrix;", "Lcom/oplus/aiunit/vision/i9n;", "q", "(Landroid/view/View;Lcom/heytap/health/video/depth/GlOverlayVideoKind;)Lcom/oplus/aiunit/vision/i9n;", ExifInterface.LONGITUDE_EAST, "(Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/i9n;F)Z", "Lkotlin/Pair;", "r", "(Landroid/view/View;)Lkotlin/Pair;", "j", "(Landroid/view/View;Lcom/heytap/health/video/depth/GlOverlayVideoKind;)I", "Landroid/graphics/Bitmap;", TtmlNode.TAG_P, "(Landroid/view/View;Lcom/heytap/health/video/depth/GlOverlayVideoKind;)Lkotlin/Pair;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/jvm/functions/Function0;", "c", "Landroid/widget/FrameLayout;", "d", "e", "Ljava/util/IdentityHashMap;", "f", "Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/view/Surface;", "boundGlSurface", "Landroidx/media3/common/Player;", "boundPlayer", "Ljava/util/List;", "lastPublishedStates", "Landroid/graphics/Matrix;", "scratchHostMatrix", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDepthGlVideoOverlayPublisher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DepthGlVideoOverlayPublisher.kt\ncom/heytap/health/video/depth/overlay/DepthGlVideoOverlayPublisher\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,391:1\n1563#2:392\n1634#2,2:393\n1636#2:396\n1#3:395\n*S KotlinDebug\n*F\n+ 1 DepthGlVideoOverlayPublisher.kt\ncom/heytap/health/video/depth/overlay/DepthGlVideoOverlayPublisher\n*L\n65#1:392\n65#1:393,2\n65#1:396\n*E\n"})
/* loaded from: classes10.dex */
public final class yl5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> hostWidth;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> hostHeight;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout betweenHost;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final FrameLayout topHost;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final IdentityHashMap<View, DepthOverlaySlot> slotByView;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final SingleVideoDepthCompositeView glView;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> isDepthEffectEnabled;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> isOverlayExportSessionActive;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> isOverlayCodecExportFeedActive;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final IdentityHashMap<View, Surface> boundGlSurface;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final IdentityHashMap<View, Player> boundPlayer;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public List<ye8.SlotState> lastPublishedStates;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Matrix scratchHostMatrix;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GlOverlayVideoKind.values().length];
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT_OUTLINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT_SPLIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[GlOverlayVideoKind.SPLIT_PORTRAIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[GlOverlayVideoKind.PLAIN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public yl5(@NotNull Function0<Integer> hostWidth, @NotNull Function0<Integer> hostHeight, @NotNull FrameLayout betweenHost, @NotNull FrameLayout topHost, @NotNull IdentityHashMap<View, DepthOverlaySlot> slotByView, @NotNull SingleVideoDepthCompositeView glView, @NotNull Function0<Boolean> isDepthEffectEnabled, @NotNull Function0<Boolean> isOverlayExportSessionActive, @NotNull Function0<Boolean> isOverlayCodecExportFeedActive) {
        Intrinsics.checkNotNullParameter(hostWidth, "hostWidth");
        Intrinsics.checkNotNullParameter(hostHeight, "hostHeight");
        Intrinsics.checkNotNullParameter(betweenHost, "betweenHost");
        Intrinsics.checkNotNullParameter(topHost, "topHost");
        Intrinsics.checkNotNullParameter(slotByView, "slotByView");
        Intrinsics.checkNotNullParameter(glView, "glView");
        Intrinsics.checkNotNullParameter(isDepthEffectEnabled, "isDepthEffectEnabled");
        Intrinsics.checkNotNullParameter(isOverlayExportSessionActive, "isOverlayExportSessionActive");
        Intrinsics.checkNotNullParameter(isOverlayCodecExportFeedActive, "isOverlayCodecExportFeedActive");
        this.hostWidth = hostWidth;
        this.hostHeight = hostHeight;
        this.betweenHost = betweenHost;
        this.topHost = topHost;
        this.slotByView = slotByView;
        this.glView = glView;
        this.isDepthEffectEnabled = isDepthEffectEnabled;
        this.isOverlayExportSessionActive = isOverlayExportSessionActive;
        this.isOverlayCodecExportFeedActive = isOverlayCodecExportFeedActive;
        this.boundGlSurface = new IdentityHashMap<>();
        this.boundPlayer = new IdentityHashMap<>();
        this.scratchHostMatrix = new Matrix();
    }

    public static final Unit B(Ref.IntRef intRef) {
        intRef.element++;
        return Unit.INSTANCE;
    }

    public static final Unit C(Ref.IntRef intRef) {
        intRef.element++;
        return Unit.INSTANCE;
    }

    public static final CharSequence D(ye8.SlotState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.getOverlayId());
    }

    public static /* synthetic */ boolean F(yl5 yl5Var, TextureWindowState textureWindowState, TextureWindowState textureWindowState2, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 0.002f;
        }
        return yl5Var.E(textureWindowState, textureWindowState2, f);
    }

    public static /* synthetic */ boolean i(yl5 yl5Var, Matrix matrix, Matrix matrix2, float f, int i, Object obj) {
        if ((i & 4) != 0) {
            f = 0.25f;
        }
        return yl5Var.h(matrix, matrix2, f);
    }

    public static final Unit t(View view, ExoPlayer exoPlayer, yl5 yl5Var, Surface surface) {
        ExoOverlayVideoView exoOverlayVideoView = view instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) view : null;
        ExoPlayer previewPlayer = exoOverlayVideoView != null ? exoOverlayVideoView.getPreviewPlayer() : null;
        if (surface == null || previewPlayer == null || previewPlayer != exoPlayer) {
            return Unit.INSTANCE;
        }
        if (!yl5Var.isOverlayCodecExportFeedActive.invoke().booleanValue()) {
            if (yl5Var.boundGlSurface.get(view) != surface || yl5Var.boundPlayer.get(view) != previewPlayer) {
                previewPlayer.setVideoSurface(surface);
                yl5Var.boundGlSurface.put(view, surface);
                yl5Var.boundPlayer.put(view, previewPlayer);
            }
            if (!yl5Var.isOverlayExportSessionActive.invoke().booleanValue() && !previewPlayer.getPlayWhenReady()) {
                previewPlayer.setPlayWhenReady(true);
            }
        }
        return Unit.INSTANCE;
    }

    public static final void w(yl5 yl5Var, View view) {
        yl5Var.s(view);
    }

    public static final void x(yl5 yl5Var, View view) {
        yl5Var.s(view);
    }

    public final void A() {
        int iIntValue = this.hostWidth.invoke().intValue();
        int iIntValue2 = this.hostHeight.invoke().intValue();
        if (iIntValue <= 0 || iIntValue2 <= 0) {
            tho.a("DepthGlOverlayPublish", "glOverlayPublish skip hostSize=" + iIntValue + "x" + iIntValue2);
            return;
        }
        ArrayList<ye8.SlotState> arrayList = new ArrayList();
        final Ref.IntRef intRef = new Ref.IntRef();
        g(this.betweenHost, false, arrayList, new Function0() { // from class: com.oplus.aiunit.vision.tl5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return yl5.B(intRef);
            }
        });
        g(this.topHost, true, arrayList, new Function0() { // from class: com.oplus.aiunit.vision.ul5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return yl5.C(intRef);
            }
        });
        List<ye8.SlotState> list = this.lastPublishedStates;
        if (list == null || !z(arrayList, list)) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (ye8.SlotState slotState : arrayList) {
                Matrix matrix = new Matrix();
                matrix.set(slotState.getHostMatrix());
                Unit unit = Unit.INSTANCE;
                arrayList2.add(ye8.SlotState.b(slotState, 0L, false, 0, 0.0f, matrix, 0.0f, 0.0f, null, 0.0f, 0.0f, 0, 0, 0, 0, null, null, null, null, 0.0f, false, false, 2097135, null));
            }
            this.lastPublishedStates = arrayList2;
            this.glView.setGlVideoOverlayStates(arrayList);
            tho.a("DepthGlOverlayPublish", "glOverlayPublish states=" + arrayList.size() + " skippedZeroSize=" + intRef.element + " host=" + iIntValue + "x" + iIntValue2 + " ids=" + CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.vl5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return yl5.D((ye8.SlotState) obj);
                }
            }, 31, null));
        }
    }

    public final boolean E(TextureWindowState a, TextureWindowState b2, float eps) {
        if (a == null && b2 == null) {
            return true;
        }
        return a != null && b2 != null && Math.abs(a.getVisibleWidth() - b2.getVisibleWidth()) <= eps && Math.abs(a.getVisibleHeight() - b2.getVisibleHeight()) <= eps && Math.abs(a.getPanX() - b2.getPanX()) <= eps && Math.abs(a.getPanY() - b2.getPanY()) <= eps;
    }

    public final void G(@NotNull View overlayRoot, @NotNull VideoSize videoSize) {
        Intrinsics.checkNotNullParameter(overlayRoot, "overlayRoot");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        if (videoSize.width <= 0 || videoSize.height <= 0) {
            return;
        }
        DepthCompositePlayerView.Companion companion = DepthCompositePlayerView.INSTANCE;
        overlayRoot.setTag(companion.e(), Integer.valueOf(videoSize.width));
        overlayRoot.setTag(companion.c(), Integer.valueOf(videoSize.height));
        overlayRoot.setTag(companion.b(), Integer.valueOf(videoSize.unappliedRotationDegrees));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(FrameLayout host, boolean abovePortrait, List<ye8.SlotState> states, Function0<Unit> onSkippedZeroSize) {
        GlOverlayVideoKind renderKind;
        int childCount = host.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = host.getChildAt(i);
            DepthOverlaySlot depthOverlaySlot = this.slotByView.get(childAt);
            if (depthOverlaySlot != null) {
                ExoOverlayVideoView exoOverlayVideoView = childAt instanceof ExoOverlayVideoView ? (ExoOverlayVideoView) childAt : null;
                if (exoOverlayVideoView != null && (renderKind = exoOverlayVideoView.getRenderKind()) != null) {
                    ExoOverlayVideoView exoOverlayVideoView2 = (ExoOverlayVideoView) childAt;
                    float width = exoOverlayVideoView2.getWidth();
                    float height = exoOverlayVideoView2.getHeight();
                    if (width <= 0.0f || height <= 0.0f) {
                        onSkippedZeroSize.invoke();
                    } else {
                        Pair<Float, Float> pairL = l(childAt, renderKind);
                        float fFloatValue = pairL.component1().floatValue();
                        float fFloatValue2 = pairL.component2().floatValue();
                        MaskedSlotOverlayVideoView maskedSlotOverlayVideoView = childAt instanceof MaskedSlotOverlayVideoView ? (MaskedSlotOverlayVideoView) childAt : null;
                        boolean z = maskedSlotOverlayVideoView != null && maskedSlotOverlayVideoView.getPortraitOnlySampling();
                        Pair<Integer, Integer> pairR = r(childAt);
                        int iIntValue = pairR.component1().intValue();
                        int iIntValue2 = pairR.component2().intValue();
                        Object tag = exoOverlayVideoView2.getTag(DepthCompositePlayerView.INSTANCE.b());
                        Integer num = tag instanceof Integer ? (Integer) tag : null;
                        int iIntValue3 = num != null ? num.intValue() : 0;
                        int iJ = j(childAt, renderKind);
                        Pair<Bitmap, Bitmap> pairP = p(childAt, renderKind);
                        Bitmap bitmapComponent1 = pairP.component1();
                        Bitmap bitmapComponent2 = pairP.component2();
                        TextureWindowState textureWindowStateQ = q(childAt, renderKind);
                        this.scratchHostMatrix.set(k(childAt, depthOverlaySlot, renderKind));
                        states.add(new ye8.SlotState(depthOverlaySlot.getId(), abovePortrait, depthOverlaySlot.getLayerZ(), depthOverlaySlot.getAlpha(), new Matrix(this.scratchHostMatrix), width, height, renderKind, fFloatValue, fFloatValue2, iIntValue, iIntValue2, iIntValue3, iJ, bitmapComponent1, bitmapComponent2, textureWindowStateQ, o(childAt, renderKind), m(childAt, renderKind), z, n(childAt, renderKind)));
                    }
                }
            }
        }
    }

    public final boolean h(Matrix a, Matrix b2, float eps) {
        float[] fArr = new float[9];
        float[] fArr2 = new float[9];
        a.getValues(fArr);
        b2.getValues(fArr2);
        for (int i = 0; i < 9; i++) {
            if (Math.abs(fArr[i] - fArr2[i]) > eps) {
                return false;
            }
        }
        return true;
    }

    public final int j(View view, GlOverlayVideoKind kind) {
        MaskedSlotOverlayVideoView maskedSlotOverlayVideoView = view instanceof MaskedSlotOverlayVideoView ? (MaskedSlotOverlayVideoView) view : null;
        if ((maskedSlotOverlayVideoView == null || !maskedSlotOverlayVideoView.getPortraitOnlySampling()) && kind != GlOverlayVideoKind.SPLIT_PORTRAIT && kind != GlOverlayVideoKind.MASKED_SLOT && kind != GlOverlayVideoKind.MASKED_SLOT_OUTLINE && kind != GlOverlayVideoKind.MASKED_SLOT_SPLIT && kind != GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE) {
            return 0;
        }
        il5 il5Var = il5.a;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.video.depth.ExoOverlayVideoView");
        return il5Var.h(((ExoOverlayVideoView) view).getExportVideoRotationDegrees());
    }

    public final Matrix k(View child, DepthOverlaySlot slot, GlOverlayVideoKind kind) {
        Matrix matrixG = lm5.a.g(child, slot);
        if (kind == GlOverlayVideoKind.MASKED_SLOT || kind == GlOverlayVideoKind.MASKED_SLOT_OUTLINE || kind == GlOverlayVideoKind.MASKED_SLOT_SPLIT || kind == GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE) {
            Intrinsics.checkNotNull(child, "null cannot be cast to non-null type com.heytap.health.video.depth.MaskedSlotOverlayVideoView");
            MaskedSlotOverlayVideoView maskedSlotOverlayVideoView = (MaskedSlotOverlayVideoView) child;
            if (!gab.a.b(maskedSlotOverlayVideoView.getTextureWindow())) {
                float width = maskedSlotOverlayVideoView.getWidth();
                float height = maskedSlotOverlayVideoView.getHeight();
                if (width > 0.0f && height > 0.0f) {
                    float left = maskedSlotOverlayVideoView.getLeft() + slot.getOffsetXPx() + (width / 2.0f);
                    float top = maskedSlotOverlayVideoView.getTop() + slot.getOffsetYPx() + (height / 2.0f);
                    float fCoerceAtLeast = width / RangesKt.coerceAtLeast(maskedSlotOverlayVideoView.getContentViewWidth(), 1);
                    float fCoerceAtLeast2 = height / RangesKt.coerceAtLeast(maskedSlotOverlayVideoView.getContentViewHeight(), 1);
                    float contentScale = maskedSlotOverlayVideoView.getContentScale();
                    if (Math.abs(contentScale - 1.0f) > 0.001f) {
                        matrixG.postScale(contentScale, contentScale, left, top);
                    }
                    float contentTranslateX = maskedSlotOverlayVideoView.getContentTranslateX() * fCoerceAtLeast;
                    float contentTranslateY = maskedSlotOverlayVideoView.getContentTranslateY() * fCoerceAtLeast2;
                    if (Math.abs(contentTranslateX) > 0.001f || Math.abs(contentTranslateY) > 0.001f) {
                        matrixG.postTranslate(contentTranslateX, contentTranslateY);
                    }
                }
            }
        }
        return matrixG;
    }

    public final Pair<Float, Float> l(View view, GlOverlayVideoKind kind) {
        MaskedSlotOverlayVideoView maskedSlotOverlayVideoView = view instanceof MaskedSlotOverlayVideoView ? (MaskedSlotOverlayVideoView) view : null;
        if (maskedSlotOverlayVideoView != null && maskedSlotOverlayVideoView.getPortraitOnlySampling()) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.video.depth.MaskedSlotOverlayVideoView");
            MaskedSlotOverlayVideoView maskedSlotOverlayVideoView2 = (MaskedSlotOverlayVideoView) view;
            return TuplesKt.to(maskedSlotOverlayVideoView2.getExportMaskEdge().getFirst(), maskedSlotOverlayVideoView2.getExportMaskEdge().getSecond());
        }
        switch (b.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
            case 2:
            case 6:
                return TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(0.08f));
            case 3:
            case 4:
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.video.depth.MaskedSlotOverlayVideoView");
                MaskedSlotOverlayVideoView maskedSlotOverlayVideoView3 = (MaskedSlotOverlayVideoView) view;
                return TuplesKt.to(maskedSlotOverlayVideoView3.getExportMaskEdge().getFirst(), maskedSlotOverlayVideoView3.getExportMaskEdge().getSecond());
            case 5:
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.video.depth.SplitPortraitOverlayVideoView");
                SplitPortraitOverlayVideoView splitPortraitOverlayVideoView = (SplitPortraitOverlayVideoView) view;
                return TuplesKt.to(splitPortraitOverlayVideoView.getExportMaskEdge().getFirst(), splitPortraitOverlayVideoView.getExportMaskEdge().getSecond());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final float m(View view, GlOverlayVideoKind kind) {
        if (kind != GlOverlayVideoKind.MASKED_SLOT && kind != GlOverlayVideoKind.MASKED_SLOT_OUTLINE && kind != GlOverlayVideoKind.MASKED_SLOT_SPLIT && kind != GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE) {
            return 0.0f;
        }
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.video.depth.MaskedSlotOverlayVideoView");
        return ((MaskedSlotOverlayVideoView) view).getMaskOutsideVideoAlpha();
    }

    public final boolean n(View view, GlOverlayVideoKind kind) {
        if (kind != GlOverlayVideoKind.MASKED_SLOT && kind != GlOverlayVideoKind.MASKED_SLOT_OUTLINE && kind != GlOverlayVideoKind.MASKED_SLOT_SPLIT && kind != GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE) {
            return false;
        }
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.video.depth.MaskedSlotOverlayVideoView");
        return ((MaskedSlotOverlayVideoView) view).getOpaqueInsideSlotMask();
    }

    public final OutlineMaskParams o(View view, GlOverlayVideoKind kind) {
        if (kind != GlOverlayVideoKind.MASKED_SLOT_OUTLINE && kind != GlOverlayVideoKind.MASKED_SLOT_SPLIT_OUTLINE) {
            return new OutlineMaskParams(0, 0.0f, 0.0f, 0.0f, 15, null);
        }
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.video.depth.MaskedSlotOverlayVideoView");
        return ((MaskedSlotOverlayVideoView) view).getOutlineParams();
    }

    public final Pair<Bitmap, Bitmap> p(View view, GlOverlayVideoKind kind) {
        int i = b.$EnumSwitchMapping$0[kind.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            return TuplesKt.to(null, null);
        }
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.video.depth.MaskedSlotOverlayVideoView");
        MaskedSlotOverlayVideoView maskedSlotOverlayVideoView = (MaskedSlotOverlayVideoView) view;
        return TuplesKt.to(maskedSlotOverlayVideoView.getForegroundSlotMask(), maskedSlotOverlayVideoView.getBackgroundSlotMask());
    }

    public final TextureWindowState q(View view, GlOverlayVideoKind kind) {
        int i = b.$EnumSwitchMapping$0[kind.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            return null;
        }
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.heytap.health.video.depth.MaskedSlotOverlayVideoView");
        return ((MaskedSlotOverlayVideoView) view).getTextureWindow();
    }

    public final Pair<Integer, Integer> r(View view) {
        DepthCompositePlayerView.Companion companion = DepthCompositePlayerView.INSTANCE;
        Object tag = view.getTag(companion.e());
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : 0;
        Object tag2 = view.getTag(companion.c());
        Integer num2 = tag2 instanceof Integer ? (Integer) tag2 : null;
        int iIntValue2 = num2 != null ? num2.intValue() : 0;
        return (iIntValue <= 0 || iIntValue2 <= 0) ? TuplesKt.to(1, 1) : TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
    }

    public final void s(@NotNull final View overlayRoot) {
        GlOverlayVideoKind renderKind;
        final ExoPlayer previewPlayer;
        Intrinsics.checkNotNullParameter(overlayRoot, "overlayRoot");
        DepthOverlaySlot depthOverlaySlot = this.slotByView.get(overlayRoot);
        if (depthOverlaySlot == null) {
            return;
        }
        boolean z = overlayRoot instanceof ExoOverlayVideoView;
        ExoOverlayVideoView exoOverlayVideoView = z ? (ExoOverlayVideoView) overlayRoot : null;
        if (exoOverlayVideoView == null || (renderKind = exoOverlayVideoView.getRenderKind()) == null) {
            return;
        }
        ExoOverlayVideoView exoOverlayVideoView2 = z ? (ExoOverlayVideoView) overlayRoot : null;
        if (exoOverlayVideoView2 == null || (previewPlayer = exoOverlayVideoView2.getPreviewPlayer()) == null) {
            return;
        }
        this.glView.c1(depthOverlaySlot.getId(), renderKind, new Function1() { // from class: com.oplus.aiunit.vision.sl5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return yl5.t(overlayRoot, previewPlayer, this, (Surface) obj);
            }
        });
    }

    public final void u() {
        Iterator<DepthOverlaySlot> it = this.slotByView.values().iterator();
        while (it.hasNext()) {
            View view = it.next().getView();
            if (view instanceof ExoOverlayVideoView) {
                s(view);
            } else {
                Object tag = view.getTag(DepthCompositePlayerView.INSTANCE.d());
                Runnable runnable = tag instanceof Runnable ? (Runnable) tag : null;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    public final void v(@NotNull final View overlayRoot, @NotNull Function1<? super Runnable, Unit> post) {
        Intrinsics.checkNotNullParameter(overlayRoot, "overlayRoot");
        Intrinsics.checkNotNullParameter(post, "post");
        overlayRoot.setTag(DepthCompositePlayerView.INSTANCE.d(), new Runnable() { // from class: com.oplus.aiunit.vision.wl5
            @Override // java.lang.Runnable
            public final void run() {
                yl5.w(this.i, overlayRoot);
            }
        });
        post.invoke(new Runnable() { // from class: com.oplus.aiunit.vision.xl5
            @Override // java.lang.Runnable
            public final void run() {
                yl5.x(this.i, overlayRoot);
            }
        });
    }

    public final void y(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.boundGlSurface.remove(view);
        this.boundPlayer.remove(view);
    }

    public final boolean z(List<ye8.SlotState> a, List<ye8.SlotState> b2) {
        if (a.size() != b2.size()) {
            return false;
        }
        int size = a.size();
        int i = 0;
        while (i < size) {
            ye8.SlotState slotState = a.get(i);
            ye8.SlotState slotState2 = b2.get(i);
            if (slotState.getOverlayId() == slotState2.getOverlayId() && slotState.getAbovePortrait() == slotState2.getAbovePortrait() && slotState.getLayerZ() == slotState2.getLayerZ() && slotState.getAlpha() == slotState2.getAlpha() && slotState.getChildWidthPx() == slotState2.getChildWidthPx() && slotState.getChildHeightPx() == slotState2.getChildHeightPx() && slotState.getKind() == slotState2.getKind() && slotState.getMaskThreshold() == slotState2.getMaskThreshold() && slotState.getMaskSoftness() == slotState2.getMaskSoftness() && slotState.getVideoWidth() == slotState2.getVideoWidth() && slotState.getVideoHeight() == slotState2.getVideoHeight() && slotState.getUnappliedRotationDegrees() == slotState2.getUnappliedRotationDegrees() && slotState.getContainerRotationDegrees() == slotState2.getContainerRotationDegrees() && slotState.getForegroundSlotMask() == slotState2.getForegroundSlotMask() && slotState.getBackgroundSlotMask() == slotState2.getBackgroundSlotMask() && Intrinsics.areEqual(slotState.getOutlineParams(), slotState2.getOutlineParams()) && slotState.getMaskOutsideVideoAlpha() == slotState2.getMaskOutsideVideoAlpha() && slotState.getPortraitOnlySampling() == slotState2.getPortraitOnlySampling() && slotState.getOpaqueInsideSlotMask() == slotState2.getOpaqueInsideSlotMask()) {
                yl5 yl5Var = this;
                if (F(yl5Var, slotState.getTextureWindow(), slotState2.getTextureWindow(), 0.0f, 4, null) && i(yl5Var, slotState.getHostMatrix(), slotState2.getHostMatrix(), 0.0f, 4, null)) {
                    i++;
                    this = yl5Var;
                }
            }
            return false;
        }
        return true;
    }
}
