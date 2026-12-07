package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/myd;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "hasSticker", "isMulti", "isLinkage", "Lcom/oplus/aiunit/vision/q3e;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;ZZZ)Lcom/oplus/aiunit/vision/q3e;", "Lcom/oplus/aiunit/vision/azm;", TypedValues.AttributesType.S_FRAME, "c", "(Lcom/oplus/aiunit/vision/azm;)Lcom/oplus/aiunit/vision/q3e;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class myd {

    @NotNull
    public static final myd a = new myd();

    public static /* synthetic */ PackLayerAssignment b(myd mydVar, TemplateImageItem templateImageItem, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 8) != 0) {
            z3 = false;
        }
        return mydVar.a(templateImageItem, z, z2, z3);
    }

    @Nullable
    public final PackLayerAssignment a(@Nullable TemplateImageItem item, boolean hasSticker, boolean isMulti, boolean isLinkage) {
        if (item == null) {
            return null;
        }
        return r3e.a.h(item, hasSticker, isMulti, isLinkage || item.isLinkage());
    }

    @Nullable
    public final PackLayerAssignment c(@NotNull TemplatePreviewFrame frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) frame.e());
        boolean z = false;
        boolean z2 = frame.getSticker() != null;
        boolean isMultiImage = frame.getIsMultiImage();
        if (templateImageItem != null && templateImageItem.isLinkage()) {
            z = true;
        }
        return a(templateImageItem, z2, isMultiImage, z);
    }
}
