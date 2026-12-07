package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.device.data.api.AGPSFileRequest;
import com.heytap.device.data.api.AGPSFileResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/t0;", "", "Lcom/heytap/device/data/api/AGPSFileRequest;", "request", "Lcom/heytap/device/data/api/AGPSFileResponse;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/device/data/api/AGPSFileRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface t0 {
    @x1e("v1/c2s/ephemeris/queryEphemerisList")
    @Nullable
    Object a(@gy1 @NotNull AGPSFileRequest aGPSFileRequest, @NotNull Continuation<? super AGPSFileResponse> continuation);
}
