package com.heytap.health.settings.watch.sporthealthsettings2;

import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.protocol.fitness.FitnessProto$IntRequest;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hz6;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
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
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.SHSettingBTRepository$Companion$changeDeviceSetting$1", f = "SHSettingBTRepository.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SHSettingBTRepository$Companion$changeDeviceSetting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ci3<Integer> $callback;
    final /* synthetic */ String $deviceMac;
    final /* synthetic */ SportHealthSetting $item;
    final /* synthetic */ MessageEvent $msg;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHSettingBTRepository$Companion$changeDeviceSetting$1(String str, MessageEvent messageEvent, ci3<Integer> ci3Var, SportHealthSetting sportHealthSetting, Continuation<? super SHSettingBTRepository$Companion$changeDeviceSetting$1> continuation) {
        super(2, continuation);
        this.$deviceMac = str;
        this.$msg = messageEvent;
        this.$callback = ci3Var;
        this.$item = sportHealthSetting;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SHSettingBTRepository$Companion$changeDeviceSetting$1(this.$deviceMac, this.$msg, this.$callback, this.$item, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0046 A[Catch: DMCallException -> 0x0068, Exception -> 0x009c, TryCatch #5 {DMCallException -> 0x0068, Exception -> 0x009c, blocks: (B:18:0x0042, B:20:0x0046, B:26:0x0060, B:29:0x006b, B:30:0x008c, B:32:0x0090, B:15:0x003b), top: B:57:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008c A[Catch: DMCallException -> 0x0068, Exception -> 0x009c, TryCatch #5 {DMCallException -> 0x0068, Exception -> 0x009c, blocks: (B:18:0x0042, B:20:0x0046, B:26:0x0060, B:29:0x006b, B:30:0x008c, B:32:0x0090, B:15:0x003b), top: B:57:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00da  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SHSettingBTRepository$Companion$changeDeviceSetting$1 sHSettingBTRepository$Companion$changeDeviceSetting$1;
        DMCallException dMCallException;
        nn4 nn4Var;
        String str;
        MessageEvent messageEvent;
        kq4.c cVar;
        MessageEvent messageEvent2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    nn4Var = lo4.devicePrimary.callApi;
                    str = this.$deviceMac;
                    Intrinsics.checkNotNull(str);
                    messageEvent = this.$msg;
                    cVar = kq4.c.a;
                    this.label = 1;
                    sHSettingBTRepository$Companion$changeDeviceSetting$1 = this;
                } catch (DMCallException e) {
                    e = e;
                    sHSettingBTRepository$Companion$changeDeviceSetting$1 = this;
                }
                try {
                    obj = nn4.b(nn4Var, str, messageEvent, cVar, 20000L, 0, sHSettingBTRepository$Companion$changeDeviceSetting$1, 16, null);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    messageEvent2 = (MessageEvent) obj;
                    if (messageEvent2 == null) {
                    }
                } catch (DMCallException e2) {
                    e = e2;
                    dMCallException = e;
                    if (Intrinsics.areEqual(dMCallException.getErrorCode(), hz6.c.b)) {
                    }
                    return Unit.INSTANCE;
                } catch (Exception unused) {
                    ci3<Integer> ci3Var = sHSettingBTRepository$Companion$changeDeviceSetting$1.$callback;
                    if (ci3Var != null) {
                        ci3Var.onResult(Boxing.boxInt(1));
                    }
                    return Unit.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.throwOnFailure(obj);
                    sHSettingBTRepository$Companion$changeDeviceSetting$1 = this;
                    messageEvent2 = (MessageEvent) obj;
                    if (messageEvent2 == null) {
                        ci3<Integer> ci3Var2 = sHSettingBTRepository$Companion$changeDeviceSetting$1.$callback;
                        SportHealthSetting sportHealthSetting = sHSettingBTRepository$Companion$changeDeviceSetting$1.$item;
                        int value = FitnessProto$IntRequest.parseFrom(messageEvent2.getData()).getValue();
                        if (ci3Var2 != null) {
                            ci3Var2.onResult(Boxing.boxInt(value == 100000 ? 0 : 1));
                        }
                        f2b.o("SHS-SettingBTRepository", "Setting response code=" + value + " setting=" + sportHealthSetting.name());
                    } else {
                        ci3<Integer> ci3Var3 = sHSettingBTRepository$Companion$changeDeviceSetting$1.$callback;
                        if (ci3Var3 != null) {
                            ci3Var3.onResult(Boxing.boxInt(3));
                        }
                    }
                } catch (DMCallException e3) {
                    dMCallException = e3;
                    sHSettingBTRepository$Companion$changeDeviceSetting$1 = this;
                    if (Intrinsics.areEqual(dMCallException.getErrorCode(), hz6.c.b)) {
                        ci3<Integer> ci3Var4 = sHSettingBTRepository$Companion$changeDeviceSetting$1.$callback;
                        if (ci3Var4 != null) {
                            ci3Var4.onResult(Boxing.boxInt(1));
                        }
                    } else {
                        ci3<Integer> ci3Var5 = sHSettingBTRepository$Companion$changeDeviceSetting$1.$callback;
                        if (ci3Var5 != null) {
                            ci3Var5.onResult(Boxing.boxInt(1));
                        }
                        f2b.o("SHS-SettingBTRepository", "send setting to device get reply time out setting = " + sHSettingBTRepository$Companion$changeDeviceSetting$1.$item.name());
                    }
                    return Unit.INSTANCE;
                }
            }
        } catch (Exception unused2) {
            sHSettingBTRepository$Companion$changeDeviceSetting$1 = this;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SHSettingBTRepository$Companion$changeDeviceSetting$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
