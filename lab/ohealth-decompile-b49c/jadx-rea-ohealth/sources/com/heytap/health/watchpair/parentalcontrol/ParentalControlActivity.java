package com.heytap.health.watchpair.parentalcontrol;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProviders;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.R$string;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.parentalcontrol.ParentalControlActivity;
import com.heytap.health.watchpair.parentalcontrol.ParentalControlViewModel;
import com.heytap.health.watchpair.parentalcontrol.fragment.SettingParentalControlFragment;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.r17;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 42\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00103\u001a\u00020-8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000b\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "ta", "Ba", CmcdData.STREAM_TYPE_LIVE, "Ca", "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "type", "Aa", "(Lcom/heytap/health/base/view/exceptionview/DevicePageType;)V", "Lkotlin/Function0;", "retryClick", "Da", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;", "ua", "()Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;", "za", "(Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlViewModel;)V", "viewmodel", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "j", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "sa", "()Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "ya", "(Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;)V", "dplLayout", "Landroid/widget/Button;", "k", "Landroid/widget/Button;", "getBtnNext", "()Landroid/widget/Button;", "wa", "(Landroid/widget/Button;)V", "btnNext", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "ra", "()Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "xa", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "currActiveDevice", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParentalControlActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParentalControlActivity.kt\ncom/heytap/health/watchpair/parentalcontrol/ParentalControlActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
/* loaded from: classes2.dex */
public final class ParentalControlActivity extends BaseActivity {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String n = "bundle_type";

    /* renamed from: i, reason: from kotlin metadata */
    public ParentalControlViewModel viewmodel;

    /* renamed from: j, reason: from kotlin metadata */
    public DevicePageLayout dplLayout;

    /* renamed from: k, reason: from kotlin metadata */
    public Button btnNext;

    /* renamed from: l, reason: from kotlin metadata */
    public UserDeviceInfo currActiveDevice;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/watchpair/parentalcontrol/ParentalControlActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "type", "", "b", "(Landroid/content/Context;Ljava/lang/String;)V", "BUNDLE_TYPE", "Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/lang/String;", "TYPE_OOBE", "TYPE_SETTING", "FRAGMENT_TAG_SETTING", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchpair.parentalcontrol.ParentalControlActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String a() {
            return ParentalControlActivity.n;
        }

        public final void b(@NotNull Context context, @NotNull String type) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(type, "type");
            if (Intrinsics.areEqual(type, "type_oobe")) {
                OobeParentalControlActivity.INSTANCE.a(context);
                return;
            }
            Intent intent = new Intent(context, (Class<?>) ParentalControlActivity.class);
            intent.putExtra(ParentalControlActivity.INSTANCE.a(), "type_setting");
            context.startActivity(intent);
        }

        public Companion() {
        }
    }

    public static final boolean Ea(Function0 function0, DevicePageLayout devicePageLayout) {
        function0.invoke();
        return true;
    }

    public static final DevicePageType va(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.s7();
    }

    public final void Aa(@NotNull DevicePageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        sa().setCurrentPageType(type);
    }

    public final void Ba() {
        if (getSupportFragmentManager().findFragmentByTag("fragment_tag_setting") != null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("settingsDeviceMac", ra().getMac());
        bundle.putString("settingsDeviceMacType", ra().getModel());
        FragmentTransaction customAnimations = getSupportFragmentManager().beginTransaction().setReorderingAllowed(true).setCustomAnimations(0, 0);
        int i = R$id.fragment_container_view;
        SettingParentalControlFragment settingParentalControlFragment = new SettingParentalControlFragment();
        settingParentalControlFragment.setArguments(bundle);
        Unit unit = Unit.INSTANCE;
        customAnimations.replace(i, settingParentalControlFragment, "fragment_tag_setting").commitAllowingStateLoss();
    }

    public final void Ca() {
        sa().setCurrentPageType(DevicePageType.NORMAL);
    }

    public final void Da(@NotNull final Function0<Unit> retryClick) {
        Intrinsics.checkNotNullParameter(retryClick, "retryClick");
        sa().setCustomExceptionBean(new r17(R$drawable.lib_base_device_disconnet, R$string.lib_base_communication_fail_timeout, R$string.lib_base_communication_fail_timeout_retry, true));
        sa().setCurrentPageType(DevicePageType.CUSTOM);
        sa().setOnRetryListener(new hgd() { // from class: com.oplus.aiunit.vision.e8e
            @Override // com.oplus.aiunit.vision.hgd
            public final boolean e3(DevicePageLayout devicePageLayout) {
                return ParentalControlActivity.Ea(retryClick, devicePageLayout);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void l() {
        sa().setCurrentPageType(DevicePageType.LOADING);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            finish();
            return;
        }
        xa(userDeviceInfoH);
        super.onCreate(savedInstanceState);
        setContentView(R$layout.oobe_parental_controls);
        View viewFindViewById = findViewById(R$id.dpl_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ya((DevicePageLayout) viewFindViewById);
        View viewFindViewById2 = findViewById(R$id.btn_btm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        wa((Button) viewFindViewById2);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(com.heytap.health.watchpair.R$string.setting_parental_controls));
        findViewById(R$id.btn_layout).setVisibility(8);
        initToolbar(this.mToolbar, true);
        changeStatusBarStyle(getColor(R$color.lib_base_common_background_color));
        String mac = ra().getMac();
        Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
        String model = ra().getModel();
        Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
        za((ParentalControlViewModel) ViewModelProviders.of(this, new ParentalControlViewModel.ParentalControlViewModelFactory(mac, model)).get(ParentalControlViewModel.class));
        if (ra().isConnectBLE()) {
            Aa((DevicePageType) ur5.b(ra()).a(new Function1() { // from class: com.oplus.aiunit.vision.d8e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ParentalControlActivity.va((uv5) obj);
                }
            }));
        } else if (ra().isDisconnectedByOppo()) {
            Aa(DevicePageType.DEVICE_CONNECT_ERROR);
        } else {
            ta();
        }
    }

    @NotNull
    public final UserDeviceInfo ra() {
        UserDeviceInfo userDeviceInfo = this.currActiveDevice;
        if (userDeviceInfo != null) {
            return userDeviceInfo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currActiveDevice");
        return null;
    }

    @NotNull
    public final DevicePageLayout sa() {
        DevicePageLayout devicePageLayout = this.dplLayout;
        if (devicePageLayout != null) {
            return devicePageLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dplLayout");
        return null;
    }

    public final void ta() {
        if (getSupportFragmentManager().findFragmentByTag("fragment_tag_setting") != null) {
            Ca();
        } else {
            l();
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(ua()), Dispatchers.getIO(), null, new ParentalControlActivity$getParentalControlsStatus$1(this, null), 2, null);
        }
    }

    @NotNull
    public final ParentalControlViewModel ua() {
        ParentalControlViewModel parentalControlViewModel = this.viewmodel;
        if (parentalControlViewModel != null) {
            return parentalControlViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewmodel");
        return null;
    }

    public final void wa(@NotNull Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.btnNext = button;
    }

    public final void xa(@NotNull UserDeviceInfo userDeviceInfo) {
        Intrinsics.checkNotNullParameter(userDeviceInfo, "<set-?>");
        this.currActiveDevice = userDeviceInfo;
    }

    public final void ya(@NotNull DevicePageLayout devicePageLayout) {
        Intrinsics.checkNotNullParameter(devicePageLayout, "<set-?>");
        this.dplLayout = devicePageLayout;
    }

    public final void za(@NotNull ParentalControlViewModel parentalControlViewModel) {
        Intrinsics.checkNotNullParameter(parentalControlViewModel, "<set-?>");
        this.viewmodel = parentalControlViewModel;
    }
}
