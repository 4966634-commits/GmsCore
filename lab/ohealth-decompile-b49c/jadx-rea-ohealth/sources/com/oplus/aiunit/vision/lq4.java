package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.devicemanager.processor.bean.DeviceNameRsp;
import com.heytap.health.network.core.BaseResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J,\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u0007\u0010\bJ \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\b\b\u0001\u0010\n\u001a\u00020\tH§@¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/lq4;", "", "", "", "param", "Lcom/heytap/health/network/core/BaseResponse;", "Lcom/heytap/health/devicemanager/processor/bean/DeviceNameRsp;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/n06;", Constants.EXTRA_PARAMS, "Lcom/oplus/aiunit/vision/o06;", "b", "(Lcom/oplus/aiunit/vision/n06;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface lq4 {
    @x1e("v1/c2s/common/querySportDeviceInfo")
    @Nullable
    Object a(@gy1 @NotNull Map<String, String> map, @NotNull Continuation<? super BaseResponse<DeviceNameRsp>> continuation);

    @x1e("v1/c2s/device/new/queryDeviceModelDetail")
    @Nullable
    Object b(@gy1 @NotNull n06 n06Var, @NotNull Continuation<? super BaseResponse<o06>> continuation);
}
