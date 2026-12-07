package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.sports.recommend.bean.AnalyzeParam;
import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.heytap.sports.recommend.ui.UploadSelectedData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0007H§@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/xrf;", "", "Lcom/heytap/sports/recommend/ui/UploadSelectedData;", Constants.EXTRA_PARAMS, "Lcom/heytap/health/network/core/BaseResponse;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/recommend/ui/UploadSelectedData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/sports/recommend/bean/AnalyzeParam;", "Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "b", "(Lcom/heytap/sports/recommend/bean/AnalyzeParam;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface xrf {
    @x1e("api/recommend/saveQuestionnaire")
    @Nullable
    Object a(@gy1 @NotNull UploadSelectedData uploadSelectedData, @NotNull Continuation<? super BaseResponse<Object>> continuation);

    @x1e("api/recommend/analysis")
    @Nullable
    Object b(@gy1 @NotNull AnalyzeParam analyzeParam, @NotNull Continuation<? super BaseResponse<AnalyzeResult>> continuation);
}
