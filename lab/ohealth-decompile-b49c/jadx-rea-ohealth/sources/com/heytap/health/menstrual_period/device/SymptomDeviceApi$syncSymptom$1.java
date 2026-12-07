package com.heytap.health.menstrual_period.device;

import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pp0;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.device.SymptomDeviceApi$syncSymptom$1", f = "SymptomDeviceApi.kt", i = {0, 1, 1, 2, 2, 3, 3}, l = {100, 101, 101, 103}, m = "invokeSuspend", n = {IDeviceEvent.FLAG_MAC, IDeviceEvent.FLAG_MAC, "syncTime", IDeviceEvent.FLAG_MAC, "syncTime", IDeviceEvent.FLAG_MAC, "syncTime"}, s = {"L$0", "L$0", "J$0", "L$0", "J$0", "L$0", "J$0"})
/* loaded from: classes10.dex */
public final class SymptomDeviceApi$syncSymptom$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $sendToDevice;
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ SymptomDeviceApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SymptomDeviceApi$syncSymptom$1(SymptomDeviceApi symptomDeviceApi, boolean z, Continuation<? super SymptomDeviceApi$syncSymptom$1> continuation) {
        super(2, continuation);
        this.this$0 = symptomDeviceApi;
        this.$sendToDevice = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SymptomDeviceApi$syncSymptom$1(this.this$0, this.$sendToDevice, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a7, code lost:
    
        if (r3.C(r2, r0, r15) == r10) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        String currActiveMac;
        Object objA;
        long jLongValue;
        String str;
        Object objR;
        String str2;
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            currActiveMac = lo4.managerApi.getCurrActiveMac();
            pp0 pp0VarV = this.this$0.v();
            this.L$0 = currActiveMac;
            this.label = 1;
            objA = pp0VarV.a(this);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.B();
                    return Unit.INSTANCE;
                }
                j = this.J$0;
                str2 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (this.$sendToDevice) {
                    SymptomDeviceApi symptomDeviceApi = this.this$0;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    this.J$0 = j;
                    this.label = 4;
                }
                this.this$0.B();
                return Unit.INSTANCE;
            }
            long j2 = this.J$0;
            String str3 = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            str = str3;
            jLongValue = j2;
            objR = obj;
            this.L$0 = str;
            this.J$0 = jLongValue;
            this.label = 3;
            if (((pp0) objR).a(this) != coroutine_suspended) {
                long j3 = jLongValue;
                str2 = str;
                j = j3;
                if (this.$sendToDevice) {
                }
                this.this$0.B();
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        currActiveMac = (String) this.L$0;
        ResultKt.throwOnFailure(obj);
        objA = obj;
        jLongValue = ((Number) objA).longValue();
        SymptomDeviceApi symptomDeviceApi2 = this.this$0;
        this.L$0 = currActiveMac;
        this.J$0 = jLongValue;
        this.label = 2;
        str = currActiveMac;
        objR = symptomDeviceApi2.r(str, jLongValue, 0, (8 & 8) != 0 ? 4294967295L : 0L, this);
        if (objR != coroutine_suspended) {
            this.L$0 = str;
            this.J$0 = jLongValue;
            this.label = 3;
            if (((pp0) objR).a(this) != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SymptomDeviceApi$syncSymptom$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
