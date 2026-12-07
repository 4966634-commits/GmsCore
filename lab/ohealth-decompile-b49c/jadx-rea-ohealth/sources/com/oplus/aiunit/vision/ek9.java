package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.hrv.bean.HrvRank;
import com.heytap.health.hrv.service.SkipDay;
import com.heytap.health.network.core.BaseResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00032\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0001H§@¢\u0006\u0004\b\t\u0010\u0006¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ek9;", "", TtmlNode.TAG_BODY, "Lcom/heytap/health/network/core/BaseResponse;", "Lcom/heytap/health/hrv/bean/HrvRank;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/heytap/health/hrv/service/SkipDay;", "b", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public interface ek9 {
    @x1e("v2/c2s/health/physical/mental/queryMyHrvRank")
    @Nullable
    Object a(@gy1 @Nullable Object obj, @NotNull Continuation<? super BaseResponse<HrvRank>> continuation);

    @x1e("v2/c2s/health/physical/mental/queryAchievementSkipDayList")
    @Nullable
    Object b(@gy1 @Nullable Object obj, @NotNull Continuation<? super BaseResponse<List<SkipDay>>> continuation);
}
