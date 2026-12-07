package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpComposition;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a;\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a1\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a?\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00112\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "", "maskChanged", "pathChanged", "frameSelectionActive", "mediaTypeChanged", "Lcom/oplus/aiunit/vision/oqo;", "c", "(Lcom/oplus/aiunit/vision/azm;ZZZZ)Lcom/oplus/aiunit/vision/oqo;", "e", "(Lcom/oplus/aiunit/vision/azm;Z)Lcom/oplus/aiunit/vision/oqo;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZZ)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "Lkotlin/Pair;", "existing", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/Pair;ZZ)Lkotlin/Pair;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class pqo {
    @NotNull
    public static final Pair<Boolean, Boolean> a(@Nullable Pair<Boolean, Boolean> pair, boolean z, boolean z2) {
        if (pair == null) {
            return TuplesKt.to(Boolean.valueOf(z), Boolean.valueOf(z2));
        }
        boolean z3 = true;
        Boolean boolValueOf = Boolean.valueOf(pair.getFirst().booleanValue() || z);
        if (!pair.getSecond().booleanValue() && !z2) {
            z3 = false;
        }
        return TuplesKt.to(boolValueOf, Boolean.valueOf(z3));
    }

    public static final VpBindMode b(TemplateImageItem templateImageItem, boolean z, boolean z2, boolean z3) {
        return templateImageItem == null ? VpBindMode.BAKED_PATH : templateImageItem.isVideoSlot() ? sqo.a.c(templateImageItem, z, z2, z3) : qqo.a.a(templateImageItem, z, z2, z3);
    }

    @Nullable
    public static final VpRefreshPlan c(@Nullable TemplatePreviewFrame templatePreviewFrame, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = z2 || z4;
        if (templatePreviewFrame == null) {
            return null;
        }
        if (!z && !z5) {
            return null;
        }
        if (z3 && z5 && !z && !z4) {
            return new VpRefreshPlan(templatePreviewFrame.getIsMultiImage() ? VpComposition.MULTI_OVERLAY : VpComposition.SLOT_MAIN, VpBindMode.BAKED_PATH, true, true, z, z5);
        }
        if (templatePreviewFrame.getIsMultiImage()) {
            return new VpRefreshPlan(VpComposition.MULTI_OVERLAY, VpBindMode.BAKED_PATH, true, false, z, z5);
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) templatePreviewFrame.e());
        VpBindMode vpBindModeB = b(templateImageItem, z, z2 || z4, z3);
        VpBindMode vpBindModeA = sqo.a.a(templateImageItem, z4);
        VpBindMode vpBindMode = vpBindModeA == null ? vpBindModeB : vpBindModeA;
        return new VpRefreshPlan(VpComposition.SLOT_MAIN, vpBindMode, true, z5 && !z4 && z3 && vpBindMode == VpBindMode.LIVE_MASK, z, z5);
    }

    public static /* synthetic */ VpRefreshPlan d(TemplatePreviewFrame templatePreviewFrame, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
        if ((i & 16) != 0) {
            z4 = false;
        }
        return c(templatePreviewFrame, z, z2, z3, z4);
    }

    @Nullable
    public static final VpRefreshPlan e(@Nullable TemplatePreviewFrame templatePreviewFrame, boolean z) {
        if (templatePreviewFrame == null) {
            return null;
        }
        if (templatePreviewFrame.getIsMultiImage()) {
            return new VpRefreshPlan(VpComposition.MULTI_OVERLAY, VpBindMode.BAKED_PATH, true, false, false, false, 48, null);
        }
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) templatePreviewFrame.e());
        return new VpRefreshPlan(VpComposition.SLOT_MAIN, (templateImageItem == null || !templateImageItem.isVideoSlot()) ? qqo.a.a(templateImageItem, false, false, z) : sqo.a.b(templateImageItem, z), true, false, z && templateImageItem != null && templateImageItem.isVideoSlot(), false);
    }
}
