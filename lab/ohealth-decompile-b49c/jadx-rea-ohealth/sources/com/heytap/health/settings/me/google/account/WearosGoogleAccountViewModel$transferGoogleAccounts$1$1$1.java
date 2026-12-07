package com.heytap.health.settings.me.google.account;

import com.google.android.libraries.wear.common.stream.SingleValueStream;
import com.google.android.libraries.wear.companion.accounts.AccountsTransferResult;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.me.google.account.WearosGoogleAccountViewModel$transferGoogleAccounts$1$1$1", f = "WearosGoogleAccountViewModel.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class WearosGoogleAccountViewModel$transferGoogleAccounts$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SingleValueStream<AccountsTransferResult> $it;
    int label;
    final /* synthetic */ WearosGoogleAccountViewModel this$0;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements FlowCollector {
        public final /* synthetic */ WearosGoogleAccountViewModel i;

        public a(WearosGoogleAccountViewModel wearosGoogleAccountViewModel) {
            this.i = wearosGoogleAccountViewModel;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AccountsTransferResult accountsTransferResult, Continuation<? super Unit> continuation) {
            this.i.mDeviceStateLiveData.postValue(DevicePageType.NORMAL);
            this.i.transferGoogleAccountsLiveData.postValue(accountsTransferResult.getResult());
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WearosGoogleAccountViewModel$transferGoogleAccounts$1$1$1(SingleValueStream<? extends AccountsTransferResult> singleValueStream, WearosGoogleAccountViewModel wearosGoogleAccountViewModel, Continuation<? super WearosGoogleAccountViewModel$transferGoogleAccounts$1$1$1> continuation) {
        super(2, continuation);
        this.$it = singleValueStream;
        this.this$0 = wearosGoogleAccountViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WearosGoogleAccountViewModel$transferGoogleAccounts$1$1$1(this.$it, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow<AccountsTransferResult> flow = this.$it.toFlow();
            a aVar = new a(this.this$0);
            this.label = 1;
            if (flow.collect(aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WearosGoogleAccountViewModel$transferGoogleAccounts$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
