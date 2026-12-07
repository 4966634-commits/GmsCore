package com.heytap.health.operation.ecg.business;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.core.router.providers.IECGService;
import com.heytap.health.device_settings.setting.IDeviceSettingService;
import com.heytap.health.devicemanager.processor.bean.AppListBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.operation.R$id;
import com.heytap.health.operation.R$layout;
import com.heytap.health.operation.R$string;
import com.heytap.health.operation.ecg.ECGService;
import com.heytap.health.operation.ecg.business.EcgActivationActivity;
import com.heytap.health.operation.ecg.helper.EcgDeviceApi;
import com.heytap.sporthealth.blib.basic.ui.BasicActivity;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hkb;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.lua;
import com.oplus.aiunit.vision.mq5;
import com.oplus.aiunit.vision.rq6;
import com.oplus.aiunit.vision.tn6;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.yp6;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/operation/EcgActivationActivity")
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 62\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u00017B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0006J\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0006J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0006J\u0011\u0010\u0018\u001a\u00020\u0017*\u00020\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001a\u0010\u0006J\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\"\u001a\u00020\f2\u0016\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u001fj\b\u0012\u0004\u0012\u00020\u0007` H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u0017H\u0002¢\u0006\u0004\b&\u0010'R\u001a\u0010,\u001a\u00020\u00178\u0006X\u0086D¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\"\u00102\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u00101R\"\u00104\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u0010\u0011\"\u0004\b5\u00101¨\u00068"}, d2 = {"Lcom/heytap/health/operation/ecg/business/EcgActivationActivity;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicActivity;", "Lcom/heytap/health/operation/ecg/business/ActivationViewModel;", "", "Lcom/oplus/aiunit/vision/mq5;", "<init>", "()V", "", "Qa", "()I", "Landroid/content/Intent;", "intent", "", "ra", "(Landroid/content/Intent;)V", "initView", "enableCardTransition", "()Z", "", "pb", "()Ljava/lang/Void;", "hb", "ob", "", "kb", "(I)Ljava/lang/String;", "onDestroy", "Lcom/heytap/health/devicemanager/processor/bean/AppListBean;", "appListBean", "appListChange", "(Lcom/heytap/health/devicemanager/processor/bean/AppListBean;)V", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "set", "m5", "(Ljava/util/HashSet;)V", "tipTitle", "tipContent", "qb", "(Ljava/lang/String;Ljava/lang/String;)V", "o", "Ljava/lang/String;", "getH5", "()Ljava/lang/String;", "h5", TtmlNode.TAG_P, "Z", "getNeedBackToEcgModel", "setNeedBackToEcgModel", "(Z)V", "needBackToEcgModel", "q", "isECGInstall", "setECGInstall", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "operation_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class EcgActivationActivity extends BasicActivity<ActivationViewModel, Boolean> implements mq5 {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final String h5 = "ecg/index.html?page=ProductManual";

    /* renamed from: p, reason: from kotlin metadata */
    public boolean needBackToEcgModel = true;

    /* renamed from: q, reason: from kotlin metadata */
    public volatile boolean isECGInstall = true;

    public static final hkb ib(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.o7();
    }

    public static final void jb(EcgActivationActivity ecgActivationActivity, boolean z) {
        tn6.a("EcgActivationActivity", "enableEcgActive 开启状态：" + z);
        ecgActivationActivity.finish();
        if (ecgActivationActivity.needBackToEcgModel) {
            ((IECGService) u1.c().g(IECGService.class)).m(true, null);
        }
    }

    public static final void lb(EcgActivationActivity ecgActivationActivity, View view) {
        ecgActivationActivity.ob();
    }

    public static final void mb(final EcgActivationActivity ecgActivationActivity, View view) {
        new yp6().l(ecgActivationActivity, new Function0() { // from class: com.oplus.aiunit.vision.dq6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EcgActivationActivity.nb(this.i);
            }
        });
    }

    public static final Unit nb(EcgActivationActivity ecgActivationActivity) throws Resources.NotFoundException {
        ecgActivationActivity.hb();
        return Unit.INSTANCE;
    }

    public static final void rb(DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public /* bridge */ /* synthetic */ Class Oa() {
        return (Class) pb();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public int Qa() {
        return R$layout.operation_ecg_active_layout;
    }

    @Override // com.oplus.aiunit.vision.mq5
    public void appListChange(@NotNull AppListBean appListBean) {
        Intrinsics.checkNotNullParameter(appListBean, "appListBean");
        f2b.o("EcgActivationAT", "app install list = " + appListBean);
        if (Intrinsics.areEqual(lo4.managerApi.getCurrActiveMac(), appListBean.getMac())) {
            this.isECGInstall = appListBean.getInstallAppSet().contains(13);
            f2b.o("EcgActivationAT", "isECGInstall = " + this.isECGInstall);
        }
    }

    @Override // com.oplus.aiunit.vision.y31
    public boolean enableCardTransition() {
        return true;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void hb() throws Resources.NotFoundException {
        tn6.a("EcgActivationActivity", "active");
        ip4 ip4Var = lo4.managerApi;
        UserDeviceInfo userDeviceInfoH = ip4Var.h();
        if (userDeviceInfoH == null || !userDeviceInfoH.isConnectByOppo()) {
            tn6.a("EcgActivationActivity", "没连接设备");
            xt7.l(R$string.operation_app_ecg_activate_not_connect_tip);
            return;
        }
        if (!ECGService.z4(userDeviceInfoH)) {
            qb(kb(R$string.operation_ecg_version_update_title), kb(R$string.operation_ecg_version_update_msg));
            return;
        }
        tn6.a("EcgActivationActivity", "click to active ");
        String currActiveMac = ip4Var.getCurrActiveMac();
        if (!this.isECGInstall) {
            qb(kb(R$string.operation_app_ecg_watch_not_install), kb(R$string.operation_app_ecg_watch_not_install_ecg));
            return;
        }
        new EcgDeviceApi().f();
        UserDeviceInfo boundDeviceInfoByMac = ip4Var.getBoundDeviceInfoByMac(currActiveMac);
        if (!(boundDeviceInfoByMac != null ? boundDeviceInfoByMac.isConnectBLE() : false) || rq6.a(currActiveMac).d()) {
            Object objNavigation = u1.c().a("/settings/device/DeviceSettingServiceImpl").navigation();
            Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.device_settings.setting.IDeviceSettingService");
            ((IDeviceSettingService) objNavigation).u2(new ci3() { // from class: com.oplus.aiunit.vision.fq6
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    EcgActivationActivity.jb(this.a, ((Boolean) obj).booleanValue());
                }
            });
        } else if (((hkb) ur5.d(currActiveMac).a(new Function1() { // from class: com.oplus.aiunit.vision.eq6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EcgActivationActivity.ib((uv5) obj);
            }
        })) instanceof lua) {
            xt7.l(R$string.operation_app_ecg_ble_tip);
        } else {
            xt7.l(R$string.operation_app_ecg_ble_tip_long_battery);
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void initView() {
        ((TextView) findViewById(R$id.tv_no_active)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bq6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EcgActivationActivity.lb(this.i, view);
            }
        });
        ((COUIButton) findViewById(R$id.btn_active)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cq6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EcgActivationActivity.mb(this.i, view);
            }
        });
        Wa(null);
        lo4.businessApi.k(this);
    }

    @NotNull
    public final String kb(int i) {
        String string = jf8.a().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.mq5
    public void m5(@NotNull HashSet<Integer> set) {
        Intrinsics.checkNotNullParameter(set, "set");
        set.add(13);
    }

    public final void ob() {
        finish();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        lo4.businessApi.b(this);
    }

    @Nullable
    public Void pb() {
        return null;
    }

    public final void qb(String tipTitle, String tipContent) throws Resources.NotFoundException {
        new AlertDismissDialog.Builder(this).setTitle(tipTitle).setMessage(tipContent).setPositiveButton(getResources().getString(com.heytap.health.base.R$string.lib_base_dialog_ok), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.gq6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                EcgActivationActivity.rb(dialogInterface, i);
            }
        }).show();
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicActivity
    public void ra(@Nullable Intent intent) {
        super.ra(intent);
        if (intent != null) {
            this.needBackToEcgModel = intent.getBooleanExtra("KEY_ECG_ACTIVE_ACTIVITY_NEED_BACK_TO_ECG", true);
        }
    }
}
