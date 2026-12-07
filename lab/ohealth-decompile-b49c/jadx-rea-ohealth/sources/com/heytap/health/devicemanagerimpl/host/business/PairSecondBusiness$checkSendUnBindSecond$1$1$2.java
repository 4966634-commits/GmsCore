package com.heytap.health.devicemanagerimpl.host.business;

import com.heytap.health.devicemanager.lock.LockDMHashMap;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.health.devicemanagerimpl.host.business.PairSecondBusiness;
import com.heytap.health.protocol.dm.DMProto$ResetResult;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.tq5;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicemanagerimpl.host.business.PairSecondBusiness$checkSendUnBindSecond$1$1$2", f = "PairSecondBusiness.kt", i = {0, 0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u241", "$i$a$-runCatching-PairSecondBusiness$checkSendUnBindSecond$1$1$2$1"}, s = {"L$0", "L$2", "I$0"})
@SourceDebugExtension({"SMAP\nPairSecondBusiness.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PairSecondBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$checkSendUnBindSecond$1$1$2\n+ 2 LockUtils.kt\ncom/heytap/health/devicemanager/lock/LockUtilsKt\n*L\n1#1,345:1\n17#2,9:346\n17#2,9:355\n*S KotlinDebug\n*F\n+ 1 PairSecondBusiness.kt\ncom/heytap/health/devicemanagerimpl/host/business/PairSecondBusiness$checkSendUnBindSecond$1$1$2\n*L\n201#1:346,9\n209#1:355,9\n*E\n"})
/* loaded from: classes10.dex */
public final class PairSecondBusiness$checkSendUnBindSecond$1$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $mac;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PairSecondBusiness$checkSendUnBindSecond$1$1$2(String str, Continuation<? super PairSecondBusiness$checkSendUnBindSecond$1$1$2> continuation) {
        super(2, continuation);
        this.$mac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PairSecondBusiness$checkSendUnBindSecond$1$1$2 pairSecondBusiness$checkSendUnBindSecond$1$1$2 = new PairSecondBusiness$checkSendUnBindSecond$1$1$2(this.$mac, continuation);
        pairSecondBusiness$checkSendUnBindSecond$1$1$2.L$0 = obj;
        return pairSecondBusiness$checkSendUnBindSecond$1$1$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PairSecondBusiness$checkSendUnBindSecond$1$1$2 pairSecondBusiness$checkSendUnBindSecond$1$1$2;
        MessageEvent messageEventW;
        PairSecondBusiness$checkSendUnBindSecond$1$1$2$1$response$1 pairSecondBusiness$checkSendUnBindSecond$1$1$2$1$response$1;
        String str;
        Object objM4889constructorimpl;
        Throwable thM4892exceptionOrNullimpl;
        Throwable th;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = this.$mac;
            try {
                Result.Companion companion = Result.INSTANCE;
                messageEventW = d5c.W(tq5.c.C0566c.d);
                Intrinsics.checkNotNullExpressionValue(messageEventW, "getRecoveryDeviceMessage(...)");
                pairSecondBusiness$checkSendUnBindSecond$1$1$2$1$response$1 = PairSecondBusiness$checkSendUnBindSecond$1$1$2$1$response$1.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = str2;
                this.L$2 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.I$0 = 0;
                this.label = 1;
                pairSecondBusiness$checkSendUnBindSecond$1$1$2 = this;
            } catch (Throwable th2) {
                th = th2;
                pairSecondBusiness$checkSendUnBindSecond$1$1$2 = this;
                th = th;
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                String str3 = pairSecondBusiness$checkSendUnBindSecond$1$1$2.$mac;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                return Unit.INSTANCE;
            }
            try {
                obj = DeviceUtilsKt.e(str2, messageEventW, pairSecondBusiness$checkSendUnBindSecond$1$1$2$1$response$1, null, 0L, 1, pairSecondBusiness$checkSendUnBindSecond$1$1$2, 24, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = str2;
            } catch (Throwable th3) {
                th = th3;
                th = th;
                Result.Companion companion22 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                String str32 = pairSecondBusiness$checkSendUnBindSecond$1$1$2.$mac;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                pairSecondBusiness$checkSendUnBindSecond$1$1$2 = this;
            } catch (Throwable th4) {
                th = th4;
                pairSecondBusiness$checkSendUnBindSecond$1$1$2 = this;
                Result.Companion companion222 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
                String str322 = pairSecondBusiness$checkSendUnBindSecond$1$1$2.$mac;
                thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
                if (thM4892exceptionOrNullimpl != null) {
                }
                return Unit.INSTANCE;
            }
        }
        DMProto$ResetResult dMProto$ResetResult = (DMProto$ResetResult) obj;
        PairSecondBusiness pairSecondBusiness = PairSecondBusiness.m;
        gp4.d(pairSecondBusiness.getTAG(), "unbind second " + d7b.a(str) + " result " + dMProto$ResetResult.getResultCode());
        if (dMProto$ResetResult.getResultCode() == 100000) {
            LockDMHashMap lockDMHashMap = PairSecondBusiness.deviceSecondStatusMaps;
            try {
                lockDMHashMap.writeLock();
                PairSecondBusiness.deviceSecondStatusMaps.put(str, PairSecondBusiness.a.d.c);
                pairSecondBusiness.M(PairSecondBusiness.deviceSecondStatusMaps);
                Unit unit = Unit.INSTANCE;
                lockDMHashMap.writeUnLock();
            } finally {
            }
        }
        objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        String str3222 = pairSecondBusiness$checkSendUnBindSecond$1$1$2.$mac;
        thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            PairSecondBusiness pairSecondBusiness2 = PairSecondBusiness.m;
            gp4.b(pairSecondBusiness2.getTAG(), "send unbind secondary fail " + thM4892exceptionOrNullimpl.getMessage());
            try {
                PairSecondBusiness.deviceSecondStatusMaps.writeLock();
                PairSecondBusiness.deviceSecondStatusMaps.put(str3222, PairSecondBusiness.a.d.c);
                pairSecondBusiness2.M(PairSecondBusiness.deviceSecondStatusMaps);
                Unit unit2 = Unit.INSTANCE;
            } finally {
            }
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PairSecondBusiness$checkSendUnBindSecond$1$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
