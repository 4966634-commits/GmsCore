package com.heytap.health.video.depth;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.oplus.aiunit.vision.OutlineMaskParams;
import com.oplus.aiunit.vision.TextureWindowState;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJs\u0010\u001e\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u00122\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001c¢\u0006\u0004\b!\u0010\"J\u001d\u0010%\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u0012¢\u0006\u0004\b%\u0010&R(\u0010,\u001a\u0004\u0018\u00010\u000f2\b\u0010'\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R(\u0010/\u001a\u0004\u0018\u00010\u000f2\b\u0010'\u001a\u0004\u0018\u00010\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b-\u0010)\u001a\u0004\b.\u0010+R$\u00104\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R$\u00107\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00103R$\u0010:\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b8\u00101\u001a\u0004\b9\u00103R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00168\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R$\u0010\u0018\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00168\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\b@\u0010>R(\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010'\u001a\u0004\u0018\u00010\u00198\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR<\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120E2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120E8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR$\u0010O\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR$\u0010\u001b\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b%\u00101\u001a\u0004\bP\u00103R$\u0010\u001d\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001c8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010Q\u001a\u0004\bR\u0010SR$\u0010U\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001c8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b1\u0010Q\u001a\u0004\bT\u0010S¨\u0006V"}, d2 = {"Lcom/heytap/health/video/depth/MaskedSlotOverlayVideoView;", "Lcom/heytap/health/video/depth/ExoOverlayVideoView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lcom/heytap/health/video/depth/GlOverlayVideoKind;", "renderKind", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Lcom/heytap/health/video/depth/GlOverlayVideoKind;)V", "Lcom/oplus/aiunit/vision/dxd;", Constants.EXTRA_PARAMS, "", "setOutlineParams", "(Lcom/oplus/aiunit/vision/dxd;)V", "Landroid/graphics/Bitmap;", "foregroundMask", "backgroundMask", "", "scale", "translateX", "translateY", "", "contentViewWidth", "contentViewHeight", "Lcom/oplus/aiunit/vision/i9n;", "textureWindow", "maskOutsideVideoAlpha", "", "opaqueInsideSlotMask", ExifInterface.LONGITUDE_EAST, "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;FFFIILcom/oplus/aiunit/vision/i9n;FZ)V", "enabled", "setPortraitOnlySampling", "(Z)V", "threshold", "softness", "D", "(FF)V", "value", "t", "Landroid/graphics/Bitmap;", "getForegroundSlotMask", "()Landroid/graphics/Bitmap;", "foregroundSlotMask", "u", "getBackgroundSlotMask", "backgroundSlotMask", "v", UserInfo.SEX_FEMALE, "getContentScale", "()F", "contentScale", "w", "getContentTranslateX", "contentTranslateX", "x", "getContentTranslateY", "contentTranslateY", "y", "I", "getContentViewWidth", "()I", "z", "getContentViewHeight", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/aiunit/vision/i9n;", "getTextureWindow", "()Lcom/oplus/aiunit/vision/i9n;", "Lkotlin/Pair;", "B", "Lkotlin/Pair;", "getExportMaskEdge", "()Lkotlin/Pair;", "exportMaskEdge", "C", "Lcom/oplus/aiunit/vision/dxd;", "getOutlineParams", "()Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "getMaskOutsideVideoAlpha", "Z", "getOpaqueInsideSlotMask", "()Z", "getPortraitOnlySampling", "portraitOnlySampling", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MaskedSlotOverlayVideoView extends ExoOverlayVideoView {

    /* renamed from: A, reason: from kotlin metadata */
    @Nullable
    public TextureWindowState textureWindow;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public Pair<Float, Float> exportMaskEdge;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public OutlineMaskParams outlineParams;

    /* renamed from: D, reason: from kotlin metadata */
    public float maskOutsideVideoAlpha;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean opaqueInsideSlotMask;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean portraitOnlySampling;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public Bitmap foregroundSlotMask;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Bitmap backgroundSlotMask;

    /* renamed from: v, reason: from kotlin metadata */
    public float contentScale;

    /* renamed from: w, reason: from kotlin metadata */
    public float contentTranslateX;

    /* renamed from: x, reason: from kotlin metadata */
    public float contentTranslateY;

    /* renamed from: y, reason: from kotlin metadata */
    public int contentViewWidth;

    /* renamed from: z, reason: from kotlin metadata */
    public int contentViewHeight;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MaskedSlotOverlayVideoView(@NotNull Context context) {
        this(context, null, null, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void D(float threshold, float softness) {
        this.exportMaskEdge = TuplesKt.to(Float.valueOf(threshold), Float.valueOf(softness));
        DepthCompositePlayerView depthCompositePlayerViewP = p();
        if (depthCompositePlayerViewP != null) {
            depthCompositePlayerViewP.a();
        }
    }

    public final void E(@Nullable Bitmap foregroundMask, @Nullable Bitmap backgroundMask, float scale, float translateX, float translateY, int contentViewWidth, int contentViewHeight, @Nullable TextureWindowState textureWindow, float maskOutsideVideoAlpha, boolean opaqueInsideSlotMask) {
        this.foregroundSlotMask = foregroundMask;
        this.backgroundSlotMask = backgroundMask;
        this.contentScale = RangesKt.coerceAtLeast(scale, 0.01f);
        this.contentTranslateX = translateX;
        this.contentTranslateY = translateY;
        this.contentViewWidth = RangesKt.coerceAtLeast(contentViewWidth, 0);
        this.contentViewHeight = RangesKt.coerceAtLeast(contentViewHeight, 0);
        this.textureWindow = textureWindow;
        this.maskOutsideVideoAlpha = RangesKt.coerceIn(maskOutsideVideoAlpha, 0.0f, 1.0f);
        this.opaqueInsideSlotMask = opaqueInsideSlotMask;
        DepthCompositePlayerView depthCompositePlayerViewP = p();
        if (depthCompositePlayerViewP != null) {
            depthCompositePlayerViewP.a();
        }
    }

    @Nullable
    public final Bitmap getBackgroundSlotMask() {
        return this.backgroundSlotMask;
    }

    public final float getContentScale() {
        return this.contentScale;
    }

    public final float getContentTranslateX() {
        return this.contentTranslateX;
    }

    public final float getContentTranslateY() {
        return this.contentTranslateY;
    }

    public final int getContentViewHeight() {
        return this.contentViewHeight;
    }

    public final int getContentViewWidth() {
        return this.contentViewWidth;
    }

    @NotNull
    public final Pair<Float, Float> getExportMaskEdge() {
        return this.exportMaskEdge;
    }

    @Nullable
    public final Bitmap getForegroundSlotMask() {
        return this.foregroundSlotMask;
    }

    public final float getMaskOutsideVideoAlpha() {
        return this.maskOutsideVideoAlpha;
    }

    public final boolean getOpaqueInsideSlotMask() {
        return this.opaqueInsideSlotMask;
    }

    @NotNull
    public final OutlineMaskParams getOutlineParams() {
        return this.outlineParams;
    }

    public final boolean getPortraitOnlySampling() {
        return this.portraitOnlySampling;
    }

    @Nullable
    public final TextureWindowState getTextureWindow() {
        return this.textureWindow;
    }

    public final void setOutlineParams(@NotNull OutlineMaskParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.outlineParams = params;
        DepthCompositePlayerView depthCompositePlayerViewP = p();
        if (depthCompositePlayerViewP != null) {
            depthCompositePlayerViewP.a();
        }
    }

    public final void setPortraitOnlySampling(boolean enabled) {
        if (this.portraitOnlySampling == enabled) {
            return;
        }
        this.portraitOnlySampling = enabled;
        DepthCompositePlayerView depthCompositePlayerViewP = p();
        if (depthCompositePlayerViewP != null) {
            depthCompositePlayerViewP.a();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MaskedSlotOverlayVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MaskedSlotOverlayVideoView(Context context, AttributeSet attributeSet, GlOverlayVideoKind glOverlayVideoKind, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet, (i & 4) != 0 ? GlOverlayVideoKind.MASKED_SLOT : glOverlayVideoKind);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MaskedSlotOverlayVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet, @NotNull GlOverlayVideoKind renderKind) {
        super(context, attributeSet, renderKind);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderKind, "renderKind");
        this.contentScale = 1.0f;
        this.exportMaskEdge = TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(0.08f));
        this.outlineParams = new OutlineMaskParams(0, 0.0f, 0.0f, 0.0f, 15, null);
    }
}
