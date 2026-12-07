package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\b\u0081\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u001aR\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010.\u001a\u0004\b0\u0010\u001aR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b/\u00104\u001a\u0004\b5\u00106R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b,\u00104\u001a\u0004\b7\u00106R\u0017\u0010\u0013\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b0\u00104\u001a\u0004\b-\u00106R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b5\u0010.\u001a\u0004\b&\u0010\u001aR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b*\u0010:¨\u0006;"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/i;", "", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "depth", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "slotIndex", "", "packRoot", "templateRootDirPath", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "overlayBundle", "", "isLinkage", "isMultiTemplate", "slotContentOnBackground", "includeFaceKitAssets", "editableWorkspaceRoot", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;", "exportMode", "<init>", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ILjava/lang/String;Ljava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;ZZZZLjava/lang/String;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "()Landroid/content/Context;", "b", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateVideoPackExporter$c;", "c", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "f", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "d", "I", "j", "e", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "k", "g", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "Z", CmcdData.STREAM_TYPE_LIVE, "()Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;", "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplateExportMode;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.i, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplateSlotPackBuildParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateVideoPackExporter.SlotDepthExport depth;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateImageItem item;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int slotIndex;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String packRoot;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String templateRootDirPath;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final d.SlotOverlayBundle overlayBundle;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean isLinkage;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean isMultiTemplate;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean slotContentOnBackground;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean includeFaceKitAssets;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @Nullable
    public final String editableWorkspaceRoot;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplateExportMode exportMode;

    public TemplateSlotPackBuildParams(@NotNull Context context, @NotNull TemplateVideoPackExporter.SlotDepthExport depth, @NotNull TemplateImageItem item, int i, @NotNull String packRoot, @NotNull String templateRootDirPath, @Nullable d.SlotOverlayBundle slotOverlayBundle, boolean z, boolean z2, boolean z3, boolean z4, @Nullable String str, @NotNull TemplateExportMode exportMode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(depth, "depth");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(packRoot, "packRoot");
        Intrinsics.checkNotNullParameter(templateRootDirPath, "templateRootDirPath");
        Intrinsics.checkNotNullParameter(exportMode, "exportMode");
        this.context = context;
        this.depth = depth;
        this.item = item;
        this.slotIndex = i;
        this.packRoot = packRoot;
        this.templateRootDirPath = templateRootDirPath;
        this.overlayBundle = slotOverlayBundle;
        this.isLinkage = z;
        this.isMultiTemplate = z2;
        this.slotContentOnBackground = z3;
        this.includeFaceKitAssets = z4;
        this.editableWorkspaceRoot = str;
        this.exportMode = exportMode;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final TemplateVideoPackExporter.SlotDepthExport getDepth() {
        return this.depth;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getEditableWorkspaceRoot() {
        return this.editableWorkspaceRoot;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TemplateExportMode getExportMode() {
        return this.exportMode;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIncludeFaceKitAssets() {
        return this.includeFaceKitAssets;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateSlotPackBuildParams)) {
            return false;
        }
        TemplateSlotPackBuildParams templateSlotPackBuildParams = (TemplateSlotPackBuildParams) other;
        return Intrinsics.areEqual(this.context, templateSlotPackBuildParams.context) && Intrinsics.areEqual(this.depth, templateSlotPackBuildParams.depth) && Intrinsics.areEqual(this.item, templateSlotPackBuildParams.item) && this.slotIndex == templateSlotPackBuildParams.slotIndex && Intrinsics.areEqual(this.packRoot, templateSlotPackBuildParams.packRoot) && Intrinsics.areEqual(this.templateRootDirPath, templateSlotPackBuildParams.templateRootDirPath) && Intrinsics.areEqual(this.overlayBundle, templateSlotPackBuildParams.overlayBundle) && this.isLinkage == templateSlotPackBuildParams.isLinkage && this.isMultiTemplate == templateSlotPackBuildParams.isMultiTemplate && this.slotContentOnBackground == templateSlotPackBuildParams.slotContentOnBackground && this.includeFaceKitAssets == templateSlotPackBuildParams.includeFaceKitAssets && Intrinsics.areEqual(this.editableWorkspaceRoot, templateSlotPackBuildParams.editableWorkspaceRoot) && this.exportMode == templateSlotPackBuildParams.exportMode;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TemplateImageItem getItem() {
        return this.item;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final d.SlotOverlayBundle getOverlayBundle() {
        return this.overlayBundle;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getPackRoot() {
        return this.packRoot;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.context.hashCode() * 31) + this.depth.hashCode()) * 31) + this.item.hashCode()) * 31) + Integer.hashCode(this.slotIndex)) * 31) + this.packRoot.hashCode()) * 31) + this.templateRootDirPath.hashCode()) * 31;
        d.SlotOverlayBundle slotOverlayBundle = this.overlayBundle;
        int iHashCode2 = (((((((((iHashCode + (slotOverlayBundle == null ? 0 : slotOverlayBundle.hashCode())) * 31) + Boolean.hashCode(this.isLinkage)) * 31) + Boolean.hashCode(this.isMultiTemplate)) * 31) + Boolean.hashCode(this.slotContentOnBackground)) * 31) + Boolean.hashCode(this.includeFaceKitAssets)) * 31;
        String str = this.editableWorkspaceRoot;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.exportMode.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final boolean getSlotContentOnBackground() {
        return this.slotContentOnBackground;
    }

    /* renamed from: j, reason: from getter */
    public final int getSlotIndex() {
        return this.slotIndex;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getTemplateRootDirPath() {
        return this.templateRootDirPath;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getIsLinkage() {
        return this.isLinkage;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getIsMultiTemplate() {
        return this.isMultiTemplate;
    }

    @NotNull
    public String toString() {
        return "TemplateSlotPackBuildParams(context=" + this.context + ", depth=" + this.depth + ", item=" + this.item + ", slotIndex=" + this.slotIndex + ", packRoot=" + this.packRoot + ", templateRootDirPath=" + this.templateRootDirPath + ", overlayBundle=" + this.overlayBundle + ", isLinkage=" + this.isLinkage + ", isMultiTemplate=" + this.isMultiTemplate + ", slotContentOnBackground=" + this.slotContentOnBackground + ", includeFaceKitAssets=" + this.includeFaceKitAssets + ", editableWorkspaceRoot=" + this.editableWorkspaceRoot + ", exportMode=" + this.exportMode + ")";
    }

    public /* synthetic */ TemplateSlotPackBuildParams(Context context, TemplateVideoPackExporter.SlotDepthExport slotDepthExport, TemplateImageItem templateImageItem, int i, String str, String str2, d.SlotOverlayBundle slotOverlayBundle, boolean z, boolean z2, boolean z3, boolean z4, String str3, TemplateExportMode templateExportMode, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, slotDepthExport, templateImageItem, i, str, str2, slotOverlayBundle, z, (i2 & 256) != 0 ? false : z2, (i2 & 512) != 0 ? false : z3, (i2 & 1024) != 0 ? true : z4, (i2 & 2048) != 0 ? null : str3, (i2 & 4096) != 0 ? TemplateExportMode.APPLY : templateExportMode);
    }
}
