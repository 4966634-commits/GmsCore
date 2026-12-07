package com.heytap.health.devicepair.manager.helper;

import androidx.media3.common.C;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicepair.manager.helper.PairConnectHelper;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.yx1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/heytap/health/devicepair/manager/helper/PairConnectHelper$b;", "", "cause", "", "attempt", "", "<anonymous>", "(Lkotlinx/coroutines/flow/FlowCollector;Ljava/lang/Throwable;J)Z"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.devicepair.manager.helper.PairConnectHelper$startPair$3", f = "PairConnectHelper.kt", i = {0, 0, 0, 0}, l = {76}, m = "invokeSuspend", n = {"cause", "attempt", "diffTime", "retryCount"}, s = {"L$0", "J$0", "J$1", "J$2"})
/* loaded from: classes10.dex */
public final class PairConnectHelper$startPair$3 extends SuspendLambda implements Function4<FlowCollector<? super PairConnectHelper.b>, Throwable, Long, Continuation<? super Boolean>, Object> {
    /* synthetic */ long J$0;
    long J$1;
    long J$2;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PairConnectHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PairConnectHelper$startPair$3(PairConnectHelper pairConnectHelper, Continuation<? super PairConnectHelper$startPair$3> continuation) {
        super(4, continuation);
        this.this$0 = pairConnectHelper;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super PairConnectHelper.b> flowCollector, Throwable th, Long l, Continuation<? super Boolean> continuation) {
        return invoke(flowCollector, th, l.longValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        long j2;
        Throwable th = (Throwable) this.L$0;
        long j3 = this.J$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = false;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.this$0.startPairTime;
            long j4 = 1 + j3;
            if (((Boolean) ur5.e(this.this$0.pairContext.getPairParams().getModel()).a(new Function1() { // from class: com.heytap.health.devicepair.manager.helper.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(((DeviceModel) obj2).M());
                }
            })).booleanValue()) {
                gp4.d(this.this$0.TAG, "retryWhen IWatch no retry");
                return Boxing.boxBoolean(false);
            }
            if (th instanceof PairConnectHelper.ConnectIllegalStateException) {
                ((PairConnectHelper.ConnectIllegalStateException) th).setRetryCount(j4);
            }
            this.L$0 = th;
            this.J$0 = j3;
            this.J$1 = jCurrentTimeMillis;
            this.J$2 = j4;
            this.label = 1;
            if (DelayKt.delay(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jCurrentTimeMillis;
            j2 = j4;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = this.J$2;
            j = this.J$1;
            ResultKt.throwOnFailure(obj);
        }
        boolean z2 = j2 <= ((long) this.this$0.MAX_RETRY_COUNT) && !(this.this$0.btState instanceof PairConnectHelper.a.C0349a);
        gp4.d(this.this$0.TAG, "retryWhen count:" + j2 + ",cause:" + th.getMessage() + ",diffTime:" + j + ",btState:" + this.this$0.btState + ",retry:" + z2);
        if (z2 && yx1.a.o()) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    public final Object invoke(FlowCollector<? super PairConnectHelper.b> flowCollector, Throwable th, long j, Continuation<? super Boolean> continuation) {
        PairConnectHelper$startPair$3 pairConnectHelper$startPair$3 = new PairConnectHelper$startPair$3(this.this$0, continuation);
        pairConnectHelper$startPair$3.L$0 = th;
        pairConnectHelper$startPair$3.J$0 = j;
        return pairConnectHelper$startPair$3.invokeSuspend(Unit.INSTANCE);
    }
}
