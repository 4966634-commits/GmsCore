package com.heytap.health.menstrual_period.device;

import com.heytap.health.menstrual_period.viewmodel.SymptomRepository;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomBack;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$SymptomPerDay;
import com.oplus.aiunit.vision.ak4;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.device.SymptomDeviceApi$fetchDeviceSymptom$2$1$1", f = "SymptomDeviceApi.kt", i = {1, 2}, l = {286, 289, 290}, m = "invokeSuspend", n = {"needRequest", "needRequest"}, s = {"Z$0", "Z$0"})
/* loaded from: classes10.dex */
public final class SymptomDeviceApi$fetchDeviceSymptom$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Result<Boolean>, Unit> $block;
    final /* synthetic */ int $curRequestIndex;
    final /* synthetic */ String $mac;
    final /* synthetic */ MenstrualCycle$SymptomBack $symptomBack;
    final /* synthetic */ List<MenstrualCycle$SymptomPerDay> $symptomList;
    boolean Z$0;
    int label;
    final /* synthetic */ SymptomDeviceApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SymptomDeviceApi$fetchDeviceSymptom$2$1$1(SymptomDeviceApi symptomDeviceApi, String str, List<MenstrualCycle$SymptomPerDay> list, MenstrualCycle$SymptomBack menstrualCycle$SymptomBack, int i, Function1<? super Result<Boolean>, Unit> function1, Continuation<? super SymptomDeviceApi$fetchDeviceSymptom$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = symptomDeviceApi;
        this.$mac = str;
        this.$symptomList = list;
        this.$symptomBack = menstrualCycle$SymptomBack;
        this.$curRequestIndex = i;
        this.$block = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SymptomDeviceApi$fetchDeviceSymptom$2$1$1(this.this$0, this.$mac, this.$symptomList, this.$symptomBack, this.$curRequestIndex, this.$block, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (((com.oplus.aiunit.vision.pp0) r14).a(r12) != r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean hasMore;
        SymptomDeviceApi$fetchDeviceSymptom$2$1$1 symptomDeviceApi$fetchDeviceSymptom$2$1$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SymptomRepository symptomRepository = this.this$0.symptomRepository;
            String str = this.$mac;
            List<MenstrualCycle$SymptomPerDay> list = this.$symptomList;
            this.label = 1;
            if (symptomRepository.f(str, list, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                symptomDeviceApi$fetchDeviceSymptom$2$1$1 = this;
                Function1<Result<Boolean>, Unit> function1 = symptomDeviceApi$fetchDeviceSymptom$2$1$1.$block;
                Result.Companion companion = Result.INSTANCE;
                function1.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boxing.boxBoolean(true))));
                return Unit.INSTANCE;
            }
            hasMore = this.Z$0;
            ResultKt.throwOnFailure(obj);
            symptomDeviceApi$fetchDeviceSymptom$2$1$1 = this;
            symptomDeviceApi$fetchDeviceSymptom$2$1$1.Z$0 = hasMore;
            symptomDeviceApi$fetchDeviceSymptom$2$1$1.label = 3;
        }
        hasMore = this.$symptomBack.getHasMore();
        if (hasMore) {
            SymptomDeviceApi symptomDeviceApi = this.this$0;
            String str2 = this.$mac;
            long jB = ak4.b(this.$symptomBack.getLastDataEndTime() + 1);
            int i2 = this.$curRequestIndex + 1;
            long packageId = this.$symptomBack.getPackageId();
            this.Z$0 = hasMore;
            this.label = 2;
            symptomDeviceApi$fetchDeviceSymptom$2$1$1 = this;
            obj = symptomDeviceApi.r(str2, jB, i2, packageId, symptomDeviceApi$fetchDeviceSymptom$2$1$1);
            if (obj != coroutine_suspended) {
                symptomDeviceApi$fetchDeviceSymptom$2$1$1.Z$0 = hasMore;
                symptomDeviceApi$fetchDeviceSymptom$2$1$1.label = 3;
            }
            return coroutine_suspended;
        }
        symptomDeviceApi$fetchDeviceSymptom$2$1$1 = this;
        Function1<Result<Boolean>, Unit> function12 = symptomDeviceApi$fetchDeviceSymptom$2$1$1.$block;
        Result.Companion companion2 = Result.INSTANCE;
        function12.invoke(Result.m4888boximpl(Result.m4889constructorimpl(Boxing.boxBoolean(true))));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SymptomDeviceApi$fetchDeviceSymptom$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
