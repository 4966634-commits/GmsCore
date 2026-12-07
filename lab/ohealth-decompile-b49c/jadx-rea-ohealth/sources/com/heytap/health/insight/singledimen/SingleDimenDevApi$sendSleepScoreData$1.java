package com.heytap.health.insight.singledimen;

import com.heytap.health.health.insight.SingleDimenNotifyId;
import com.heytap.health.health.insight.SingleDimenType;
import com.heytap.health.insight.signs.InsightRepository;
import com.heytap.health.insight.singledimen.util.TrackUtil;
import com.heytap.health.protocol.dm.DMProto$DMCmdId;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.singledimen.SingleDimenDevApi$sendSleepScoreData$1", f = "SingleDimenDevApi.kt", i = {}, l = {DMProto$DMCmdId.CID_DM_PULL_UP_DEVICE_APP_SMALL_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class SingleDimenDevApi$sendSleepScoreData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SingleDimenDevApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleDimenDevApi$sendSleepScoreData$1(SingleDimenDevApi singleDimenDevApi, Continuation<? super SingleDimenDevApi$sendSleepScoreData$1> continuation) {
        super(2, continuation);
        this.this$0 = singleDimenDevApi;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1$lambda$0(boolean z, SingleDimenDevApi singleDimenDevApi) {
        if (z) {
            singleDimenDevApi.insightSync.n().z(SingleDimenType.SINGLE_SLEEP);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleDimenDevApi$sendSleepScoreData$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InsightRepository insightRepositoryR = this.this$0.insightSync.r();
            this.label = 1;
            obj = insightRepositoryR.J(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InsightRepository.DevScoreData devScoreData = (InsightRepository.DevScoreData) obj;
        if (devScoreData != null) {
            final SingleDimenDevApi singleDimenDevApi = this.this$0;
            TrackUtil trackUtil = TrackUtil.a;
            TrackUtil.NotifySource notifySource = TrackUtil.NotifySource.LOCAL;
            SingleDimenNotifyId singleDimenNotifyId = SingleDimenNotifyId.SLEEP_SCORE_WEEK;
            trackUtil.c(notifySource, singleDimenNotifyId.getId());
            final boolean zP = singleDimenDevApi.insightSync.n().p(SingleDimenType.SINGLE_SLEEP);
            if (singleDimenDevApi.n(devScoreData)) {
                f2b.o("SingleDimenDevApi", "score has decrease, do nothing");
                return Unit.INSTANCE;
            }
            f2b.o("SingleDimenDevApi", "send scoreData:" + zP);
            singleDimenDevApi.insightSync.p().K(singleDimenNotifyId.getId(), zP, singleDimenDevApi.m().f(devScoreData.getAfterAvgScore() - devScoreData.getBeforeAvgScore()), singleDimenDevApi.m().e(devScoreData.getAfterAvgScore() - devScoreData.getBeforeAvgScore()), devScoreData, new Function0() { // from class: com.heytap.health.insight.singledimen.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SingleDimenDevApi$sendSleepScoreData$1.invokeSuspend$lambda$1$lambda$0(zP, singleDimenDevApi);
                }
            });
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SingleDimenDevApi$sendSleepScoreData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
