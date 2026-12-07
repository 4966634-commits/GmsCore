package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.devicelog.feedback.CacheErrorException;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.oplus.aiunit.vision.xea;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\b\u001a\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0006H\u0096@¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/oplus/aiunit/vision/j3o;", "Lcom/oplus/aiunit/vision/xea;", "Lcom/oplus/aiunit/vision/f1b;", "Lcom/oplus/aiunit/vision/g1b;", "<init>", "()V", "Lcom/oplus/aiunit/vision/xea$a;", "chain", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/xea$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class j3o implements xea<LogGetParam, LogGetResult> {
    @Override // com.oplus.aiunit.vision.xea
    @Nullable
    public Object a(@NotNull xea.a<LogGetParam, LogGetResult> aVar, @NotNull Continuation<? super LogGetResult> continuation) {
        LogGetParam logGetParam = (LogGetParam) aVar.request();
        MutableLiveData<Float> mutableLiveDataE = logGetParam.e();
        if (mutableLiveDataE != null) {
            mutableLiveDataE.postValue(Boxing.boxFloat(1.0f));
        }
        FeedbackOption fbOption = logGetParam.getFbOption();
        try {
            j1b j1bVar = j1b.a;
            String logType = fbOption.getLogType();
            String contact = fbOption.getContact();
            Integer reproduceRate = fbOption.getReproduceRate();
            int iIntValue = reproduceRate != null ? reproduceRate.intValue() : 0;
            Long recentTime = fbOption.getRecentTime();
            long jLongValue = recentTime != null ? recentTime.longValue() : System.currentTimeMillis();
            String userDetail = fbOption.toUserDetail();
            Map<String, String> fileKeys = fbOption.getFileKeys();
            if (fileKeys == null) {
                fileKeys = logGetParam.d();
            }
            return new LogGetResult(j1bVar.a(logType, contact, iIntValue, jLongValue, userDetail, fileKeys));
        } catch (Exception e) {
            e = e;
            String message = e.getMessage();
            if (message != null) {
                e = message;
            }
            String str = "反馈提交失败\n" + e;
            Map<String, String> fileKeys2 = fbOption.getFileKeys();
            if (fileKeys2 == null) {
                fileKeys2 = logGetParam.d();
            }
            throw new CacheErrorException(str, FeedbackOption.copy$default(fbOption, null, null, null, 0L, null, null, null, fileKeys2, null, false, null, null, 3967, null));
        }
    }
}
