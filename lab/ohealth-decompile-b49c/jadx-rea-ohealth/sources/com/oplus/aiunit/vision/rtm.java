package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateSlotMediaType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "d", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/Bitmap;", "c", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Landroid/graphics/Bitmap;", "", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Z", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateImageItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateImageItem.kt\ncom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItemKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,447:1\n1#2:448\n*E\n"})
/* loaded from: classes2.dex */
public final class rtm {
    @NotNull
    public static final TemplateImageItem a(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        return templateImageItem.isCoop() ? TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, false, 0.0f, 0.0f, 0.0f, 0, 0, null, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -4161, -1, 3, null) : templateImageItem;
    }

    public static final boolean b(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        return templateImageItem.getMediaType() == TemplateSlotMediaType.LIVEPHOTO;
    }

    @Nullable
    public static final Bitmap c(@NotNull TemplateImageItem templateImageItem) {
        Bitmap dofBitmap;
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        if (!templateImageItem.getStrokeParams().getEnabled()) {
            if ((!templateImageItem.getDofEnabled() && !templateImageItem.getCutoutEnabled()) || (dofBitmap = templateImageItem.getDofBitmap()) == null || dofBitmap.isRecycled()) {
                return null;
            }
            return dofBitmap;
        }
        Bitmap borderDofBitmap = templateImageItem.getBorderDofBitmap();
        if (borderDofBitmap != null) {
            if (borderDofBitmap.isRecycled()) {
                borderDofBitmap = null;
            }
            if (borderDofBitmap != null) {
                return borderDofBitmap;
            }
        }
        Bitmap dofBitmap2 = templateImageItem.getDofBitmap();
        if (dofBitmap2 == null || dofBitmap2.isRecycled()) {
            return null;
        }
        return dofBitmap2;
    }

    @NotNull
    public static final TemplateImageItem d(@NotNull TemplateImageItem templateImageItem) {
        Intrinsics.checkNotNullParameter(templateImageItem, "<this>");
        return (templateImageItem.isCoop() && templateImageItem.isVideoType() && (!templateImageItem.getCutoutEnabled() || !Intrinsics.areEqual(templateImageItem.getBgColor(), TemplateImageItem.COOP_VIDEO_TRANSPARENT_BG))) ? TemplateImageItem.copy$default(templateImageItem, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, false, null, null, false, false, false, false, null, false, false, true, 0.0f, 0.0f, 0.0f, 0, 0, TemplateImageItem.COOP_VIDEO_TRANSPARENT_BG, null, null, false, null, null, 0L, null, null, null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, null, false, false, null, null, null, null, null, null, -1, -261, 3, null) : templateImageItem;
    }
}
