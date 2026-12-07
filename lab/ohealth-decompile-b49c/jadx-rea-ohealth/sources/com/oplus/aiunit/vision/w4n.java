package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "", "", "widgetSlotIds", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;Ljava/util/Set;)Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class w4n {
    @NotNull
    public static final TemplateTopOverlayData a(@NotNull TemplateTopOverlayData templateTopOverlayData, @NotNull Set<String> widgetSlotIds) {
        Intrinsics.checkNotNullParameter(templateTopOverlayData, "<this>");
        Intrinsics.checkNotNullParameter(widgetSlotIds, "widgetSlotIds");
        String text = templateTopOverlayData.getText();
        if (text == null || StringsKt.isBlank(text)) {
            return templateTopOverlayData;
        }
        String imagePath = templateTopOverlayData.getImagePath();
        return ((imagePath == null || StringsKt.isBlank(imagePath)) && widgetSlotIds.contains(templateTopOverlayData.getSlotId())) ? TemplateTopOverlayData.b(templateTopOverlayData, null, null, null, null, null, null, Float.valueOf(32.0f), null, null, SysFontMode.SYS_OPPO_SANS_MEDIUM, null, null, null, null, null, null, null, null, null, false, null, null, 4193343, null) : templateTopOverlayData;
    }
}
