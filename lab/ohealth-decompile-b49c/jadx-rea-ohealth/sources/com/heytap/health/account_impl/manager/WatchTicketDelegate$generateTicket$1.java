package com.heytap.health.account_impl.manager;

import android.app.Activity;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.heytap.health.account.IAccount;
import com.heytap.health.account.VerifyBusinessType;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.accountsdk.base.account.beans.AcAccountToken;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.account.ticket.AcTicketManager;
import com.oplus.accountsdk.base.account.ticket.AcTicketParam;
import com.oplus.accountsdk.base.account.ticket.api.bean.AcTicketResponse;
import com.oplus.aiunit.vision.VerifyResult;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fo9;
import com.oplus.aiunit.vision.nbo;
import com.oplus.aiunit.vision.nm;
import com.oplus.aiunit.vision.xs9;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.account_impl.manager.WatchTicketDelegate$generateTicket$1", f = "WatchTicketDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class WatchTicketDelegate$generateTicket$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ fo9 $accountClient;
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $appId;
    final /* synthetic */ String $appKey;
    final /* synthetic */ boolean $autoVerifyIfNeeded;
    final /* synthetic */ IAccount.a<nm> $callback;
    final /* synthetic */ String $guid;
    final /* synthetic */ boolean $hasInvokeLogin;
    int label;
    final /* synthetic */ WatchTicketDelegate this$0;

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/account_impl/manager/WatchTicketDelegate$generateTicket$1$a", "Lcom/oplus/aiunit/vision/xs9;", "", "Q6", "()V", "onLogout", "M5", "", NotificationCompat.CATEGORY_MESSAGE, "G1", "(Ljava/lang/String;)V", "account_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements xs9 {
        public final /* synthetic */ WatchTicketDelegate i;
        public final /* synthetic */ Activity j;
        public final /* synthetic */ fo9 k;
        public final /* synthetic */ String l;
        public final /* synthetic */ String m;
        public final /* synthetic */ String n;
        public final /* synthetic */ IAccount.a<nm> o;
        public final /* synthetic */ boolean p;

        public a(WatchTicketDelegate watchTicketDelegate, Activity activity, fo9 fo9Var, String str, String str2, String str3, IAccount.a<nm> aVar, boolean z) {
            this.i = watchTicketDelegate;
            this.j = activity;
            this.k = fo9Var;
            this.l = str;
            this.m = str2;
            this.n = str3;
            this.o = aVar;
            this.p = z;
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void G1(String msg) {
            f2b.c("WatchTicketDelegate", "generateTicket onLoginFailed");
            bm.a().t(this);
            this.o.a(new nm(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, "", "", this.l, this.m));
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void M5() {
            f2b.c("WatchTicketDelegate", "generateTicket onLoginCancel");
            bm.a().t(this);
            this.o.a(new nm(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE, "", "", this.l, this.m));
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void Q6() {
            f2b.c("WatchTicketDelegate", "generateTicket onLoginSuccess");
            bm.a().t(this);
            this.i.c(this.j, this.k, this.l, this.m, this.n, this.o, true, this.p);
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void onLogout() {
            f2b.c("WatchTicketDelegate", "generateTicket onLogout");
            bm.a().t(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/health/account_impl/manager/WatchTicketDelegate$generateTicket$1$b", "Lcom/oplus/aiunit/vision/xs9;", "", "Q6", "()V", "onLogout", "M5", "", NotificationCompat.CATEGORY_MESSAGE, "G1", "(Ljava/lang/String;)V", "account_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements xs9 {
        public final /* synthetic */ WatchTicketDelegate i;
        public final /* synthetic */ Activity j;
        public final /* synthetic */ fo9 k;
        public final /* synthetic */ String l;
        public final /* synthetic */ String m;
        public final /* synthetic */ String n;
        public final /* synthetic */ IAccount.a<nm> o;
        public final /* synthetic */ boolean p;

        public b(WatchTicketDelegate watchTicketDelegate, Activity activity, fo9 fo9Var, String str, String str2, String str3, IAccount.a<nm> aVar, boolean z) {
            this.i = watchTicketDelegate;
            this.j = activity;
            this.k = fo9Var;
            this.l = str;
            this.m = str2;
            this.n = str3;
            this.o = aVar;
            this.p = z;
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void G1(String msg) {
            f2b.c("WatchTicketDelegate", "generateTicket onLoginFailed");
            bm.a().t(this);
            this.o.a(new nm(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, "", "", this.l, this.m));
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void M5() {
            f2b.c("WatchTicketDelegate", "generateTicket onLoginCancel");
            bm.a().t(this);
            this.o.a(new nm(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_NO_RUNNING_SPORT_VALUE, "", "", this.l, this.m));
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void Q6() {
            f2b.c("WatchTicketDelegate", "generateTicket onLoginSuccess");
            bm.a().t(this);
            this.i.c(this.j, this.k, this.l, this.m, this.n, this.o, true, this.p);
        }

        @Override // com.oplus.aiunit.vision.xs9
        public void onLogout() {
            f2b.c("WatchTicketDelegate", "generateTicket onLogout");
            bm.a().t(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchTicketDelegate$generateTicket$1(fo9 fo9Var, String str, String str2, Activity activity, IAccount.a<nm> aVar, String str3, boolean z, boolean z2, WatchTicketDelegate watchTicketDelegate, Continuation<? super WatchTicketDelegate$generateTicket$1> continuation) {
        super(2, continuation);
        this.$accountClient = fo9Var;
        this.$appKey = str;
        this.$guid = str2;
        this.$activity = activity;
        this.$callback = aVar;
        this.$appId = str3;
        this.$autoVerifyIfNeeded = z;
        this.$hasInvokeLogin = z2;
        this.this$0 = watchTicketDelegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(WatchTicketDelegate watchTicketDelegate, Activity activity, AcTicketParam acTicketParam, IAccount.a aVar, String str, String str2, VerifyResult verifyResult) {
        BuildersKt__Builders_commonKt.launch$default(watchTicketDelegate.scope, null, null, new WatchTicketDelegate$generateTicket$1$1$1(verifyResult, activity, acTicketParam, aVar, str, str2, null), 3, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchTicketDelegate$generateTicket$1(this.$accountClient, this.$appKey, this.$guid, this.$activity, this.$callback, this.$appId, this.$autoVerifyIfNeeded, this.$hasInvokeLogin, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$accountClient.isLogin()) {
            AcApiResponse<AcAccountToken> accountToken = this.$accountClient.getAccountToken();
            f2b.o("WatchTicketDelegate", "generateTicket getAccountToken code=" + accountToken.getCode());
            if (accountToken.isSuccess()) {
                String token = accountToken.getData().getToken();
                final AcTicketParam acTicketParamF = new AcTicketParam.b().h(this.$appKey).k(token).i(accountToken.getData().getDeviceId()).j("WATCH_RTOS_LOGIN").g(this.$guid).f();
                AcApiResponse<AcTicketResponse> acApiResponseGenerateTicket = AcTicketManager.generateTicket(this.$activity, acTicketParamF, true);
                Intrinsics.checkNotNullExpressionValue(acApiResponseGenerateTicket, "generateTicket(...)");
                if (!acApiResponseGenerateTicket.isSuccess() || TextUtils.isEmpty(acApiResponseGenerateTicket.getData().getTicket())) {
                    f2b.g("WatchTicketDelegate", "generateTicket fail, response=" + acApiResponseGenerateTicket);
                    int code = acApiResponseGenerateTicket.getCode();
                    if (code == 103201) {
                        if (!this.$autoVerifyIfNeeded) {
                            this.$callback.a(new nm(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_INVALID_PARAM_VALUE, "", "", this.$appId, this.$appKey));
                            return Unit.INSTANCE;
                        }
                        nbo nboVar = new nbo();
                        Activity activity = this.$activity;
                        String str = this.$appId;
                        String str2 = this.$appKey;
                        Intrinsics.checkNotNull(token);
                        VerifyBusinessType verifyBusinessType = VerifyBusinessType.GENERATE_ACCOUNT_TICKET;
                        final WatchTicketDelegate watchTicketDelegate = this.this$0;
                        final Activity activity2 = this.$activity;
                        final IAccount.a<nm> aVar = this.$callback;
                        final String str3 = this.$appId;
                        final String str4 = this.$appKey;
                        nboVar.c(activity, str, str2, token, verifyBusinessType, new IAccount.a() { // from class: com.heytap.health.account_impl.manager.a
                            @Override // com.heytap.health.account.IAccount.a
                            public final void a(Object obj2) {
                                WatchTicketDelegate$generateTicket$1.invokeSuspend$lambda$0(watchTicketDelegate, activity2, acTicketParamF, aVar, str3, str4, (VerifyResult) obj2);
                            }
                        });
                    } else if (code == ResponseEnum.NET_ACCOUNT_EXPIRED.code || code == 3040) {
                        f2b.o("WatchTicketDelegate", "token invalid, reLogin, autoVerifyIfNeeded=" + this.$autoVerifyIfNeeded);
                        if (this.$hasInvokeLogin || !this.$autoVerifyIfNeeded) {
                            this.$callback.a(new nm(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, "", "", this.$appId, this.$appKey));
                        } else {
                            bm.a().w(new a(this.this$0, this.$activity, this.$accountClient, this.$appId, this.$appKey, this.$guid, this.$callback, this.$autoVerifyIfNeeded));
                            this.this$0.login.run();
                        }
                    } else {
                        this.$callback.a(new nm(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, "", "", this.$appId, this.$appKey));
                    }
                } else {
                    f2b.o("WatchTicketDelegate", "generateTicket success");
                    this.$callback.a(new nm(100000, acApiResponseGenerateTicket.getData().getTicket(), acApiResponseGenerateTicket.getData().getUserCountry(), this.$appId, this.$appKey));
                }
                return Unit.INSTANCE;
            }
        }
        f2b.o("WatchTicketDelegate", "generateTicket isLogin=" + this.$accountClient.isLogin() + ", hasInvokeLogin=" + this.$hasInvokeLogin + ", autoVerifyIfNeeded=" + this.$autoVerifyIfNeeded);
        if (this.$hasInvokeLogin || !this.$autoVerifyIfNeeded) {
            this.$callback.a(new nm(ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_FAILED_VALUE, "", "", this.$appId, this.$appKey));
        } else {
            bm.a().w(new b(this.this$0, this.$activity, this.$accountClient, this.$appId, this.$appKey, this.$guid, this.$callback, this.$autoVerifyIfNeeded));
            this.this$0.login.run();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WatchTicketDelegate$generateTicket$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
