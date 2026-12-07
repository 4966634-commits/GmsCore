package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/azm;", "previous", "current", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/azm;Lcom/oplus/aiunit/vision/azm;)Z", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ry1 {
    public static final boolean a(@NotNull TemplatePreviewFrame previous, @NotNull TemplatePreviewFrame current) {
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(current, "current");
        TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) previous.e());
        Bitmap border = templateImageItem != null ? templateImageItem.getBorder() : null;
        TemplateImageItem templateImageItem2 = (TemplateImageItem) CollectionsKt.firstOrNull((List) current.e());
        return border != (templateImageItem2 != null ? templateImageItem2.getBorder() : null);
    }
}
