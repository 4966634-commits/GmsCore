package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.DepthSlotMasks;
import com.oplus.aiunit.vision.PlayerPresentationShapeSpec;
import com.oplus.aiunit.vision.TextureWindowState;
import com.oplus.aiunit.vision.erm;
import com.oplus.aiunit.vision.g3n;
import com.oplus.aiunit.vision.i1n;
import com.oplus.aiunit.vision.s1n;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b*\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0001\u001aBq\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0086\u0001\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b+\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b,\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b+\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010-\u001a\u0004\b0\u0010/R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0018\u00101\u001a\u0004\b2\u0010\u001dR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b4\u0010/R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0011\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b:\u00108R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "", "Lcom/oplus/aiunit/vision/i9n;", "textureWindowState", "Lcom/oplus/aiunit/vision/hpe;", "presentationShapeSpec", "", "previewLayoutWidthPx", "previewLayoutHeightPx", "", "depthEffectEnabled", "cutoutEnabled", "", "cutoutColor", "userMaskEffectEnabled", "", "maskThreshold", "maskSoftness", "Lcom/oplus/aiunit/vision/cn5;", "slotMasks", "<init>", "(Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/hpe;IIZZLjava/lang/String;ZFFLcom/oplus/aiunit/vision/cn5;)V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "g", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/i9n;Lcom/oplus/aiunit/vision/hpe;IIZZLjava/lang/String;ZFFLcom/oplus/aiunit/vision/cn5;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "Lcom/oplus/aiunit/vision/i9n;", "f", "()Lcom/oplus/aiunit/vision/i9n;", "b", "Lcom/oplus/aiunit/vision/hpe;", "c", "()Lcom/oplus/aiunit/vision/hpe;", "I", "e", "d", "Z", "getDepthEffectEnabled", "()Z", "getCutoutEnabled", "Ljava/lang/String;", "getCutoutColor", CmcdData.STREAMING_FORMAT_HLS, "getUserMaskEffectEnabled", CmcdData.OBJECT_TYPE_INIT_SEGMENT, UserInfo.SEX_FEMALE, "getMaskThreshold", "()F", "j", "getMaskSoftness", "k", "Lcom/oplus/aiunit/vision/cn5;", "getSlotMasks", "()Lcom/oplus/aiunit/vision/cn5;", CmcdData.STREAM_TYPE_LIVE, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplatePackExportSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplatePackExportSnapshot.kt\ncom/heytap/health/watchface/business/creation/category/template/engine/apply/TemplatePackExportSnapshot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1#2:144\n*E\n"})
/* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TemplatePackExportSnapshot {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int m = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    public final TextureWindowState textureWindowState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final PlayerPresentationShapeSpec presentationShapeSpec;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int previewLayoutWidthPx;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int previewLayoutHeightPx;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean depthEffectEnabled;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean cutoutEnabled;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final String cutoutColor;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean userMaskEffectEnabled;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final float maskThreshold;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final float maskSoftness;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final DepthSlotMasks slotMasks;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h$a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/h;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.engine.apply.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TemplatePackExportSnapshot a(@NotNull TemplateImageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            return b(item);
        }

        @NotNull
        public final TemplatePackExportSnapshot b(@NotNull TemplateImageItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            boolean z = true;
            TextureWindowState textureWindowStateX = erm.x(erm.a, item, RangesKt.coerceAtLeast(item.getWidthPx(), 1), RangesKt.coerceAtLeast(item.getHeightPx(), 1), null, null, 24, null);
            Bitmap bitmapK = i1n.a.k(item);
            Bitmap bitmapM = item.isVideoSlot() ? g3n.a.m(item) : s1n.a.c(item);
            DepthSlotMasks depthSlotMasks = bitmapK != null ? new DepthSlotMasks(bitmapK, bitmapM) : null;
            PlayerPresentationShapeSpec playerPresentationShapeSpec = new PlayerPresentationShapeSpec(null, 0.0f, 3, null);
            int iCoerceAtLeast = RangesKt.coerceAtLeast(item.getWidthPx(), 1);
            int iCoerceAtLeast2 = RangesKt.coerceAtLeast(item.getHeightPx(), 1);
            boolean dofEnabled = item.getDofEnabled();
            boolean cutoutEnabled = item.getCutoutEnabled();
            String bgColor = item.getBgColor();
            if (bitmapK == null && bitmapM == null) {
                z = false;
            }
            return new TemplatePackExportSnapshot(textureWindowStateX, playerPresentationShapeSpec, iCoerceAtLeast, iCoerceAtLeast2, dofEnabled, cutoutEnabled, bgColor, z, 0.0f, 0.0f, depthSlotMasks, 768, null);
        }

        public Companion() {
        }
    }

    public TemplatePackExportSnapshot(@Nullable TextureWindowState textureWindowState, @Nullable PlayerPresentationShapeSpec playerPresentationShapeSpec, int i, int i2, boolean z, boolean z2, @Nullable String str, boolean z3, float f, float f2, @Nullable DepthSlotMasks depthSlotMasks) {
        this.textureWindowState = textureWindowState;
        this.presentationShapeSpec = playerPresentationShapeSpec;
        this.previewLayoutWidthPx = i;
        this.previewLayoutHeightPx = i2;
        this.depthEffectEnabled = z;
        this.cutoutEnabled = z2;
        this.cutoutColor = str;
        this.userMaskEffectEnabled = z3;
        this.maskThreshold = f;
        this.maskSoftness = f2;
        this.slotMasks = depthSlotMasks;
    }

    public static /* synthetic */ TemplatePackExportSnapshot b(TemplatePackExportSnapshot templatePackExportSnapshot, TextureWindowState textureWindowState, PlayerPresentationShapeSpec playerPresentationShapeSpec, int i, int i2, boolean z, boolean z2, String str, boolean z3, float f, float f2, DepthSlotMasks depthSlotMasks, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            textureWindowState = templatePackExportSnapshot.textureWindowState;
        }
        if ((i3 & 2) != 0) {
            playerPresentationShapeSpec = templatePackExportSnapshot.presentationShapeSpec;
        }
        if ((i3 & 4) != 0) {
            i = templatePackExportSnapshot.previewLayoutWidthPx;
        }
        if ((i3 & 8) != 0) {
            i2 = templatePackExportSnapshot.previewLayoutHeightPx;
        }
        if ((i3 & 16) != 0) {
            z = templatePackExportSnapshot.depthEffectEnabled;
        }
        if ((i3 & 32) != 0) {
            z2 = templatePackExportSnapshot.cutoutEnabled;
        }
        if ((i3 & 64) != 0) {
            str = templatePackExportSnapshot.cutoutColor;
        }
        if ((i3 & 128) != 0) {
            z3 = templatePackExportSnapshot.userMaskEffectEnabled;
        }
        if ((i3 & 256) != 0) {
            f = templatePackExportSnapshot.maskThreshold;
        }
        if ((i3 & 512) != 0) {
            f2 = templatePackExportSnapshot.maskSoftness;
        }
        if ((i3 & 1024) != 0) {
            depthSlotMasks = templatePackExportSnapshot.slotMasks;
        }
        float f3 = f2;
        DepthSlotMasks depthSlotMasks2 = depthSlotMasks;
        boolean z4 = z3;
        float f4 = f;
        boolean z5 = z2;
        String str2 = str;
        boolean z6 = z;
        int i4 = i;
        return templatePackExportSnapshot.a(textureWindowState, playerPresentationShapeSpec, i4, i2, z6, z5, str2, z4, f4, f3, depthSlotMasks2);
    }

    @NotNull
    public final TemplatePackExportSnapshot a(@Nullable TextureWindowState textureWindowState, @Nullable PlayerPresentationShapeSpec presentationShapeSpec, int previewLayoutWidthPx, int previewLayoutHeightPx, boolean depthEffectEnabled, boolean cutoutEnabled, @Nullable String cutoutColor, boolean userMaskEffectEnabled, float maskThreshold, float maskSoftness, @Nullable DepthSlotMasks slotMasks) {
        return new TemplatePackExportSnapshot(textureWindowState, presentationShapeSpec, previewLayoutWidthPx, previewLayoutHeightPx, depthEffectEnabled, cutoutEnabled, cutoutColor, userMaskEffectEnabled, maskThreshold, maskSoftness, slotMasks);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final PlayerPresentationShapeSpec getPresentationShapeSpec() {
        return this.presentationShapeSpec;
    }

    /* renamed from: d, reason: from getter */
    public final int getPreviewLayoutHeightPx() {
        return this.previewLayoutHeightPx;
    }

    /* renamed from: e, reason: from getter */
    public final int getPreviewLayoutWidthPx() {
        return this.previewLayoutWidthPx;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplatePackExportSnapshot)) {
            return false;
        }
        TemplatePackExportSnapshot templatePackExportSnapshot = (TemplatePackExportSnapshot) other;
        return Intrinsics.areEqual(this.textureWindowState, templatePackExportSnapshot.textureWindowState) && Intrinsics.areEqual(this.presentationShapeSpec, templatePackExportSnapshot.presentationShapeSpec) && this.previewLayoutWidthPx == templatePackExportSnapshot.previewLayoutWidthPx && this.previewLayoutHeightPx == templatePackExportSnapshot.previewLayoutHeightPx && this.depthEffectEnabled == templatePackExportSnapshot.depthEffectEnabled && this.cutoutEnabled == templatePackExportSnapshot.cutoutEnabled && Intrinsics.areEqual(this.cutoutColor, templatePackExportSnapshot.cutoutColor) && this.userMaskEffectEnabled == templatePackExportSnapshot.userMaskEffectEnabled && Float.compare(this.maskThreshold, templatePackExportSnapshot.maskThreshold) == 0 && Float.compare(this.maskSoftness, templatePackExportSnapshot.maskSoftness) == 0 && Intrinsics.areEqual(this.slotMasks, templatePackExportSnapshot.slotMasks);
    }

    @Nullable
    /* renamed from: f, reason: from getter */
    public final TextureWindowState getTextureWindowState() {
        return this.textureWindowState;
    }

    @NotNull
    public final TemplatePackExportSnapshot g(@NotNull TemplateImageItem item) {
        TextureWindowState textureWindowState;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean zS = b.a.s(item, item.isVideoSlot());
        TemplatePackExportSnapshot templatePackExportSnapshotB = INSTANCE.b(item);
        if (zS) {
            return b(this, templatePackExportSnapshotB.textureWindowState, null, 0, 0, false, item.getCutoutEnabled(), item.getBgColor(), true, 0.0f, 0.0f, templatePackExportSnapshotB.slotMasks, 798, null);
        }
        TextureWindowState textureWindowState2 = this.textureWindowState;
        return b(this, ((textureWindowState2 == null || erm.a.h(textureWindowState2)) && (textureWindowState = templatePackExportSnapshotB.textureWindowState) != null) ? textureWindowState : textureWindowState2, null, 0, 0, false, false, null, false, 0.0f, 0.0f, null, 862, null);
    }

    public int hashCode() {
        TextureWindowState textureWindowState = this.textureWindowState;
        int iHashCode = (textureWindowState == null ? 0 : textureWindowState.hashCode()) * 31;
        PlayerPresentationShapeSpec playerPresentationShapeSpec = this.presentationShapeSpec;
        int iHashCode2 = (((((((((iHashCode + (playerPresentationShapeSpec == null ? 0 : playerPresentationShapeSpec.hashCode())) * 31) + Integer.hashCode(this.previewLayoutWidthPx)) * 31) + Integer.hashCode(this.previewLayoutHeightPx)) * 31) + Boolean.hashCode(this.depthEffectEnabled)) * 31) + Boolean.hashCode(this.cutoutEnabled)) * 31;
        String str = this.cutoutColor;
        int iHashCode3 = (((((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.userMaskEffectEnabled)) * 31) + Float.hashCode(this.maskThreshold)) * 31) + Float.hashCode(this.maskSoftness)) * 31;
        DepthSlotMasks depthSlotMasks = this.slotMasks;
        return iHashCode3 + (depthSlotMasks != null ? depthSlotMasks.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TemplatePackExportSnapshot(textureWindowState=" + this.textureWindowState + ", presentationShapeSpec=" + this.presentationShapeSpec + ", previewLayoutWidthPx=" + this.previewLayoutWidthPx + ", previewLayoutHeightPx=" + this.previewLayoutHeightPx + ", depthEffectEnabled=" + this.depthEffectEnabled + ", cutoutEnabled=" + this.cutoutEnabled + ", cutoutColor=" + this.cutoutColor + ", userMaskEffectEnabled=" + this.userMaskEffectEnabled + ", maskThreshold=" + this.maskThreshold + ", maskSoftness=" + this.maskSoftness + ", slotMasks=" + this.slotMasks + ")";
    }

    public /* synthetic */ TemplatePackExportSnapshot(TextureWindowState textureWindowState, PlayerPresentationShapeSpec playerPresentationShapeSpec, int i, int i2, boolean z, boolean z2, String str, boolean z3, float f, float f2, DepthSlotMasks depthSlotMasks, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(textureWindowState, playerPresentationShapeSpec, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, z, z2, str, z3, (i3 & 256) != 0 ? 0.5f : f, (i3 & 512) != 0 ? 0.08f : f2, (i3 & 1024) != 0 ? null : depthSlotMasks);
    }
}
