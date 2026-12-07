package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/nqo;", "", "<init>", "()V", "", "frameSelectionActive", "isLiveMaskBind", "Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "planMode", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZZLcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "b", "(ZZ)Lcom/heytap/health/watchface/business/creation/category/template/preview/session/VpBindMode;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class nqo {

    @NotNull
    public static final nqo a = new nqo();

    @NotNull
    public final VpBindMode a(boolean frameSelectionActive, boolean isLiveMaskBind, @Nullable VpBindMode planMode) {
        if (!frameSelectionActive && !isLiveMaskBind) {
            return planMode == null ? VpBindMode.BAKED_PATH : planMode;
        }
        return VpBindMode.LIVE_MASK;
    }

    @NotNull
    public final VpBindMode b(boolean isLiveMaskBind, boolean frameSelectionActive) {
        if (!isLiveMaskBind && !frameSelectionActive) {
            return VpBindMode.BAKED_PATH;
        }
        return VpBindMode.LIVE_MASK;
    }
}
