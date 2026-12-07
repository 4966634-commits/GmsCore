package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.d;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.overlay.OverlayScene;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.OverlayExportBundle;
import com.oplus.aiunit.vision.PackLayerAssignment;
import com.oplus.aiunit.vision.pyd;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jk\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/l;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;", "overlayBundle", "", "hostWidth", "hostHeight", "Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;", "scene", "", "depthEffectEnabled", "Landroid/graphics/Bitmap;", "borderBitmap", "Lcom/oplus/aiunit/vision/q3e;", "assignment", "", "images", "Lcom/oplus/aiunit/vision/uyd;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;Lcom/heytap/health/watchface/business/creation/category/template/engine/apply/d$a;IILcom/heytap/health/watchface/business/creation/category/template/engine/apply/overlay/OverlayScene;ZLandroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/q3e;Ljava/util/List;)Lcom/oplus/aiunit/vision/uyd;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class l {

    @NotNull
    public static final l a = new l();

    @NotNull
    public final OverlayExportBundle a(@NotNull Context context, @NotNull TemplateImageItem item, @Nullable d.SlotOverlayBundle overlayBundle, int hostWidth, int hostHeight, @NotNull OverlayScene scene, boolean depthEffectEnabled, @Nullable Bitmap borderBitmap, @NotNull PackLayerAssignment assignment, @NotNull List<TemplateImageItem> images) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(assignment, "assignment");
        Intrinsics.checkNotNullParameter(images, "images");
        return pyd.k(pyd.a, context, overlayBundle, hostWidth, hostHeight, scene, depthEffectEnabled, borderBitmap, assignment, item.getWidgetId(), null, images, 512, null);
    }
}
