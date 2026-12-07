package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/aiunit/vision/a0a;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "item", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Landroid/graphics/Bitmap;", "Lcom/oplus/aiunit/vision/v9b;", "b", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;)Lcom/oplus/aiunit/vision/v9b;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nImageBgMaskRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageBgMaskRepository.kt\ncom/heytap/health/watchface/business/creation/category/template/editor/image/repository/ImageBgMaskRepository\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
/* loaded from: classes2.dex */
public final class a0a {
    @Nullable
    public final Bitmap a(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Bitmap bgMask = item.getBgMask();
        if (bgMask != null && !bgMask.isRecycled()) {
            return bgMask;
        }
        String bgMaskPath = item.getBgMaskPath();
        Bitmap bitmapB = null;
        if (bgMaskPath != null) {
            if (StringsKt.isBlank(bgMaskPath)) {
                bgMaskPath = null;
            }
            if (bgMaskPath != null && (bitmapB = ln1.b(bgMaskPath)) == null) {
                yr6.a.c("ImageBgMaskRepository", "decodeBgMask decode fail widgetId=" + item.getWidgetId() + " path=" + bgMaskPath);
            }
        }
        return bitmapB;
    }

    @Nullable
    public final MaskOpaqueBounds b(@NotNull TemplateImageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Bitmap bitmapA = a(item);
        if (bitmapA != null) {
            return y9b.a.a(bitmapA);
        }
        return null;
    }
}
