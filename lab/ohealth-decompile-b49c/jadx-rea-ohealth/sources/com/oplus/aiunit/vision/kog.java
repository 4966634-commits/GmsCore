package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemError;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/kog;", "", "<init>", "()V", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;", StravaActivity.ERROR, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemError;)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class kog {

    @NotNull
    public static final kog a = new kog();

    public final int a(@NotNull RedeemError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (error instanceof RedeemError.Incompatible) {
            return 0;
        }
        return (Intrinsics.areEqual(error, RedeemError.Expired.INSTANCE) || Intrinsics.areEqual(error, RedeemError.Paused.INSTANCE) || (error instanceof RedeemError.Offline) || Intrinsics.areEqual(error, RedeemError.Unavailable.INSTANCE) || Intrinsics.areEqual(error, RedeemError.NotFound.INSTANCE)) ? 1 : 2;
    }
}
