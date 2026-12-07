package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b3\b\u0080\b\u0018\u00002\u00020\u0001BÓ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u0006\u0010\u0012\u001a\u00020\f\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\f\u0012\u0006\u0010\u0016\u001a\u00020\f\u0012\b\b\u0002\u0010\u0017\u001a\u00020\f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001a\u001a\u00020\f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\f\u0012\b\b\u0002\u0010\u001c\u001a\u00020\f\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010\u001f\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\f\u0012\u0006\u0010!\u001a\u00020\f\u0012\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0082\u0002\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\f2\b\b\u0002\u0010\u0016\u001a\u00020\f2\b\b\u0002\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\f2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\f2\b\b\u0002\u0010!\u001a\u00020\f2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010.\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b?\u0010AR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b=\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bI\u0010F\u001a\u0004\bJ\u0010HR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bK\u0010C\u001a\u0004\bL\u0010ER\u0017\u0010\u0012\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bM\u0010C\u001a\u0004\b;\u0010ER\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\b7\u0010)R\u0017\u0010\u0015\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bP\u0010C\u001a\u0004\bQ\u0010ER\u0017\u0010\u0016\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b9\u0010C\u001a\u0004\bB\u0010ER\u0017\u0010\u0017\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b5\u0010C\u001a\u0004\bN\u0010ER\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bP\u0010TR\u0017\u0010\u001a\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bJ\u0010C\u001a\u0004\bU\u0010ER\u0017\u0010\u001b\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\bI\u0010ER\u0017\u0010\u001c\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bL\u0010C\u001a\u0004\bV\u0010ER\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\bD\u0010W\u001a\u0004\bM\u0010XR\u0017\u0010\u001f\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b1\u0010W\u001a\u0004\bK\u0010XR\u0017\u0010 \u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bU\u0010C\u001a\u0004\bY\u0010ER\u0017\u0010!\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bQ\u0010C\u001a\u0004\bR\u0010ER\u0019\u0010#\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\bZ\u0010\\¨\u0006]"}, d2 = {"Lcom/oplus/aiunit/vision/w97;", "", "Lcom/oplus/aiunit/vision/i9n;", "textureWindowState", "Lcom/oplus/aiunit/vision/bb7;", "presentationShape", "Lcom/oplus/aiunit/vision/sre;", "portraitTopOverlayCompositor", "Lcom/oplus/aiunit/vision/sn5;", "depthStaticLayerExportSource", "Lcom/oplus/aiunit/vision/qj5;", "depthBackgroundExportSource", "", "staticBgPortraitVideoHybrid", "Landroid/graphics/Bitmap;", "slotForegroundMask", "slotBackgroundMask", "slotMaskExportEnabled", "cutoutEnabled", "", "cutoutColor", "userMaskEffectEnabled", "depthEffectEnabled", "outlineEffectEnabled", "Lcom/oplus/aiunit/vision/dxd;", "outlineParams", "useSplitVideoSampling", "fusedStageHalfBgMode", "isFusedStage", "", "maskThreshold", "maskSoftness", "wasMainPlaying", "requiresVideoTimelineForExport", "Landroid/net/Uri;", "videoUri", "<init>", "(Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/bb7;Lcom/oplus/aiunit/vision/sre;Lcom/oplus/aiunit/vision/sn5;Lcom/oplus/aiunit/vision/qj5;ZLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZLjava/lang/String;ZZZLcom/oplus/aiunit/vision/dxd;ZZZFFZZLandroid/net/Uri;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/bb7;Lcom/oplus/aiunit/vision/sre;Lcom/oplus/aiunit/vision/sn5;Lcom/oplus/aiunit/vision/qj5;ZLandroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZLjava/lang/String;ZZZLcom/oplus/aiunit/vision/dxd;ZZZFFZZLandroid/net/Uri;)Lcom/oplus/aiunit/vision/w97;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/i9n;", "t", "()Lcom/oplus/aiunit/vision/i9n;", "b", "Lcom/oplus/aiunit/vision/bb7;", "n", "()Lcom/oplus/aiunit/vision/bb7;", "c", "Lcom/oplus/aiunit/vision/sre;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/oplus/aiunit/vision/sre;", "d", "Lcom/oplus/aiunit/vision/sn5;", "g", "()Lcom/oplus/aiunit/vision/sn5;", "e", "Lcom/oplus/aiunit/vision/qj5;", "()Lcom/oplus/aiunit/vision/qj5;", "f", "Z", CmcdData.STREAMING_FORMAT_SS, "()Z", "Landroid/graphics/Bitmap;", "q", "()Landroid/graphics/Bitmap;", CmcdData.STREAMING_FORMAT_HLS, TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "r", "j", "k", "Ljava/lang/String;", CmcdData.STREAM_TYPE_LIVE, "v", "o", "Lcom/oplus/aiunit/vision/dxd;", "()Lcom/oplus/aiunit/vision/dxd;", "u", "y", UserInfo.SEX_FEMALE, "()F", "x", "w", "Landroid/net/Uri;", "()Landroid/net/Uri;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.w97, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class ExportEditorSnapshot {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextureWindowState textureWindowState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ExportPresentationShape presentationShape;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final sre portraitTopOverlayCompositor;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final DepthStaticLayerExportSource depthStaticLayerExportSource;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final DepthBackgroundExportSource depthBackgroundExportSource;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean staticBgPortraitVideoHybrid;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap slotForegroundMask;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap slotBackgroundMask;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean slotMaskExportEnabled;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean cutoutEnabled;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String cutoutColor;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean userMaskEffectEnabled;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean depthEffectEnabled;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final boolean outlineEffectEnabled;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final OutlineMaskParams outlineParams;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final boolean useSplitVideoSampling;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final boolean fusedStageHalfBgMode;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final boolean isFusedStage;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final float maskThreshold;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final float maskSoftness;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final boolean wasMainPlaying;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final boolean requiresVideoTimelineForExport;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    @Nullable
    public final Uri videoUri;

    public ExportEditorSnapshot(@NotNull TextureWindowState textureWindowState, @NotNull ExportPresentationShape presentationShape, @Nullable sre sreVar, @Nullable DepthStaticLayerExportSource depthStaticLayerExportSource, @Nullable DepthBackgroundExportSource depthBackgroundExportSource, boolean z, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, boolean z2, boolean z3, @NotNull String cutoutColor, boolean z4, boolean z5, boolean z6, @NotNull OutlineMaskParams outlineParams, boolean z7, boolean z8, boolean z9, float f, float f2, boolean z10, boolean z11, @Nullable Uri uri) {
        Intrinsics.checkNotNullParameter(textureWindowState, "textureWindowState");
        Intrinsics.checkNotNullParameter(presentationShape, "presentationShape");
        Intrinsics.checkNotNullParameter(cutoutColor, "cutoutColor");
        Intrinsics.checkNotNullParameter(outlineParams, "outlineParams");
        this.textureWindowState = textureWindowState;
        this.presentationShape = presentationShape;
        this.portraitTopOverlayCompositor = sreVar;
        this.depthStaticLayerExportSource = depthStaticLayerExportSource;
        this.depthBackgroundExportSource = depthBackgroundExportSource;
        this.staticBgPortraitVideoHybrid = z;
        this.slotForegroundMask = bitmap;
        this.slotBackgroundMask = bitmap2;
        this.slotMaskExportEnabled = z2;
        this.cutoutEnabled = z3;
        this.cutoutColor = cutoutColor;
        this.userMaskEffectEnabled = z4;
        this.depthEffectEnabled = z5;
        this.outlineEffectEnabled = z6;
        this.outlineParams = outlineParams;
        this.useSplitVideoSampling = z7;
        this.fusedStageHalfBgMode = z8;
        this.isFusedStage = z9;
        this.maskThreshold = f;
        this.maskSoftness = f2;
        this.wasMainPlaying = z10;
        this.requiresVideoTimelineForExport = z11;
        this.videoUri = uri;
    }

    public static /* synthetic */ ExportEditorSnapshot b(ExportEditorSnapshot exportEditorSnapshot, TextureWindowState textureWindowState, ExportPresentationShape exportPresentationShape, sre sreVar, DepthStaticLayerExportSource depthStaticLayerExportSource, DepthBackgroundExportSource depthBackgroundExportSource, boolean z, Bitmap bitmap, Bitmap bitmap2, boolean z2, boolean z3, String str, boolean z4, boolean z5, boolean z6, OutlineMaskParams outlineMaskParams, boolean z7, boolean z8, boolean z9, float f, float f2, boolean z10, boolean z11, Uri uri, int i, Object obj) {
        Uri uri2;
        boolean z12;
        TextureWindowState textureWindowState2 = (i & 1) != 0 ? exportEditorSnapshot.textureWindowState : textureWindowState;
        ExportPresentationShape exportPresentationShape2 = (i & 2) != 0 ? exportEditorSnapshot.presentationShape : exportPresentationShape;
        sre sreVar2 = (i & 4) != 0 ? exportEditorSnapshot.portraitTopOverlayCompositor : sreVar;
        DepthStaticLayerExportSource depthStaticLayerExportSource2 = (i & 8) != 0 ? exportEditorSnapshot.depthStaticLayerExportSource : depthStaticLayerExportSource;
        DepthBackgroundExportSource depthBackgroundExportSource2 = (i & 16) != 0 ? exportEditorSnapshot.depthBackgroundExportSource : depthBackgroundExportSource;
        boolean z13 = (i & 32) != 0 ? exportEditorSnapshot.staticBgPortraitVideoHybrid : z;
        Bitmap bitmap3 = (i & 64) != 0 ? exportEditorSnapshot.slotForegroundMask : bitmap;
        Bitmap bitmap4 = (i & 128) != 0 ? exportEditorSnapshot.slotBackgroundMask : bitmap2;
        boolean z14 = (i & 256) != 0 ? exportEditorSnapshot.slotMaskExportEnabled : z2;
        boolean z15 = (i & 512) != 0 ? exportEditorSnapshot.cutoutEnabled : z3;
        String str2 = (i & 1024) != 0 ? exportEditorSnapshot.cutoutColor : str;
        boolean z16 = (i & 2048) != 0 ? exportEditorSnapshot.userMaskEffectEnabled : z4;
        boolean z17 = (i & 4096) != 0 ? exportEditorSnapshot.depthEffectEnabled : z5;
        boolean z18 = (i & 8192) != 0 ? exportEditorSnapshot.outlineEffectEnabled : z6;
        TextureWindowState textureWindowState3 = textureWindowState2;
        OutlineMaskParams outlineMaskParams2 = (i & 16384) != 0 ? exportEditorSnapshot.outlineParams : outlineMaskParams;
        boolean z19 = (i & 32768) != 0 ? exportEditorSnapshot.useSplitVideoSampling : z7;
        boolean z20 = (i & 65536) != 0 ? exportEditorSnapshot.fusedStageHalfBgMode : z8;
        boolean z21 = (i & 131072) != 0 ? exportEditorSnapshot.isFusedStage : z9;
        float f3 = (i & 262144) != 0 ? exportEditorSnapshot.maskThreshold : f;
        float f4 = (i & 524288) != 0 ? exportEditorSnapshot.maskSoftness : f2;
        boolean z22 = (i & 1048576) != 0 ? exportEditorSnapshot.wasMainPlaying : z10;
        boolean z23 = (i & 2097152) != 0 ? exportEditorSnapshot.requiresVideoTimelineForExport : z11;
        if ((i & 4194304) != 0) {
            z12 = z23;
            uri2 = exportEditorSnapshot.videoUri;
        } else {
            uri2 = uri;
            z12 = z23;
        }
        return exportEditorSnapshot.a(textureWindowState3, exportPresentationShape2, sreVar2, depthStaticLayerExportSource2, depthBackgroundExportSource2, z13, bitmap3, bitmap4, z14, z15, str2, z16, z17, z18, outlineMaskParams2, z19, z20, z21, f3, f4, z22, z12, uri2);
    }

    @NotNull
    public final ExportEditorSnapshot a(@NotNull TextureWindowState textureWindowState, @NotNull ExportPresentationShape presentationShape, @Nullable sre portraitTopOverlayCompositor, @Nullable DepthStaticLayerExportSource depthStaticLayerExportSource, @Nullable DepthBackgroundExportSource depthBackgroundExportSource, boolean staticBgPortraitVideoHybrid, @Nullable Bitmap slotForegroundMask, @Nullable Bitmap slotBackgroundMask, boolean slotMaskExportEnabled, boolean cutoutEnabled, @NotNull String cutoutColor, boolean userMaskEffectEnabled, boolean depthEffectEnabled, boolean outlineEffectEnabled, @NotNull OutlineMaskParams outlineParams, boolean useSplitVideoSampling, boolean fusedStageHalfBgMode, boolean isFusedStage, float maskThreshold, float maskSoftness, boolean wasMainPlaying, boolean requiresVideoTimelineForExport, @Nullable Uri videoUri) {
        Intrinsics.checkNotNullParameter(textureWindowState, "textureWindowState");
        Intrinsics.checkNotNullParameter(presentationShape, "presentationShape");
        Intrinsics.checkNotNullParameter(cutoutColor, "cutoutColor");
        Intrinsics.checkNotNullParameter(outlineParams, "outlineParams");
        return new ExportEditorSnapshot(textureWindowState, presentationShape, portraitTopOverlayCompositor, depthStaticLayerExportSource, depthBackgroundExportSource, staticBgPortraitVideoHybrid, slotForegroundMask, slotBackgroundMask, slotMaskExportEnabled, cutoutEnabled, cutoutColor, userMaskEffectEnabled, depthEffectEnabled, outlineEffectEnabled, outlineParams, useSplitVideoSampling, fusedStageHalfBgMode, isFusedStage, maskThreshold, maskSoftness, wasMainPlaying, requiresVideoTimelineForExport, videoUri);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getCutoutColor() {
        return this.cutoutColor;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getCutoutEnabled() {
        return this.cutoutEnabled;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final DepthBackgroundExportSource getDepthBackgroundExportSource() {
        return this.depthBackgroundExportSource;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportEditorSnapshot)) {
            return false;
        }
        ExportEditorSnapshot exportEditorSnapshot = (ExportEditorSnapshot) other;
        return Intrinsics.areEqual(this.textureWindowState, exportEditorSnapshot.textureWindowState) && Intrinsics.areEqual(this.presentationShape, exportEditorSnapshot.presentationShape) && Intrinsics.areEqual(this.portraitTopOverlayCompositor, exportEditorSnapshot.portraitTopOverlayCompositor) && Intrinsics.areEqual(this.depthStaticLayerExportSource, exportEditorSnapshot.depthStaticLayerExportSource) && Intrinsics.areEqual(this.depthBackgroundExportSource, exportEditorSnapshot.depthBackgroundExportSource) && this.staticBgPortraitVideoHybrid == exportEditorSnapshot.staticBgPortraitVideoHybrid && Intrinsics.areEqual(this.slotForegroundMask, exportEditorSnapshot.slotForegroundMask) && Intrinsics.areEqual(this.slotBackgroundMask, exportEditorSnapshot.slotBackgroundMask) && this.slotMaskExportEnabled == exportEditorSnapshot.slotMaskExportEnabled && this.cutoutEnabled == exportEditorSnapshot.cutoutEnabled && Intrinsics.areEqual(this.cutoutColor, exportEditorSnapshot.cutoutColor) && this.userMaskEffectEnabled == exportEditorSnapshot.userMaskEffectEnabled && this.depthEffectEnabled == exportEditorSnapshot.depthEffectEnabled && this.outlineEffectEnabled == exportEditorSnapshot.outlineEffectEnabled && Intrinsics.areEqual(this.outlineParams, exportEditorSnapshot.outlineParams) && this.useSplitVideoSampling == exportEditorSnapshot.useSplitVideoSampling && this.fusedStageHalfBgMode == exportEditorSnapshot.fusedStageHalfBgMode && this.isFusedStage == exportEditorSnapshot.isFusedStage && Float.compare(this.maskThreshold, exportEditorSnapshot.maskThreshold) == 0 && Float.compare(this.maskSoftness, exportEditorSnapshot.maskSoftness) == 0 && this.wasMainPlaying == exportEditorSnapshot.wasMainPlaying && this.requiresVideoTimelineForExport == exportEditorSnapshot.requiresVideoTimelineForExport && Intrinsics.areEqual(this.videoUri, exportEditorSnapshot.videoUri);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getDepthEffectEnabled() {
        return this.depthEffectEnabled;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final DepthStaticLayerExportSource getDepthStaticLayerExportSource() {
        return this.depthStaticLayerExportSource;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getFusedStageHalfBgMode() {
        return this.fusedStageHalfBgMode;
    }

    public int hashCode() {
        int iHashCode = ((this.textureWindowState.hashCode() * 31) + this.presentationShape.hashCode()) * 31;
        sre sreVar = this.portraitTopOverlayCompositor;
        int iHashCode2 = (iHashCode + (sreVar == null ? 0 : sreVar.hashCode())) * 31;
        DepthStaticLayerExportSource depthStaticLayerExportSource = this.depthStaticLayerExportSource;
        int iHashCode3 = (iHashCode2 + (depthStaticLayerExportSource == null ? 0 : depthStaticLayerExportSource.hashCode())) * 31;
        DepthBackgroundExportSource depthBackgroundExportSource = this.depthBackgroundExportSource;
        int iHashCode4 = (((iHashCode3 + (depthBackgroundExportSource == null ? 0 : depthBackgroundExportSource.hashCode())) * 31) + Boolean.hashCode(this.staticBgPortraitVideoHybrid)) * 31;
        Bitmap bitmap = this.slotForegroundMask;
        int iHashCode5 = (iHashCode4 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.slotBackgroundMask;
        int iHashCode6 = (((((((((((((((((((((((((((((iHashCode5 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31) + Boolean.hashCode(this.slotMaskExportEnabled)) * 31) + Boolean.hashCode(this.cutoutEnabled)) * 31) + this.cutoutColor.hashCode()) * 31) + Boolean.hashCode(this.userMaskEffectEnabled)) * 31) + Boolean.hashCode(this.depthEffectEnabled)) * 31) + Boolean.hashCode(this.outlineEffectEnabled)) * 31) + this.outlineParams.hashCode()) * 31) + Boolean.hashCode(this.useSplitVideoSampling)) * 31) + Boolean.hashCode(this.fusedStageHalfBgMode)) * 31) + Boolean.hashCode(this.isFusedStage)) * 31) + Float.hashCode(this.maskThreshold)) * 31) + Float.hashCode(this.maskSoftness)) * 31) + Boolean.hashCode(this.wasMainPlaying)) * 31) + Boolean.hashCode(this.requiresVideoTimelineForExport)) * 31;
        Uri uri = this.videoUri;
        return iHashCode6 + (uri != null ? uri.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final float getMaskSoftness() {
        return this.maskSoftness;
    }

    /* renamed from: j, reason: from getter */
    public final float getMaskThreshold() {
        return this.maskThreshold;
    }

    /* renamed from: k, reason: from getter */
    public final boolean getOutlineEffectEnabled() {
        return this.outlineEffectEnabled;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final OutlineMaskParams getOutlineParams() {
        return this.outlineParams;
    }

    @Nullable
    /* renamed from: m, reason: from getter */
    public final sre getPortraitTopOverlayCompositor() {
        return this.portraitTopOverlayCompositor;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final ExportPresentationShape getPresentationShape() {
        return this.presentationShape;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getRequiresVideoTimelineForExport() {
        return this.requiresVideoTimelineForExport;
    }

    @Nullable
    /* renamed from: p, reason: from getter */
    public final Bitmap getSlotBackgroundMask() {
        return this.slotBackgroundMask;
    }

    @Nullable
    /* renamed from: q, reason: from getter */
    public final Bitmap getSlotForegroundMask() {
        return this.slotForegroundMask;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getSlotMaskExportEnabled() {
        return this.slotMaskExportEnabled;
    }

    /* renamed from: s, reason: from getter */
    public final boolean getStaticBgPortraitVideoHybrid() {
        return this.staticBgPortraitVideoHybrid;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final TextureWindowState getTextureWindowState() {
        return this.textureWindowState;
    }

    @NotNull
    public String toString() {
        return "ExportEditorSnapshot(textureWindowState=" + this.textureWindowState + ", presentationShape=" + this.presentationShape + ", portraitTopOverlayCompositor=" + this.portraitTopOverlayCompositor + ", depthStaticLayerExportSource=" + this.depthStaticLayerExportSource + ", depthBackgroundExportSource=" + this.depthBackgroundExportSource + ", staticBgPortraitVideoHybrid=" + this.staticBgPortraitVideoHybrid + ", slotForegroundMask=" + this.slotForegroundMask + ", slotBackgroundMask=" + this.slotBackgroundMask + ", slotMaskExportEnabled=" + this.slotMaskExportEnabled + ", cutoutEnabled=" + this.cutoutEnabled + ", cutoutColor=" + this.cutoutColor + ", userMaskEffectEnabled=" + this.userMaskEffectEnabled + ", depthEffectEnabled=" + this.depthEffectEnabled + ", outlineEffectEnabled=" + this.outlineEffectEnabled + ", outlineParams=" + this.outlineParams + ", useSplitVideoSampling=" + this.useSplitVideoSampling + ", fusedStageHalfBgMode=" + this.fusedStageHalfBgMode + ", isFusedStage=" + this.isFusedStage + ", maskThreshold=" + this.maskThreshold + ", maskSoftness=" + this.maskSoftness + ", wasMainPlaying=" + this.wasMainPlaying + ", requiresVideoTimelineForExport=" + this.requiresVideoTimelineForExport + ", videoUri=" + this.videoUri + ")";
    }

    /* renamed from: u, reason: from getter */
    public final boolean getUseSplitVideoSampling() {
        return this.useSplitVideoSampling;
    }

    /* renamed from: v, reason: from getter */
    public final boolean getUserMaskEffectEnabled() {
        return this.userMaskEffectEnabled;
    }

    @Nullable
    /* renamed from: w, reason: from getter */
    public final Uri getVideoUri() {
        return this.videoUri;
    }

    /* renamed from: x, reason: from getter */
    public final boolean getWasMainPlaying() {
        return this.wasMainPlaying;
    }

    /* renamed from: y, reason: from getter */
    public final boolean getIsFusedStage() {
        return this.isFusedStage;
    }
}
