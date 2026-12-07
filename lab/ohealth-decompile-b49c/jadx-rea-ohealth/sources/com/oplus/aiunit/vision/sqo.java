package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/sqo;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "maskChanged", "pathChanged", "frameSelectionActive", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZZ)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Z)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "mediaTypeChanged", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class sqo {

    @NotNull
    public static final sqo a = new sqo();

    @Nullable
    public final VpBindMode a(@Nullable TemplateImageItem item, boolean mediaTypeChanged) {
        if (mediaTypeChanged && item != null && item.isVideoSlot()) {
            return VpBindMode.LIVE_MASK;
        }
        return null;
    }

    @NotNull
    public final VpBindMode b(@Nullable TemplateImageItem item, boolean frameSelectionActive) {
        return (!frameSelectionActive || item == null) ? (item == null || !item.isVideoSlot() || com.heytap.health.watchface.business.creation.category.template.preview.h.a.b(item)) ? c(item, false, false, frameSelectionActive) : VpBindMode.LIVE_MASK : VpBindMode.LIVE_MASK;
    }

    @NotNull
    public final VpBindMode c(@Nullable TemplateImageItem item, boolean maskChanged, boolean pathChanged, boolean frameSelectionActive) {
        String sourceUri;
        if (item == null) {
            return VpBindMode.BAKED_PATH;
        }
        if (frameSelectionActive) {
            return VpBindMode.LIVE_MASK;
        }
        com.heytap.health.watchface.business.creation.category.template.preview.h hVar = com.heytap.health.watchface.business.creation.category.template.preview.h.a;
        boolean zA = hVar.a(item);
        return (pathChanged && zA && item.isVideoSlot() && (sourceUri = item.getSourceUri()) != null && !StringsKt.isBlank(sourceUri)) ? stm.a.g(item) ? VpBindMode.BAKED_PATH : VpBindMode.LIVE_MASK : (pathChanged && zA) ? VpBindMode.BAKED_PATH : (!maskChanged || pathChanged) ? (!item.isVideoSlot() || hVar.b(item)) ? VpBindMode.BAKED_PATH : VpBindMode.LIVE_MASK : VpBindMode.LIVE_MASK;
    }
}
