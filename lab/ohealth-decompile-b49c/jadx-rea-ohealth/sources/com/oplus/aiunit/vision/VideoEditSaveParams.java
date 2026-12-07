package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b6\b\u0087\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u0006\u0012\b\b\u0002\u0010!\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#JÚ\u0001\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e2\b\b\u0002\u0010 \u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010,\u001a\u00020\u00062\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u00106\u001a\u0004\b7\u00108R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b:\u00108R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b7\u0010>\u001a\u0004\b?\u0010*R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b<\u0010>\u001a\u0004\b@\u0010*R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\bA\u0010>\u001a\u0004\bB\u0010*R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bA\u0010ER\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b@\u0010R\u001a\u0004\bJ\u0010SR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bH\u0010T\u001a\u0004\bN\u0010UR#\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001c0\u001b8\u0006¢\u0006\f\n\u0004\b?\u0010V\u001a\u0004\bF\u0010WR\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001e8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bC\u0010ZR\u0017\u0010 \u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b[\u00106\u001a\u0004\bX\u00108R\u0017\u0010!\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b[\u00108¨\u0006\\"}, d2 = {"Lcom/oplus/aiunit/vision/sgo;", "", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "template", "", "dofEnabled", "strokeEnabled", "Lcom/oplus/aiunit/vision/nsh;", "fileStore", "", "previewW", "previewH", "slotIndex", "Lcom/oplus/aiunit/vision/hgo;", "gate", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "previewSession", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController;", "previewController", "Landroid/widget/FrameLayout;", "previewHost", "Ljava/io/File;", "outRoot", "Lcom/oplus/aiunit/vision/ic4;", "pendingVideoCrop", "Lkotlin/Function1;", "", "onSyncVideoTransformFromCrop", "Lkotlin/Function0;", "onDismissLoading", "promoteArtifacts", "readLiveCrop", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZLcom/oplus/aiunit/vision/nsh;IIILcom/oplus/aiunit/vision/hgo;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController;Landroid/widget/FrameLayout;Ljava/io/File;Lcom/oplus/aiunit/vision/ic4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZZ)V", "c", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZLcom/oplus/aiunit/vision/nsh;IIILcom/oplus/aiunit/vision/hgo;Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController;Landroid/widget/FrameLayout;Ljava/io/File;Lcom/oplus/aiunit/vision/ic4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZZ)Lcom/oplus/aiunit/vision/sgo;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "e", "()Landroid/content/Context;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.STREAMING_FORMAT_SS, "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Z", "f", "()Z", "d", "r", "Lcom/oplus/aiunit/vision/nsh;", "g", "()Lcom/oplus/aiunit/vision/nsh;", "I", "o", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAMING_FORMAT_HLS, "getSlotIndex", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/hgo;", "()Lcom/oplus/aiunit/vision/hgo;", "j", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "n", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/session/a;", "k", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController;", "getPreviewController", "()Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateEditPreviewController;", CmcdData.STREAM_TYPE_LIVE, "Landroid/widget/FrameLayout;", "getPreviewHost", "()Landroid/widget/FrameLayout;", "Ljava/io/File;", "()Ljava/io/File;", "Lcom/oplus/aiunit/vision/ic4;", "()Lcom/oplus/aiunit/vision/ic4;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "q", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.sgo, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class VideoEditSaveParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateImageItem template;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean dofEnabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean strokeEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final nsh fileStore;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int previewW;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int previewH;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final int slotIndex;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final VideoEditGateContext gate;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final com.heytap.health.watchface.business.creation.category.template.preview.session.a previewSession;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final TemplateEditPreviewController previewController;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final FrameLayout previewHost;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final File outRoot;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @Nullable
    public final ic4 pendingVideoCrop;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<ic4, Unit> onSyncVideoTransformFromCrop;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onDismissLoading;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final boolean promoteArtifacts;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final boolean readLiveCrop;

    /* JADX WARN: Multi-variable type inference failed */
    public VideoEditSaveParams(@NotNull Context context, @NotNull TemplateImageItem template, boolean z, boolean z2, @NotNull nsh fileStore, int i, int i2, int i3, @NotNull VideoEditGateContext gate, @NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a previewSession, @Nullable TemplateEditPreviewController templateEditPreviewController, @NotNull FrameLayout previewHost, @NotNull File outRoot, @Nullable ic4 ic4Var, @NotNull Function1<? super ic4, Unit> onSyncVideoTransformFromCrop, @NotNull Function0<Unit> onDismissLoading, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(previewSession, "previewSession");
        Intrinsics.checkNotNullParameter(previewHost, "previewHost");
        Intrinsics.checkNotNullParameter(outRoot, "outRoot");
        Intrinsics.checkNotNullParameter(onSyncVideoTransformFromCrop, "onSyncVideoTransformFromCrop");
        Intrinsics.checkNotNullParameter(onDismissLoading, "onDismissLoading");
        this.context = context;
        this.template = template;
        this.dofEnabled = z;
        this.strokeEnabled = z2;
        this.fileStore = fileStore;
        this.previewW = i;
        this.previewH = i2;
        this.slotIndex = i3;
        this.gate = gate;
        this.previewSession = previewSession;
        this.previewController = templateEditPreviewController;
        this.previewHost = previewHost;
        this.outRoot = outRoot;
        this.pendingVideoCrop = ic4Var;
        this.onSyncVideoTransformFromCrop = onSyncVideoTransformFromCrop;
        this.onDismissLoading = onDismissLoading;
        this.promoteArtifacts = z3;
        this.readLiveCrop = z4;
    }

    public static final Unit b() {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ VideoEditSaveParams d(VideoEditSaveParams videoEditSaveParams, Context context, TemplateImageItem templateImageItem, boolean z, boolean z2, nsh nshVar, int i, int i2, int i3, VideoEditGateContext hgoVar, com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar, TemplateEditPreviewController templateEditPreviewController, FrameLayout frameLayout, File file, ic4 ic4Var, Function1 function1, Function0 function0, boolean z3, boolean z4, int i4, Object obj) {
        boolean z5;
        boolean z6;
        Context context2 = (i4 & 1) != 0 ? videoEditSaveParams.context : context;
        TemplateImageItem templateImageItem2 = (i4 & 2) != 0 ? videoEditSaveParams.template : templateImageItem;
        boolean z7 = (i4 & 4) != 0 ? videoEditSaveParams.dofEnabled : z;
        boolean z8 = (i4 & 8) != 0 ? videoEditSaveParams.strokeEnabled : z2;
        nsh nshVar2 = (i4 & 16) != 0 ? videoEditSaveParams.fileStore : nshVar;
        int i5 = (i4 & 32) != 0 ? videoEditSaveParams.previewW : i;
        int i6 = (i4 & 64) != 0 ? videoEditSaveParams.previewH : i2;
        int i7 = (i4 & 128) != 0 ? videoEditSaveParams.slotIndex : i3;
        VideoEditGateContext hgoVar2 = (i4 & 256) != 0 ? videoEditSaveParams.gate : hgoVar;
        com.heytap.health.watchface.business.creation.category.template.preview.session.a aVar2 = (i4 & 512) != 0 ? videoEditSaveParams.previewSession : aVar;
        TemplateEditPreviewController templateEditPreviewController2 = (i4 & 1024) != 0 ? videoEditSaveParams.previewController : templateEditPreviewController;
        FrameLayout frameLayout2 = (i4 & 2048) != 0 ? videoEditSaveParams.previewHost : frameLayout;
        File file2 = (i4 & 4096) != 0 ? videoEditSaveParams.outRoot : file;
        ic4 ic4Var2 = (i4 & 8192) != 0 ? videoEditSaveParams.pendingVideoCrop : ic4Var;
        Context context3 = context2;
        Function1 function12 = (i4 & 16384) != 0 ? videoEditSaveParams.onSyncVideoTransformFromCrop : function1;
        Function0 function02 = (i4 & 32768) != 0 ? videoEditSaveParams.onDismissLoading : function0;
        boolean z9 = (i4 & 65536) != 0 ? videoEditSaveParams.promoteArtifacts : z3;
        if ((i4 & 131072) != 0) {
            z6 = z9;
            z5 = videoEditSaveParams.readLiveCrop;
        } else {
            z5 = z4;
            z6 = z9;
        }
        return videoEditSaveParams.c(context3, templateImageItem2, z7, z8, nshVar2, i5, i6, i7, hgoVar2, aVar2, templateEditPreviewController2, frameLayout2, file2, ic4Var2, function12, function02, z6, z5);
    }

    @NotNull
    public final VideoEditSaveParams c(@NotNull Context context, @NotNull TemplateImageItem template, boolean dofEnabled, boolean strokeEnabled, @NotNull nsh fileStore, int previewW, int previewH, int slotIndex, @NotNull VideoEditGateContext gate, @NotNull com.heytap.health.watchface.business.creation.category.template.preview.session.a previewSession, @Nullable TemplateEditPreviewController previewController, @NotNull FrameLayout previewHost, @NotNull File outRoot, @Nullable ic4 pendingVideoCrop, @NotNull Function1<? super ic4, Unit> onSyncVideoTransformFromCrop, @NotNull Function0<Unit> onDismissLoading, boolean promoteArtifacts, boolean readLiveCrop) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(fileStore, "fileStore");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(previewSession, "previewSession");
        Intrinsics.checkNotNullParameter(previewHost, "previewHost");
        Intrinsics.checkNotNullParameter(outRoot, "outRoot");
        Intrinsics.checkNotNullParameter(onSyncVideoTransformFromCrop, "onSyncVideoTransformFromCrop");
        Intrinsics.checkNotNullParameter(onDismissLoading, "onDismissLoading");
        return new VideoEditSaveParams(context, template, dofEnabled, strokeEnabled, fileStore, previewW, previewH, slotIndex, gate, previewSession, previewController, previewHost, outRoot, pendingVideoCrop, onSyncVideoTransformFromCrop, onDismissLoading, promoteArtifacts, readLiveCrop);
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoEditSaveParams)) {
            return false;
        }
        VideoEditSaveParams videoEditSaveParams = (VideoEditSaveParams) other;
        return Intrinsics.areEqual(this.context, videoEditSaveParams.context) && Intrinsics.areEqual(this.template, videoEditSaveParams.template) && this.dofEnabled == videoEditSaveParams.dofEnabled && this.strokeEnabled == videoEditSaveParams.strokeEnabled && Intrinsics.areEqual(this.fileStore, videoEditSaveParams.fileStore) && this.previewW == videoEditSaveParams.previewW && this.previewH == videoEditSaveParams.previewH && this.slotIndex == videoEditSaveParams.slotIndex && Intrinsics.areEqual(this.gate, videoEditSaveParams.gate) && Intrinsics.areEqual(this.previewSession, videoEditSaveParams.previewSession) && Intrinsics.areEqual(this.previewController, videoEditSaveParams.previewController) && Intrinsics.areEqual(this.previewHost, videoEditSaveParams.previewHost) && Intrinsics.areEqual(this.outRoot, videoEditSaveParams.outRoot) && Intrinsics.areEqual(this.pendingVideoCrop, videoEditSaveParams.pendingVideoCrop) && Intrinsics.areEqual(this.onSyncVideoTransformFromCrop, videoEditSaveParams.onSyncVideoTransformFromCrop) && Intrinsics.areEqual(this.onDismissLoading, videoEditSaveParams.onDismissLoading) && this.promoteArtifacts == videoEditSaveParams.promoteArtifacts && this.readLiveCrop == videoEditSaveParams.readLiveCrop;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getDofEnabled() {
        return this.dofEnabled;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final nsh getFileStore() {
        return this.fileStore;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final VideoEditGateContext getGate() {
        return this.gate;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.context.hashCode() * 31) + this.template.hashCode()) * 31) + Boolean.hashCode(this.dofEnabled)) * 31) + Boolean.hashCode(this.strokeEnabled)) * 31) + this.fileStore.hashCode()) * 31) + Integer.hashCode(this.previewW)) * 31) + Integer.hashCode(this.previewH)) * 31) + Integer.hashCode(this.slotIndex)) * 31) + this.gate.hashCode()) * 31) + this.previewSession.hashCode()) * 31;
        TemplateEditPreviewController templateEditPreviewController = this.previewController;
        int iHashCode2 = (((((iHashCode + (templateEditPreviewController == null ? 0 : templateEditPreviewController.hashCode())) * 31) + this.previewHost.hashCode()) * 31) + this.outRoot.hashCode()) * 31;
        ic4 ic4Var = this.pendingVideoCrop;
        return ((((((((iHashCode2 + (ic4Var != null ? ic4Var.hashCode() : 0)) * 31) + this.onSyncVideoTransformFromCrop.hashCode()) * 31) + this.onDismissLoading.hashCode()) * 31) + Boolean.hashCode(this.promoteArtifacts)) * 31) + Boolean.hashCode(this.readLiveCrop);
    }

    @NotNull
    public final Function0<Unit> i() {
        return this.onDismissLoading;
    }

    @NotNull
    public final Function1<ic4, Unit> j() {
        return this.onSyncVideoTransformFromCrop;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final File getOutRoot() {
        return this.outRoot;
    }

    @Nullable
    /* renamed from: l, reason: from getter */
    public final ic4 getPendingVideoCrop() {
        return this.pendingVideoCrop;
    }

    /* renamed from: m, reason: from getter */
    public final int getPreviewH() {
        return this.previewH;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final com.heytap.health.watchface.business.creation.category.template.preview.session.a getPreviewSession() {
        return this.previewSession;
    }

    /* renamed from: o, reason: from getter */
    public final int getPreviewW() {
        return this.previewW;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getPromoteArtifacts() {
        return this.promoteArtifacts;
    }

    /* renamed from: q, reason: from getter */
    public final boolean getReadLiveCrop() {
        return this.readLiveCrop;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getStrokeEnabled() {
        return this.strokeEnabled;
    }

    @NotNull
    /* renamed from: s, reason: from getter */
    public final TemplateImageItem getTemplate() {
        return this.template;
    }

    @NotNull
    public String toString() {
        return "VideoEditSaveParams(context=" + this.context + ", template=" + this.template + ", dofEnabled=" + this.dofEnabled + ", strokeEnabled=" + this.strokeEnabled + ", fileStore=" + this.fileStore + ", previewW=" + this.previewW + ", previewH=" + this.previewH + ", slotIndex=" + this.slotIndex + ", gate=" + this.gate + ", previewSession=" + this.previewSession + ", previewController=" + this.previewController + ", previewHost=" + this.previewHost + ", outRoot=" + this.outRoot + ", pendingVideoCrop=" + this.pendingVideoCrop + ", onSyncVideoTransformFromCrop=" + this.onSyncVideoTransformFromCrop + ", onDismissLoading=" + this.onDismissLoading + ", promoteArtifacts=" + this.promoteArtifacts + ", readLiveCrop=" + this.readLiveCrop + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ VideoEditSaveParams(android.content.Context r21, com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem r22, boolean r23, boolean r24, com.oplus.aiunit.vision.nsh r25, int r26, int r27, int r28, com.oplus.aiunit.vision.VideoEditGateContext r29, com.heytap.health.watchface.business.creation.category.template.preview.session.a r30, com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController r31, android.widget.FrameLayout r32, java.io.File r33, com.oplus.aiunit.vision.ic4 r34, kotlin.jvm.functions.Function1 r35, kotlin.jvm.functions.Function0 r36, boolean r37, boolean r38, int r39, kotlin.jvm.internal.DefaultConstructorMarker r40) {
        /*
            r20 = this;
            r0 = r39 & 8
            if (r0 == 0) goto Le
            com.heytap.health.watchface.business.creation.category.template.preview.TemplateStrokeParams r0 = r22.getStrokeParams()
            boolean r0 = r0.getEnabled()
            r5 = r0
            goto L10
        Le:
            r5 = r24
        L10:
            r0 = 32768(0x8000, float:4.5918E-41)
            r0 = r39 & r0
            if (r0 == 0) goto L1f
            com.oplus.aiunit.vision.rgo r0 = new com.oplus.aiunit.vision.rgo
            r0.<init>()
            r17 = r0
            goto L21
        L1f:
            r17 = r36
        L21:
            r0 = 65536(0x10000, float:9.1835E-41)
            r0 = r39 & r0
            r1 = 1
            if (r0 == 0) goto L2b
            r18 = r1
            goto L2d
        L2b:
            r18 = r37
        L2d:
            r0 = 131072(0x20000, float:1.83671E-40)
            r0 = r39 & r0
            if (r0 == 0) goto L54
            r19 = r1
            r2 = r21
            r3 = r22
            r4 = r23
            r6 = r25
            r7 = r26
            r8 = r27
            r9 = r28
            r10 = r29
            r11 = r30
            r12 = r31
            r13 = r32
            r14 = r33
            r15 = r34
            r16 = r35
            r1 = r20
            goto L74
        L54:
            r19 = r38
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r6 = r25
            r7 = r26
            r8 = r27
            r9 = r28
            r10 = r29
            r11 = r30
            r12 = r31
            r13 = r32
            r14 = r33
            r15 = r34
            r16 = r35
        L74:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.VideoEditSaveParams.<init>(android.content.Context, com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem, boolean, boolean, com.oplus.aiunit.vision.nsh, int, int, int, com.oplus.aiunit.vision.hgo, com.heytap.health.watchface.business.creation.category.template.preview.session.a, com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateEditPreviewController, android.widget.FrameLayout, java.io.File, com.oplus.aiunit.vision.ic4, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
