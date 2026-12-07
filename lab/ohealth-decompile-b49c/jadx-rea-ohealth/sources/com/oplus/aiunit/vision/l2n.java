package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.PictureLayoutOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/ten;", "style", "Lcom/oplus/aiunit/vision/uen;", "b", "(Lcom/oplus/aiunit/vision/ten;)Lcom/oplus/aiunit/vision/uen;", "Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/ten;)Lcom/heytap/health/watchface/business/creation/category/template/engine/parser/TemplateRect;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class l2n {
    @Nullable
    public static final TemplateRect a(@NotNull TimeStyleChoice style) {
        TemplateRect rect;
        Intrinsics.checkNotNullParameter(style, "style");
        TemplateRect rect2 = style.getRect();
        if (rect2 == null) {
            return null;
        }
        PictureLayoutOption pictureLayout = style.getPictureLayout();
        return (pictureLayout == null || (rect = pictureLayout.getRect()) == null) ? rect2 : rect;
    }

    @Nullable
    public static final TimeStyleLayoutRects b(@NotNull TimeStyleChoice style) {
        Intrinsics.checkNotNullParameter(style, "style");
        TemplateRect rect = style.getRect();
        if (rect == null) {
            return null;
        }
        PictureLayoutOption pictureLayout = style.getPictureLayout();
        TemplateRect rect2 = pictureLayout != null ? pictureLayout.getRect() : null;
        return new TimeStyleLayoutRects(rect, rect2 != null ? new TemplateRect(rect.getX() + rect2.getX(), rect.getY() + rect2.getY(), rect2.getW(), rect2.getH()) : rect);
    }
}
