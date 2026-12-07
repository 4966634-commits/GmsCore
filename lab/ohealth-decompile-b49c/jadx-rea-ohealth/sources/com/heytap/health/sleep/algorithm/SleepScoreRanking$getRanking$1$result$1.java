package com.heytap.health.sleep.algorithm;

import androidx.camera.video.AudioStats;
import com.heytap.health.sleep.bean.SleepScoreRankingBean;
import com.oplus.aiunit.vision.jbj;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.algorithm.SleepScoreRanking$getRanking$1$result$1", f = "SleepScoreRanking.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSleepScoreRanking.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepScoreRanking.kt\ncom/heytap/health/sleep/algorithm/SleepScoreRanking$getRanking$1$result$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1869#2,2:118\n*S KotlinDebug\n*F\n+ 1 SleepScoreRanking.kt\ncom/heytap/health/sleep/algorithm/SleepScoreRanking$getRanking$1$result$1\n*L\n56#1:118,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepScoreRanking$getRanking$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Double>, Object> {
    final /* synthetic */ int $age;
    final /* synthetic */ int $sleepScore;
    int label;
    final /* synthetic */ jbj this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepScoreRanking$getRanking$1$result$1(jbj jbjVar, int i, int i2, Continuation<? super SleepScoreRanking$getRanking$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = jbjVar;
        this.$age = i;
        this.$sleepScore = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SleepScoreRanking$getRanking$1$result$1(this.this$0, this.$age, this.$sleepScore, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<SleepScoreRankingBean> listB = this.this$0.b();
        int i = this.$age;
        SleepScoreRankingBean sleepScoreRankingBean = null;
        for (SleepScoreRankingBean sleepScoreRankingBean2 : listB) {
            if (i >= sleepScoreRankingBean2.getAgeRangeMin() && i <= sleepScoreRankingBean2.getAgeRangeMax()) {
                sleepScoreRankingBean = sleepScoreRankingBean2;
            }
        }
        double dOptDouble = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (sleepScoreRankingBean != null) {
            int i2 = this.$sleepScore;
            JSONObject jSONObject = new JSONObject(sleepScoreRankingBean.getScoreDistinct());
            if (i2 < 50) {
                i2 = 50;
            }
            if (i2 > 98) {
                i2 = 98;
            }
            if (!jSONObject.has(String.valueOf(i2))) {
                int i3 = 1;
                while (true) {
                    i2 += i3;
                    if (jSONObject.has(String.valueOf(i2))) {
                        dOptDouble = jSONObject.optDouble(String.valueOf(i2));
                        break;
                    }
                    if (i3 == 48) {
                        break;
                    }
                    i3++;
                }
            } else {
                dOptDouble = jSONObject.optDouble(String.valueOf(i2));
            }
        }
        return Boxing.boxDouble(dOptDouble);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Double> continuation) {
        return ((SleepScoreRanking$getRanking$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
