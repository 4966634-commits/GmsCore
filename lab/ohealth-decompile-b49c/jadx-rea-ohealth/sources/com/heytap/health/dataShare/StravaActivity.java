package com.heytap.health.dataShare;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.extractor.ts.TsExtractor;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.transition.platform.MaterialContainerTransform;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.sp.MultiProgressDataStoreRepository;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.dialog.BaseNearAlertDialog;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.health.dataShare.strava.data.StravaApiService;
import com.heytap.health.dataShare.strava.data.entity.ATEntity;
import com.heytap.health.dataShare.strava.data.entity.RFTEntity;
import com.heytap.health.dataShare.strava.data.rsp.DeAuthRsp;
import com.heytap.health.dataShare.strava.data.rsp.TokenExchangeRsp;
import com.heytap.health.dataShare.strava.data.utils.AccessTokenUtil;
import com.heytap.health.dataShare.strava.data.utils.AuthValueUtil;
import com.heytap.health.dataShare.strava.data.utils.UploadFilesToStrava;
import com.heytap.health.health.impl.R$id;
import com.heytap.health.health.impl.R$layout;
import com.heytap.health.health.impl.R$string;
import com.heytap.health.sport.IDialogService;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.uy6;
import com.platform.account.webview.constant.Constants;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/health/StravaActivity")
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\b\u0010\u0010\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\rH\u0002J\b\u0010\u0012\u001a\u00020\rH\u0002J\b\u0010\u0013\u001a\u00020\rH\u0002J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0014J\b\u0010\u0017\u001a\u00020\rH\u0014J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J\b\u0010\u001a\u001a\u00020\rH\u0002J\b\u0010\u001b\u001a\u00020\rH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/dataShare/StravaActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "stravaBtn", "Landroid/widget/Button;", "stravaContent", "Landroid/widget/TextView;", "btnState", "", "userId", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "uploadFilesToStrava", "initToolbar", "showOpenDialog", "onNewIntent", "intent", "Landroid/content/Intent;", Constants.JS_ACTION_ON_RESUME, "exchangeAccessToken", "code", "showCloseDialog", "deAuthorize", "Companion", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStravaActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StravaActivity.kt\ncom/heytap/health/dataShare/StravaActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,334:1\n29#2:335\n*S KotlinDebug\n*F\n+ 1 StravaActivity.kt\ncom/heytap/health/dataShare/StravaActivity\n*L\n161#1:335\n*E\n"})
/* loaded from: classes10.dex */
public final class StravaActivity extends BaseActivity {

    @NotNull
    public static final String ACTIVITY_WRITE_SCOPE = "activity:write";

    @NotNull
    public static final String APPROVAL_PROMPT = "approval_prompt";

    @NotNull
    public static final String CLIENT_ID = "client_id";

    @NotNull
    public static final String CODE = "code";

    @NotNull
    public static final String ERROR = "error";

    @NotNull
    public static final String ERROR_DESCRIPTION = "error_description";

    @NotNull
    public static final String FORCE = "force";

    @NotNull
    public static final String READ_SCOPE = "read";

    @NotNull
    public static final String REDIRECT_URI = "redirect_uri";

    @NotNull
    public static final String RESPONSE_TYPE = "response_type";

    @NotNull
    public static final String SCOPE = "scope";

    @NotNull
    public static final String STATE = "state";

    @NotNull
    public static final String STRAVA_AUTHORIZE_URL = "https://www.strava.com/oauth/authorize";

    @NotNull
    public static final String STRAVA_REDIRECT_URI = "https://aps-sport.health.heytapmobile.com/h5/strava-callback/index.html";

    @NotNull
    public static final String STRAVA_TOKEN_EXCHANGE_GRANT_TYPE = "authorization_code";
    private int btnState = -1;
    private Button stravaBtn;
    private TextView stravaContent;
    private String userId;
    public static final int $stable = 8;

    @NotNull
    public static final String TAG = "StravaActivity";

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(new CoroutineName(TAG)));

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.StravaActivity$deAuthorize$1", f = "StravaActivity.kt", i = {1, 1, 1}, l = {297, TypedValues.AttributesType.TYPE_PATH_ROTATE}, m = "invokeSuspend", n = {"accessTokenUtil", "at", "rft"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.heytap.health.dataShare.StravaActivity$deAuthorize$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00e1  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object at;
            Object objDeAuthorize;
            RFTEntity rFTEntity;
            ATEntity aTEntity;
            DeAuthRsp deAuthRsp;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AccessTokenUtil.Companion companion = AccessTokenUtil.INSTANCE;
                this.label = 1;
                at = companion.getAT(this);
                if (at != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                rFTEntity = (RFTEntity) this.L$2;
                aTEntity = (ATEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                objDeAuthorize = obj;
                deAuthRsp = (DeAuthRsp) objDeAuthorize;
                f2b.c(StravaActivity.TAG, "deAuthRsp:" + deAuthRsp);
                if (deAuthRsp != null) {
                    ATEntity aTEntity2 = new ATEntity(aTEntity.getAthleteId(), aTEntity.getAccessToken(), aTEntity.getExpiresAt(), false);
                    MultiProgressDataStoreRepository.Companion aVar = MultiProgressDataStoreRepository.INSTANCE;
                    Context contextA = jf8.a();
                    Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                    aVar.a(contextA, "strava").t("strava_access_token", nk8.g(aTEntity2));
                    RFTEntity rFTEntity2 = new RFTEntity(rFTEntity.getAthleteId(), rFTEntity.getRefreshToken(), false);
                    Context contextA2 = jf8.a();
                    Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
                    aVar.a(contextA2, "strava").t("strava_refresh_token", nk8.g(rFTEntity2));
                    f2b.o(StravaActivity.TAG, "disconnect successful");
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            at = obj;
            String str = (String) at;
            if (str.length() == 0) {
                return Unit.INSTANCE;
            }
            MultiProgressDataStoreRepository.Companion aVar2 = MultiProgressDataStoreRepository.INSTANCE;
            Context contextA3 = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA3, "getAppContext(...)");
            ATEntity aTEntity3 = (ATEntity) nk8.a(aVar2.a(contextA3, "strava").o("strava_access_token", ""), ATEntity.class);
            Context contextA4 = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA4, "getAppContext(...)");
            RFTEntity rFTEntity3 = (RFTEntity) nk8.a(aVar2.a(contextA4, "strava").o("strava_refresh_token", ""), RFTEntity.class);
            if (aTEntity3 == null || rFTEntity3 == null || !aTEntity3.getScope()) {
                f2b.o(StravaActivity.TAG, "origin has no scope, return");
                return Unit.INSTANCE;
            }
            StravaApiService stravaApiService = (StravaApiService) k3h.g(StravaApiService.class);
            String accessToken = aTEntity3.getAccessToken();
            String str2 = "Bearer " + aTEntity3.getAccessToken();
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.L$1 = aTEntity3;
            this.L$2 = rFTEntity3;
            this.label = 2;
            objDeAuthorize = stravaApiService.deAuthorize(accessToken, str2, this);
            if (objDeAuthorize != coroutine_suspended) {
                rFTEntity = rFTEntity3;
                aTEntity = aTEntity3;
                deAuthRsp = (DeAuthRsp) objDeAuthorize;
                f2b.c(StravaActivity.TAG, "deAuthRsp:" + deAuthRsp);
                if (deAuthRsp != null) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.StravaActivity$exchangeAccessToken$1", f = "StravaActivity.kt", i = {1, 1, 1}, l = {241, 262}, m = "invokeSuspend", n = {"tokenExchangeRsp", "at", "rft"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: com.heytap.health.dataShare.StravaActivity$exchangeAccessToken$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C11351(String str, Continuation<? super C11351> continuation) {
            super(2, continuation);
            this.$code = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return StravaActivity.this.new C11351(this.$code, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0117, code lost:
        
            if (((com.heytap.health.base.router.health.IStravaShareService) r1).insertAllData(r15) == r6) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StravaApiService stravaApiService = (StravaApiService) k3h.g(StravaApiService.class);
                String strA = uy6.a(StravaActivity.this, tg0.N);
                Intrinsics.checkNotNullExpressionValue(strA, "decrypt(...)");
                String strA2 = uy6.a(StravaActivity.this, tg0.O);
                Intrinsics.checkNotNullExpressionValue(strA2, "decrypt(...)");
                String str = this.$code;
                this.label = 1;
                obj2 = stravaApiService.tokenExchanged(strA, strA2, str, "authorization_code", this);
                if (obj2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            obj2 = obj;
            TokenExchangeRsp tokenExchangeRsp = (TokenExchangeRsp) obj2;
            f2b.c(StravaActivity.TAG, "tokenExchangeRsp:" + tokenExchangeRsp);
            if (tokenExchangeRsp != null) {
                iin.e(StravaActivity.this.getString(R$string.strava_dialog_connect_succeed));
                ATEntity aTEntity = new ATEntity(tokenExchangeRsp.getAthlete().getId(), tokenExchangeRsp.getAccessToken(), tokenExchangeRsp.getExpiresAt(), true);
                MultiProgressDataStoreRepository.Companion aVar = MultiProgressDataStoreRepository.INSTANCE;
                Context contextA = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                aVar.a(contextA, "strava").t("strava_access_token", nk8.g(aTEntity));
                RFTEntity rFTEntity = new RFTEntity(tokenExchangeRsp.getAthlete().getId(), tokenExchangeRsp.getRefreshToken(), true);
                Context contextA2 = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA2, "getAppContext(...)");
                aVar.a(contextA2, "strava").t("strava_refresh_token", nk8.g(rFTEntity));
                Context contextA3 = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA3, "getAppContext(...)");
                aVar.a(contextA3, "strava").r("connect_strava_with_client_id", 1);
                Object objNavigation = u1.c().a("/health/StravaDataManager").navigation();
                Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.base.router.health.IStravaShareService");
                this.L$0 = SpillingKt.nullOutSpilledVariable(tokenExchangeRsp);
                this.L$1 = SpillingKt.nullOutSpilledVariable(aTEntity);
                this.L$2 = SpillingKt.nullOutSpilledVariable(rFTEntity);
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.dataShare.StravaActivity$uploadFilesToStrava$1", f = "StravaActivity.kt", i = {1}, l = {132, TsExtractor.TS_STREAM_TYPE_DTS_HD}, m = "invokeSuspend", n = {"accessToken"}, s = {"L$0"})
    /* renamed from: com.heytap.health.dataShare.StravaActivity$uploadFilesToStrava$1, reason: invalid class name and case insensitive filesystem */
    public static final class C11361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C11361(Continuation<? super C11361> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11361(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
        
            if (r1.uploadFiles(r5, r4) == r0) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AccessTokenUtil.Companion companion = AccessTokenUtil.INSTANCE;
                this.label = 1;
                obj = companion.getAT(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) obj;
            if (str.length() == 0) {
                return Unit.INSTANCE;
            }
            UploadFilesToStrava.Companion companion2 = UploadFilesToStrava.INSTANCE;
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final void deAuthorize() {
        f2b.o(TAG, "disconnect from strava start");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(null), 3, null);
    }

    private final void exchangeAccessToken(String code) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C11351(code, null), 3, null);
    }

    private final void initView() {
        String string;
        initToolbar();
        View viewFindViewById = findViewById(R$id.strava_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        Button button = (Button) viewFindViewById;
        this.stravaBtn = button;
        TextView textView = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stravaBtn");
            button = null;
        }
        if (this.btnState == 0) {
            string = getString(R$string.strava_btn_open);
        } else {
            uploadFilesToStrava();
            string = getString(R$string.strava_btn_close);
        }
        button.setText(string);
        Button button2 = this.stravaBtn;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stravaBtn");
            button2 = null;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mgl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StravaActivity.initView$lambda$0(this.i, view);
            }
        });
        View viewFindViewById2 = findViewById(R$id.strava_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById2;
        this.stravaContent = textView2;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stravaContent");
        } else {
            textView = textView2;
        }
        textView.setText(this.btnState == 0 ? getString(R$string.strava_content) : getString(R$string.strava_content1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(StravaActivity stravaActivity, View view) {
        if (stravaActivity.btnState == 0) {
            stravaActivity.showOpenDialog();
        } else {
            stravaActivity.showCloseDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$4(StravaActivity stravaActivity) {
        if (stravaActivity.btnState == 1) {
            Object objNavigation = u1.c().a("/sports/IDialogService").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.sport.IDialogService");
            ((IDialogService) objNavigation).g1(stravaActivity, null);
        }
    }

    private final void showCloseDialog() {
        BaseNearAlertDialog.Builder builder = new BaseNearAlertDialog.Builder(this);
        builder.setTitle(getString(R$string.strava_dialog_close_title));
        builder.setMessage(getString(R$string.strava_dialog_close_content));
        builder.setNegativeButton(getString(R$string.strava_dialog_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.hgl
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                StravaActivity.showCloseDialog$lambda$5(dialogInterface, i);
            }
        });
        builder.setPositiveButton(getString(R$string.strava_dialog_close_confirm), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.igl
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                StravaActivity.showCloseDialog$lambda$6(this.i, dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCloseDialog$lambda$5(DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCloseDialog$lambda$6(StravaActivity stravaActivity, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        try {
            stravaActivity.deAuthorize();
            stravaActivity.btnState = 0;
            TextView textView = stravaActivity.stravaContent;
            Button button = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stravaContent");
                textView = null;
            }
            textView.setText(stravaActivity.getString(R$string.strava_content));
            MultiProgressDataStoreRepository.Companion aVar = MultiProgressDataStoreRepository.INSTANCE;
            Context contextA = jf8.a();
            Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
            aVar.a(contextA, "strava").r("strava_connect_state", 0);
            Button button2 = stravaActivity.stravaBtn;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stravaBtn");
            } else {
                button = button2;
            }
            button.setText(stravaActivity.getString(R$string.strava_btn_open));
        } catch (Exception e) {
            f2b.g(TAG, "deAuthorize e:" + e.getMessage());
        }
        dialog.dismiss();
    }

    private final void showOpenDialog() {
        BaseNearAlertDialog.Builder builder = new BaseNearAlertDialog.Builder(this);
        builder.setTitle(getString(R$string.strava_dialog_open_title));
        builder.setMessage(getString(R$string.strava_dialog_open_content));
        builder.setNegativeButton(getString(R$string.strava_dialog_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.jgl
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                StravaActivity.showOpenDialog$lambda$1(dialogInterface, i);
            }
        });
        builder.setPositiveButton(getString(R$string.strava_dialog_confirm), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.kgl
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                StravaActivity.showOpenDialog$lambda$2(this.i, dialogInterface, i);
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOpenDialog$lambda$1(DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOpenDialog$lambda$2(StravaActivity stravaActivity, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String strReplace$default = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        f2b.c(TAG, "showOpenDialog callbackState:" + strReplace$default);
        MultiProgressDataStoreRepository.Companion aVar = MultiProgressDataStoreRepository.INSTANCE;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        aVar.a(contextA, "strava").t("strava_callback_state", strReplace$default);
        stravaActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(STRAVA_AUTHORIZE_URL).buildUpon().appendQueryParameter("client_id", uy6.a(stravaActivity, tg0.N)).appendQueryParameter("redirect_uri", STRAVA_REDIRECT_URI).appendQueryParameter("response_type", "code").appendQueryParameter("state", strReplace$default).appendQueryParameter(APPROVAL_PROMPT, FORCE).appendQueryParameter("scope", "read,activity:write").build()));
        dialog.dismiss();
    }

    private final void uploadFilesToStrava() {
        f2b.o(TAG, "uploadFilesToStrava");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C11361(null), 3, null);
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ boolean allowViewSizeControl() {
        return super.allowViewSizeControl();
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ MaterialContainerTransform buildTransition(View view, Boolean bool, int i) {
        return super.buildTransition(view, bool, i);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void changeStatusBarStyle(BaseActivity baseActivity, int i) {
        super.changeStatusBarStyle(baseActivity, i);
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ void configActivityTransition(Activity activity) {
        super.configActivityTransition(activity);
    }

    @Override // com.oplus.aiunit.vision.r31
    public /* bridge */ /* synthetic */ void configDensity(BaseActivity baseActivity) {
        super.configDensity(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.u31
    public /* bridge */ /* synthetic */ void configOrientationByScreen(BaseActivity baseActivity) {
        super.configOrientationByScreen(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void configStatusBar(BaseActivity baseActivity) {
        super.configStatusBar(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ boolean enableCardTransition() {
        return super.enableCardTransition();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void fitStatusBar(BaseActivity baseActivity) {
        super.fitStatusBar(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void fitStatusBarColor(BaseActivity baseActivity, boolean z) {
        super.fitStatusBarColor(baseActivity, z);
    }

    @Override // com.oplus.aiunit.vision.r31
    public /* bridge */ /* synthetic */ Resources getCustomResources(Resources resources, BaseActivity baseActivity) {
        return super.getCustomResources(resources, baseActivity);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.w31
    public /* bridge */ /* synthetic */ void initToolbar(BaseActivity baseActivity, COUIToolbar cOUIToolbar, boolean z) {
        super.initToolbar(baseActivity, cOUIToolbar, z);
    }

    @Override // com.oplus.aiunit.vision.r31
    public /* bridge */ /* synthetic */ boolean isDisableDisplayDpiChange() {
        return super.isDisableDisplayDpiChange();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ boolean isFullScreen() {
        return super.isFullScreen();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ boolean isFullScreenWithNavigationBar() {
        return super.isFullScreenWithNavigationBar();
    }

    @Override // com.oplus.aiunit.vision.u31
    public /* bridge */ /* synthetic */ boolean isNeedSetLandscape() {
        return super.isNeedSetLandscape();
    }

    @Override // com.oplus.aiunit.vision.u31
    public /* bridge */ /* synthetic */ boolean isNeedSetPortrait() {
        return super.isNeedSetPortrait();
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ boolean isStatusBarLight(BaseActivity baseActivity) {
        return super.isStatusBarLight(baseActivity);
    }

    @Override // com.oplus.aiunit.vision.u31
    /* renamed from: observeConfigOrientation */
    public /* bridge */ /* synthetic */ void K4(BaseActivity baseActivity) {
        super.K4(baseActivity);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.health_activity_strava);
        String ssoid = bm.a().getSsoid();
        Intrinsics.checkNotNullExpressionValue(ssoid, "getSsoid(...)");
        this.userId = ssoid;
        AuthValueUtil.Companion companion = AuthValueUtil.INSTANCE;
        if (ssoid == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userId");
            ssoid = null;
        }
        this.btnState = companion.getBtnState(ssoid);
        initView();
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ void onEnterActivityTransitionEnd() {
        super.onEnterActivityTransitionEnd();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        if (!Intrinsics.areEqual(intent.getAction(), "android.intent.action.VIEW")) {
            f2b.v(TAG, "Ignore callback with invalid action");
            return;
        }
        Uri data = intent.getData();
        if (data == null) {
            f2b.v(TAG, "Ignore callback without uri");
            return;
        }
        String queryParameter = data.getQueryParameter(ERROR);
        if (queryParameter != null && queryParameter.length() != 0) {
            String queryParameter2 = data.getQueryParameter(ERROR_DESCRIPTION);
            f2b.v(TAG, "strava callback error:" + queryParameter + ", description:" + (queryParameter2 != null ? queryParameter2 : ""));
            return;
        }
        String queryParameter3 = data.getQueryParameter("code");
        if (queryParameter3 == null) {
            queryParameter3 = "";
        }
        String queryParameter4 = data.getQueryParameter("scope");
        if (queryParameter4 == null) {
            queryParameter4 = "";
        }
        String queryParameter5 = data.getQueryParameter("state");
        if (queryParameter5 == null) {
            queryParameter5 = "";
        }
        MultiProgressDataStoreRepository.Companion aVar = MultiProgressDataStoreRepository.INSTANCE;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        MultiProgressDataStoreRepository multiProgressDataStoreRepositoryA = aVar.a(contextA, "strava");
        String strO = multiProgressDataStoreRepositoryA.o("strava_callback_state", "");
        boolean z = !StringsKt.isBlank(strO) && Intrinsics.areEqual(strO, queryParameter5);
        Button button = null;
        if (!StringsKt.contains$default((CharSequence) queryParameter4, (CharSequence) ACTIVITY_WRITE_SCOPE, false, 2, (Object) null) || queryParameter3.length() <= 0 || !z) {
            f2b.v(TAG, "Ignore callback due to invalid oauth params");
            return;
        }
        f2b.o(TAG, "revoke exchangeAccessToken");
        multiProgressDataStoreRepositoryA.t("strava_callback_state", "");
        try {
            exchangeAccessToken(queryParameter3);
            this.btnState = 1;
            TextView textView = this.stravaContent;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stravaContent");
                textView = null;
            }
            textView.setText(getString(R$string.strava_content1));
            multiProgressDataStoreRepositoryA.r("strava_connect_state", 1);
            Button button2 = this.stravaBtn;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stravaBtn");
            } else {
                button = button2;
            }
            button.setText(getString(R$string.strava_btn_close));
        } catch (Exception e) {
            f2b.g(TAG, "exchangeAccessToken e:" + e.getMessage());
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.lgl
            @Override // java.lang.Runnable
            public final void run() {
                StravaActivity.onResume$lambda$4(this.i);
            }
        }, 1000L);
    }

    @Override // com.oplus.aiunit.vision.x31
    public /* bridge */ /* synthetic */ void reportAppStartDeep() {
        super.reportAppStartDeep();
    }

    @Override // com.oplus.aiunit.vision.u31
    /* renamed from: setOrientationByScreen */
    public /* bridge */ /* synthetic */ void P3(BaseActivity baseActivity, NearUIConfig.Status status) {
        super.P3(baseActivity, status);
    }

    @Override // com.oplus.aiunit.vision.y31
    public /* bridge */ /* synthetic */ void setTransitionTargetView(@NonNull Activity activity, View view) {
        super.setTransitionTargetView(activity, view);
    }

    private final void initToolbar() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.health_toolbar);
        cOUIToolbar.setTitle(getString(R$string.strava));
        initToolbar(cOUIToolbar, true);
    }

    @Override // com.oplus.aiunit.vision.v31
    public /* bridge */ /* synthetic */ void fitStatusBar(BaseActivity baseActivity, boolean z, boolean z2) {
        super.fitStatusBar(baseActivity, z, z2);
    }
}
