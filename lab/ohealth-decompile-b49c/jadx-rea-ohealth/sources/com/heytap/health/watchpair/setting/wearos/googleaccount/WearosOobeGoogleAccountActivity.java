package com.heytap.health.watchpair.setting.wearos.googleaccount;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.accounts.AccountsTransferResult;
import com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.setting.ui.ConnectErrorActivity;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.heytap.health.watchpair.setting.wearos.googleaccount.WearosOobeGoogleAccountActivity;
import com.heytap.health.watchpair.view.MaterialLoading;
import com.heytap.health.watchpair.view.OobeLayoutView;
import com.heytap.health.watchpair.view.PairFailView;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.llo;
import com.oplus.aiunit.vision.njo;
import com.oplus.aiunit.vision.nsa;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.wrc;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0005J3\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001b\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0005R\u0014\u0010&\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/googleaccount/WearosOobeGoogleAccountActivity;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity;", "Lcom/heytap/health/watchpair/setting/wearos/googleaccount/WearosOobeGoogleAccountViewModel;", "Lcom/google/android/libraries/wear/companion/setup/GoogleAccountsSetupStep$Status;", "<init>", "()V", "", "Vb", "", "ob", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "Ta", "(Landroid/os/Bundle;)V", CmcdData.STREAM_TYPE_LIVE, "", DBHealthReviewPlan.TITLE, "tip", "firstBtnStr", "", "imgRes", "Tb", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "Lcom/oplus/aiunit/vision/nsa;", "Wb", "()Lcom/oplus/aiunit/vision/nsa;", "onDestroy", "Wa", "Lcom/oplus/aiunit/vision/llo;", "ab", "()Lcom/oplus/aiunit/vision/llo;", "status", "cc", "(Lcom/google/android/libraries/wear/companion/setup/GoogleAccountsSetupStep$Status;)V", "Sb", "C", "Ljava/lang/String;", "TAG", "Lcom/heytap/health/watchpair/view/MaterialLoading;", "D", "Lcom/heytap/health/watchpair/view/MaterialLoading;", "progress", "Landroid/view/View;", ExifInterface.LONGITUDE_EAST, "Landroid/view/View;", "loadingRoot", "Lcom/heytap/health/watchpair/view/PairFailView;", UserInfo.SEX_FEMALE, "Lcom/heytap/health/watchpair/view/PairFailView;", "failView", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosOobeGoogleAccountActivity extends BaseWearosOobeActivity<WearosOobeGoogleAccountViewModel, GoogleAccountsSetupStep.Status> {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosOobeGoogleAccountActivity";

    /* renamed from: D, reason: from kotlin metadata */
    public MaterialLoading progress;

    /* renamed from: E, reason: from kotlin metadata */
    public View loadingRoot;

    /* renamed from: F, reason: from kotlin metadata */
    public PairFailView failView;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AccountsTransferResult.Result.values().length];
            try {
                iArr[AccountsTransferResult.Result.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AccountsTransferResult.Result.SKIPPED_BY_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AccountsTransferResult.Result.SOURCE_NO_ACCOUNTS_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AccountsTransferResult.Result.ACCOUNT_BLOCKED_BY_TARGET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AccountsTransferResult.Result.NETWORK_CONNECTION_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AccountsTransferResult.Result.NO_NETWORK_CONNECTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AccountsTransferResult.Result.ABORTED_BY_USER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AccountsTransferResult.Result.BLUETOOTH_DISABLED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void Ub(WearosOobeGoogleAccountActivity wearosOobeGoogleAccountActivity, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        if ((i2 & 4) != 0) {
            str3 = wearosOobeGoogleAccountActivity.getString(R$string.oobe_setpass_ofwear_connect_again);
            Intrinsics.checkNotNullExpressionValue(str3, "getString(...)");
        }
        if ((i2 & 8) != 0) {
            i = R$drawable.oobe_fail_error;
        }
        wearosOobeGoogleAccountActivity.Tb(str, str2, str3, i);
    }

    private final void Vb() {
        Ma().getStepIcon().setVisibility(8);
        Na().setVisibility(8);
        Ma().getTitleTipRoot().setVisibility(8);
        Ma().getTipMask().setVisibility(8);
    }

    public static final Unit Xb(WearosOobeGoogleAccountActivity wearosOobeGoogleAccountActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearosOobeGoogleAccountActivity.db(it);
        return Unit.INSTANCE;
    }

    public static final void Yb(WearosOobeGoogleAccountActivity wearosOobeGoogleAccountActivity) {
        MaterialLoading materialLoading = wearosOobeGoogleAccountActivity.progress;
        if (materialLoading == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            materialLoading = null;
        }
        materialLoading.l();
    }

    public static final Unit Zb(WearosOobeGoogleAccountActivity wearosOobeGoogleAccountActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearosOobeGoogleAccountActivity.Pa(it);
        return Unit.INSTANCE;
    }

    public static final void ac(WearosOobeGoogleAccountActivity wearosOobeGoogleAccountActivity, View view) {
        gp4.d(wearosOobeGoogleAccountActivity.TAG, "failview click retry");
        wearosOobeGoogleAccountActivity.l();
        wearosOobeGoogleAccountActivity.Wa();
    }

    public static final void bc(WearosOobeGoogleAccountActivity wearosOobeGoogleAccountActivity, View view) {
        gp4.d(wearosOobeGoogleAccountActivity.TAG, "failview click skip");
        wearosOobeGoogleAccountActivity.zb().R();
    }

    public static final boolean dc(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return !applyInfo.d9();
    }

    public static final void ec(WearosOobeGoogleAccountActivity wearosOobeGoogleAccountActivity) {
        MaterialLoading materialLoading = wearosOobeGoogleAccountActivity.progress;
        if (materialLoading == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            materialLoading = null;
        }
        materialLoading.l();
    }

    public final void Sb() {
        ConnectErrorActivity.R();
        Intent intent = new Intent(this, (Class<?>) ConnectErrorActivity.class);
        intent.setFlags(335544320);
        startActivity(intent);
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.Ta(savedInstanceState);
        Vb();
        View viewFindViewById = findViewById(R$id.oobe_indeterminate_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.loadingRoot = viewFindViewById;
        ((TextView) findViewById(R$id.oobe_loading_title)).setText(R$string.oobe_sync_google_account);
        ((TextView) findViewById(R$id.oobe_loading_title_tip)).setText(R$string.oobe_wearos_connect_title_tip);
        GoogleAccountsSetupStep.Status statusT = zb().T();
        View viewFindViewById2 = findViewById(R$id.progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.progress = (MaterialLoading) viewFindViewById2;
        PairFailView pairFailView = null;
        if (Intrinsics.areEqual(GoogleAccountsSetupStep.Status.InProgress.INSTANCE, statusT) || Intrinsics.areEqual(GoogleAccountsSetupStep.Status.NotStarted.INSTANCE, statusT)) {
            MaterialLoading materialLoading = this.progress;
            if (materialLoading == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progress");
                materialLoading = null;
            }
            materialLoading.post(new Runnable() { // from class: com.oplus.aiunit.vision.dap
                @Override // java.lang.Runnable
                public final void run() {
                    WearosOobeGoogleAccountActivity.Yb(this.i);
                }
            });
        }
        this.failView = new PairFailView(this, null, 0, 6, null);
        OobeLayoutView oobeLayoutViewMa = Ma();
        PairFailView pairFailView2 = this.failView;
        if (pairFailView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView2 = null;
        }
        oobeLayoutViewMa.d(new njo(pairFailView2, new Function1() { // from class: com.oplus.aiunit.vision.eap
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosOobeGoogleAccountActivity.Zb(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        }));
        PairFailView pairFailView3 = this.failView;
        if (pairFailView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView3 = null;
        }
        pairFailView3.setVisibility(8);
        PairFailView pairFailView4 = this.failView;
        if (pairFailView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView4 = null;
        }
        pairFailView4.setTopImg(R$drawable.oobe_fail_error);
        PairFailView pairFailView5 = this.failView;
        if (pairFailView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView5 = null;
        }
        String string = getString(R$string.oobe_sync_google_account_fail);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        pairFailView5.p(string, "");
        PairFailView pairFailView6 = this.failView;
        if (pairFailView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView6 = null;
        }
        pairFailView6.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fap
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearosOobeGoogleAccountActivity.ac(this.i, view);
            }
        });
        PairFailView pairFailView7 = this.failView;
        if (pairFailView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
        } else {
            pairFailView = pairFailView7;
        }
        pairFailView.setSecondOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gap
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearosOobeGoogleAccountActivity.bc(this.i, view);
            }
        });
    }

    public final void Tb(@NotNull String title, @NotNull String tip, @NotNull String firstBtnStr, int imgRes) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tip, "tip");
        Intrinsics.checkNotNullParameter(firstBtnStr, "firstBtnStr");
        Vb();
        View view = this.loadingRoot;
        PairFailView pairFailView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingRoot");
            view = null;
        }
        view.setVisibility(8);
        MaterialLoading materialLoading = this.progress;
        if (materialLoading == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            materialLoading = null;
        }
        materialLoading.setVisibility(8);
        MaterialLoading materialLoading2 = this.progress;
        if (materialLoading2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            materialLoading2 = null;
        }
        materialLoading2.e();
        PairFailView pairFailView2 = this.failView;
        if (pairFailView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView2 = null;
        }
        pairFailView2.setVisibility(0);
        PairFailView pairFailView3 = this.failView;
        if (pairFailView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView3 = null;
        }
        pairFailView3.p(title, tip);
        PairFailView pairFailView4 = this.failView;
        if (pairFailView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView4 = null;
        }
        pairFailView4.setTopImg(imgRes);
        PairFailView pairFailView5 = this.failView;
        if (pairFailView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
        } else {
            pairFailView = pairFailView5;
        }
        String string = getString(R$string.oobe_setting_next);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        pairFailView.o(firstBtnStr, string);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
        gp4.d(this.TAG, "startSyncGoogleAccount");
        zb().P();
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    /* renamed from: Wb, reason: merged with bridge method [inline-methods] */
    public nsa Sa() {
        return new nsa(R$layout.layout_oobe_account_loading, new Function1() { // from class: com.oplus.aiunit.vision.iap
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosOobeGoogleAccountActivity.Xb(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public llo ab() {
        llo lloVarAb = super.ab();
        lloVarAb.d(8);
        return lloVarAb;
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: cc, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull GoogleAccountsSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        gp4.a(this.TAG, "status onChanged :" + status);
        if (Intrinsics.areEqual(status, GoogleAccountsSetupStep.Status.InProgress.INSTANCE) || Intrinsics.areEqual(status, GoogleAccountsSetupStep.Status.NotStarted.INSTANCE)) {
            return;
        }
        if (!(status instanceof GoogleAccountsSetupStep.Status.Result)) {
            throw new NoWhenBranchMatchedException();
        }
        GoogleAccountsSetupStep.Status.Result result = (GoogleAccountsSetupStep.Status.Result) status;
        gp4.d(this.TAG, "status accountsTransferResult onChanged :" + result.getAccountsTransferResult().getResult().name());
        switch (a.$EnumSwitchMapping$0[result.getAccountsTransferResult().getResult().ordinal()]) {
            case 1:
                LiveData<GoogleAccountsSetupStep.Status> liveDataA = zb().A();
                if (liveDataA != null) {
                    liveDataA.removeObserver(this);
                }
                zb().N();
                return;
            case 2:
                zb().R();
                return;
            case 3:
                zb().R();
                return;
            case 4:
                zb().R();
                return;
            case 5:
                String string = getString(R$string.oobe_network_error_hint);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Ub(this, string, null, null, 0, 14, null);
                return;
            case 6:
                String string2 = getString(R$string.oobe_network_error_hint);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Ub(this, string2, null, null, 0, 14, null);
                return;
            case 7:
                String string3 = getString(R$string.oobe_sync_google_account_title);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = getString(R$string.oobe_login);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                Ub(this, string3, null, string4, R$drawable.oobe_reset_img, 2, null);
                return;
            case 8:
                if (((Boolean) ur5.d(this.k).a(new Function1() { // from class: com.oplus.aiunit.vision.hap
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(WearosOobeGoogleAccountActivity.dc((uv5) obj));
                    }
                })).booleanValue()) {
                    Sb();
                }
                String string5 = getString(R$string.oobe_sync_google_account_fail);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                Ub(this, string5, null, null, 0, 14, null);
                return;
            default:
                if (wrc.e()) {
                    String string6 = getString(R$string.oobe_sync_google_account_fail);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    Ub(this, string6, null, null, 0, 14, null);
                    return;
                } else {
                    gp4.c("Network Not Enable");
                    String string7 = getString(R$string.oobe_network_error_hint);
                    Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                    Ub(this, string7, null, null, 0, 14, null);
                    return;
                }
        }
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void l() {
        PairFailView pairFailView = this.failView;
        MaterialLoading materialLoading = null;
        if (pairFailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView = null;
        }
        pairFailView.setVisibility(8);
        Vb();
        View view = this.loadingRoot;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingRoot");
            view = null;
        }
        view.setVisibility(0);
        MaterialLoading materialLoading2 = this.progress;
        if (materialLoading2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            materialLoading2 = null;
        }
        materialLoading2.setVisibility(0);
        MaterialLoading materialLoading3 = this.progress;
        if (materialLoading3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
        } else {
            materialLoading = materialLoading3;
        }
        materialLoading.post(new Runnable() { // from class: com.oplus.aiunit.vision.jap
            @Override // java.lang.Runnable
            public final void run() {
                WearosOobeGoogleAccountActivity.ec(this.i);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public boolean ob() {
        return false;
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MaterialLoading materialLoading = this.progress;
        if (materialLoading == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            materialLoading = null;
        }
        materialLoading.e();
    }
}
