package com.heytap.sports.record.details.vm;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.heytap.sporthealth.blib.data.NetResult;
import com.heytap.sports.record.details.bean.RunningPostureVideoEntity;
import com.heytap.sports.record.details.model.SportRecordRepository;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.v2l;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.vm.SportRecordViewModel$queryRunningPostureVideoSource$1", f = "SportRecordViewModel.kt", i = {0}, l = {307}, m = "invokeSuspend", n = {"$i$a$-runCatching-SportRecordViewModel$queryRunningPostureVideoSource$1$1"}, s = {"I$0"})
@SourceDebugExtension({"SMAP\nSportRecordViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportRecordViewModel.kt\ncom/heytap/sports/record/details/vm/SportRecordViewModel$queryRunningPostureVideoSource$1\n+ 2 Expand.kt\ncom/heytap/sporthealth/blib/helper/ExpandKt\n*L\n1#1,709:1\n51#2,10:710\n*S KotlinDebug\n*F\n+ 1 SportRecordViewModel.kt\ncom/heytap/sports/record/details/vm/SportRecordViewModel$queryRunningPostureVideoSource$1\n*L\n311#1:710,10\n*E\n"})
/* loaded from: classes7.dex */
public final class SportRecordViewModel$queryRunningPostureVideoSource$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int label;
    final /* synthetic */ SportRecordViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordViewModel$queryRunningPostureVideoSource$1(SportRecordViewModel sportRecordViewModel, Continuation<? super SportRecordViewModel$queryRunningPostureVideoSource$1> continuation) {
        super(2, continuation);
        this.this$0 = sportRecordViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordViewModel$queryRunningPostureVideoSource$1(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        String data;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SportRecordViewModel sportRecordViewModel = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                SportRecordRepository sportRecordRepository = sportRecordViewModel.sportRecordRepository;
                this.I$0 = 0;
                this.label = 1;
                obj = sportRecordRepository.d(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM4889constructorimpl = Result.m4889constructorimpl((NetResult) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        SportRecordViewModel sportRecordViewModel2 = this.this$0;
        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
            NetResult netResult = (NetResult) objM4889constructorimpl;
            if (netResult.isSucceed()) {
                f2b.o("SportRecordViewModel", "queryRunningPostureVideoSource() succeed");
                v2l.NetConfig netConfig = (v2l.NetConfig) netResult.body;
                if (netConfig != null && (data = netConfig.getData()) != null) {
                    List<RunningPostureVideoEntity> list = null;
                    try {
                        if (data.length() != 0) {
                            list = (List) new Gson().fromJson(data, new TypeToken<List<? extends RunningPostureVideoEntity>>() { // from class: com.heytap.sports.record.details.vm.SportRecordViewModel$queryRunningPostureVideoSource$1$invokeSuspend$lambda$2$$inlined$toListObj$1
                            }.getType());
                        }
                    } catch (JsonSyntaxException e) {
                        iha.c("toListObj error " + e.getMessage() + " > " + data);
                    }
                    if (list != null) {
                        sportRecordViewModel2.Z().setValue(list);
                    }
                }
            } else {
                f2b.o("SportRecordViewModel", "queryRunningPostureVideoSource() err:" + netResult.errorCode);
            }
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("SportRecordViewModel", "coroutineContext throwable:" + thM4892exceptionOrNullimpl.getMessage() + " " + thM4892exceptionOrNullimpl.getCause());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordViewModel$queryRunningPostureVideoSource$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
