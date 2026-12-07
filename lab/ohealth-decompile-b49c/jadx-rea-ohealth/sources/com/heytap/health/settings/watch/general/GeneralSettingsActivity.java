package com.heytap.health.settings.watch.general;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.general.GeneralSettingsActivity;
import com.heytap.sporthealth.blib.weiget.COUISwitchExKt;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010'¨\u0006+"}, d2 = {"Lcom/heytap/health/settings/watch/general/GeneralSettingsActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/oplus/aiunit/vision/vr5;", "<init>", "()V", "", "initView", "xa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "info", "", "state", "M6", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "onDestroy", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "switch", "Ca", "(Lcom/coui/appcompat/couiswitch/COUISwitch;)V", "Ba", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "j", "macAddress", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "k", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "devicePageLayout", "Lcom/heytap/health/settings/watch/general/GeneralSettingsViewModel;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/settings/watch/general/GeneralSettingsViewModel;", "viewModel", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/coui/appcompat/couiswitch/COUISwitch;", "showUnreadDotsSwitch", "n", "autoMediaControlsSwitch", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class GeneralSettingsActivity extends BaseActivity implements vr5 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "GeneralSetting";

    /* renamed from: j, reason: from kotlin metadata */
    public String macAddress;

    /* renamed from: k, reason: from kotlin metadata */
    public DevicePageLayout devicePageLayout;

    /* renamed from: l, reason: from kotlin metadata */
    public GeneralSettingsViewModel viewModel;

    /* renamed from: m, reason: from kotlin metadata */
    public COUISwitch showUnreadDotsSwitch;

    /* renamed from: n, reason: from kotlin metadata */
    public COUISwitch autoMediaControlsSwitch;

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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/settings/watch/general/GeneralSettingsActivity$b", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements COUISwitch.d {
        public b() {
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            GeneralSettingsActivity generalSettingsActivity = GeneralSettingsActivity.this;
            COUISwitch cOUISwitch = generalSettingsActivity.showUnreadDotsSwitch;
            if (cOUISwitch == null) {
                Intrinsics.throwUninitializedPropertyAccessException("showUnreadDotsSwitch");
                cOUISwitch = null;
            }
            generalSettingsActivity.Ca(cOUISwitch);
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/settings/watch/general/GeneralSettingsActivity$c", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements COUISwitch.d {
        public c() {
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            GeneralSettingsActivity generalSettingsActivity = GeneralSettingsActivity.this;
            COUISwitch cOUISwitch = generalSettingsActivity.autoMediaControlsSwitch;
            if (cOUISwitch == null) {
                Intrinsics.throwUninitializedPropertyAccessException("autoMediaControlsSwitch");
                cOUISwitch = null;
            }
            generalSettingsActivity.Ba(cOUISwitch);
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    public static final Unit Aa(GeneralSettingsActivity generalSettingsActivity, Boolean bool) {
        COUISwitch cOUISwitch = generalSettingsActivity.autoMediaControlsSwitch;
        COUISwitch cOUISwitch2 = null;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("autoMediaControlsSwitch");
            cOUISwitch = null;
        }
        cOUISwitch.H();
        COUISwitch cOUISwitch3 = generalSettingsActivity.autoMediaControlsSwitch;
        if (cOUISwitch3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("autoMediaControlsSwitch");
        } else {
            cOUISwitch2 = cOUISwitch3;
        }
        Intrinsics.checkNotNull(bool);
        cOUISwitch2.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }

    private final void initView() {
        View viewFindViewById = findViewById(R$id.dpl_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.devicePageLayout = (DevicePageLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.switch_show_unread_notification_dots);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        COUISwitch cOUISwitch = (COUISwitch) viewFindViewById2;
        this.showUnreadDotsSwitch = cOUISwitch;
        COUISwitch cOUISwitch2 = null;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showUnreadDotsSwitch");
            cOUISwitch = null;
        }
        cOUISwitch.setLoadingStyle(true);
        View viewFindViewById3 = findViewById(R$id.switch_auto_launch_media_controls);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        COUISwitch cOUISwitch3 = (COUISwitch) viewFindViewById3;
        this.autoMediaControlsSwitch = cOUISwitch3;
        if (cOUISwitch3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("autoMediaControlsSwitch");
            cOUISwitch3 = null;
        }
        cOUISwitch3.setLoadingStyle(true);
        COUISwitch cOUISwitch4 = this.showUnreadDotsSwitch;
        if (cOUISwitch4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showUnreadDotsSwitch");
            cOUISwitch4 = null;
        }
        cOUISwitch4.setClickable(true);
        COUISwitch cOUISwitch5 = this.showUnreadDotsSwitch;
        if (cOUISwitch5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showUnreadDotsSwitch");
            cOUISwitch5 = null;
        }
        cOUISwitch5.setEnabled(true);
        COUISwitch cOUISwitch6 = this.autoMediaControlsSwitch;
        if (cOUISwitch6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("autoMediaControlsSwitch");
            cOUISwitch6 = null;
        }
        cOUISwitch6.setClickable(true);
        COUISwitch cOUISwitch7 = this.autoMediaControlsSwitch;
        if (cOUISwitch7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("autoMediaControlsSwitch");
        } else {
            cOUISwitch2 = cOUISwitch7;
        }
        cOUISwitch2.setEnabled(true);
    }

    public static final void wa(UserDeviceInfo userDeviceInfo, GeneralSettingsActivity generalSettingsActivity) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null || !userDeviceInfoH.getMac().equals(userDeviceInfo.getMac())) {
            return;
        }
        generalSettingsActivity.xa();
    }

    private final void xa() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        COUISwitch cOUISwitch = null;
        DevicePageLayout devicePageLayout = null;
        DevicePageLayout devicePageLayout2 = null;
        DevicePageLayout devicePageLayout3 = null;
        if (userDeviceInfoH == null) {
            DevicePageLayout devicePageLayout4 = this.devicePageLayout;
            if (devicePageLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            } else {
                devicePageLayout = devicePageLayout4;
            }
            devicePageLayout.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
            return;
        }
        if (userDeviceInfoH.isConnectBLE()) {
            DevicePageLayout devicePageLayout5 = this.devicePageLayout;
            if (devicePageLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            } else {
                devicePageLayout2 = devicePageLayout5;
            }
            devicePageLayout2.setCurrentPageType((DevicePageType) ur5.b(userDeviceInfoH).a(new Function1() { // from class: com.oplus.aiunit.vision.lc8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeneralSettingsActivity.ya((uv5) obj);
                }
            }));
            return;
        }
        if (!lo4.devicePrimary.wearOsNodeApi.c()) {
            DevicePageLayout devicePageLayout6 = this.devicePageLayout;
            if (devicePageLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
                devicePageLayout6 = null;
            }
            devicePageLayout6.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
            DevicePageLayout devicePageLayout7 = this.devicePageLayout;
            if (devicePageLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
                devicePageLayout7 = null;
            }
            devicePageLayout7.setExceptionTitle(getString(R$string.setting_wearos_bt_disconnected_title));
            DevicePageLayout devicePageLayout8 = this.devicePageLayout;
            if (devicePageLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            } else {
                devicePageLayout3 = devicePageLayout8;
            }
            devicePageLayout3.setExceptionTipsVisibility(8);
            return;
        }
        DevicePageLayout devicePageLayout9 = this.devicePageLayout;
        if (devicePageLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            devicePageLayout9 = null;
        }
        devicePageLayout9.setCurrentPageType(DevicePageType.NORMAL);
        GeneralSettingsViewModel generalSettingsViewModel = this.viewModel;
        if (generalSettingsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            generalSettingsViewModel = null;
        }
        generalSettingsViewModel.s().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.mc8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeneralSettingsActivity.za(this.i, (Boolean) obj);
            }
        }));
        GeneralSettingsViewModel generalSettingsViewModel2 = this.viewModel;
        if (generalSettingsViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            generalSettingsViewModel2 = null;
        }
        generalSettingsViewModel2.r().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.nc8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GeneralSettingsActivity.Aa(this.i, (Boolean) obj);
            }
        }));
        COUISwitch cOUISwitch2 = this.showUnreadDotsSwitch;
        if (cOUISwitch2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showUnreadDotsSwitch");
            cOUISwitch2 = null;
        }
        cOUISwitch2.setOnLoadingStateChangedListener(new b());
        COUISwitch cOUISwitch3 = this.autoMediaControlsSwitch;
        if (cOUISwitch3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("autoMediaControlsSwitch");
        } else {
            cOUISwitch = cOUISwitch3;
        }
        cOUISwitch.setOnLoadingStateChangedListener(new c());
    }

    public static final DevicePageType ya(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.s7();
    }

    public static final Unit za(GeneralSettingsActivity generalSettingsActivity, Boolean bool) {
        COUISwitch cOUISwitch = generalSettingsActivity.showUnreadDotsSwitch;
        COUISwitch cOUISwitch2 = null;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showUnreadDotsSwitch");
            cOUISwitch = null;
        }
        cOUISwitch.H();
        COUISwitch cOUISwitch3 = generalSettingsActivity.showUnreadDotsSwitch;
        if (cOUISwitch3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showUnreadDotsSwitch");
        } else {
            cOUISwitch2 = cOUISwitch3;
        }
        Intrinsics.checkNotNull(bool);
        cOUISwitch2.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void Ba(COUISwitch cOUISwitch) {
        boolean z = !cOUISwitch.isChecked();
        GeneralSettingsViewModel generalSettingsViewModel = this.viewModel;
        String str = null;
        if (generalSettingsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            generalSettingsViewModel = null;
        }
        if (generalSettingsViewModel.r().getValue() != null) {
            GeneralSettingsViewModel generalSettingsViewModel2 = this.viewModel;
            if (generalSettingsViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                generalSettingsViewModel2 = null;
            }
            if (!Intrinsics.areEqual(generalSettingsViewModel2.r().getValue(), Boolean.valueOf(z))) {
                GeneralSettingsViewModel generalSettingsViewModel3 = this.viewModel;
                if (generalSettingsViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    generalSettingsViewModel3 = null;
                }
                String str2 = this.macAddress;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("macAddress");
                } else {
                    str = str2;
                }
                generalSettingsViewModel3.w(str, z);
                return;
            }
        }
        COUISwitchExKt.a(cOUISwitch);
    }

    public final void Ca(COUISwitch cOUISwitch) {
        boolean z = !cOUISwitch.isChecked();
        GeneralSettingsViewModel generalSettingsViewModel = this.viewModel;
        String str = null;
        if (generalSettingsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            generalSettingsViewModel = null;
        }
        if (generalSettingsViewModel.s().getValue() != null) {
            GeneralSettingsViewModel generalSettingsViewModel2 = this.viewModel;
            if (generalSettingsViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                generalSettingsViewModel2 = null;
            }
            if (!Intrinsics.areEqual(generalSettingsViewModel2.s().getValue(), Boolean.valueOf(z))) {
                GeneralSettingsViewModel generalSettingsViewModel3 = this.viewModel;
                if (generalSettingsViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    generalSettingsViewModel3 = null;
                }
                String str2 = this.macAddress;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("macAddress");
                } else {
                    str = str2;
                }
                generalSettingsViewModel3.x(str, z);
                return;
            }
        }
        cOUISwitch.H();
    }

    @Override // com.oplus.aiunit.vision.vr5
    public void M6(@NotNull final UserDeviceInfo info, int state) {
        Intrinsics.checkNotNullParameter(info, "info");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.oc8
            @Override // java.lang.Runnable
            public final void run() {
                GeneralSettingsActivity.wa(info, this);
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
        setContentView(R$layout.settings_activity_general);
        getWindow().getDecorView().setBackground(new ColorDrawable(getColor(R$color.lib_base_common_background_color)));
        String stringExtra = getIntent().getStringExtra("settingsDeviceMac");
        if (stringExtra == null || stringExtra.length() == 0) {
            finish();
            return;
        }
        this.macAddress = stringExtra;
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.settings_common_setting));
        initToolbar(this.mToolbar, true);
        lo4.managerApi.q(this);
        GeneralSettingsViewModel generalSettingsViewModel = (GeneralSettingsViewModel) new ViewModelProvider(this).get(GeneralSettingsViewModel.class);
        this.viewModel = generalSettingsViewModel;
        String str = null;
        if (generalSettingsViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            generalSettingsViewModel = null;
        }
        String str2 = this.macAddress;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("macAddress");
        } else {
            str = str2;
        }
        generalSettingsViewModel.t(str, this);
        initView();
        xa();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        lo4.managerApi.B(this);
    }
}
