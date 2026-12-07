package com.heytap.sports.home.frag.badminton;

import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.SportsHomeRecordData;
import java.util.List;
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
@DebugMetadata(c = "com.heytap.sports.home.frag.badminton.BadmintonHomeVM$queryLatestRecord$1", f = "BadmintonHomeVM.kt", i = {}, l = {63}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class BadmintonHomeVM$queryLatestRecord$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ BadmintonHomeVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BadmintonHomeVM$queryLatestRecord$1(BadmintonHomeVM badmintonHomeVM, Continuation<? super BadmintonHomeVM$queryLatestRecord$1> continuation) {
        super(2, continuation);
        this.this$0 = badmintonHomeVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BadmintonHomeVM$queryLatestRecord$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData<SportsHomeRecordData> mutableLiveData;
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableLiveData<SportsHomeRecordData> mutableLiveDataT = this.this$0.t();
            BadmintonHomeRepo badmintonHomeRepo = this.this$0.repository;
            this.L$0 = mutableLiveDataT;
            this.J$0 = 0L;
            this.label = 1;
            Object objB = badmintonHomeRepo.b(this);
            if (objB == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objB;
            mutableLiveData = mutableLiveDataT;
            j = 0;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = this.J$0;
            mutableLiveData = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
            j = j2;
        }
        mutableLiveData.postValue(new SportsHomeRecordData(j, (List) obj, 1, null));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BadmintonHomeVM$queryLatestRecord$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
