package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import java.nio.FloatBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\bE\b\u0000\u0018\u00002\u00020\u0001BÓ\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010 \u001a\u00020\u0017\u0012\b\b\u0002\u0010!\u001a\u00020\u0017\u0012\b\b\u0002\u0010\"\u001a\u00020\u0017\u0012\u0006\u0010#\u001a\u00020\u0002\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\b\b\u0002\u0010%\u001a\u00020\u0002\u0012\b\b\u0002\u0010&\u001a\u00020\u0017\u0012\b\b\u0002\u0010'\u001a\u00020\u0017\u0012\u0006\u0010(\u001a\u00020\r\u0012\u0006\u0010)\u001a\u00020\r\u0012\u0006\u0010*\u001a\u00020\r\u0012\u0006\u0010+\u001a\u00020\r\u0012\u0006\u0010-\u001a\u00020,\u0012\b\b\u0002\u0010.\u001a\u00020\u0002\u0012\b\b\u0002\u0010/\u001a\u00020\u0002¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b7\u00105R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u00103\u001a\u0004\b9\u00105R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u00103\u001a\u0004\b;\u00105R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b7\u0010A\u001a\u0004\b3\u0010CR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bD\u0010A\u001a\u0004\b@\u0010CR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bE\u0010>\u001a\u0004\bF\u0010GR\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bH\u0010>\u001a\u0004\bI\u0010GR\u0017\u0010\u0010\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bJ\u0010>\u001a\u0004\bK\u0010GR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bL\u0010>\u001a\u0004\bM\u0010GR\"\u0010\u0012\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u00103\u001a\u0004\bO\u00105\"\u0004\bP\u0010QR\"\u0010\u0013\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u00103\u001a\u0004\b6\u00105\"\u0004\bS\u0010QR\"\u0010\u0014\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00103\u001a\u0004\bT\u00105\"\u0004\bU\u0010QR\"\u0010\u0015\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010>\u001a\u0004\bL\u0010G\"\u0004\bV\u0010WR\"\u0010\u0016\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bX\u0010>\u001a\u0004\bJ\u0010G\"\u0004\bY\u0010WR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u0017\u0010\u0019\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b^\u0010[\u001a\u0004\b:\u0010]R\u0017\u0010\u001a\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bK\u0010=\u001a\u0004\b8\u0010?R\u0017\u0010\u001b\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bM\u0010[\u001a\u0004\b<\u0010]R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b_\u0010[\u001a\u0004\bX\u0010]R\u0017\u0010\u001d\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b`\u0010[\u001a\u0004\b\u001d\u0010]R\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\bO\u0010a\u001a\u0004\bZ\u0010bR\u0017\u0010 \u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bT\u0010[\u001a\u0004\bc\u0010]R\u0017\u0010!\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bd\u0010[\u001a\u0004\bd\u0010]R\u0017\u0010\"\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b4\u0010[\u001a\u0004\b^\u0010]R\u0017\u0010#\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\be\u00103\u001a\u0004\bD\u00105R\u0017\u0010$\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bf\u00103\u001a\u0004\b2\u00105R\u0017\u0010%\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bc\u00103\u001a\u0004\b_\u00105R\u0017\u0010&\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bg\u0010[\u001a\u0004\bg\u0010]R\"\u0010'\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010[\u001a\u0004\bE\u0010]\"\u0004\bh\u0010iR\"\u0010(\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010>\u001a\u0004\bj\u0010G\"\u0004\bk\u0010WR\"\u0010)\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010>\u001a\u0004\bR\u0010G\"\u0004\bl\u0010WR\"\u0010*\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010>\u001a\u0004\bN\u0010G\"\u0004\bm\u0010WR\"\u0010+\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010>\u001a\u0004\bH\u0010G\"\u0004\bn\u0010WR\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bI\u0010o\u001a\u0004\b`\u0010pR\u0017\u0010.\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u00103\u001a\u0004\bf\u00105R\u0017\u0010/\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bh\u00103\u001a\u0004\be\u00105¨\u0006q"}, d2 = {"Lcom/oplus/aiunit/vision/qa7;", "", "", "sourceTexId", "fboId", "outWidth", "outHeight", "", "texMatrix", "Ljava/nio/FloatBuffer;", "vertexBuffer", "uvBuffer", "encoderBlitUvBuffer", "", "visibleWidth", "visibleHeight", "panX", "panY", "rotationDegrees", "colorTransfer", "shaderColorTransfer", "maskThreshold", "maskSoftness", "", "userMaskEffectEnabled", "cutoutEnabled", "cutoutColorRgb", "depthEffectEnabled", "outlineEffectEnabled", "isFusedStage", "Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "splitHalfMode", "skipSlotOutsidePreview", "outlineSlotBaseBeforeDepth", "fgSlotMaskTexId", "bgSlotMaskTexId", "placeholderMaskTexId", "staticBgPortraitVideoHybrid", "forceSlotBgMaskOnly", "toneMapExposureGainValue", "minDisplayLuminance", "maxDisplayLuminance", "hdrPeakLuminance", "Lcom/oplus/aiunit/vision/nb7;", "programs", "sourceVideoWidth", "sourceVideoHeight", "<init>", "(IIII[FLjava/nio/FloatBuffer;Ljava/nio/FloatBuffer;Ljava/nio/FloatBuffer;FFFFIIIFFZZ[FZZZLcom/oplus/aiunit/vision/dxd;ZZZIIIZZFFFFLcom/oplus/aiunit/vision/nb7;II)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()I", "b", "g", "c", TtmlNode.TAG_P, "d", "o", "e", "[F", UserInfo.SEX_FEMALE, "()[F", "f", "Ljava/nio/FloatBuffer;", "J", "()Ljava/nio/FloatBuffer;", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "L", "()F", "j", "K", "k", "t", CmcdData.STREAM_TYPE_LIVE, "u", CmcdData.OBJECT_TYPE_MANIFEST, "x", "setRotationDegrees", "(I)V", "n", "setColorTransfer", "y", "setShaderColorTransfer", "setMaskThreshold", "(F)V", "q", "N", "r", "Z", "H", "()Z", CmcdData.STREAMING_FORMAT_SS, "v", "w", "Lcom/oplus/aiunit/vision/dxd;", "()Lcom/oplus/aiunit/vision/dxd;", "D", "z", "B", "C", ExifInterface.LONGITUDE_EAST, "M", "(Z)V", "G", "setToneMapExposureGainValue", "setMinDisplayLuminance", "setMaxDisplayLuminance", "setHdrPeakLuminance", "Lcom/oplus/aiunit/vision/nb7;", "()Lcom/oplus/aiunit/vision/nb7;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class qa7 {

    /* renamed from: A, reason: from kotlin metadata */
    public final boolean outlineSlotBaseBeforeDepth;

    /* renamed from: B, reason: from kotlin metadata */
    public final int fgSlotMaskTexId;

    /* renamed from: C, reason: from kotlin metadata */
    public final int bgSlotMaskTexId;

    /* renamed from: D, reason: from kotlin metadata */
    public final int placeholderMaskTexId;

    /* renamed from: E, reason: from kotlin metadata */
    public final boolean staticBgPortraitVideoHybrid;

    /* renamed from: F, reason: from kotlin metadata */
    public boolean forceSlotBgMaskOnly;

    /* renamed from: G, reason: from kotlin metadata */
    public float toneMapExposureGainValue;

    /* renamed from: H, reason: from kotlin metadata */
    public float minDisplayLuminance;

    /* renamed from: I, reason: from kotlin metadata */
    public float maxDisplayLuminance;

    /* renamed from: J, reason: from kotlin metadata */
    public float hdrPeakLuminance;

    /* renamed from: K, reason: from kotlin metadata */
    @NotNull
    public final ExportSplitPrograms programs;

    /* renamed from: L, reason: from kotlin metadata */
    public final int sourceVideoWidth;

    /* renamed from: M, reason: from kotlin metadata */
    public final int sourceVideoHeight;

    /* renamed from: a, reason: from kotlin metadata */
    public final int sourceTexId;

    /* renamed from: b, reason: from kotlin metadata */
    public final int fboId;

    /* renamed from: c, reason: from kotlin metadata */
    public final int outWidth;

    /* renamed from: d, reason: from kotlin metadata */
    public final int outHeight;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final float[] texMatrix;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer vertexBuffer;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer uvBuffer;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final FloatBuffer encoderBlitUvBuffer;

    /* renamed from: i, reason: from kotlin metadata */
    public final float visibleWidth;

    /* renamed from: j, reason: from kotlin metadata */
    public final float visibleHeight;

    /* renamed from: k, reason: from kotlin metadata */
    public final float panX;

    /* renamed from: l, reason: from kotlin metadata */
    public final float panY;

    /* renamed from: m, reason: from kotlin metadata */
    public int rotationDegrees;

    /* renamed from: n, reason: from kotlin metadata */
    public int colorTransfer;

    /* renamed from: o, reason: from kotlin metadata */
    public int shaderColorTransfer;

    /* renamed from: p, reason: from kotlin metadata */
    public float maskThreshold;

    /* renamed from: q, reason: from kotlin metadata */
    public float maskSoftness;

    /* renamed from: r, reason: from kotlin metadata */
    public final boolean userMaskEffectEnabled;

    /* renamed from: s, reason: from kotlin metadata */
    public final boolean cutoutEnabled;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final float[] cutoutColorRgb;

    /* renamed from: u, reason: from kotlin metadata */
    public final boolean depthEffectEnabled;

    /* renamed from: v, reason: from kotlin metadata */
    public final boolean outlineEffectEnabled;

    /* renamed from: w, reason: from kotlin metadata */
    public final boolean isFusedStage;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final OutlineMaskParams outlineParams;

    /* renamed from: y, reason: from kotlin metadata */
    public final boolean splitHalfMode;

    /* renamed from: z, reason: from kotlin metadata */
    public final boolean skipSlotOutsidePreview;

    public qa7(int i, int i2, int i3, int i4, @NotNull float[] texMatrix, @NotNull FloatBuffer vertexBuffer, @NotNull FloatBuffer uvBuffer, @NotNull FloatBuffer encoderBlitUvBuffer, float f, float f2, float f3, float f4, int i5, int i6, int i7, float f5, float f6, boolean z, boolean z2, @NotNull float[] cutoutColorRgb, boolean z3, boolean z4, boolean z5, @NotNull OutlineMaskParams outlineParams, boolean z6, boolean z7, boolean z8, int i8, int i9, int i10, boolean z9, boolean z10, float f7, float f8, float f9, float f10, @NotNull ExportSplitPrograms programs, int i11, int i12) {
        Intrinsics.checkNotNullParameter(texMatrix, "texMatrix");
        Intrinsics.checkNotNullParameter(vertexBuffer, "vertexBuffer");
        Intrinsics.checkNotNullParameter(uvBuffer, "uvBuffer");
        Intrinsics.checkNotNullParameter(encoderBlitUvBuffer, "encoderBlitUvBuffer");
        Intrinsics.checkNotNullParameter(cutoutColorRgb, "cutoutColorRgb");
        Intrinsics.checkNotNullParameter(outlineParams, "outlineParams");
        Intrinsics.checkNotNullParameter(programs, "programs");
        this.sourceTexId = i;
        this.fboId = i2;
        this.outWidth = i3;
        this.outHeight = i4;
        this.texMatrix = texMatrix;
        this.vertexBuffer = vertexBuffer;
        this.uvBuffer = uvBuffer;
        this.encoderBlitUvBuffer = encoderBlitUvBuffer;
        this.visibleWidth = f;
        this.visibleHeight = f2;
        this.panX = f3;
        this.panY = f4;
        this.rotationDegrees = i5;
        this.colorTransfer = i6;
        this.shaderColorTransfer = i7;
        this.maskThreshold = f5;
        this.maskSoftness = f6;
        this.userMaskEffectEnabled = z;
        this.cutoutEnabled = z2;
        this.cutoutColorRgb = cutoutColorRgb;
        this.depthEffectEnabled = z3;
        this.outlineEffectEnabled = z4;
        this.isFusedStage = z5;
        this.outlineParams = outlineParams;
        this.splitHalfMode = z6;
        this.skipSlotOutsidePreview = z7;
        this.outlineSlotBaseBeforeDepth = z8;
        this.fgSlotMaskTexId = i8;
        this.bgSlotMaskTexId = i9;
        this.placeholderMaskTexId = i10;
        this.staticBgPortraitVideoHybrid = z9;
        this.forceSlotBgMaskOnly = z10;
        this.toneMapExposureGainValue = f7;
        this.minDisplayLuminance = f8;
        this.maxDisplayLuminance = f9;
        this.hdrPeakLuminance = f10;
        this.programs = programs;
        this.sourceVideoWidth = i11;
        this.sourceVideoHeight = i12;
    }

    /* renamed from: A, reason: from getter */
    public final int getSourceTexId() {
        return this.sourceTexId;
    }

    /* renamed from: B, reason: from getter */
    public final int getSourceVideoHeight() {
        return this.sourceVideoHeight;
    }

    /* renamed from: C, reason: from getter */
    public final int getSourceVideoWidth() {
        return this.sourceVideoWidth;
    }

    /* renamed from: D, reason: from getter */
    public final boolean getSplitHalfMode() {
        return this.splitHalfMode;
    }

    /* renamed from: E, reason: from getter */
    public final boolean getStaticBgPortraitVideoHybrid() {
        return this.staticBgPortraitVideoHybrid;
    }

    @NotNull
    /* renamed from: F, reason: from getter */
    public final float[] getTexMatrix() {
        return this.texMatrix;
    }

    /* renamed from: G, reason: from getter */
    public final float getToneMapExposureGainValue() {
        return this.toneMapExposureGainValue;
    }

    /* renamed from: H, reason: from getter */
    public final boolean getUserMaskEffectEnabled() {
        return this.userMaskEffectEnabled;
    }

    @NotNull
    /* renamed from: I, reason: from getter */
    public final FloatBuffer getUvBuffer() {
        return this.uvBuffer;
    }

    @NotNull
    /* renamed from: J, reason: from getter */
    public final FloatBuffer getVertexBuffer() {
        return this.vertexBuffer;
    }

    /* renamed from: K, reason: from getter */
    public final float getVisibleHeight() {
        return this.visibleHeight;
    }

    /* renamed from: L, reason: from getter */
    public final float getVisibleWidth() {
        return this.visibleWidth;
    }

    public final void M(boolean z) {
        this.forceSlotBgMaskOnly = z;
    }

    public final void N(float f) {
        this.maskSoftness = f;
    }

    /* renamed from: a, reason: from getter */
    public final int getBgSlotMaskTexId() {
        return this.bgSlotMaskTexId;
    }

    /* renamed from: b, reason: from getter */
    public final int getColorTransfer() {
        return this.colorTransfer;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final float[] getCutoutColorRgb() {
        return this.cutoutColorRgb;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getCutoutEnabled() {
        return this.cutoutEnabled;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getDepthEffectEnabled() {
        return this.depthEffectEnabled;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final FloatBuffer getEncoderBlitUvBuffer() {
        return this.encoderBlitUvBuffer;
    }

    /* renamed from: g, reason: from getter */
    public final int getFboId() {
        return this.fboId;
    }

    /* renamed from: h, reason: from getter */
    public final int getFgSlotMaskTexId() {
        return this.fgSlotMaskTexId;
    }

    /* renamed from: i, reason: from getter */
    public final boolean getForceSlotBgMaskOnly() {
        return this.forceSlotBgMaskOnly;
    }

    /* renamed from: j, reason: from getter */
    public final float getHdrPeakLuminance() {
        return this.hdrPeakLuminance;
    }

    /* renamed from: k, reason: from getter */
    public final float getMaskSoftness() {
        return this.maskSoftness;
    }

    /* renamed from: l, reason: from getter */
    public final float getMaskThreshold() {
        return this.maskThreshold;
    }

    /* renamed from: m, reason: from getter */
    public final float getMaxDisplayLuminance() {
        return this.maxDisplayLuminance;
    }

    /* renamed from: n, reason: from getter */
    public final float getMinDisplayLuminance() {
        return this.minDisplayLuminance;
    }

    /* renamed from: o, reason: from getter */
    public final int getOutHeight() {
        return this.outHeight;
    }

    /* renamed from: p, reason: from getter */
    public final int getOutWidth() {
        return this.outWidth;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getOutlineEffectEnabled() {
        return this.outlineEffectEnabled;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final OutlineMaskParams getOutlineParams() {
        return this.outlineParams;
    }

    /* renamed from: s, reason: from getter */
    public final boolean getOutlineSlotBaseBeforeDepth() {
        return this.outlineSlotBaseBeforeDepth;
    }

    /* renamed from: t, reason: from getter */
    public final float getPanX() {
        return this.panX;
    }

    /* renamed from: u, reason: from getter */
    public final float getPanY() {
        return this.panY;
    }

    /* renamed from: v, reason: from getter */
    public final int getPlaceholderMaskTexId() {
        return this.placeholderMaskTexId;
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final ExportSplitPrograms getPrograms() {
        return this.programs;
    }

    /* renamed from: x, reason: from getter */
    public final int getRotationDegrees() {
        return this.rotationDegrees;
    }

    /* renamed from: y, reason: from getter */
    public final int getShaderColorTransfer() {
        return this.shaderColorTransfer;
    }

    /* renamed from: z, reason: from getter */
    public final boolean getSkipSlotOutsidePreview() {
        return this.skipSlotOutsidePreview;
    }

    public /* synthetic */ qa7(int i, int i2, int i3, int i4, float[] fArr, FloatBuffer floatBuffer, FloatBuffer floatBuffer2, FloatBuffer floatBuffer3, float f, float f2, float f3, float f4, int i5, int i6, int i7, float f5, float f6, boolean z, boolean z2, float[] fArr2, boolean z3, boolean z4, boolean z5, OutlineMaskParams outlineMaskParams, boolean z6, boolean z7, boolean z8, int i8, int i9, int i10, boolean z9, boolean z10, float f7, float f8, float f9, float f10, ExportSplitPrograms exportSplitPrograms, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, fArr, floatBuffer, floatBuffer2, floatBuffer3, f, f2, f3, f4, i5, i6, i7, f5, f6, z, z2, fArr2, z3, (i13 & 2097152) != 0 ? false : z4, (i13 & 4194304) != 0 ? false : z5, (i13 & 8388608) != 0 ? new OutlineMaskParams(0, 0.0f, 0.0f, 0.0f, 15, null) : outlineMaskParams, z6, (i13 & 33554432) != 0 ? false : z7, (i13 & 67108864) != 0 ? false : z8, i8, i9, (i13 & 536870912) != 0 ? 0 : i10, (i13 & 1073741824) != 0 ? false : z9, (i13 & Integer.MIN_VALUE) != 0 ? false : z10, f7, f8, f9, f10, exportSplitPrograms, (i14 & 32) != 0 ? 0 : i11, (i14 & 64) != 0 ? 0 : i12);
    }
}
