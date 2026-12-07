package com.heytap.sports.home;

import android.graphics.Bitmap;
import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.sports.home.util.RecordDataRepository;
import com.oplus.aiunit.vision.o1l;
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
@DebugMetadata(c = "com.heytap.sports.home.SportsHomeViewModel$findRunningRecord$1$1$1", f = "SportsHomeViewModel.kt", i = {0, 0}, l = {356}, m = "invokeSuspend", n = {"it", "$i$a$-let-SportsHomeViewModel$findRunningRecord$1$1$1$1"}, s = {"L$0", "I$0"})
/* loaded from: classes7.dex */
public final class SportsHomeViewModel$findRunningRecord$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TrackMetadataStat $record;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ SportsHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeViewModel$findRunningRecord$1$1$1(SportsHomeViewModel sportsHomeViewModel, TrackMetadataStat trackMetadataStat, Continuation<? super SportsHomeViewModel$findRunningRecord$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sportsHomeViewModel;
        this.$record = trackMetadataStat;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportsHomeViewModel$findRunningRecord$1$1$1(this.this$0, this.$record, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        Bitmap bitmap;
        String clientDataId;
        MutableLiveData mutableLiveData2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableLiveData = this.this$0.oRunRecordTrickBitmap;
            TrackMetadataStat trackMetadataStat = this.$record;
            if (trackMetadataStat == null || (clientDataId = trackMetadataStat.getClientDataId()) == null) {
                bitmap = null;
                mutableLiveData.postValue(bitmap);
                return Unit.INSTANCE;
            }
            SportsHomeViewModel sportsHomeViewModel = this.this$0;
            TrackMetadataStat trackMetadataStat2 = this.$record;
            RecordDataRepository recordDataRepository = sportsHomeViewModel.trackBitmapRepository;
            boolean zB = o1l.b(trackMetadataStat2);
            this.L$0 = SpillingKt.nullOutSpilledVariable(clientDataId);
            this.L$1 = mutableLiveData;
            this.I$0 = 0;
            this.label = 1;
            Object objA = recordDataRepository.a(clientDataId, zB, this);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableLiveData2 = mutableLiveData;
            obj = objA;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData2 = (MutableLiveData) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        bitmap = (Bitmap) obj;
        mutableLiveData = mutableLiveData2;
        mutableLiveData.postValue(bitmap);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportsHomeViewModel$findRunningRecord$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
