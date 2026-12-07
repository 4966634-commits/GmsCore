package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.sporthealth.blib.data.NetResult;
import com.heytap.sports.share.repo.StickerData;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J2\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\b\u0010\tJ7\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\n2\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00052\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@¢\u0006\u0004\b\u000e\u0010\t¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/pf0;", "", "", "", Constants.EXTRA_PARAMS, "Lcom/heytap/sporthealth/blib/data/NetResult;", "", "Lcom/oplus/aiunit/vision/db3;", "b", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/bo2;", "c", "(Ljava/util/Map;)Lcom/oplus/aiunit/vision/bo2;", "Lcom/heytap/sports/share/repo/StickerData;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface pf0 {
    @x1e("v1/c2s/switch/querySwitchStatus")
    @Nullable
    Object a(@gy1 @NotNull Map<String, String> map, @NotNull Continuation<? super NetResult<StickerData>> continuation);

    @x1e("v1/c2s/operation/queryOperationList")
    @Nullable
    Object b(@gy1 @NotNull Map<String, String> map, @NotNull Continuation<? super NetResult<List<CloudImgs>>> continuation);

    @x1e("v1/c2s/operation/queryOperationList")
    @NotNull
    bo2<NetResult<List<CloudImgs>>> c(@gy1 @NotNull Map<String, String> params);
}
