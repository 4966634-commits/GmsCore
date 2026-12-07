package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemActionPolicy;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemResourceResp;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.ResourceSource;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;", "resp", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemActionPolicy;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemResourceResp;)Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemActionPolicy;", "watchface_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class apg {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResourceSource.values().length];
            try {
                iArr[ResourceSource.CREATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResourceSource.STORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final RedeemActionPolicy a(@NotNull RedeemResourceResp resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        int i = a.$EnumSwitchMapping$0[resp.getResourceSource().ordinal()];
        if (i == 1) {
            return RedeemActionPolicy.APPLY_AND_EDIT;
        }
        if (i == 2) {
            return RedeemActionPolicy.APPLY_ONLY;
        }
        throw new NoWhenBranchMatchedException();
    }
}
