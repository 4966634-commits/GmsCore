package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.device.data.api.ECGActivationPicUrlResponse;
import com.heytap.health.network.core.BaseResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J.\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H§@¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/jn6;", "", "", "", "", Constants.EXTRA_PARAMS, "Lcom/heytap/health/network/core/BaseResponse;", "Lcom/heytap/device/data/api/ECGActivationPicUrlResponse;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface jn6 {
    @x1e("v1/c2s/switch/querySwitchStatus")
    @Nullable
    Object a(@gy1 @NotNull Map<String, Integer> map, @NotNull Continuation<? super BaseResponse<ECGActivationPicUrlResponse>> continuation);
}
