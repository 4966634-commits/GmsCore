package com.heytap.health.settings.watch.sporthealthsettings2;

import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.fitness.FitnessProtoV2$SkipTodayConfirm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.tn4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.HrvSettingRepository$sendDevSkipTodayResult$1", f = "HrvSettingRepository.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class HrvSettingRepository$sendDevSkipTodayResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $deviceMac;
    final /* synthetic */ MessageEvent $event;
    final /* synthetic */ FitnessProtoV2$SkipTodayConfirm $skipTodayConfirm;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HrvSettingRepository$sendDevSkipTodayResult$1(FitnessProtoV2$SkipTodayConfirm fitnessProtoV2$SkipTodayConfirm, String str, MessageEvent messageEvent, Continuation<? super HrvSettingRepository$sendDevSkipTodayResult$1> continuation) {
        super(2, continuation);
        this.$skipTodayConfirm = fitnessProtoV2$SkipTodayConfirm;
        this.$deviceMac = str;
        this.$event = messageEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HrvSettingRepository$sendDevSkipTodayResult$1(this.$skipTodayConfirm, this.$deviceMac, this.$event, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f2b.o("HrvSettingRepository", "send skipTodayConfirm Message:" + this.$skipTodayConfirm.getCode() + ", :" + this.$skipTodayConfirm.getCurrentMonthSkippedCount());
                nn4 nn4Var = lo4.devicePrimary.callApi;
                String str = this.$deviceMac;
                MessageEvent messageEvent = this.$event;
                kq4.c cVar = kq4.c.a;
                this.label = 1;
                if (nn4.b(nn4Var, str, messageEvent, cVar, 20000L, 0, this, 16, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (DMCallException e) {
            if (!Intrinsics.areEqual(e.getErrorCode(), tn4.c.b)) {
                f2b.o("HrvSettingRepository", "error1 :" + e.getMessage());
            }
        } catch (Exception e2) {
            f2b.o("HrvSettingRepository", "error2 :" + e2.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HrvSettingRepository$sendDevSkipTodayResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
