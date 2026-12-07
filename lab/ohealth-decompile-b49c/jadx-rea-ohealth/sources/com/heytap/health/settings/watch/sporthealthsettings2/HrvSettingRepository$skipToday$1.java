package com.heytap.health.settings.watch.sporthealthsettings2;

import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.fitness.FitnessProto$IntRequest;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.tn4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.HrvSettingRepository$skipToday$1", f = "HrvSettingRepository.kt", i = {0}, l = {58}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class HrvSettingRepository$skipToday$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $deviceMac;
    final /* synthetic */ MessageEvent $event;
    final /* synthetic */ ci3<Pair<Integer, String>> $resultCallback;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HrvSettingRepository$skipToday$1(String str, MessageEvent messageEvent, ci3<Pair<Integer, String>> ci3Var, Continuation<? super HrvSettingRepository$skipToday$1> continuation) {
        super(2, continuation);
        this.$deviceMac = str;
        this.$event = messageEvent;
        this.$resultCallback = ci3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HrvSettingRepository$skipToday$1 hrvSettingRepository$skipToday$1 = new HrvSettingRepository$skipToday$1(this.$deviceMac, this.$event, this.$resultCallback, continuation);
        hrvSettingRepository$skipToday$1.L$0 = obj;
        return hrvSettingRepository$skipToday$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objB;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                nn4 nn4Var = lo4.devicePrimary.callApi;
                String str = this.$deviceMac;
                MessageEvent messageEvent = this.$event;
                kq4.c cVar = kq4.c.a;
                this.L$0 = coroutineScope;
                this.label = 1;
                objB = nn4.b(nn4Var, str, messageEvent, cVar, 20000L, 0, this, 16, null);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objB = obj;
            }
            MessageEvent messageEvent2 = (MessageEvent) objB;
            if (messageEvent2 != null) {
                ci3<Pair<Integer, String>> ci3Var = this.$resultCallback;
                String str2 = this.$deviceMac;
                int value = FitnessProto$IntRequest.parseFrom(messageEvent2.getData()).getValue();
                ci3Var.onResult(value == 100000 ? new Pair<>(Boxing.boxInt(0), str2) : new Pair<>(Boxing.boxInt(1), str2));
                f2b.o("HrvSettingRepository", "skipToday response code=:" + value);
            } else {
                this.$resultCallback.onResult(new Pair<>(Boxing.boxInt(1), this.$deviceMac));
            }
        } catch (DMCallException e) {
            if (Intrinsics.areEqual(e.getErrorCode(), tn4.c.b)) {
                this.$resultCallback.onResult(new Pair<>(Boxing.boxInt(2), this.$deviceMac));
                f2b.o("HrvSettingRepository", "skipToday time out");
            } else {
                f2b.o("HrvSettingRepository", "error1 :" + e.getMessage());
                this.$resultCallback.onResult(new Pair<>(Boxing.boxInt(1), this.$deviceMac));
            }
        } catch (Exception e2) {
            f2b.o("HrvSettingRepository", "error2 :" + e2.getMessage());
            this.$resultCallback.onResult(new Pair<>(Boxing.boxInt(1), this.$deviceMac));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HrvSettingRepository$skipToday$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
