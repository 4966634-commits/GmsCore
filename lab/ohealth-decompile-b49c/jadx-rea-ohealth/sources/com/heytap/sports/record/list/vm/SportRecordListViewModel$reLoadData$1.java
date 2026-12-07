package com.heytap.sports.record.list.vm;

import com.heytap.sporthealth.blib.data.NetResult;
import com.oplus.aiunit.vision.eek;
import com.oplus.aiunit.vision.f2b;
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
@DebugMetadata(c = "com.heytap.sports.record.list.vm.SportRecordListViewModel$reLoadData$1", f = "SportRecordListViewModel.kt", i = {0, 1, 2}, l = {81, 86, 88}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes7.dex */
public final class SportRecordListViewModel$reLoadData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Long $loadDateTime;
    final /* synthetic */ int $sportMode;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SportRecordListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordListViewModel$reLoadData$1(SportRecordListViewModel sportRecordListViewModel, int i, Long l, Continuation<? super SportRecordListViewModel$reLoadData$1> continuation) {
        super(2, continuation);
        this.this$0 = sportRecordListViewModel;
        this.$sportMode = i;
        this.$loadDateTime = l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SportRecordListViewModel$reLoadData$1 sportRecordListViewModel$reLoadData$1 = new SportRecordListViewModel$reLoadData$1(this.this$0, this.$sportMode, this.$loadDateTime, continuation);
        sportRecordListViewModel$reLoadData$1.L$0 = obj;
        return sportRecordListViewModel$reLoadData$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007d, code lost:
    
        if (r11 == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0095, code lost:
    
        if (r11 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4 A[Catch: all -> 0x00bb, TryCatch #0 {all -> 0x00bb, blocks: (B:28:0x00a3, B:30:0x00ac, B:32:0x00b3, B:38:0x00be, B:40:0x00c6, B:39:0x00c4), top: B:46:0x00a3 }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        List list;
        Object bVar;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportRecordListViewModel sportRecordListViewModel = this.this$0;
            int i2 = this.$sportMode;
            this.L$0 = coroutineScope;
            this.label = 1;
            if (sportRecordListViewModel.I(i2, this) != coroutine_suspended) {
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
                list = (List) ((NetResult) obj).body;
                SportRecordListViewModel sportRecordListViewModel2 = this.this$0;
                synchronized (coroutineScope) {
                    if (list != null) {
                        try {
                            if (list.isEmpty()) {
                                bVar = eek.a.a;
                            } else {
                                if (list.size() < 30 || list.size() % 30 != 0) {
                                    z = false;
                                }
                                bVar = new eek.b(list, z);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    sportRecordListViewModel2.mSportListDataLiveData.postValue(bVar);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            list = (List) obj;
            SportRecordListViewModel sportRecordListViewModel22 = this.this$0;
            synchronized (coroutineScope) {
            }
        }
        this.this$0.mCurrentPage = 1;
        f2b.c("SportRecordListViewModel", "发起查询 currentPage:" + this.this$0.mCurrentPage + " loadDateTime:" + this.$loadDateTime);
        Long l = this.$loadDateTime;
        if (l != null) {
            SportRecordListViewModel sportRecordListViewModel3 = this.this$0;
            int i3 = this.$sportMode;
            long jLongValue = l.longValue();
            this.L$0 = coroutineScope;
            this.label = 2;
            obj = sportRecordListViewModel3.H(i3, jLongValue, this);
        } else {
            SportRecordListViewModel sportRecordListViewModel4 = this.this$0;
            int i4 = this.$sportMode;
            int i5 = (sportRecordListViewModel4.mCurrentPage - 1) * 30;
            this.L$0 = coroutineScope;
            this.label = 3;
            obj = sportRecordListViewModel4.M(i4, i5, this);
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordListViewModel$reLoadData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
