package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.editor.MediaEditKind;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/editor/MediaEditKind;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class hob {
    @NotNull
    public static final MediaEditKind a(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        return templateImageItem.isVideoSlot() ? MediaEditKind.VIDEO : MediaEditKind.IMAGE;
    }
}
