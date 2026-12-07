package com.heytap.sports.record.list;

import android.graphics.Bitmap;
import androidx.compose.runtime.MutableState;
import com.heytap.sports.home.util.RecordDataRepository;
import com.oplus.aiunit.vision.SportItemUiInfo;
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
@DebugMetadata(c = "com.heytap.sports.record.list.SportRecordListFragment$SportRecordsList$1$1$2$3$1$1", f = "SportRecordListFragment.kt", i = {}, l = {391}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportRecordListFragment$SportRecordsList$1$1$2$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Bitmap> $bitmap$delegate;
    final /* synthetic */ SportItemUiInfo $itemData;
    Object L$0;
    int label;
    final /* synthetic */ SportRecordListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordListFragment$SportRecordsList$1$1$2$3$1$1(SportRecordListFragment sportRecordListFragment, SportItemUiInfo sportItemUiInfo, MutableState<Bitmap> mutableState, Continuation<? super SportRecordListFragment$SportRecordsList$1$1$2$3$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sportRecordListFragment;
        this.$itemData = sportItemUiInfo;
        this.$bitmap$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordListFragment$SportRecordsList$1$1$2$3$1$1(this.this$0, this.$itemData, this.$bitmap$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableState<Bitmap> mutableState;
        Bitmap bitmap;
        MutableState<Bitmap> mutableState2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableState = this.$bitmap$delegate;
            bitmap = (Bitmap) this.this$0.trackImgMap.get(this.$itemData.getRecordId());
            if (bitmap == null) {
                RecordDataRepository recordDataRepository = new RecordDataRepository();
                String recordId = this.$itemData.getRecordId();
                boolean isFatMode = this.$itemData.getIsFatMode();
                this.L$0 = mutableState;
                this.label = 1;
                Object objA = recordDataRepository.a(recordId, isFatMode, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableState2 = mutableState;
                obj = objA;
            }
            SportRecordListFragment.k1(mutableState, bitmap);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableState2 = (MutableState) this.L$0;
        ResultKt.throwOnFailure(obj);
        bitmap = (Bitmap) obj;
        if (bitmap != null) {
            SportRecordListFragment sportRecordListFragment = this.this$0;
            SportItemUiInfo sportItemUiInfo = this.$itemData;
            sportRecordListFragment.trackImgMap.put(sportItemUiInfo.getRecordId(), bitmap);
            f2b.c("SportRecordListFragment", "SportRecordsList() : getTrackBitmap(" + sportRecordListFragment.trackImgMap.size() + ") id=" + sportItemUiInfo.getRecordId());
        } else {
            bitmap = null;
        }
        mutableState = mutableState2;
        SportRecordListFragment.k1(mutableState, bitmap);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordListFragment$SportRecordsList$1$1$2$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
