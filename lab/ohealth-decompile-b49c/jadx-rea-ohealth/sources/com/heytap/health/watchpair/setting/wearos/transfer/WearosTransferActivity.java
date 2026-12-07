package com.heytap.health.watchpair.setting.wearos.transfer;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.libraries.wear.companion.setup.steps.phoneswitching.PhoneSwitchingSetupStep;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicepair.manager.PairContext;
import com.heytap.health.devicepair.manager.PairManager;
import com.heytap.health.devicepair.manager.ResultData;
import com.heytap.health.devicepair.manager.params.PairParams;
import com.heytap.health.devicepair.manager.task.TaskBindDevice;
import com.heytap.health.devicepair.manager.task.TaskGetDeviceInfo;
import com.heytap.health.devicepair.manager.task.TaskReportDeviceInfo;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.manager.OobeHelper;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.heytap.health.watchpair.setting.wearos.transfer.WearosTransferActivity;
import com.heytap.health.watchpair.view.MaterialLoading;
import com.heytap.health.watchpair.view.OobeLayoutView;
import com.heytap.health.watchpair.view.PairFailView;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.llo;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.njo;
import com.oplus.aiunit.vision.nsa;
import com.oplus.aiunit.vision.xkd;
import com.oplus.aiunit.vision.yx1;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0006J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001c\u0010\u0006J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u0006J5\u0010)\u001a\u00020\u00072\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010%\u001a\u00020#2\b\b\u0002\u0010&\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0006R\u0014\u0010.\u001a\u00020#8\u0002X\u0082D¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/heytap/health/watchpair/setting/wearos/transfer/WearosTransferActivity;", "Lcom/heytap/health/watchpair/setting/wearos/BaseWearosOobeActivity;", "Lcom/heytap/health/watchpair/setting/wearos/transfer/WearosTransferViewModel;", "Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status;", "Lcom/heytap/health/devicepair/manager/PairManager$a;", "<init>", "()V", "", "Qb", "", "ob", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Ta", "Lcom/oplus/aiunit/vision/nsa;", "Rb", "()Lcom/oplus/aiunit/vision/nsa;", "Wa", "Lcom/oplus/aiunit/vision/llo;", "ab", "()Lcom/oplus/aiunit/vision/llo;", "status", "Vb", "(Lcom/google/android/libraries/wear/companion/setup/steps/phoneswitching/PhoneSwitchingSetupStep$Status;)V", "Fb", "onDestroy", "Lcom/heytap/health/devicepair/manager/ResultData;", "resultData", "p5", "(Lcom/heytap/health/devicepair/manager/ResultData;)V", "E6", "Zb", "", DBHealthReviewPlan.TITLE, "tip", "firstBtnStr", "", "imgRes", "Wb", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "ac", "C", "Ljava/lang/String;", "TAG", "Lcom/heytap/health/watchpair/view/MaterialLoading;", "D", "Lcom/heytap/health/watchpair/view/MaterialLoading;", "progress", "Landroid/view/View;", ExifInterface.LONGITUDE_EAST, "Landroid/view/View;", "loadingRoot", "Lcom/heytap/health/watchpair/view/PairFailView;", UserInfo.SEX_FEMALE, "Lcom/heytap/health/watchpair/view/PairFailView;", "failView", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WearosTransferActivity extends BaseWearosOobeActivity<WearosTransferViewModel, PhoneSwitchingSetupStep.Status> implements PairManager.a {

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosTransferActivity";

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
            int[] iArr = new int[PhoneSwitchingSetupStep.Error.values().length];
            try {
                iArr[PhoneSwitchingSetupStep.Error.API_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PhoneSwitchingSetupStep.Error.ACCOUNTS_MISMATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PhoneSwitchingSetupStep.Error.CONNECTION_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/heytap/health/watchpair/setting/wearos/transfer/WearosTransferActivity$b", "Lcom/heytap/health/watchpair/manager/OobeHelper$a;", "", IDeviceEvent.FLAG_MAC, "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "response", "", "e", "(Ljava/lang/String;Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", "", "throwable", "g", "(Ljava/lang/Throwable;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends OobeHelper.a {
        public b() {
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void e(String mac, MessageEvent response) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(response, "response");
        }

        @Override // com.heytap.health.watchpair.manager.OobeHelper.a
        public void g(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            gp4.b(WearosTransferActivity.this.TAG, "sendTransferSuccess fail " + throwable.getMessage());
        }
    }

    private final void Qb() {
        Ma().getStepIcon().setVisibility(8);
        Na().setVisibility(8);
        Ma().getTitleTipRoot().setVisibility(8);
        Ma().getTipMask().setVisibility(8);
    }

    public static final Unit Sb(WearosTransferActivity wearosTransferActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearosTransferActivity.db(it);
        return Unit.INSTANCE;
    }

    public static final void Tb(WearosTransferActivity wearosTransferActivity) {
        MaterialLoading materialLoading = wearosTransferActivity.progress;
        if (materialLoading == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progress");
            materialLoading = null;
        }
        materialLoading.l();
    }

    public static final Unit Ub(WearosTransferActivity wearosTransferActivity, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        wearosTransferActivity.Pa(it);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void Xb(WearosTransferActivity wearosTransferActivity, String str, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        if ((i2 & 4) != 0) {
            str3 = wearosTransferActivity.getString(R$string.oobe_exit_pair);
            Intrinsics.checkNotNullExpressionValue(str3, "getString(...)");
        }
        if ((i2 & 8) != 0) {
            i = R$drawable.oobe_fail_error;
        }
        wearosTransferActivity.Wb(str, str2, str3, i);
    }

    public static final void Yb(WearosTransferActivity wearosTransferActivity, View view) {
        wearosTransferActivity.ac();
    }

    @Override // com.heytap.health.devicepair.manager.PairManager.a
    public void E6(@NotNull ResultData resultData) {
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        gp4.d(this.TAG, "pairFaile " + resultData);
        WearosTransferViewModel wearosTransferViewModelZb = zb();
        String mDeviceMac = this.k;
        Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
        wearosTransferViewModelZb.Q(mDeviceMac);
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity
    public void Fb() {
        ac();
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    /* renamed from: Rb, reason: merged with bridge method [inline-methods] */
    public nsa Sa() {
        return new nsa(R$layout.layout_oobe_transfer_loading, new Function1() { // from class: com.oplus.aiunit.vision.hbp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosTransferActivity.Sb(this.i, (ConstraintLayout.LayoutParams) obj);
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
        ((TextView) findViewById(R$id.oobe_loading_title)).setText(R$string.oobe_transfer_ing_title);
        ((TextView) findViewById(R$id.oobe_loading_title_tip)).setText(R$string.oobe_transfer_ing_tip);
        PhoneSwitchingSetupStep.Status statusN = zb().N();
        PairFailView pairFailView = null;
        if ((statusN instanceof PhoneSwitchingSetupStep.Status.InProgress) || Intrinsics.areEqual(PhoneSwitchingSetupStep.Status.NotStarted.INSTANCE, statusN)) {
            MaterialLoading materialLoading = this.progress;
            if (materialLoading == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progress");
                materialLoading = null;
            }
            materialLoading.post(new Runnable() { // from class: com.oplus.aiunit.vision.ibp
                @Override // java.lang.Runnable
                public final void run() {
                    WearosTransferActivity.Tb(this.i);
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
        oobeLayoutViewMa.d(new njo(pairFailView2, new Function1() { // from class: com.oplus.aiunit.vision.jbp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosTransferActivity.Ub(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        }));
        PairFailView pairFailView3 = this.failView;
        if (pairFailView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
        } else {
            pairFailView = pairFailView3;
        }
        pairFailView.setVisibility(8);
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: Vb, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull PhoneSwitchingSetupStep.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        gp4.d(this.TAG, "status onChanged :" + status);
        if (!(status instanceof PhoneSwitchingSetupStep.Status.Failed)) {
            if (!(status instanceof PhoneSwitchingSetupStep.Status.InProgress)) {
                if (Intrinsics.areEqual(status, PhoneSwitchingSetupStep.Status.NotStarted.INSTANCE)) {
                    return;
                }
                if (!(status instanceof PhoneSwitchingSetupStep.Status.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                Zb();
                return;
            }
            PhoneSwitchingSetupStep.Status.InProgress inProgress = (PhoneSwitchingSetupStep.Status.InProgress) status;
            gp4.d(this.TAG, "InProgress progress:" + inProgress.getProgress().getProgress() + " name:" + inProgress.getProgress().name());
            return;
        }
        int i = a.$EnumSwitchMapping$0[((PhoneSwitchingSetupStep.Status.Failed) status).getError().ordinal()];
        if (i == 1) {
            String string = getString(R$string.oobe_bluetooth_disconnect_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Xb(this, string, null, null, 0, 14, null);
        } else {
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                String string2 = getString(R$string.oobe_bluetooth_disconnect_title);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Xb(this, string2, null, null, 0, 14, null);
                return;
            }
            String string3 = getString(R$string.oobe_transfer_account_mismatch_title);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String string4 = getString(R$string.oobe_transfer_account_mismatch_tip);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Xb(this, string3, string4, null, 0, 12, null);
        }
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
    }

    public final void Wb(String title, String tip, String firstBtnStr, int imgRes) {
        if (!yx1.a.o()) {
            title = getString(R$string.oobe_bluetooth_disconnect_title);
            Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
        }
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
            pairFailView5 = null;
        }
        pairFailView5.o(firstBtnStr, "");
        PairFailView pairFailView6 = this.failView;
        if (pairFailView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("failView");
        } else {
            pairFailView = pairFailView6;
        }
        pairFailView.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kbp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WearosTransferActivity.Yb(this.i, view2);
            }
        });
    }

    public final void Zb() {
        if (!zb().L()) {
            gp4.b(this.TAG, "setup not Available");
            return;
        }
        lo4.managerApi.A("");
        OobeHelper oobeHelper = OobeHelper.a;
        String mDeviceMac = this.k;
        Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
        oobeHelper.r(mDeviceMac, new b());
        String mDeviceMac2 = this.k;
        Intrinsics.checkNotNullExpressionValue(mDeviceMac2, "mDeviceMac");
        String mDeviceModel = this.l;
        Intrinsics.checkNotNullExpressionValue(mDeviceModel, "mDeviceModel");
        PairContext pairContext = new PairContext(this, new PairParams(mDeviceMac2, mDeviceModel, false, true, false, "", ""));
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TaskGetDeviceInfo(pairContext));
        arrayList.add(new TaskBindDevice(pairContext));
        arrayList.add(new TaskReportDeviceInfo(pairContext));
        PairManager pairManager = new PairManager(pairContext);
        pairManager.d(arrayList);
        pairManager.s(this);
        pairManager.t();
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public llo ab() {
        llo lloVarAb = super.ab();
        lloVarAb.d(8);
        return lloVarAb;
    }

    public final void ac() {
        Ma().getDevicePageLayout().setCurrentPageType(DevicePageType.LOADING);
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(this.k);
        if (boundDeviceInfoByMac != null) {
            lo4.businessApi.t(boundDeviceInfoByMac);
        }
        xkd.u(this, false, false, 0L, null, 30, null);
    }

    @Override // com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity, com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public boolean ob() {
        return false;
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OobeHelper.a.g();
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

    @Override // com.heytap.health.devicepair.manager.PairManager.a
    public void p5(@NotNull ResultData resultData) {
        Intrinsics.checkNotNullParameter(resultData, "resultData");
        gp4.d(this.TAG, "pairSuccess " + resultData);
        WearosTransferViewModel wearosTransferViewModelZb = zb();
        String mDeviceMac = this.k;
        Intrinsics.checkNotNullExpressionValue(mDeviceMac, "mDeviceMac");
        wearosTransferViewModelZb.Q(mDeviceMac);
    }
}
