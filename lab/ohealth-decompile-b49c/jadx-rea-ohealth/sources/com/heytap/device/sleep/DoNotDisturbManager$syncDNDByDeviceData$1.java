package com.heytap.device.sleep;

import android.os.Build;
import com.heytap.device.sleep.DoNotDisturbRepository;
import com.heytap.health.protocol.dnd.DNDProto$DoNotDisturb;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.device.sleep.DoNotDisturbManager$syncDNDByDeviceData$1", f = "DoNotDisturbManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class DoNotDisturbManager$syncDNDByDeviceData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $deviceDNDEnable;
    final /* synthetic */ int $deviceUpdateTime;
    final /* synthetic */ boolean $fromDeviceSleepMode;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoNotDisturbManager$syncDNDByDeviceData$1(boolean z, int i, boolean z2, Continuation<? super DoNotDisturbManager$syncDNDByDeviceData$1> continuation) {
        super(2, continuation);
        this.$deviceDNDEnable = z;
        this.$deviceUpdateTime = i;
        this.$fromDeviceSleepMode = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DoNotDisturbManager$syncDNDByDeviceData$1(this.$deviceDNDEnable, this.$deviceUpdateTime, this.$fromDeviceSleepMode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        DoNotDisturbRepository.Companion companion = DoNotDisturbRepository.INSTANCE;
        DNDProto$DoNotDisturb dNDProto$DoNotDisturbH = companion.h();
        if (dNDProto$DoNotDisturbH == null) {
            f2b.g("DoNotDisturbHelper", "Read phone dnd fail, phoneDND=null, OSVersion=" + Build.VERSION.SDK_INT + ", change dnd directly, state=" + this.$deviceDNDEnable);
            companion.b(this.$deviceDNDEnable);
            return Unit.INSTANCE;
        }
        if ((dNDProto$DoNotDisturbH.getStatus() == 1) == this.$deviceDNDEnable) {
            f2b.o("DoNotDisturbHelper", "Sync dnd cancel because status is same, status=" + dNDProto$DoNotDisturbH.getStatus());
            return Unit.INSTANCE;
        }
        if (dNDProto$DoNotDisturbH.getStatusChangedTime() <= this.$deviceUpdateTime) {
            companion.b(this.$deviceDNDEnable);
        } else if (this.$fromDeviceSleepMode) {
            f2b.o("DoNotDisturbMgr", "Sync from device sleep mode, can`t change device dnd, phoneDND=" + dNDProto$DoNotDisturbH.getStatus());
        } else {
            companion.a(dNDProto$DoNotDisturbH.getStatus() == 1, dNDProto$DoNotDisturbH.getStatusChangedTime());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DoNotDisturbManager$syncDNDByDeviceData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
