package com.heytap.health.settings.me.google;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.pay.GooglePayApi;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.me.google.WearosGoogleListActivity;
import com.heytap.health.settings.me.google.account.WearosGoogleAccountActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.vr5;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/settings/me/google/WearosGoogleListActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/oplus/aiunit/vision/vr5;", "<init>", "()V", "", "Ga", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "info", "", "state", "M6", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "xa", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "j", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "devicePageLayout", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class WearosGoogleListActivity extends BaseActivity implements vr5 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "GoogleSettingTAG";

    /* renamed from: j, reason: from kotlin metadata */
    public DevicePageLayout devicePageLayout;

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

    public static final void Aa(String str, final WearosGoogleListActivity wearosGoogleListActivity, View view) {
        Watch watchQ = WearOsHelper.a.q(str);
        if (watchQ != null) {
            watchQ.getGoogleAssistantModel().startAssistantSetup().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.y8p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WearosGoogleListActivity.Ba(this.i, (Result) obj);
                }
            });
        }
    }

    public static final Unit Ba(WearosGoogleListActivity wearosGoogleListActivity, Result result) {
        gp4.d(wearosGoogleListActivity.TAG, "startAssistantSetup result:" + result);
        return Unit.INSTANCE;
    }

    public static final void Ca(View view) {
        CompanionSdk.INSTANCE.getApiProvider().getPrivacyConsentApi().requestPrivacyConsents();
    }

    public static final Unit Da(WearosGoogleListActivity wearosGoogleListActivity, Boolean bool) {
        f2b.o(wearosGoogleListActivity.TAG, "Google pay available=" + bool);
        return Unit.INSTANCE;
    }

    public static final void Ea(String str, final WearosGoogleListActivity wearosGoogleListActivity, GooglePayApi googlePayApi, View view) {
        Watch watchQ = WearOsHelper.a.q(str);
        if (watchQ != null) {
            UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
            if (userDeviceInfoH == null || !userDeviceInfoH.isConnectBLE()) {
                googlePayApi.startPaySetup(watchQ.getPeerId()).toLiveData().observeForever(new a(new Function1() { // from class: com.oplus.aiunit.vision.x8p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WearosGoogleListActivity.Fa(this.i, (Result) obj);
                    }
                }));
            } else {
                iin.d(wearosGoogleListActivity.getResources().getString(R$string.lib_base_on_low_smart_module));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit Fa(WearosGoogleListActivity wearosGoogleListActivity, Result result) {
        String str = wearosGoogleListActivity.TAG;
        boolean zM4803isSuccessimpl = Result.m4803isSuccessimpl(result.getZza());
        GooglePayApi.ErrorCode errorCode = (GooglePayApi.ErrorCode) Result.m4798errorOrNullimpl(result.getZza());
        f2b.o(str, "startPaySetup isSuccess=" + zM4803isSuccessimpl + " errorCode=" + (errorCode != null ? errorCode.name() : null) + " errorType=" + (((GooglePayApi.ErrorCode) Result.m4798errorOrNullimpl(result.getZza())) != null ? GooglePayApi.ErrorCode.class.getName() : null));
        GooglePayApi.ErrorCode errorCode2 = (GooglePayApi.ErrorCode) Result.m4798errorOrNullimpl(result.getZza());
        String strName = errorCode2 != null ? errorCode2.name() : null;
        if (strName == null) {
            f2b.o(wearosGoogleListActivity.TAG, "Else do nothing");
        } else {
            int iHashCode = strName.hashCode();
            if (iHashCode != -1709475179) {
                if (iHashCode != -595185223) {
                    iin.d(wearosGoogleListActivity.getResources().getString(com.heytap.health.settings.R$string.settings_google_pay_no_support));
                } else {
                    iin.d(wearosGoogleListActivity.getResources().getString(com.heytap.health.settings.R$string.settings_google_pay_no_support));
                }
            } else if (strName.equals("NO_VALID_ACCOUNT_ERROR")) {
                wearosGoogleListActivity.xa();
            }
        }
        return Unit.INSTANCE;
    }

    private final void Ga() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        DevicePageLayout devicePageLayout = null;
        if (userDeviceInfoH == null) {
            DevicePageLayout devicePageLayout2 = this.devicePageLayout;
            if (devicePageLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            } else {
                devicePageLayout = devicePageLayout2;
            }
            devicePageLayout.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
            return;
        }
        if (userDeviceInfoH.isConnectBLE()) {
            DevicePageLayout devicePageLayout3 = this.devicePageLayout;
            if (devicePageLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            } else {
                devicePageLayout = devicePageLayout3;
            }
            devicePageLayout.setCurrentPageType((DevicePageType) ur5.b(userDeviceInfoH).a(new Function1() { // from class: com.oplus.aiunit.vision.w8p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WearosGoogleListActivity.Ha((uv5) obj);
                }
            }));
            return;
        }
        if (lo4.devicePrimary.wearOsNodeApi.c()) {
            DevicePageLayout devicePageLayout4 = this.devicePageLayout;
            if (devicePageLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            } else {
                devicePageLayout = devicePageLayout4;
            }
            devicePageLayout.setCurrentPageType(DevicePageType.NORMAL);
            return;
        }
        DevicePageLayout devicePageLayout5 = this.devicePageLayout;
        if (devicePageLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            devicePageLayout5 = null;
        }
        devicePageLayout5.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
        DevicePageLayout devicePageLayout6 = this.devicePageLayout;
        if (devicePageLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            devicePageLayout6 = null;
        }
        devicePageLayout6.setExceptionTitle(getString(com.heytap.health.settings.R$string.setting_wearos_bt_disconnected_title));
        DevicePageLayout devicePageLayout7 = this.devicePageLayout;
        if (devicePageLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
        } else {
            devicePageLayout = devicePageLayout7;
        }
        devicePageLayout.setExceptionTipsVisibility(8);
    }

    public static final DevicePageType Ha(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.s7();
    }

    public static final void ya(UserDeviceInfo userDeviceInfo, WearosGoogleListActivity wearosGoogleListActivity) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null || !userDeviceInfoH.getMac().equals(userDeviceInfo.getMac())) {
            return;
        }
        wearosGoogleListActivity.Ga();
    }

    public static final void za(WearosGoogleListActivity wearosGoogleListActivity, View view) {
        wearosGoogleListActivity.xa();
    }

    @Override // com.oplus.aiunit.vision.vr5
    public void M6(@NotNull final UserDeviceInfo info, int state) {
        Intrinsics.checkNotNullParameter(info, "info");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z8p
            @Override // java.lang.Runnable
            public final void run() {
                WearosGoogleListActivity.ya(info, this);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_google_list);
        getWindow().getDecorView().setBackground(new ColorDrawable(getColor(R$color.lib_base_common_background_color)));
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(com.heytap.health.settings.R$string.settings_google));
        initToolbar(this.mToolbar, true);
        View viewFindViewById = findViewById(R$id.dpl_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.devicePageLayout = (DevicePageLayout) viewFindViewById;
        findViewById(R$id.ll_google_account).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.r8p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearosGoogleListActivity.za(this.i, view);
            }
        });
        ip4 ip4Var = lo4.managerApi;
        final String currActiveMac = ip4Var.getCurrActiveMac();
        ip4Var.q(this);
        findViewById(R$id.ll_google_assistant).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.s8p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearosGoogleListActivity.Aa(currActiveMac, this, view);
            }
        });
        findViewById(R$id.ll_google_privacy_options).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.t8p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearosGoogleListActivity.Ca(view);
            }
        });
        View viewFindViewById2 = findViewById(R$id.ll_google_wallet);
        final GooglePayApi googlePayApi = CompanionSdk.INSTANCE.getApiProvider().getGooglePayApi();
        Watch watchQ = WearOsHelper.a.q(currActiveMac);
        Ga();
        if (watchQ != null) {
            googlePayApi.isGooglePayAvailable(watchQ.getPeerId()).toLiveData().observeForever(new a(new Function1() { // from class: com.oplus.aiunit.vision.u8p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WearosGoogleListActivity.Da(this.i, (Boolean) obj);
                }
            }));
        }
        viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.v8p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WearosGoogleListActivity.Ea(currActiveMac, this, googlePayApi, view);
            }
        });
    }

    public final void xa() {
        startActivity(new Intent(this, (Class<?>) WearosGoogleAccountActivity.class));
    }
}
