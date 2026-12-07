package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.business.creation.category.template.preview.session.VpBindMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/lqo;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/oqo;", "existing", "incoming", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/oqo;Lcom/oplus/aiunit/vision/oqo;)Lcom/oplus/aiunit/vision/oqo;", "pending", "Lkotlin/Pair;", "", "b", "(Lcom/oplus/aiunit/vision/oqo;Lcom/oplus/aiunit/vision/oqo;)Lkotlin/Pair;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class lqo {

    @NotNull
    public static final lqo a = new lqo();

    @NotNull
    public final VpRefreshPlan a(@Nullable VpRefreshPlan existing, @NotNull VpRefreshPlan incoming) {
        Intrinsics.checkNotNullParameter(incoming, "incoming");
        VpBindMode mode = existing != null ? existing.getMode() : null;
        VpBindMode vpBindMode = VpBindMode.LIVE_MASK;
        if (mode != vpBindMode || incoming.getMode() == vpBindMode) {
            return incoming;
        }
        return VpRefreshPlan.b(existing, null, null, existing.getTrackChanged() || incoming.getTrackChanged(), false, existing.getMaskRevisionChanged() || incoming.getMaskRevisionChanged(), existing.getPathRevisionChanged() || incoming.getPathRevisionChanged(), 11, null);
    }

    @NotNull
    public final Pair<VpRefreshPlan, Boolean> b(@Nullable VpRefreshPlan pending, @NotNull VpRefreshPlan incoming) {
        Intrinsics.checkNotNullParameter(incoming, "incoming");
        VpRefreshPlan vpRefreshPlanA = a(pending, incoming);
        VpBindMode mode = pending != null ? pending.getMode() : null;
        VpBindMode vpBindMode = VpBindMode.LIVE_MASK;
        return TuplesKt.to(vpRefreshPlanA, Boolean.valueOf(mode == vpBindMode && incoming.getMode() != vpBindMode && vpRefreshPlanA.getMode() == vpBindMode));
    }
}
