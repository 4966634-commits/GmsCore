package com.heytap.device.sleep;

import com.heytap.health.protocol.dnd.DNDProto$DoNotDisturb;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.o1e;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.sleep.DoNotDisturbManager$syncPhoneAndDeviceDND$1", f = "DoNotDisturbManager.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {213, 214}, m = "invokeSuspend", n = {"$this$launch", "deviceTask", "phoneTask", "$this$launch", "deviceTask", "phoneTask", "deviceDND"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes8.dex */
public final class DoNotDisturbManager$syncPhoneAndDeviceDND$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    public DoNotDisturbManager$syncPhoneAndDeviceDND$1(Continuation<? super DoNotDisturbManager$syncPhoneAndDeviceDND$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DoNotDisturbManager$syncPhoneAndDeviceDND$1 doNotDisturbManager$syncPhoneAndDeviceDND$1 = new DoNotDisturbManager$syncPhoneAndDeviceDND$1(continuation);
        doNotDisturbManager$syncPhoneAndDeviceDND$1.L$0 = obj;
        return doNotDisturbManager$syncPhoneAndDeviceDND$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        Deferred deferred;
        DNDProto$DoNotDisturb dNDProto$DoNotDisturb;
        DNDProto$DoNotDisturb dNDProto$DoNotDisturb2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new DoNotDisturbManager$syncPhoneAndDeviceDND$1$deviceTask$1(null), 3, null);
            deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new DoNotDisturbManager$syncPhoneAndDeviceDND$1$phoneTask$1(null), 3, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(deferredAsync$default2);
            this.L$2 = deferredAsync$default;
            this.label = 1;
            obj = deferredAsync$default2.await(this);
            if (obj != coroutine_suspended) {
                deferred = deferredAsync$default2;
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dNDProto$DoNotDisturb = (DNDProto$DoNotDisturb) this.L$3;
            ResultKt.throwOnFailure(obj);
            dNDProto$DoNotDisturb2 = (DNDProto$DoNotDisturb) obj;
            if (dNDProto$DoNotDisturb != null || dNDProto$DoNotDisturb2 == null) {
                f2b.g("DoNotDisturbHelper", "Read dnd fail, phoneDND=" + o1e.c(dNDProto$DoNotDisturb2) + " deviceDND=" + o1e.c(dNDProto$DoNotDisturb));
                return Unit.INSTANCE;
            }
            DoNotDisturbManager doNotDisturbManager = DoNotDisturbManager.i;
            DoNotDisturbManager.isSyncOpen = dNDProto$DoNotDisturb.getSupportLinkage() == 1;
            if (!DoNotDisturbManager.isSyncOpen) {
                f2b.g("DoNotDisturbHelper", "Sync dnd cancel because device sync is close");
                return Unit.INSTANCE;
            }
            if (dNDProto$DoNotDisturb2.getStatus() != dNDProto$DoNotDisturb.getStatus()) {
                if (dNDProto$DoNotDisturb2.getStatusChangedTime() > dNDProto$DoNotDisturb.getStatusChangedTime()) {
                    DoNotDisturbRepository.INSTANCE.a(dNDProto$DoNotDisturb2.getStatus() == 1, dNDProto$DoNotDisturb2.getStatusChangedTime());
                } else {
                    DoNotDisturbRepository.INSTANCE.b(dNDProto$DoNotDisturb.getStatus() == 1);
                }
                return Unit.INSTANCE;
            }
            f2b.o("DoNotDisturbHelper", "Sync dnd cancel because status is same, status=" + dNDProto$DoNotDisturb2.getStatus());
            return Unit.INSTANCE;
        }
        deferredAsync$default = (Deferred) this.L$2;
        deferred = (Deferred) this.L$1;
        ResultKt.throwOnFailure(obj);
        DNDProto$DoNotDisturb dNDProto$DoNotDisturb3 = (DNDProto$DoNotDisturb) obj;
        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
        this.L$1 = SpillingKt.nullOutSpilledVariable(deferred);
        this.L$2 = SpillingKt.nullOutSpilledVariable(deferredAsync$default);
        this.L$3 = dNDProto$DoNotDisturb3;
        this.label = 2;
        Object objAwait = deferredAsync$default.await(this);
        if (objAwait != coroutine_suspended) {
            dNDProto$DoNotDisturb = dNDProto$DoNotDisturb3;
            obj = objAwait;
            dNDProto$DoNotDisturb2 = (DNDProto$DoNotDisturb) obj;
            if (dNDProto$DoNotDisturb != null) {
            }
            f2b.g("DoNotDisturbHelper", "Read dnd fail, phoneDND=" + o1e.c(dNDProto$DoNotDisturb2) + " deviceDND=" + o1e.c(dNDProto$DoNotDisturb));
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DoNotDisturbManager$syncPhoneAndDeviceDND$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
