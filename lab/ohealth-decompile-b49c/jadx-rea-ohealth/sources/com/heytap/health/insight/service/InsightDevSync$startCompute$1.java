package com.heytap.health.insight.service;

import androidx.media3.common.C;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.insight.signs.InsightRepository;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fx9;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.insight.service.InsightDevSync$startCompute$1", f = "InsightDevSync.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nInsightDevSync.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightDevSync.kt\ncom/heytap/health/insight/service/InsightDevSync$startCompute$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n1869#2,2:124\n*S KotlinDebug\n*F\n+ 1 InsightDevSync.kt\ncom/heytap/health/insight/service/InsightDevSync$startCompute$1\n*L\n83#1:124,2\n*E\n"})
/* loaded from: classes10.dex */
public final class InsightDevSync$startCompute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public InsightDevSync$startCompute$1(Continuation<? super InsightDevSync$startCompute$1> continuation) {
        super(2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1() {
        Iterator it = InsightDevSync.a.u().iterator();
        while (it.hasNext()) {
            ((fx9) it.next()).a();
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InsightDevSync$startCompute$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.o("InsightDevSync", "startCompute in io");
            InsightRepository insightRepositoryR = InsightDevSync.a.r();
            this.label = 1;
            obj = insightRepositoryR.K(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InsightRepository.InsightNetData insightNetData = (InsightRepository.InsightNetData) obj;
        f2b.o("InsightDevSync", "startCompute obtain insightData:" + insightNetData);
        InsightDevSync.a.t().postValue(insightNetData);
        ThreadUtils.doInBackground(new Runnable() { // from class: com.heytap.health.insight.service.a
            @Override // java.lang.Runnable
            public final void run() {
                InsightDevSync$startCompute$1.invokeSuspend$lambda$1();
            }
        }, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InsightDevSync$startCompute$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
