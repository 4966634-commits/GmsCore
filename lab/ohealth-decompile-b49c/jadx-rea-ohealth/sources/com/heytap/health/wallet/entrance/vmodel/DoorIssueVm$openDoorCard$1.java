package com.heytap.health.wallet.entrance.vmodel;

import androidx.lifecycle.MutableLiveData;
import com.heytap.health.wallet.repository.OperateCardRepositoryKt;
import com.oplus.aiunit.vision.CreateCardError;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.y1b;
import com.oppo.lib.common.R;
import com.oppo.wear.wallet.proto.OperateCard;
import com.oppo.wear.wallet.proto.OverSeasCardConstant;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.wallet.entrance.vmodel.DoorIssueVm$openDoorCard$1", f = "DoorIssueVm.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class DoorIssueVm$openDoorCard$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DoorIssueVm this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoorIssueVm$openDoorCard$1(DoorIssueVm doorIssueVm, Continuation<? super DoorIssueVm$openDoorCard$1> continuation) {
        super(2, continuation);
        this.this$0 = doorIssueVm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DoorIssueVm$openDoorCard$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OverSeasCardConstant.State state;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        OverSeasCardConstant.OperateErrorCode code = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String operate_open_card = this.this$0.getOPERATE_OPEN_CARD();
            this.label = 1;
            obj = OperateCardRepositoryKt.j(operate_open_card, null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        OperateCard.OperateCardResponse operateCardResponse = (OperateCard.OperateCardResponse) obj;
        if (operateCardResponse != null && (state = operateCardResponse.getState()) != null) {
            code = state.getCode();
        }
        y1b.b("DoorIssueVm", "openDoorCard code = " + code);
        if (code == OverSeasCardConstant.OperateErrorCode.OPERATE_ERROR_CODE_SUCCESS) {
            this.this$0._createCardResult.postValue(Boxing.boxBoolean(true));
        } else {
            this.this$0._createCardResult.postValue(Boxing.boxBoolean(false));
            MutableLiveData mutableLiveData = this.this$0._createCardError;
            String string = jf8.b().getString(R.string.entrance_card_open_fail_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = jf8.b().getString(R.string.entrance_card_open_fail_desc);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            mutableLiveData.postValue(new CreateCardError(string, string2, -1));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DoorIssueVm$openDoorCard$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
