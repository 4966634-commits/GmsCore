package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ=\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/wgo;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "", "maskPath", "fusedPath", "Lcom/oplus/aiunit/vision/s98;", "fusionMode", "videoContentKey", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/s98;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/ic4;", "crop", "", "previewW", "previewH", "", "dofEnabled", "c", "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/oplus/aiunit/vision/ic4;IIZ)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class wgo {

    @NotNull
    public static final wgo a = new wgo();

    @NotNull
    public final TemplateImageItem a(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return e3n.a(item);
    }

    @NotNull
    public final TemplateImageItem b(@NotNull TemplateImageItem item, @NotNull String maskPath, @Nullable String fusedPath, @NotNull s98 fusionMode, @Nullable String videoContentKey) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(maskPath, "maskPath");
        Intrinsics.checkNotNullParameter(fusionMode, "fusionMode");
        TemplateImageItem templateImageItemP = e3n.p(item, maskPath);
        if (fusedPath != null && !StringsKt.isBlank(fusedPath)) {
            templateImageItemP = e3n.o(templateImageItemP, fusedPath, fusionMode);
        }
        return TemplateImageItem.copy$default(templateImageItemP, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, videoContentKey == null ? item.getVideoContentKey() : videoContentKey, false, false, null, null, null, null, null, null, -1, -33554433, 3, null);
    }

    @NotNull
    public final TemplateImageItem c(@NotNull Context context, @NotNull TemplateImageItem item, @NotNull ic4 crop, int previewW, int previewH, boolean dofEnabled) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(crop, "crop");
        Triple<Float, Float, Float> tripleL = erm.a.l(context, item, crop, previewW, previewH, dofEnabled);
        TextureWindowState textureWindowStateA = jc4.a(crop);
        TemplateImageItem templateImageItemWithPersistedCropRegion = item.withPersistedCropRegion(crop);
        if (tripleL == null) {
            yr6.a.c("VideoEditTemplatePatches", "withTransformFromCrop content* miss widgetId=" + item.getWidgetId() + " crop=" + crop + " view=" + previewW + "x" + previewH);
        }
        return TemplateImageItem.copy$default(templateImageItemWithPersistedCropRegion, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, tripleL != null ? tripleL.getFirst().floatValue() : item.getContentScale(), tripleL != null ? tripleL.getSecond().floatValue() : item.getContentTranslateX(), tripleL != null ? tripleL.getThird().floatValue() : item.getContentTranslateY(), previewW, previewH, null, null, null, false, null, null, 0L, null, null, null, null, null, null, textureWindowStateA.getVisibleWidth(), textureWindowStateA.getVisibleHeight(), textureWindowStateA.getPanX(), textureWindowStateA.getPanY(), null, false, false, null, null, null, null, null, null, -1, -31457529, 3, null);
    }
}
