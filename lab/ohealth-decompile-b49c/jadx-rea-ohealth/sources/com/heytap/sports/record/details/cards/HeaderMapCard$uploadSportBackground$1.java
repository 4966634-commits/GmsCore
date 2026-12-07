package com.heytap.sports.record.details.cards;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.heytap.health.base.resource.ResourceBean;
import com.heytap.sports.record.details.cards.HeaderMapCard;
import com.heytap.sports.record.details.vm.SportChartDataViewModel;
import com.oplus.aiunit.vision.efk;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.cards.HeaderMapCard$uploadSportBackground$1", f = "HeaderMapCard.kt", i = {0, 0}, l = {344}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u241", "$i$a$-run-HeaderMapCard$uploadSportBackground$1$1"}, s = {"L$1", "I$0"})
/* loaded from: classes7.dex */
public final class HeaderMapCard$uploadSportBackground$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ HeaderMapCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderMapCard$uploadSportBackground$1(HeaderMapCard headerMapCard, Continuation<? super HeaderMapCard$uploadSportBackground$1> continuation) {
        super(2, continuation);
        this.this$0 = headerMapCard;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1$lambda$0(HeaderMapCard headerMapCard, Bitmap bitmap) {
        headerMapCard.sportBackgroundBitmap = bitmap;
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HeaderMapCard$uploadSportBackground$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SportChartDataViewModel sportChartDataViewModel;
        final HeaderMapCard headerMapCard;
        String fileUrl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SportChartDataViewModel viewModel = this.this$0.getViewModel();
            if (viewModel != null) {
                HeaderMapCard headerMapCard2 = this.this$0;
                int iB = efk.b(headerMapCard2.getMSportMode(), headerMapCard2.getMOneTimeSport().getDeviceType());
                this.L$0 = headerMapCard2;
                this.L$1 = viewModel;
                this.I$0 = 0;
                this.label = 1;
                Object objO0 = viewModel.o0(iB, this);
                if (objO0 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sportChartDataViewModel = viewModel;
                obj = objO0;
                headerMapCard = headerMapCard2;
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        sportChartDataViewModel = (SportChartDataViewModel) this.L$1;
        headerMapCard = (HeaderMapCard) this.L$0;
        ResultKt.throwOnFailure(obj);
        ResourceBean resourceBean = (ResourceBean) obj;
        if (headerMapCard.getMContext() != null && (fileUrl = resourceBean.getFileUrl()) != null && fileUrl.length() != 0) {
            Context mContext = headerMapCard.getMContext();
            Intrinsics.checkNotNull(mContext);
            String fileUrl2 = resourceBean.getFileUrl();
            if (fileUrl2 == null) {
                fileUrl2 = "";
            }
            MutableLiveData<Bitmap> mutableLiveDataM0 = sportChartDataViewModel.m0(mContext, fileUrl2);
            Object mContext2 = headerMapCard.getMContext();
            Intrinsics.checkNotNull(mContext2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveDataM0.observe((LifecycleOwner) mContext2, new HeaderMapCard.b(new Function1() { // from class: com.heytap.sports.record.details.cards.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return HeaderMapCard$uploadSportBackground$1.invokeSuspend$lambda$1$lambda$0(headerMapCard, (Bitmap) obj2);
                }
            }));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HeaderMapCard$uploadSportBackground$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
