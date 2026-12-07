package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.OverlayRole;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTopOverlayData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\bJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\b¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/ajn;", "", "<init>", "()V", "Lcom/heytap/health/watchface/business/creation/category/template/preview/k;", "overlay", "", "e", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/k;)Z", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "d", "c", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class ajn {

    @NotNull
    public static final ajn a = new ajn();

    public final boolean a(@NotNull TemplateTopOverlayData overlay) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        return StringsKt.equals(overlay.getSlotId(), "bottom", true);
    }

    public final boolean b(@NotNull TemplateTopOverlayData overlay) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        return f(overlay) && a(overlay);
    }

    public final boolean c(@NotNull TemplateTopOverlayData overlay) {
        String text;
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        return (f(overlay) || (text = overlay.getText()) == null || StringsKt.isBlank(text)) ? false : true;
    }

    public final boolean d(@NotNull TemplateTopOverlayData overlay) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        return f(overlay) && !b(overlay);
    }

    public final boolean e(@NotNull TemplateTopOverlayData overlay) {
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        return overlay.getOverlayRole() == OverlayRole.WIDGET_BG;
    }

    public final boolean f(@NotNull TemplateTopOverlayData overlay) {
        String imagePath;
        Intrinsics.checkNotNullParameter(overlay, "overlay");
        return (e(overlay) || (imagePath = overlay.getImagePath()) == null || StringsKt.isBlank(imagePath)) ? false : true;
    }
}
