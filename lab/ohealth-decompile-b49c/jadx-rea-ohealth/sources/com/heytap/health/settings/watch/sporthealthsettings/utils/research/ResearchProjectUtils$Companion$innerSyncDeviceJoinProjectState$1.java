package com.heytap.health.settings.watch.sporthealthsettings.utils.research;

import com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectState$1", f = "ResearchProjectUtils.kt", i = {1}, l = {96, 109}, m = "invokeSuspend", n = {"spState"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayTimeMillis;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectState$1(long j, Continuation<? super ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectState$1> continuation) {
        super(2, continuation);
        this.$delayTimeMillis = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectState$1(this.$delayTimeMillis, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
    
        if (r8 == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$delayTimeMillis;
            this.label = 1;
            if (DelayKt.delay(j, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SyncProjectBean syncProjectBean = (SyncProjectBean) obj;
            if ((syncProjectBean != null ? syncProjectBean.getData() : null) == null) {
                f2b.g(ResearchProjectUtils.INSTANCE.x(), "syncDeviceJoinProjectState() sp and cloud no data");
                return Unit.INSTANCE;
            }
            ResearchProjectUtils.Companion companion = ResearchProjectUtils.INSTANCE;
            f2b.c(companion.x(), "syncDeviceJoinProjectState() use cloud = " + syncProjectBean);
            companion.G(syncProjectBean);
            companion.D(companion.o(syncProjectBean));
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        ResearchProjectUtils.Companion companion2 = ResearchProjectUtils.INSTANCE;
        SyncProjectBean syncProjectBeanV = ResearchProjectUtils.Companion.v(companion2, null, 1, null);
        if ((syncProjectBeanV != null ? syncProjectBeanV.getData() : null) != null) {
            f2b.c(companion2.x(), "syncDeviceJoinProjectState() use sp = " + syncProjectBeanV);
            companion2.B(syncProjectBeanV, true);
            companion2.D(companion2.o(syncProjectBeanV));
            return Unit.INSTANCE;
        }
        this.L$0 = SpillingKt.nullOutSpilledVariable(syncProjectBeanV);
        this.label = 2;
        obj = companion2.q(this);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ResearchProjectUtils$Companion$innerSyncDeviceJoinProjectState$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
