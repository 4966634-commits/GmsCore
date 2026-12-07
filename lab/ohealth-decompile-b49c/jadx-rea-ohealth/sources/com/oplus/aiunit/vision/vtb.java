package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.menstrual_period.net.SwitchUserResult;
import com.heytap.health.network.core.BaseResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J.\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0007\u0010\bJ.\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\t\u0010\b¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/vtb;", "", "", "", Constants.EXTRA_PARAMS, "Lcom/heytap/health/network/core/BaseResponse;", "Lcom/heytap/health/menstrual_period/net/SwitchUserResult;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface vtb {
    @x1e("v1/c2s/switch/queryUserSetting")
    @Nullable
    Object a(@gy1 @NotNull Map<String, String> map, @NotNull Continuation<? super BaseResponse<SwitchUserResult>> continuation);

    @x1e("v1/c2s/switch/syncUserSetting")
    @Nullable
    Object b(@gy1 @NotNull Map<String, String> map, @NotNull Continuation<? super BaseResponse<Object>> continuation);
}
