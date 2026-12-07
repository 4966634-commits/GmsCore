package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.kym;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\b\u0081\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010)\u001a\u0004\b+\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u001bR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b1\u0010/\u001a\u0004\b1\u0010\u001bR\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b2\u0010\u001bR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b+\u00103\u001a\u0004\b.\u00104R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b,\u00107R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b*\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0014\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b2\u00108\u001a\u0004\b(\u0010:R\u0017\u0010\u0015\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b0\u00108\u001a\u0004\b5\u0010:R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b9\u0010;\u001a\u0004\b$\u0010<¨\u0006="}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/j;", "", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "slotIndex", "screenW", "screenH", "", "templateTempDirPath", "packRoot", "templateRootDirPath", "Lcom/oplus/aiunit/vision/kym;", "packEditorProvider", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "overlayBundle", "", "isLinkage", "includeFaceKitAssets", "singleFrameExport", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;", "exportMode", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/kym;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;ZZZLcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "()Landroid/content/Context;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "d", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "c", "I", "k", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "e", CmcdData.STREAMING_FORMAT_HLS, "f", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_MANIFEST, "g", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/kym;", "()Lcom/oplus/aiunit/vision/kym;", "j", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "Z", "n", "()Z", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.j, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateSlotPackExportParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateImageItem item;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int slotIndex;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int screenW;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int screenH;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String templateTempDirPath;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packRoot;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String templateRootDirPath;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final kym packEditorProvider;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final d.SlotOverlayBundle overlayBundle;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean isLinkage;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean includeFaceKitAssets;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final boolean singleFrameExport;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateExportMode exportMode;

    public TemplateSlotPackExportParams(@NotNull Context context, @NotNull TemplateImageItem item, int i, int i2, int i3, @NotNull String templateTempDirPath, @NotNull String packRoot, @NotNull String templateRootDirPath, @Nullable kym kymVar, @Nullable d.SlotOverlayBundle slotOverlayBundle, boolean z, boolean z2, boolean z3, @NotNull TemplateExportMode exportMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(templateTempDirPath, "templateTempDirPath");
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(templateRootDirPath, "templateRootDirPath");
        Intrinsics.checkNotNullParameter(exportMode, "exportMode");
        this.context = context;
        this.item = item;
        this.slotIndex = i;
        this.screenW = i2;
        this.screenH = i3;
        this.templateTempDirPath = templateTempDirPath;
        this.packRoot = packRoot;
        this.templateRootDirPath = templateRootDirPath;
        this.packEditorProvider = kymVar;
        this.overlayBundle = slotOverlayBundle;
        this.isLinkage = z;
        this.includeFaceKitAssets = z2;
        this.singleFrameExport = z3;
        this.exportMode = exportMode;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TemplateExportMode getExportMode() {
        return this.exportMode;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIncludeFaceKitAssets() {
        return this.includeFaceKitAssets;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TemplateImageItem getItem() {
        return this.item;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final d.SlotOverlayBundle getOverlayBundle() {
        return this.overlayBundle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateSlotPackExportParams)) {
            return false;
        }
        TemplateSlotPackExportParams templateSlotPackExportParams = (TemplateSlotPackExportParams) other;
        return Intrinsics.areEqual(this.context, templateSlotPackExportParams.context) && Intrinsics.areEqual(this.item, templateSlotPackExportParams.item) && this.slotIndex == templateSlotPackExportParams.slotIndex && this.screenW == templateSlotPackExportParams.screenW && this.screenH == templateSlotPackExportParams.screenH && Intrinsics.areEqual(this.templateTempDirPath, templateSlotPackExportParams.templateTempDirPath) && Intrinsics.areEqual(this.packRoot, templateSlotPackExportParams.packRoot) && Intrinsics.areEqual(this.templateRootDirPath, templateSlotPackExportParams.templateRootDirPath) && Intrinsics.areEqual(this.packEditorProvider, templateSlotPackExportParams.packEditorProvider) && Intrinsics.areEqual(this.overlayBundle, templateSlotPackExportParams.overlayBundle) && this.isLinkage == templateSlotPackExportParams.isLinkage && this.includeFaceKitAssets == templateSlotPackExportParams.includeFaceKitAssets && this.singleFrameExport == templateSlotPackExportParams.singleFrameExport && this.exportMode == templateSlotPackExportParams.exportMode;
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final kym getPackEditorProvider() {
        return this.packEditorProvider;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getPackRoot() {
        return this.packRoot;
    }

    /* renamed from: h, reason: from getter */
    public final int getScreenH() {
        return this.screenH;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.context.hashCode() * 31) + this.item.hashCode()) * 31) + Integer.hashCode(this.slotIndex)) * 31) + Integer.hashCode(this.screenW)) * 31) + Integer.hashCode(this.screenH)) * 31) + this.templateTempDirPath.hashCode()) * 31) + this.packRoot.hashCode()) * 31) + this.templateRootDirPath.hashCode()) * 31;
        kym kymVar = this.packEditorProvider;
        int iHashCode2 = (iHashCode + (kymVar == null ? 0 : kymVar.hashCode())) * 31;
        d.SlotOverlayBundle slotOverlayBundle = this.overlayBundle;
        return ((((((((iHashCode2 + (slotOverlayBundle != null ? slotOverlayBundle.hashCode() : 0)) * 31) + Boolean.hashCode(this.isLinkage)) * 31) + Boolean.hashCode(this.includeFaceKitAssets)) * 31) + Boolean.hashCode(this.singleFrameExport)) * 31) + this.exportMode.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final int getScreenW() {
        return this.screenW;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getSingleFrameExport() {
        return this.singleFrameExport;
    }

    /* renamed from: k, reason: from getter */
    public final int getSlotIndex() {
        return this.slotIndex;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getTemplateRootDirPath() {
        return this.templateRootDirPath;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getTemplateTempDirPath() {
        return this.templateTempDirPath;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getIsLinkage() {
        return this.isLinkage;
    }

    @NotNull
    public String toString() {
        return "TemplateSlotPackExportParams(context=" + this.context + ", item=" + this.item + ", slotIndex=" + this.slotIndex + ", screenW=" + this.screenW + ", screenH=" + this.screenH + ", templateTempDirPath=" + this.templateTempDirPath + ", packRoot=" + this.packRoot + ", templateRootDirPath=" + this.templateRootDirPath + ", packEditorProvider=" + this.packEditorProvider + ", overlayBundle=" + this.overlayBundle + ", isLinkage=" + this.isLinkage + ", includeFaceKitAssets=" + this.includeFaceKitAssets + ", singleFrameExport=" + this.singleFrameExport + ", exportMode=" + this.exportMode + ")";
    }
}
