package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.FrameLayout;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.depth.SingleVideoDepthCompositeView;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001:\u0002%9BÃ\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0002\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u0013¢\u0006\u0004\b \u0010\u001eJ\r\u0010!\u001a\u00020\u0013¢\u0006\u0004\b!\u0010\u001eJ\u000f\u0010\"\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0003H\u0002¢\u0006\u0004\b$\u0010#J\u000f\u0010%\u001a\u00020\u0018H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0018H\u0002¢\u0006\u0004\b'\u0010&J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u0018H\u0002¢\u0006\u0004\b-\u0010.JW\u00109\u001a\u0002082\u0006\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u00032\u0006\u00101\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u00032\u0006\u00103\u001a\u00020\u00032\u0006\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00032\u0006\u00106\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u0018H\u0002¢\u0006\u0004\b9\u0010:J]\u0010A\u001a\u0004\u0018\u00010@2\u0006\u0010(\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u00032\u0006\u0010=\u001a\u00020\u00112\b\b\u0002\u0010+\u001a\u00020\u00182\b\b\u0002\u0010,\u001a\u00020\u00182\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\bA\u0010BJ;\u0010<\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u00062\u0006\u0010;\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u00032\b\b\u0002\u0010C\u001a\u00020\u00032\b\b\u0002\u0010D\u001a\u00020\u0003H\u0002¢\u0006\u0004\b<\u0010ER\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010FR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010GR\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010GR \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010HR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010IR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010JR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010FR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010FR\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010FR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010FR\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010FR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010FR\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010FR\"\u0010P\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010M\u001a\u0004\bN\u0010&\"\u0004\bL\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010W\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010Z\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lcom/oplus/aiunit/vision/zl5;", "", "Lkotlin/Function0;", "", "hostWidth", "hostHeight", "Landroid/widget/FrameLayout;", "betweenHost", "topHost", "Ljava/util/IdentityHashMap;", "Landroid/view/View;", "Lcom/oplus/aiunit/vision/mm5;", "slotByView", "Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "glView", "Lcom/oplus/aiunit/vision/yl5;", "glPublisher", "", "isDepthEffectEnabled", "", "onInvalidateSelection", "isRingActive", "ringContentWidthPx", "ringContentHeightPx", "", "ringOffsetLeftPx", "ringOffsetTopPx", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroid/widget/FrameLayout;Landroid/widget/FrameLayout;Ljava/util/IdentityHashMap;Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;Lcom/oplus/aiunit/vision/yl5;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "o", "()V", "n", CmcdData.STREAM_TYPE_LIVE, "g", "f", "()I", "e", "b", "()F", "c", "host", "d", "(Landroid/widget/FrameLayout;)Z", "canvasOffsetX", "canvasOffsetY", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(FF)V", "separate", "viewW", "viewH", "hostW", "hostH", "layoutLeft", "layoutTop", "canvasX", "canvasY", "Lcom/oplus/aiunit/vision/zl5$a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZIIIIIIFF)Lcom/oplus/aiunit/vision/zl5$a;", "w", CmcdData.STREAMING_FORMAT_HLS, "applyMiddleLayerAlpha", "maxLayerZInclusive", "minLayerZInclusive", "Landroid/graphics/Bitmap;", "j", "(Landroid/widget/FrameLayout;IIZFFLjava/lang/Integer;Ljava/lang/Integer;)Landroid/graphics/Bitmap;", TtmlNode.LEFT, "top", "(Landroid/widget/FrameLayout;IIII)V", "Lkotlin/jvm/functions/Function0;", "Landroid/widget/FrameLayout;", "Ljava/util/IdentityHashMap;", "Lcom/heytap/health/video/depth/SingleVideoDepthCompositeView;", "Lcom/oplus/aiunit/vision/yl5;", "k", CmcdData.OBJECT_TYPE_MANIFEST, UserInfo.SEX_FEMALE, "getMiddleLayerAlpha", "(F)V", "middleLayerAlpha", "Lcom/oplus/aiunit/vision/vn5;", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/vn5;", "spritePublisher", "q", "Lcom/oplus/aiunit/vision/zl5$a;", "betweenSignature", "r", "Z", "fullscreenTopHoldsBand", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class zl5 {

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
    public final yl5 glPublisher;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> isDepthEffectEnabled;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onInvalidateSelection;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Function0<Boolean> isRingActive;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> ringContentWidthPx;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Function0<Integer> ringContentHeightPx;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Function0<Float> ringOffsetLeftPx;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Function0<Float> ringOffsetTopPx;

    /* renamed from: o, reason: from kotlin metadata */
    public float middleLayerAlpha;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final vn5 spritePublisher;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public BetweenBandSignature betweenSignature;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean fullscreenTopHoldsBand;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b%\b\u0082\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010\u0018R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u0018R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010!\u001a\u0004\b4\u0010\u0018R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/zl5$a;", "", "", "separate", "", "viewW", "viewH", "hostW", "hostH", "layoutLeft", "layoutTop", "", "canvasX", "canvasY", "middleAlphaBits", "", "Lcom/oplus/aiunit/vision/zl5$b;", "children", "<init>", "(ZIIIIIIFFILjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "getSeparate", "()Z", "b", "I", "getViewW", "c", "getViewH", "d", "getHostW", "e", "getHostH", "f", "getLayoutLeft", "g", "getLayoutTop", CmcdData.STREAMING_FORMAT_HLS, UserInfo.SEX_FEMALE, "getCanvasX", "()F", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getCanvasY", "j", "getMiddleAlphaBits", "k", "Ljava/util/List;", "getChildren", "()Ljava/util/List;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.zl5$a, reason: from toString */
    public static final /* data */ class BetweenBandSignature {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean separate;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int viewW;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int viewH;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int hostW;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int hostH;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int layoutLeft;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int layoutTop;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final float canvasX;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final float canvasY;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final int middleAlphaBits;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<BetweenChildKey> children;

        public BetweenBandSignature(boolean z, int i, int i2, int i3, int i4, int i5, int i6, float f, float f2, int i7, @NotNull List<BetweenChildKey> children) {
            Intrinsics.checkNotNullParameter(children, "children");
            this.separate = z;
            this.viewW = i;
            this.viewH = i2;
            this.hostW = i3;
            this.hostH = i4;
            this.layoutLeft = i5;
            this.layoutTop = i6;
            this.canvasX = f;
            this.canvasY = f2;
            this.middleAlphaBits = i7;
            this.children = children;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BetweenBandSignature)) {
                return false;
            }
            BetweenBandSignature betweenBandSignature = (BetweenBandSignature) other;
            return this.separate == betweenBandSignature.separate && this.viewW == betweenBandSignature.viewW && this.viewH == betweenBandSignature.viewH && this.hostW == betweenBandSignature.hostW && this.hostH == betweenBandSignature.hostH && this.layoutLeft == betweenBandSignature.layoutLeft && this.layoutTop == betweenBandSignature.layoutTop && Float.compare(this.canvasX, betweenBandSignature.canvasX) == 0 && Float.compare(this.canvasY, betweenBandSignature.canvasY) == 0 && this.middleAlphaBits == betweenBandSignature.middleAlphaBits && Intrinsics.areEqual(this.children, betweenBandSignature.children);
        }

        public int hashCode() {
            return (((((((((((((((((((Boolean.hashCode(this.separate) * 31) + Integer.hashCode(this.viewW)) * 31) + Integer.hashCode(this.viewH)) * 31) + Integer.hashCode(this.hostW)) * 31) + Integer.hashCode(this.hostH)) * 31) + Integer.hashCode(this.layoutLeft)) * 31) + Integer.hashCode(this.layoutTop)) * 31) + Float.hashCode(this.canvasX)) * 31) + Float.hashCode(this.canvasY)) * 31) + Integer.hashCode(this.middleAlphaBits)) * 31) + this.children.hashCode();
        }

        @NotNull
        public String toString() {
            return "BetweenBandSignature(separate=" + this.separate + ", viewW=" + this.viewW + ", viewH=" + this.viewH + ", hostW=" + this.hostW + ", hostH=" + this.hostH + ", layoutLeft=" + this.layoutLeft + ", layoutTop=" + this.layoutTop + ", canvasX=" + this.canvasX + ", canvasY=" + this.canvasY + ", middleAlphaBits=" + this.middleAlphaBits + ", children=" + this.children + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b \b\u0082\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010\u0017R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u0017R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u00100R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b6\u00100R\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010!\u001a\u0004\b8\u0010\u0017¨\u00069"}, d2 = {"Lcom/oplus/aiunit/vision/zl5$b;", "", "", "id", "", "layerZ", "alphaBits", TtmlNode.LEFT, "top", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", "offsetX", "offsetY", "scale", "rotationDeg", "contentToken", "<init>", "(JIIIIIIFFFFI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "getId", "()J", "b", "I", "getLayerZ", "c", "getAlphaBits", "d", "getLeft", "e", "getTop", "f", "getWidth", "g", "getHeight", CmcdData.STREAMING_FORMAT_HLS, UserInfo.SEX_FEMALE, "getOffsetX", "()F", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getOffsetY", "j", "getScale", "k", "getRotationDeg", CmcdData.STREAM_TYPE_LIVE, "getContentToken", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.zl5$b, reason: from toString */
    public static final /* data */ class BetweenChildKey {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int layerZ;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int alphaBits;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int left;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final int top;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final int width;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final int height;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final float offsetX;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final float offsetY;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final float scale;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final float rotationDeg;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public final int contentToken;

        public BetweenChildKey(long j, int i, int i2, int i3, int i4, int i5, int i6, float f, float f2, float f3, float f4, int i7) {
            this.id = j;
            this.layerZ = i;
            this.alphaBits = i2;
            this.left = i3;
            this.top = i4;
            this.width = i5;
            this.height = i6;
            this.offsetX = f;
            this.offsetY = f2;
            this.scale = f3;
            this.rotationDeg = f4;
            this.contentToken = i7;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BetweenChildKey)) {
                return false;
            }
            BetweenChildKey betweenChildKey = (BetweenChildKey) other;
            return this.id == betweenChildKey.id && this.layerZ == betweenChildKey.layerZ && this.alphaBits == betweenChildKey.alphaBits && this.left == betweenChildKey.left && this.top == betweenChildKey.top && this.width == betweenChildKey.width && this.height == betweenChildKey.height && Float.compare(this.offsetX, betweenChildKey.offsetX) == 0 && Float.compare(this.offsetY, betweenChildKey.offsetY) == 0 && Float.compare(this.scale, betweenChildKey.scale) == 0 && Float.compare(this.rotationDeg, betweenChildKey.rotationDeg) == 0 && this.contentToken == betweenChildKey.contentToken;
        }

        public int hashCode() {
            return (((((((((((((((((((((Long.hashCode(this.id) * 31) + Integer.hashCode(this.layerZ)) * 31) + Integer.hashCode(this.alphaBits)) * 31) + Integer.hashCode(this.left)) * 31) + Integer.hashCode(this.top)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Float.hashCode(this.offsetX)) * 31) + Float.hashCode(this.offsetY)) * 31) + Float.hashCode(this.scale)) * 31) + Float.hashCode(this.rotationDeg)) * 31) + Integer.hashCode(this.contentToken);
        }

        @NotNull
        public String toString() {
            return "BetweenChildKey(id=" + this.id + ", layerZ=" + this.layerZ + ", alphaBits=" + this.alphaBits + ", left=" + this.left + ", top=" + this.top + ", width=" + this.width + ", height=" + this.height + ", offsetX=" + this.offsetX + ", offsetY=" + this.offsetY + ", scale=" + this.scale + ", rotationDeg=" + this.rotationDeg + ", contentToken=" + this.contentToken + ")";
        }
    }

    public zl5(@NotNull Function0<Integer> hostWidth, @NotNull Function0<Integer> hostHeight, @NotNull FrameLayout betweenHost, @NotNull FrameLayout topHost, @NotNull IdentityHashMap<View, DepthOverlaySlot> slotByView, @NotNull SingleVideoDepthCompositeView glView, @NotNull yl5 glPublisher, @NotNull Function0<Boolean> isDepthEffectEnabled, @NotNull Function0<Unit> onInvalidateSelection, @NotNull Function0<Boolean> isRingActive, @NotNull Function0<Integer> ringContentWidthPx, @NotNull Function0<Integer> ringContentHeightPx, @NotNull Function0<Float> ringOffsetLeftPx, @NotNull Function0<Float> ringOffsetTopPx) {
        Intrinsics.checkNotNullParameter(hostWidth, "hostWidth");
        Intrinsics.checkNotNullParameter(hostHeight, "hostHeight");
        Intrinsics.checkNotNullParameter(betweenHost, "betweenHost");
        Intrinsics.checkNotNullParameter(topHost, "topHost");
        Intrinsics.checkNotNullParameter(slotByView, "slotByView");
        Intrinsics.checkNotNullParameter(glView, "glView");
        Intrinsics.checkNotNullParameter(glPublisher, "glPublisher");
        Intrinsics.checkNotNullParameter(isDepthEffectEnabled, "isDepthEffectEnabled");
        Intrinsics.checkNotNullParameter(onInvalidateSelection, "onInvalidateSelection");
        Intrinsics.checkNotNullParameter(isRingActive, "isRingActive");
        Intrinsics.checkNotNullParameter(ringContentWidthPx, "ringContentWidthPx");
        Intrinsics.checkNotNullParameter(ringContentHeightPx, "ringContentHeightPx");
        Intrinsics.checkNotNullParameter(ringOffsetLeftPx, "ringOffsetLeftPx");
        Intrinsics.checkNotNullParameter(ringOffsetTopPx, "ringOffsetTopPx");
        this.hostWidth = hostWidth;
        this.hostHeight = hostHeight;
        this.betweenHost = betweenHost;
        this.topHost = topHost;
        this.slotByView = slotByView;
        this.glView = glView;
        this.glPublisher = glPublisher;
        this.isDepthEffectEnabled = isDepthEffectEnabled;
        this.onInvalidateSelection = onInvalidateSelection;
        this.isRingActive = isRingActive;
        this.ringContentWidthPx = ringContentWidthPx;
        this.ringContentHeightPx = ringContentHeightPx;
        this.ringOffsetLeftPx = ringOffsetLeftPx;
        this.ringOffsetTopPx = ringOffsetTopPx;
        this.middleLayerAlpha = 1.0f;
        this.spritePublisher = new vn5();
    }

    public static /* synthetic */ Bitmap k(zl5 zl5Var, FrameLayout frameLayout, int i, int i2, boolean z, float f, float f2, Integer num, Integer num2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            f = 0.0f;
        }
        if ((i3 & 32) != 0) {
            f2 = 0.0f;
        }
        if ((i3 & 64) != 0) {
            num = null;
        }
        if ((i3 & 128) != 0) {
            num2 = null;
        }
        return zl5Var.j(frameLayout, i, i2, z, f, f2, num, num2);
    }

    public final BetweenBandSignature a(boolean separate, int viewW, int viewH, int hostW, int hostH, int layoutLeft, int layoutTop, float canvasX, float canvasY) {
        DepthOverlaySlot depthOverlaySlot;
        ArrayList arrayList = new ArrayList();
        int childCount = this.betweenHost.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.betweenHost.getChildAt(i);
            lm5 lm5Var = lm5.a;
            Intrinsics.checkNotNull(childAt);
            if (!lm5Var.f(childAt) && (depthOverlaySlot = this.slotByView.get(childAt)) != null) {
                arrayList.add(new BetweenChildKey(depthOverlaySlot.getId(), depthOverlaySlot.getLayerZ(), Float.floatToRawIntBits(depthOverlaySlot.getAlpha()), childAt.getLeft(), childAt.getTop(), childAt.getWidth(), childAt.getHeight(), depthOverlaySlot.getOffsetXPx(), depthOverlaySlot.getOffsetYPx(), depthOverlaySlot.getScale(), depthOverlaySlot.getRotationDeg(), this.spritePublisher.b(childAt)));
            }
        }
        return new BetweenBandSignature(separate, viewW, viewH, hostW, hostH, layoutLeft, layoutTop, canvasX, canvasY, Float.floatToRawIntBits(this.middleLayerAlpha), arrayList);
    }

    public final float b() {
        if (this.isRingActive.invoke().booleanValue()) {
            return this.ringOffsetLeftPx.invoke().floatValue();
        }
        return 0.0f;
    }

    public final float c() {
        if (this.isRingActive.invoke().booleanValue()) {
            return this.ringOffsetTopPx.invoke().floatValue();
        }
        return 0.0f;
    }

    public final boolean d(FrameLayout host) {
        int childCount = host.getChildCount();
        for (int i = 0; i < childCount; i++) {
            lm5 lm5Var = lm5.a;
            View childAt = host.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            if (lm5Var.f(childAt)) {
                return true;
            }
        }
        return false;
    }

    public final int e() {
        return RangesKt.coerceAtLeast((this.isRingActive.invoke().booleanValue() ? this.ringContentHeightPx : this.hostHeight).invoke().intValue(), 1);
    }

    public final int f() {
        return RangesKt.coerceAtLeast((this.isRingActive.invoke().booleanValue() ? this.ringContentWidthPx : this.hostWidth).invoke().intValue(), 1);
    }

    public final void g() {
        this.betweenSignature = null;
        this.fullscreenTopHoldsBand = false;
        this.spritePublisher.c();
    }

    public final void h(FrameLayout host, int w, int h, int left, int top) {
        host.measure(View.MeasureSpec.makeMeasureSpec(w, 1073741824), View.MeasureSpec.makeMeasureSpec(h, 1073741824));
        host.layout(left, top, w + left, h + top);
    }

    public final void i(float canvasOffsetX, float canvasOffsetY) {
        List<un5> listA = this.spritePublisher.a(this.topHost, this.slotByView, canvasOffsetX, canvasOffsetY);
        if (listA != null) {
            this.glView.setTopStaticSprites(listA);
        }
    }

    public final Bitmap j(FrameLayout host, int w, int h, boolean applyMiddleLayerAlpha, float canvasOffsetX, float canvasOffsetY, Integer maxLayerZInclusive, Integer minLayerZInclusive) {
        return lm5.a.k(host, this.slotByView, w, h, applyMiddleLayerAlpha, this.middleLayerAlpha, canvasOffsetX, canvasOffsetY, maxLayerZInclusive, minLayerZInclusive);
    }

    public final void l() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        if (this.hostWidth.invoke().intValue() <= 0 || this.hostHeight.invoke().intValue() <= 0) {
            return;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(this.hostWidth.invoke().intValue(), 1);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(this.hostHeight.invoke().intValue(), 1);
        int iF = f();
        int iE = e();
        int iFloatValue = (int) this.ringOffsetLeftPx.invoke().floatValue();
        int iFloatValue2 = (int) this.ringOffsetTopPx.invoke().floatValue();
        float fB = b();
        float fC = c();
        h(this.betweenHost, iF, iE, iFloatValue, iFloatValue2);
        h(this.topHost, iF, iE, iFloatValue, iFloatValue2);
        this.glPublisher.A();
        if (this.isDepthEffectEnabled.invoke().booleanValue() || d(this.betweenHost) || d(this.topHost)) {
            i = iF;
            i2 = iCoerceAtLeast;
            i3 = iFloatValue;
            i4 = iE;
            i5 = iCoerceAtLeast2;
            i6 = iFloatValue2;
            z = true;
        } else {
            i = iF;
            i2 = iCoerceAtLeast;
            i3 = iFloatValue;
            i4 = iE;
            i5 = iCoerceAtLeast2;
            i6 = iFloatValue2;
            z = false;
        }
        BetweenBandSignature betweenBandSignatureA = a(z, i2, i5, i, i4, i3, i6, fB, fC);
        boolean z2 = z;
        if (!Intrinsics.areEqual(betweenBandSignatureA, this.betweenSignature)) {
            if (z2) {
                Bitmap bitmapJ = j(this.betweenHost, i2, i5, true, fB, fC, -2, -3);
                Bitmap bitmapJ2 = j(this.betweenHost, i2, i5, true, fB, fC, -4, -4);
                Bitmap bitmapK = k(this, this.betweenHost, i2, i5, true, fB, fC, null, -1, 64, null);
                this.glView.L3(bitmapJ, this.middleLayerAlpha);
                this.glView.w3(bitmapJ2, this.middleLayerAlpha);
                this.glView.k3(bitmapK, this.middleLayerAlpha);
            } else {
                Bitmap bitmapK2 = k(this, this.betweenHost, i2, i5, true, fB, fC, null, null, 192, null);
                this.glView.L3(null, 1.0f);
                this.glView.w3(null, 1.0f);
                this.glView.k3(null, 1.0f);
                this.glView.I3(bitmapK2, 1.0f);
                this.fullscreenTopHoldsBand = bitmapK2 != null;
            }
            this.betweenSignature = betweenBandSignatureA;
        }
        if (z2 && this.fullscreenTopHoldsBand) {
            this.glView.I3(null, 1.0f);
            this.fullscreenTopHoldsBand = false;
        }
        i(fB, fC);
        lm5 lm5Var = lm5.a;
        lm5Var.d(this.betweenHost);
        lm5Var.d(this.topHost);
        this.onInvalidateSelection.invoke();
    }

    public final void m(float f) {
        this.middleLayerAlpha = f;
    }

    public final void n() {
        if (this.hostWidth.invoke().intValue() <= 0 || this.hostHeight.invoke().intValue() <= 0) {
            return;
        }
        o();
        this.glPublisher.A();
    }

    public final void o() {
        int iF = f();
        int iE = e();
        int iFloatValue = (int) this.ringOffsetLeftPx.invoke().floatValue();
        int iFloatValue2 = (int) this.ringOffsetTopPx.invoke().floatValue();
        h(this.betweenHost, iF, iE, iFloatValue, iFloatValue2);
        h(this.topHost, iF, iE, iFloatValue, iFloatValue2);
    }
}
