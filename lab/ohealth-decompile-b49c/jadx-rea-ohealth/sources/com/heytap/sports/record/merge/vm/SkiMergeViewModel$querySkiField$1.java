package com.heytap.sports.record.merge.vm;

import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.heytap.sporthealth.blib.data.NetResult;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.kqi;
import com.oplus.aiunit.vision.sqi;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.merge.vm.SkiMergeViewModel$querySkiField$1", f = "SkiMergeViewModel.kt", i = {0}, l = {140}, m = "invokeSuspend", n = {"$i$a$-runCatching-SkiMergeViewModel$querySkiField$1$1"}, s = {"I$0"})
@SourceDebugExtension({"SMAP\nSkiMergeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkiMergeViewModel.kt\ncom/heytap/sports/record/merge/vm/SkiMergeViewModel$querySkiField$1\n+ 2 Expand.kt\ncom/heytap/sporthealth/blib/helper/ExpandKt\n*L\n1#1,163:1\n51#2,10:164\n*S KotlinDebug\n*F\n+ 1 SkiMergeViewModel.kt\ncom/heytap/sports/record/merge/vm/SkiMergeViewModel$querySkiField$1\n*L\n145#1:164,10\n*E\n"})
/* loaded from: classes7.dex */
public final class SkiMergeViewModel$querySkiField$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int label;
    final /* synthetic */ SkiMergeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkiMergeViewModel$querySkiField$1(SkiMergeViewModel skiMergeViewModel, Continuation<? super SkiMergeViewModel$querySkiField$1> continuation) {
        super(2, continuation);
        this.this$0 = skiMergeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkiMergeViewModel$querySkiField$1(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM4889constructorimpl;
        String data;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SkiMergeViewModel skiMergeViewModel = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                sqi sqiVar = skiMergeViewModel.mRepository;
                this.I$0 = 0;
                this.label = 1;
                obj = sqiVar.c(this);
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
        SkiMergeViewModel skiMergeViewModel2 = this.this$0;
        if (Result.m4896isSuccessimpl(objM4889constructorimpl)) {
            NetResult netResult = (NetResult) objM4889constructorimpl;
            if (netResult.isSucceed()) {
                v2l.NetConfig netConfig = (v2l.NetConfig) netResult.body;
                if (netConfig == null || (data = netConfig.getData()) == null) {
                    data = "{}";
                }
                String strOptString = new JSONObject(data).optString("705", "");
                f2b.c("SkiMergeViewModel", "querySkiField body:" + strOptString);
                MutableLiveData mutableLiveData = skiMergeViewModel2.mSkiFieldData;
                Intrinsics.checkNotNull(strOptString);
                try {
                } catch (JsonSyntaxException e) {
                    iha.c("toListObj error " + e.getMessage() + " > " + strOptString);
                }
                if (strOptString.length() == 0) {
                    list = null;
                    mutableLiveData.postValue(list);
                } else {
                    list = (List) new Gson().fromJson(strOptString, new TypeToken<List<? extends kqi>>() { // from class: com.heytap.sports.record.merge.vm.SkiMergeViewModel$querySkiField$1$invokeSuspend$lambda$1$$inlined$toListObj$1
                    }.getType());
                    mutableLiveData.postValue(list);
                }
            } else {
                skiMergeViewModel2.mSkiFieldData.postValue(null);
            }
            f2b.o("SkiMergeViewModel", "querySkiField result = " + netResult.errorCode);
        }
        SkiMergeViewModel skiMergeViewModel3 = this.this$0;
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.g("SkiMergeViewModel", "coroutineContext throwable:" + thM4892exceptionOrNullimpl.getMessage() + " " + thM4892exceptionOrNullimpl.getCause());
            skiMergeViewModel3.mSkiFieldData.postValue(null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SkiMergeViewModel$querySkiField$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
