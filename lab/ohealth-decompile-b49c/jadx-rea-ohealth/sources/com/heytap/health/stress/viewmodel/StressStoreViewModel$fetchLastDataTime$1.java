package com.heytap.health.stress.viewmodel;

import androidx.lifecycle.ViewModelKt;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.oplus.aiunit.vision.fra;
import com.oplus.aiunit.vision.h55;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.stress.viewmodel.StressStoreViewModel$fetchLastDataTime$1", f = "StressStoreViewModel.kt", i = {0, 0, 1, 1, 1}, l = {38, 39}, m = "invokeSuspend", n = {"firstDataDef", "lastDataDef", "firstDataDef", "lastDataDef", "firstData"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes11.dex */
public final class StressStoreViewModel$fetchLastDataTime$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ fra $lastDataListener;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ StressStoreViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressStoreViewModel$fetchLastDataTime$1(StressStoreViewModel stressStoreViewModel, fra fraVar, Continuation<? super StressStoreViewModel$fetchLastDataTime$1> continuation) {
        super(2, continuation);
        this.this$0 = stressStoreViewModel;
        this.$lastDataListener = fraVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StressStoreViewModel$fetchLastDataTime$1(this.this$0, this.$lastDataListener, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Deferred deferred;
        StressDataStat stressDataStat;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(ViewModelKt.getViewModelScope(this.this$0), null, null, new StressStoreViewModel$fetchLastDataTime$1$firstDataDef$1(this.this$0, null), 3, null);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(ViewModelKt.getViewModelScope(this.this$0), null, null, new StressStoreViewModel$fetchLastDataTime$1$lastDataDef$1(this.this$0, null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
            this.L$1 = deferredAsync$default;
            this.label = 1;
            Object objAwait = deferredAsync$default2.await(this);
            if (objAwait != coroutine_suspended) {
                deferred = deferredAsync$default2;
                obj = objAwait;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            stressDataStat = (StressDataStat) this.L$2;
            ResultKt.throwOnFailure(obj);
            StressDataStat stressDataStat2 = (StressDataStat) obj;
            long jA = stressDataStat == null ? h55.a(stressDataStat.getDate()) : SlicePageUtil.CHART_DETAILS_START_TIME;
            fra fraVar = this.$lastDataListener;
            Intrinsics.checkNotNull(fraVar);
            fraVar.callBack(Boxing.boxLong(jA), stressDataStat2);
            return Unit.INSTANCE;
        }
        deferredAsync$default = (Deferred) this.L$1;
        deferred = (Deferred) this.L$0;
        ResultKt.throwOnFailure(obj);
        StressDataStat stressDataStat3 = (StressDataStat) obj;
        this.L$0 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
        this.L$2 = stressDataStat3;
        this.label = 2;
        Object objAwait2 = deferredAsync$default.await(this);
        if (objAwait2 != coroutine_suspended) {
            stressDataStat = stressDataStat3;
            obj = objAwait2;
            StressDataStat stressDataStat22 = (StressDataStat) obj;
            if (stressDataStat == null) {
            }
            fra fraVar2 = this.$lastDataListener;
            Intrinsics.checkNotNull(fraVar2);
            fraVar2.callBack(Boxing.boxLong(jA), stressDataStat22);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StressStoreViewModel$fetchLastDataTime$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
