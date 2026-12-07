package com.heytap.health.device.log;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.sporthealth.blib.data.NetResult;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.x1e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bb\u0018\u00002\u00020\u0001J1\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\u0019\b\u0003\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u00040\u0002H§@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/device/log/a;", "", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", Constants.EXTRA_PARAMS, "Lcom/heytap/sporthealth/blib/data/NetResult;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
interface a {
    @x1e("v1/c2s/log/uploadEapLog")
    @Nullable
    Object a(@gy1 @NotNull Map<String, Object> map, @NotNull Continuation<? super NetResult<String>> continuation);
}
