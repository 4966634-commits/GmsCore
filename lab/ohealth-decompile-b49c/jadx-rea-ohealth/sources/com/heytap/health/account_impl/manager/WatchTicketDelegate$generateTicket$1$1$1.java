package com.heytap.health.account_impl.manager;

import android.app.Activity;
import android.text.TextUtils;
import com.heytap.health.account.IAccount;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.account.ticket.AcTicketManager;
import com.oplus.accountsdk.base.account.ticket.AcTicketParam;
import com.oplus.accountsdk.base.account.ticket.api.bean.AcTicketResponse;
import com.oplus.aiunit.vision.VerifyResult;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.nm;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.account_impl.manager.WatchTicketDelegate$generateTicket$1$1$1", f = "WatchTicketDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class WatchTicketDelegate$generateTicket$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $appId;
    final /* synthetic */ String $appKey;
    final /* synthetic */ IAccount.a<nm> $callback;
    final /* synthetic */ AcTicketParam $ticketParam;
    final /* synthetic */ VerifyResult $verifyResult;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchTicketDelegate$generateTicket$1$1$1(VerifyResult verifyResult, Activity activity, AcTicketParam acTicketParam, IAccount.a<nm> aVar, String str, String str2, Continuation<? super WatchTicketDelegate$generateTicket$1$1$1> continuation) {
        super(2, continuation);
        this.$verifyResult = verifyResult;
        this.$activity = activity;
        this.$ticketParam = acTicketParam;
        this.$callback = aVar;
        this.$appId = str;
        this.$appKey = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchTicketDelegate$generateTicket$1$1$1(this.$verifyResult, this.$activity, this.$ticketParam, this.$callback, this.$appId, this.$appKey, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        String str;
        String str2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.c("WatchTicketDelegate", "verifyResult=" + this.$verifyResult);
        boolean success = this.$verifyResult.getSuccess();
        int i2 = ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE;
        if (success) {
            AcApiResponse<AcTicketResponse> acApiResponseGenerateTicket = AcTicketManager.generateTicket(this.$activity, this.$ticketParam, true);
            Intrinsics.checkNotNullExpressionValue(acApiResponseGenerateTicket, "generateTicket(...)");
            if (acApiResponseGenerateTicket.isSuccess() && !TextUtils.isEmpty(acApiResponseGenerateTicket.getData().getTicket())) {
                f2b.o("WatchTicketDelegate", "generateTicket reGenerate success");
                String ticket = acApiResponseGenerateTicket.getData().getTicket();
                Intrinsics.checkNotNull(ticket);
                String userCountry = acApiResponseGenerateTicket.getData().getUserCountry();
                str = ticket;
                i = 100000;
                str2 = userCountry != null ? userCountry : "";
                this.$callback.a(new nm(i, str, str2, this.$appId, this.$appKey));
                return Unit.INSTANCE;
            }
            f2b.g("WatchTicketDelegate", "generateTicket reGenerate fail, response=" + acApiResponseGenerateTicket);
        } else if (this.$verifyResult.getIsCancel()) {
            i2 = ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE;
        }
        i = i2;
        str = "";
        str2 = str;
        this.$callback.a(new nm(i, str, str2, this.$appId, this.$appKey));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WatchTicketDelegate$generateTicket$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
