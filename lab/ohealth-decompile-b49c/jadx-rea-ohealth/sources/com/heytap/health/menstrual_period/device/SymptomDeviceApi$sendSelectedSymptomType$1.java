package com.heytap.health.menstrual_period.device;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.gson.JsonSyntaxException;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.menstrual_period.net.CycleNetRepository;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SelectSymptomType;
import com.heytap.health.protocol.workout.WorkoutProto$ErrorCode;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nn4;
import com.oplus.aiunit.vision.y6a;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.device.SymptomDeviceApi$sendSelectedSymptomType$1", f = "SymptomDeviceApi.kt", i = {0, 1, 1, 1, 1, 1}, l = {TypedValues.AttributesType.TYPE_PIVOT_TARGET, y6a.PRIORITY_HIGH_30}, m = "invokeSuspend", n = {IDeviceEvent.FLAG_MAC, IDeviceEvent.FLAG_MAC, "selectedType", "symptomSelectedType", "messageEvent", "selectedTypeForInt"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "I$0"})
/* loaded from: classes10.dex */
public final class SymptomDeviceApi$sendSelectedSymptomType$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SymptomDeviceApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SymptomDeviceApi$sendSelectedSymptomType$1(SymptomDeviceApi symptomDeviceApi, Continuation<? super SymptomDeviceApi$sendSelectedSymptomType$1> continuation) {
        super(2, continuation);
        this.this$0 = symptomDeviceApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SymptomDeviceApi$sendSelectedSymptomType$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a7, code lost:
    
        if (r14 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws JsonSyntaxException, DMCallException {
        String currActiveMac;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            currActiveMac = lo4.managerApi.getCurrActiveMac();
            CycleNetRepository cycleNetRepositoryY = this.this$0.y();
            this.L$0 = currActiveMac;
            this.label = 1;
            obj = cycleNetRepositoryY.h(this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MessageEvent messageEvent = (MessageEvent) obj;
            if (messageEvent == null) {
                return Unit.INSTANCE;
            }
            f2b.o("SymptomDeviceApi", "sendSelectedSymptomType " + WorkoutProto$ErrorCode.parseFrom(messageEvent.getData()).getCode());
            return Unit.INSTANCE;
        }
        currActiveMac = (String) this.L$0;
        ResultKt.throwOnFailure(obj);
        String str = currActiveMac;
        List<Integer> followSymptoms = ((CycleNetRepository.MarkSymptoms) obj).getFollowSymptoms();
        if (followSymptoms == null) {
            followSymptoms = CollectionsKt.emptyList();
        }
        int iG = this.this$0.G(followSymptoms);
        MenstrualCycle$SelectSymptomType menstrualCycle$SelectSymptomTypeBuild = MenstrualCycle$SelectSymptomType.newBuilder().setSymptomType(iG).build();
        MessageEvent messageEvent2 = new MessageEvent(5, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_SELECTED_SEND_VALUE, menstrualCycle$SelectSymptomTypeBuild.toByteArray());
        nn4 nn4Var = lo4.devicePrimary.callApi;
        this.L$0 = SpillingKt.nullOutSpilledVariable(str);
        this.L$1 = SpillingKt.nullOutSpilledVariable(followSymptoms);
        this.L$2 = SpillingKt.nullOutSpilledVariable(menstrualCycle$SelectSymptomTypeBuild);
        this.L$3 = SpillingKt.nullOutSpilledVariable(messageEvent2);
        this.I$0 = iG;
        this.label = 2;
        obj = nn4.b(nn4Var, str, messageEvent2, null, 0L, 0, this, 28, null);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SymptomDeviceApi$sendSelectedSymptomType$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
