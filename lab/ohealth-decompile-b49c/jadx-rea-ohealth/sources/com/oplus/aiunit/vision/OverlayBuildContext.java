package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\b\u0081\b\u0018\u0000 02\u00020\u0001:\u0001\u0012Ba\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011Jp\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010(\u001a\u0004\b+\u0010)R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b*\u0010.R\u0017\u0010\u000e\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010,\u001a\u0004\b0\u0010.¨\u00061"}, d2 = {"Lcom/oplus/aiunit/vision/lyd;", "", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "scene", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "Lcom/oplus/aiunit/vision/q3e;", "assignment", "Landroid/graphics/Bitmap;", "borderBitmap", "shadeBackground", "", "includeWidgetBackgroundInExport", "dofEnabled", "multiSlotDofOnTop", "selectedSlotDof", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/q3e;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/q3e;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;ZZZZ)Lcom/oplus/aiunit/vision/lyd;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "b", "Lcom/oplus/aiunit/vision/azm;", "f", "()Lcom/oplus/aiunit/vision/azm;", "c", "Lcom/oplus/aiunit/vision/q3e;", "()Lcom/oplus/aiunit/vision/q3e;", "d", "Landroid/graphics/Bitmap;", "()Landroid/graphics/Bitmap;", "e", "k", "Z", "g", "()Z", CmcdData.STREAMING_FORMAT_HLS, "j", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.lyd, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class OverlayBuildContext {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int k = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final OverlayScene scene;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TemplatePreviewFrame frame;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final PackLayerAssignment assignment;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap borderBitmap;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Bitmap shadeBackground;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean includeWidgetBackgroundInExport;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean dofEnabled;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean multiSlotDofOnTop;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean selectedSlotDof;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Je\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/lyd$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "scene", "", "isMultiImage", "dofEnabled", "multiSlotDofOnTop", "selectedSlotDof", "Lcom/oplus/aiunit/vision/q3e;", "assignment", "", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "topOverlays", "includeWidgetBackgroundInExport", "Lcom/oplus/aiunit/vision/lyd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;ZZZZLcom/oplus/aiunit/vision/q3e;Ljava/util/List;Z)Lcom/oplus/aiunit/vision/lyd;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.lyd$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ OverlayBuildContext b(Companion companion, OverlayScene overlayScene, boolean z, boolean z2, boolean z3, boolean z4, PackLayerAssignment packLayerAssignment, List list, boolean z5, int i, Object obj) {
            boolean z6;
            List list2;
            boolean z7;
            PackLayerAssignment packLayerAssignment2;
            boolean z8;
            boolean z9;
            OverlayScene overlayScene2;
            boolean z10;
            Companion companion2;
            if ((i & 1) != 0) {
                overlayScene = OverlayScene.VP;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = true;
            }
            if ((i & 8) != 0) {
                z3 = false;
            }
            if ((i & 16) != 0) {
                z4 = false;
            }
            if ((i & 32) != 0) {
                packLayerAssignment = null;
            }
            if ((i & 64) != 0) {
                list = CollectionsKt.emptyList();
            }
            if ((i & 128) != 0) {
                z6 = false;
                packLayerAssignment2 = packLayerAssignment;
                list2 = list;
                z9 = z3;
                z7 = z4;
                z10 = z;
                z8 = z2;
                companion2 = companion;
                overlayScene2 = overlayScene;
            } else {
                z6 = z5;
                list2 = list;
                z7 = z4;
                packLayerAssignment2 = packLayerAssignment;
                z8 = z2;
                z9 = z3;
                overlayScene2 = overlayScene;
                z10 = z;
                companion2 = companion;
            }
            return companion2.a(overlayScene2, z10, z8, z9, z7, packLayerAssignment2, list2, z6);
        }

        @NotNull
        public final OverlayBuildContext a(@NotNull OverlayScene scene, boolean isMultiImage, boolean dofEnabled, boolean multiSlotDofOnTop, boolean selectedSlotDof, @Nullable PackLayerAssignment assignment, @NotNull List<TemplateTopOverlayData> topOverlays, boolean includeWidgetBackgroundInExport) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(topOverlays, "topOverlays");
            return new OverlayBuildContext(scene, new TemplatePreviewFrame("", "", 1, 1, null, isMultiImage, null, 0L, null, topOverlays, null, 1488, null), assignment, null, null, includeWidgetBackgroundInExport, dofEnabled, multiSlotDofOnTop, selectedSlotDof, 24, null);
        }

        public Companion() {
        }
    }

    public OverlayBuildContext(@NotNull OverlayScene scene, @NotNull TemplatePreviewFrame frame, @Nullable PackLayerAssignment packLayerAssignment, @Nullable Bitmap bitmap, @Nullable Bitmap bitmap2, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(frame, "frame");
        this.scene = scene;
        this.frame = frame;
        this.assignment = packLayerAssignment;
        this.borderBitmap = bitmap;
        this.shadeBackground = bitmap2;
        this.includeWidgetBackgroundInExport = z;
        this.dofEnabled = z2;
        this.multiSlotDofOnTop = z3;
        this.selectedSlotDof = z4;
    }

    public static /* synthetic */ OverlayBuildContext b(OverlayBuildContext overlayBuildContext, OverlayScene overlayScene, TemplatePreviewFrame templatePreviewFrame, PackLayerAssignment packLayerAssignment, Bitmap bitmap, Bitmap bitmap2, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 1) != 0) {
            overlayScene = overlayBuildContext.scene;
        }
        if ((i & 2) != 0) {
            templatePreviewFrame = overlayBuildContext.frame;
        }
        if ((i & 4) != 0) {
            packLayerAssignment = overlayBuildContext.assignment;
        }
        if ((i & 8) != 0) {
            bitmap = overlayBuildContext.borderBitmap;
        }
        if ((i & 16) != 0) {
            bitmap2 = overlayBuildContext.shadeBackground;
        }
        if ((i & 32) != 0) {
            z = overlayBuildContext.includeWidgetBackgroundInExport;
        }
        if ((i & 64) != 0) {
            z2 = overlayBuildContext.dofEnabled;
        }
        if ((i & 128) != 0) {
            z3 = overlayBuildContext.multiSlotDofOnTop;
        }
        if ((i & 256) != 0) {
            z4 = overlayBuildContext.selectedSlotDof;
        }
        boolean z5 = z3;
        boolean z6 = z4;
        boolean z7 = z;
        boolean z8 = z2;
        Bitmap bitmap3 = bitmap2;
        PackLayerAssignment packLayerAssignment2 = packLayerAssignment;
        return overlayBuildContext.a(overlayScene, templatePreviewFrame, packLayerAssignment2, bitmap, bitmap3, z7, z8, z5, z6);
    }

    @NotNull
    public final OverlayBuildContext a(@NotNull OverlayScene scene, @NotNull TemplatePreviewFrame frame, @Nullable PackLayerAssignment assignment, @Nullable Bitmap borderBitmap, @Nullable Bitmap shadeBackground, boolean includeWidgetBackgroundInExport, boolean dofEnabled, boolean multiSlotDofOnTop, boolean selectedSlotDof) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(frame, "frame");
        return new OverlayBuildContext(scene, frame, assignment, borderBitmap, shadeBackground, includeWidgetBackgroundInExport, dofEnabled, multiSlotDofOnTop, selectedSlotDof);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final PackLayerAssignment getAssignment() {
        return this.assignment;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final Bitmap getBorderBitmap() {
        return this.borderBitmap;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getDofEnabled() {
        return this.dofEnabled;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverlayBuildContext)) {
            return false;
        }
        OverlayBuildContext overlayBuildContext = (OverlayBuildContext) other;
        return this.scene == overlayBuildContext.scene && Intrinsics.areEqual(this.frame, overlayBuildContext.frame) && Intrinsics.areEqual(this.assignment, overlayBuildContext.assignment) && Intrinsics.areEqual(this.borderBitmap, overlayBuildContext.borderBitmap) && Intrinsics.areEqual(this.shadeBackground, overlayBuildContext.shadeBackground) && this.includeWidgetBackgroundInExport == overlayBuildContext.includeWidgetBackgroundInExport && this.dofEnabled == overlayBuildContext.dofEnabled && this.multiSlotDofOnTop == overlayBuildContext.multiSlotDofOnTop && this.selectedSlotDof == overlayBuildContext.selectedSlotDof;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final TemplatePreviewFrame getFrame() {
        return this.frame;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIncludeWidgetBackgroundInExport() {
        return this.includeWidgetBackgroundInExport;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getMultiSlotDofOnTop() {
        return this.multiSlotDofOnTop;
    }

    public int hashCode() {
        int iHashCode = ((this.scene.hashCode() * 31) + this.frame.hashCode()) * 31;
        PackLayerAssignment packLayerAssignment = this.assignment;
        int iHashCode2 = (iHashCode + (packLayerAssignment == null ? 0 : packLayerAssignment.hashCode())) * 31;
        Bitmap bitmap = this.borderBitmap;
        int iHashCode3 = (iHashCode2 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.shadeBackground;
        return ((((((((iHashCode3 + (bitmap2 != null ? bitmap2.hashCode() : 0)) * 31) + Boolean.hashCode(this.includeWidgetBackgroundInExport)) * 31) + Boolean.hashCode(this.dofEnabled)) * 31) + Boolean.hashCode(this.multiSlotDofOnTop)) * 31) + Boolean.hashCode(this.selectedSlotDof);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final OverlayScene getScene() {
        return this.scene;
    }

    /* renamed from: j, reason: from getter */
    public final boolean getSelectedSlotDof() {
        return this.selectedSlotDof;
    }

    @Nullable
    /* renamed from: k, reason: from getter */
    public final Bitmap getShadeBackground() {
        return this.shadeBackground;
    }

    @NotNull
    public String toString() {
        return "OverlayBuildContext(scene=" + this.scene + ", frame=" + this.frame + ", assignment=" + this.assignment + ", borderBitmap=" + this.borderBitmap + ", shadeBackground=" + this.shadeBackground + ", includeWidgetBackgroundInExport=" + this.includeWidgetBackgroundInExport + ", dofEnabled=" + this.dofEnabled + ", multiSlotDofOnTop=" + this.multiSlotDofOnTop + ", selectedSlotDof=" + this.selectedSlotDof + ")";
    }

    public /* synthetic */ OverlayBuildContext(OverlayScene overlayScene, TemplatePreviewFrame templatePreviewFrame, PackLayerAssignment packLayerAssignment, Bitmap bitmap, Bitmap bitmap2, boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(overlayScene, templatePreviewFrame, packLayerAssignment, (i & 8) != 0 ? null : bitmap, (i & 16) != 0 ? null : bitmap2, (i & 32) != 0 ? false : z, (i & 64) != 0 ? true : z2, (i & 128) != 0 ? false : z3, (i & 256) != 0 ? false : z4);
    }
}
