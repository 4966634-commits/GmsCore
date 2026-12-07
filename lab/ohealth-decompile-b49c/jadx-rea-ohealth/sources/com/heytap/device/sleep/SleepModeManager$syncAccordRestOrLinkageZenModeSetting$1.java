package com.heytap.device.sleep;

import com.heytap.databaseengine.model.SleepModelSettings;
import com.heytap.device.sleep.SleepModeBTRepository;
import com.heytap.health.protocol.fitness.FitnessProto$SleepModelSetting;
import com.heytap.health.watch.watchface.proto.Proto;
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
@DebugMetadata(c = "com.heytap.device.sleep.SleepModeManager$syncAccordRestOrLinkageZenModeSetting$1", f = "SleepModeManager.kt", i = {}, l = {Proto.SyncEventMessage.VIDEO_WF_VERSION_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class SleepModeManager$syncAccordRestOrLinkageZenModeSetting$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public SleepModeManager$syncAccordRestOrLinkageZenModeSetting$1(Continuation<? super SleepModeManager$syncAccordRestOrLinkageZenModeSetting$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SleepModeManager$syncAccordRestOrLinkageZenModeSetting$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SleepModeBTRepository.Companion companion = SleepModeBTRepository.INSTANCE;
            SleepModelSettings sleepModeSetting = SleepModeManager.a.q().getSleepModeSetting();
            this.label = 1;
            obj = companion.p(sleepModeSetting, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FitnessProto$SleepModelSetting fitnessProto$SleepModelSetting = (FitnessProto$SleepModelSetting) obj;
        if (fitnessProto$SleepModelSetting != null) {
            SleepModelSettings sleepModeSetting2 = SleepModeManager.a.q().getSleepModeSetting();
            sleepModeSetting2.setStartNow(fitnessProto$SleepModelSetting.getStartNow());
            sleepModeSetting2.setTimestamp(fitnessProto$SleepModelSetting.getTime());
            SleepModeBTRepository.INSTANCE.t(sleepModeSetting2);
        } else {
            f2b.g("SleepModeManager", "Read device sleep mode state fail");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SleepModeManager$syncAccordRestOrLinkageZenModeSetting$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
