package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001aG\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/bp5;", "result", "Lcom/oplus/aiunit/vision/phj;", "transform", "", "screenW", "screenH", "", "cutoutEnabled", "", "bgColor", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/bp5;Lcom/oplus/aiunit/vision/phj;IILjava/lang/Boolean;Ljava/lang/String;)Lcom/oplus/aiunit/vision/bp5;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ghj {
    @NotNull
    public static final DetectResult a(@NotNull DetectResult result, @NotNull SmartTransform transform, int i, int i2, @Nullable Boolean bool, @Nullable String str) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(transform, "transform");
        TemplateImageItem templateItem = result.getTemplateItem();
        return DetectResult.b(result, null, null, null, TemplateImageItem.copy$default(templateItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, bool != null ? bool.booleanValue() : templateItem.getCutoutEnabled(), transform.getScale(), transform.getOffsetX(), transform.getOffsetY(), i, i2, str == null ? templateItem.getBgColor() : str, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -509, 3, null), null, null, null, 0, 0, null, null, null, 4087, null);
    }

    public static /* synthetic */ DetectResult b(DetectResult detectResult, SmartTransform smartTransform, int i, int i2, Boolean bool, String str, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            bool = null;
        }
        if ((i3 & 32) != 0) {
            str = null;
        }
        return a(detectResult, smartTransform, i, i2, bool, str);
    }
}
