package com.heytap.health.watchpair.setting.wearos.frp;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection.FactoryResetProtectionSetupStep;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.heytap.health.watchpair.setting.wearos.frp.WearosFrpActivity;
import com.heytap.health.watchpair.view.MaterialLoading;
import com.heytap.health.watchpair.view.OobeLayoutView;
import com.heytap.health.watchpair.view.PairFailView;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.llo;
import com.oplus.aiunit.vision.njo;
import com.oplus.aiunit.vision.nsa;
import com.oplus.aiunit.vision.xkd;
import com.oplus.aiunit.vision.z2h;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0019\u0010\u0005J\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0017\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\u0005R\u0014\u0010\"\u001a\u00020\u001b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/frp/WearosFrpActivity;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity;", "Lcom/heytap/health/watchpair/setting/wearos/frp/WearosFrpViewModel;", "Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status;", "<init>", "()V", "", "ob", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "Ta", "(Landroid/os/Bundle;)V", "Lcom/oplus/aiunit/vision/nsa;", "Rb", "()Lcom/oplus/aiunit/vision/nsa;", "Wa", "Lcom/oplus/aiunit/vision/llo;", "ab", "()Lcom/oplus/aiunit/vision/llo;", "status", "Ub", "(Lcom/google/android/libraries/wear/companion/setup/steps/factoryresetprotection/FactoryResetProtectionSetupStep$Status;)V", "Fb", "onDestroy", "Yb", "", "tip", "Wb", "(Ljava/lang/String;)V", "Qb", "C", "Ljava/lang/String;", "TAG", "Lcom/heytap/health/watchpair/view/MaterialLoading;", "D", "Lcom/heytap/health/watchpair/view/MaterialLoading;", "progress", "Landroid/view/View;", ExifInterface.LONGITUDE_EAST, "Landroid/view/View;", "loadingRoot", "Lcom/heytap/health/watchpair/view/PairFailView;", UserInfo.SEX_FEMALE, "Lcom/heytap/health/watchpair/view/PairFailView;", "failView", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosFrpActivity extends BaseWearosOobeActivity<WearosFrpViewModel, FactoryResetProtectionSetupStep.Status> {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosFrpActivity";

    /* renamed from: D, reason: from kotlin metadata */
    public MaterialLoading progress;

    /* renamed from: E, reason: from kotlin metadata */
    public View loadingRoot;

    /* renamed from: F, reason: from kotlin metadata */
    public PairFailView failView;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final Unit Sb(WearosFrpActivity wearosFrpActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearosFrpActivity.db(it);
        return Unit.INSTANCE;
    }

    public static final Unit Tb(WearosFrpActivity wearosFrpActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearosFrpActivity.Pa(it);
        return Unit.INSTANCE;
    }

    public static final Unit Vb(WearosFrpActivity wearosFrpActivity, z2h z2hVar) {
        xkd.u(wearosFrpActivity, false, false, 0L, null, 30, null);
        return Unit.INSTANCE;
    }

    public static final void Xb(WearosFrpActivity wearosFrpActivity, View view) {
        wearosFrpActivity.Yb();
        wearosFrpActivity.zb().N();
    }

    public static final void Zb(WearosFrpActivity wearosFrpActivity) {
        MaterialLoading materialLoading = wearosFrpActivity.progress;
        if (materialLoading == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            materialLoading = null;
        }
        materialLoading.l();
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity
    public void Fb() {
        Ka().setCurrentPageType(DevicePageType.LOADING);
        Qb();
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
        } else {
            pairFailView = pairFailView2;
        }
        pairFailView.setVisibility(8);
        WearOsHelper.a.s().l().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.j8p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosFrpActivity.Vb(this.i, (z2h) obj);
            }
        }));
    }

    public final void Qb() {
        Ma().getStepIcon().setVisibility(8);
        Na().setVisibility(8);
        Ma().getTitleTipRoot().setVisibility(8);
        Ma().getTipMask().setVisibility(8);
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    /* renamed from: Rb, reason: merged with bridge method [inline-methods] */
    public nsa Sa() {
        return new nsa(R$layout.layout_oobe_frp_loading, new Function1() { // from class: com.oplus.aiunit.vision.g8p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosFrpActivity.Sb(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        });
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.Ta(savedInstanceState);
        Qb();
        View viewFindViewById = findViewById(R$id.oobe_indeterminate_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.loadingRoot = viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.progress);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.progress = (MaterialLoading) viewFindViewById2;
        ((TextView) findViewById(R$id.oobe_loading_title)).setText(R$string.oobe_frp_title);
        ((TextView) findViewById(R$id.oobe_loading_title_tip)).setText(R$string.oobe_frp_tips);
        this.failView = new PairFailView(this, null, 0, 6, null);
        OobeLayoutView oobeLayoutViewMa = Ma();
        PairFailView pairFailView = this.failView;
        if (pairFailView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
            pairFailView = null;
        }
        oobeLayoutViewMa.d(new njo(pairFailView, new Function1() { // from class: com.oplus.aiunit.vision.f8p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosFrpActivity.Tb(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        }));
        Yb();
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: Ub, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull FactoryResetProtectionSetupStep.Status status) {
        String string;
        Intrinsics.checkNotNullParameter(status, "status");
        gp4.d(this.TAG, "status onChanged :" + status);
        if (Intrinsics.areEqual(status, FactoryResetProtectionSetupStep.Status.Initializing.INSTANCE) || Intrinsics.areEqual(status, FactoryResetProtectionSetupStep.Status.AccountTransferInProgress.INSTANCE) || Intrinsics.areEqual(status, FactoryResetProtectionSetupStep.Status.PinOrPatternInProgress.INSTANCE)) {
            return;
        }
        if (Intrinsics.areEqual(status, FactoryResetProtectionSetupStep.Status.AccountTransferNeeded.INSTANCE)) {
            zb().N();
            return;
        }
        if (!(status instanceof FactoryResetProtectionSetupStep.Status.Failed)) {
            if (!Intrinsics.areEqual(status, FactoryResetProtectionSetupStep.Status.Success.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            zb().L();
            return;
        }
        FactoryResetProtectionSetupStep.Status.Error error = ((FactoryResetProtectionSetupStep.Status.Failed) status).getError();
        if (Intrinsics.areEqual(error, FactoryResetProtectionSetupStep.Status.Error.ACCOUNT_DOES_NOT_MATCH.INSTANCE)) {
            string = getString(R$string.oobe_frp_account_not_match);
        } else {
            if (!(error instanceof FactoryResetProtectionSetupStep.Status.Error.ACCOUNT_TRANSFER_FAILED) && !Intrinsics.areEqual(error, FactoryResetProtectionSetupStep.Status.Error.UNKNOWN.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            string = getString(R$string.settings_operation_failed);
        }
        Intrinsics.checkNotNull(string);
        Wb(string);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
    }

    public final void Wb(String tip) {
        Qb();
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
        String string = getString(R$string.oobe_frp_fail_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        pairFailView3.p(string, tip);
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
        String string2 = getString(R$string.oobe_setpass_ofwear_connect_again);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        pairFailView5.o(string2, "");
        PairFailView pairFailView6 = this.failView;
        if (pairFailView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
        } else {
            pairFailView = pairFailView6;
        }
        pairFailView.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.i8p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WearosFrpActivity.Xb(this.i, view2);
            }
        });
    }

    public final void Yb() {
        Qb();
        View view = this.loadingRoot;
        PairFailView pairFailView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingRoot");
            view = null;
        }
        view.setVisibility(0);
        MaterialLoading materialLoading = this.progress;
        if (materialLoading == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            materialLoading = null;
        }
        materialLoading.setVisibility(0);
        MaterialLoading materialLoading2 = this.progress;
        if (materialLoading2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            materialLoading2 = null;
        }
        materialLoading2.post(new Runnable() { // from class: com.oplus.aiunit.vision.h8p
            @Override // java.lang.Runnable
            public final void run() {
                WearosFrpActivity.Zb(this.i);
            }
        });
        PairFailView pairFailView2 = this.failView;
        if (pairFailView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
        } else {
            pairFailView = pairFailView2;
        }
        pairFailView.setVisibility(8);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public llo ab() {
        llo lloVarAb = super.ab();
        lloVarAb.d(8);
        return lloVarAb;
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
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
