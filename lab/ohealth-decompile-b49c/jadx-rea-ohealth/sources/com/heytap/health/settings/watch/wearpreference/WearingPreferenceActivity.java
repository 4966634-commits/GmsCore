package com.heytap.health.settings.watch.wearpreference;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.wearpreference.WearingPreferenceActivity;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010,\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010'R\u0016\u0010.\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010'R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00106\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00101R\u0016\u00108\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00101R\u0014\u0010;\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010:R\u0014\u0010>\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b=\u0010:R\u0014\u0010@\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b?\u0010:¨\u0006A"}, d2 = {"Lcom/heytap/health/settings/watch/wearpreference/WearingPreferenceActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/oplus/aiunit/vision/vr5;", "<init>", "()V", "", "initView", "ta", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "info", "", "state", "M6", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Lcom/heytap/health/settings/watch/wearpreference/WearingPreferenceViewModel;", "j", "Lcom/heytap/health/settings/watch/wearpreference/WearingPreferenceViewModel;", "viewModel", "k", "macAddress", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "devicePageLayout", "Landroid/widget/RadioButton;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/widget/RadioButton;", "cbWristLeft", "n", "cbWristRight", "o", "cbCrownLeft", TtmlNode.TAG_P, "cbCrownRight", "Landroid/widget/RelativeLayout;", "q", "Landroid/widget/RelativeLayout;", "wristLeftLayout", "r", "wristRightLayout", CmcdData.STREAMING_FORMAT_SS, "crownLeftLayout", "t", "crownRightLayout", "u", "I", "wristLeft", "wristRight", "w", "crownLeft", "x", "crownRight", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class WearingPreferenceActivity extends BaseActivity implements View.OnClickListener, vr5 {

    /* renamed from: j, reason: from kotlin metadata */
    public WearingPreferenceViewModel viewModel;

    /* renamed from: k, reason: from kotlin metadata */
    public String macAddress;

    /* renamed from: l, reason: from kotlin metadata */
    public DevicePageLayout devicePageLayout;

    /* renamed from: m, reason: from kotlin metadata */
    public RadioButton cbWristLeft;

    /* renamed from: n, reason: from kotlin metadata */
    public RadioButton cbWristRight;

    /* renamed from: o, reason: from kotlin metadata */
    public RadioButton cbCrownLeft;

    /* renamed from: p, reason: from kotlin metadata */
    public RadioButton cbCrownRight;

    /* renamed from: q, reason: from kotlin metadata */
    public RelativeLayout wristLeftLayout;

    /* renamed from: r, reason: from kotlin metadata */
    public RelativeLayout wristRightLayout;

    /* renamed from: s, reason: from kotlin metadata */
    public RelativeLayout crownLeftLayout;

    /* renamed from: t, reason: from kotlin metadata */
    public RelativeLayout crownRightLayout;

    /* renamed from: u, reason: from kotlin metadata */
    public final int wristLeft;

    /* renamed from: x, reason: from kotlin metadata */
    public final int crownRight;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "GeneralSetting";

    /* renamed from: v, reason: from kotlin metadata */
    public final int wristRight = 1;

    /* renamed from: w, reason: from kotlin metadata */
    public final int crownLeft = 1;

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

    private final void initView() {
        View viewFindViewById = findViewById(R$id.dpl_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.devicePageLayout = (DevicePageLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.cb_wrist_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.cbWristLeft = (RadioButton) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.cb_wrist_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.cbWristRight = (RadioButton) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.cb_crown_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.cbCrownLeft = (RadioButton) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.cb_crown_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.cbCrownRight = (RadioButton) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.rll_wrist_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.wristLeftLayout = (RelativeLayout) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.rll_wrist_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.wristRightLayout = (RelativeLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.rll_crown_left);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.crownLeftLayout = (RelativeLayout) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.rll_crown_right);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.crownRightLayout = (RelativeLayout) viewFindViewById9;
        RelativeLayout relativeLayout = this.wristLeftLayout;
        RelativeLayout relativeLayout2 = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wristLeftLayout");
            relativeLayout = null;
        }
        relativeLayout.setOnClickListener(this);
        RelativeLayout relativeLayout3 = this.wristRightLayout;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wristRightLayout");
            relativeLayout3 = null;
        }
        relativeLayout3.setOnClickListener(this);
        RelativeLayout relativeLayout4 = this.crownLeftLayout;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("crownLeftLayout");
            relativeLayout4 = null;
        }
        relativeLayout4.setOnClickListener(this);
        RelativeLayout relativeLayout5 = this.crownRightLayout;
        if (relativeLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("crownRightLayout");
        } else {
            relativeLayout2 = relativeLayout5;
        }
        relativeLayout2.setOnClickListener(this);
    }

    public static final void sa(UserDeviceInfo userDeviceInfo, WearingPreferenceActivity wearingPreferenceActivity) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null || !userDeviceInfoH.getMac().equals(userDeviceInfo.getMac())) {
            return;
        }
        wearingPreferenceActivity.ta();
    }

    private final void ta() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        WearingPreferenceViewModel wearingPreferenceViewModel = null;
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
            devicePageLayout2.setCurrentPageType((DevicePageType) ur5.b(userDeviceInfoH).a(new Function1() { // from class: com.oplus.aiunit.vision.w6p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WearingPreferenceActivity.ua((uv5) obj);
                }
            }));
            return;
        }
        if (lo4.devicePrimary.wearOsNodeApi.c()) {
            DevicePageLayout devicePageLayout6 = this.devicePageLayout;
            if (devicePageLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
                devicePageLayout6 = null;
            }
            devicePageLayout6.setCurrentPageType(DevicePageType.NORMAL);
            WearingPreferenceViewModel wearingPreferenceViewModel2 = this.viewModel;
            if (wearingPreferenceViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                wearingPreferenceViewModel2 = null;
            }
            wearingPreferenceViewModel2.r().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.x6p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WearingPreferenceActivity.va(this.i, (Integer) obj);
                }
            }));
            WearingPreferenceViewModel wearingPreferenceViewModel3 = this.viewModel;
            if (wearingPreferenceViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                wearingPreferenceViewModel = wearingPreferenceViewModel3;
            }
            wearingPreferenceViewModel.p().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.y6p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WearingPreferenceActivity.wa(this.i, (Integer) obj);
                }
            }));
            return;
        }
        DevicePageLayout devicePageLayout7 = this.devicePageLayout;
        if (devicePageLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            devicePageLayout7 = null;
        }
        devicePageLayout7.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
        DevicePageLayout devicePageLayout8 = this.devicePageLayout;
        if (devicePageLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            devicePageLayout8 = null;
        }
        devicePageLayout8.setExceptionTitle(getString(R$string.setting_wearos_bt_disconnected_title));
        DevicePageLayout devicePageLayout9 = this.devicePageLayout;
        if (devicePageLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
        } else {
            devicePageLayout3 = devicePageLayout9;
        }
        devicePageLayout3.setExceptionTipsVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DevicePageType ua(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.s7();
    }

    public static final Unit va(WearingPreferenceActivity wearingPreferenceActivity, Integer num) {
        RadioButton radioButton = wearingPreferenceActivity.cbWristLeft;
        RadioButton radioButton2 = null;
        if (radioButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbWristLeft");
            radioButton = null;
        }
        boolean z = false;
        radioButton.setChecked(num != null && num.intValue() == wearingPreferenceActivity.wristLeft);
        RadioButton radioButton3 = wearingPreferenceActivity.cbWristRight;
        if (radioButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbWristRight");
        } else {
            radioButton2 = radioButton3;
        }
        int i = wearingPreferenceActivity.wristRight;
        if (num != null && num.intValue() == i) {
            z = true;
        }
        radioButton2.setChecked(z);
        return Unit.INSTANCE;
    }

    public static final Unit wa(WearingPreferenceActivity wearingPreferenceActivity, Integer num) {
        RadioButton radioButton = wearingPreferenceActivity.cbCrownLeft;
        RadioButton radioButton2 = null;
        if (radioButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbCrownLeft");
            radioButton = null;
        }
        boolean z = false;
        radioButton.setChecked(num != null && num.intValue() == wearingPreferenceActivity.crownLeft);
        RadioButton radioButton3 = wearingPreferenceActivity.cbCrownRight;
        if (radioButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cbCrownRight");
        } else {
            radioButton2 = radioButton3;
        }
        int i = wearingPreferenceActivity.crownRight;
        if (num != null && num.intValue() == i) {
            z = true;
        }
        radioButton2.setChecked(z);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.vr5
    public void M6(@NotNull final UserDeviceInfo info, int state) {
        Intrinsics.checkNotNullParameter(info, "info");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z6p
            @Override // java.lang.Runnable
            public final void run() {
                WearingPreferenceActivity.sa(info, this);
            }
        });
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) throws NumberFormatException {
        RelativeLayout relativeLayout = this.wristLeftLayout;
        String str = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wristLeftLayout");
            relativeLayout = null;
        }
        if (Intrinsics.areEqual(v, relativeLayout)) {
            WearingPreferenceViewModel wearingPreferenceViewModel = this.viewModel;
            if (wearingPreferenceViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                wearingPreferenceViewModel = null;
            }
            String str2 = this.macAddress;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("macAddress");
            } else {
                str = str2;
            }
            wearingPreferenceViewModel.v(str, this.wristLeft);
            return;
        }
        RelativeLayout relativeLayout2 = this.wristRightLayout;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wristRightLayout");
            relativeLayout2 = null;
        }
        if (Intrinsics.areEqual(v, relativeLayout2)) {
            WearingPreferenceViewModel wearingPreferenceViewModel2 = this.viewModel;
            if (wearingPreferenceViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                wearingPreferenceViewModel2 = null;
            }
            String str3 = this.macAddress;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("macAddress");
            } else {
                str = str3;
            }
            wearingPreferenceViewModel2.v(str, this.wristRight);
            return;
        }
        RelativeLayout relativeLayout3 = this.crownLeftLayout;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("crownLeftLayout");
            relativeLayout3 = null;
        }
        if (Intrinsics.areEqual(v, relativeLayout3)) {
            WearingPreferenceViewModel wearingPreferenceViewModel3 = this.viewModel;
            if (wearingPreferenceViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                wearingPreferenceViewModel3 = null;
            }
            String str4 = this.macAddress;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("macAddress");
            } else {
                str = str4;
            }
            wearingPreferenceViewModel3.u(str, this.crownLeft);
            return;
        }
        RelativeLayout relativeLayout4 = this.crownRightLayout;
        if (relativeLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("crownRightLayout");
            relativeLayout4 = null;
        }
        if (Intrinsics.areEqual(v, relativeLayout4)) {
            WearingPreferenceViewModel wearingPreferenceViewModel4 = this.viewModel;
            if (wearingPreferenceViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                wearingPreferenceViewModel4 = null;
            }
            String str5 = this.macAddress;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("macAddress");
            } else {
                str = str5;
            }
            wearingPreferenceViewModel4.u(str, this.crownRight);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_wearing_preference);
        getWindow().getDecorView().setBackground(new ColorDrawable(getColor(R$color.lib_base_common_background_color)));
        String stringExtra = getIntent().getStringExtra("settingsDeviceMac");
        if (stringExtra == null || stringExtra.length() == 0) {
            finish();
            return;
        }
        this.macAddress = stringExtra;
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.settings_wearing_preference));
        initToolbar(this.mToolbar, true);
        lo4.managerApi.q(this);
        WearingPreferenceViewModel wearingPreferenceViewModel = (WearingPreferenceViewModel) new ViewModelProvider(this).get(WearingPreferenceViewModel.class);
        this.viewModel = wearingPreferenceViewModel;
        String str = null;
        if (wearingPreferenceViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            wearingPreferenceViewModel = null;
        }
        String str2 = this.macAddress;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("macAddress");
        } else {
            str = str2;
        }
        wearingPreferenceViewModel.s(str, this);
        initView();
        ta();
    }
}
