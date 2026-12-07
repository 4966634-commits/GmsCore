package com.heytap.health.wallet.entrance.vmodel;

import com.heytap.health.wallet.bean.CardPackageListRspVo;
import com.heytap.health.wallet.bean.CardPackageRspVo;
import com.heytap.health.wallet.model.response.PayCardInfo;
import com.heytap.health.wallet.repository.OperateCardRepositoryKt;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.y1b;
import com.oppo.lib.common.R;
import com.oppo.wear.wallet.proto.GetCardInfo;
import com.oppo.wear.wallet.proto.OverSeasCardConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.wallet.entrance.vmodel.CardPackageViewModel$cardPkgAsync$1", f = "CardPackageViewModel.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCardPackageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardPackageViewModel.kt\ncom/heytap/health/wallet/entrance/vmodel/CardPackageViewModel$cardPkgAsync$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
/* loaded from: classes10.dex */
public final class CardPackageViewModel$cardPkgAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ CardPackageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardPackageViewModel$cardPkgAsync$1(CardPackageViewModel cardPackageViewModel, Continuation<? super CardPackageViewModel$cardPkgAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = cardPackageViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardPackageViewModel$cardPkgAsync$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CardPackageRspVo cardPackageRspVo;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = OperateCardRepositoryKt.f(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        GetCardInfo.GetCardInfoResponse getCardInfoResponse = (GetCardInfo.GetCardInfoResponse) obj;
        if (getCardInfoResponse == null) {
            y1b.b(this.this$0.TAG, "cardPkgAsync getFromDevice is null");
            cardPackageRspVo = new CardPackageRspVo();
            cardPackageRspVo.setName(jf8.b().getResources().getString(R.string.entrance_card));
            cardPackageRspVo.setSubName(jf8.b().getResources().getString(R.string.wallet_card_package_message));
            cardPackageRspVo.setCardType("3");
        } else {
            List<OverSeasCardConstant.PayCardInfo> cardInfoList = getCardInfoResponse.getCardInfoList();
            List list = cardInfoList != null ? CollectionsKt.toList(cardInfoList) : null;
            List<PayCardInfo> listU = list != null ? this.this$0.u(list) : null;
            cardPackageRspVo = new CardPackageRspVo();
            cardPackageRspVo.setName(jf8.b().getResources().getString(R.string.entrance_card));
            cardPackageRspVo.setSubName(jf8.b().getResources().getString(R.string.wallet_card_package_message));
            cardPackageRspVo.setCardType("3");
            cardPackageRspVo.setPayCardInfos(listU);
        }
        CardPackageViewModel cardPackageViewModel = this.this$0;
        CardPackageListRspVo cardPackageListRspVo = new CardPackageListRspVo();
        cardPackageListRspVo.setCardPackageRspVoList(CollectionsKt.listOf(cardPackageRspVo));
        cardPackageViewModel.B(cardPackageListRspVo);
        y1b.b(this.this$0.TAG, "cardPkgAsync getFromDevice cardPkg = " + this.this$0.getCardPkg());
        this.this$0._initDevInfoState.postValue(DevInfoState.SUCCESS);
        return Boxing.boxBoolean(true);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((CardPackageViewModel$cardPkgAsync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
