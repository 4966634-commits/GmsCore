package com.heytap.health.settings.watch.accessibility;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.seekbar.COUISectionSeekBar;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$array;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.accessibility.AccessibilitySettingActivity;
import com.heytap.sporthealth.blib.weiget.COUISwitchExKt;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.vr5;
import com.support.dialog.R$style;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J3\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00102\u001a\u00020!8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b-\u0010#\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, d2 = {"Lcom/heytap/health/settings/watch/accessibility/AccessibilitySettingActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/oplus/aiunit/vision/vr5;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "info", "", "state", "M6", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "onDestroy", "La", "Lcom/coui/appcompat/seekbar/COUISectionSeekBar;", "seekBar", "Da", "(Lcom/coui/appcompat/seekbar/COUISectionSeekBar;)V", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "switch", "Ua", "(Lcom/coui/appcompat/couiswitch/COUISwitch;)V", "Ta", "msgResId", "Lkotlin/Function0;", "doConfirmed", "doCancel", "Qa", "(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Lcom/heytap/health/settings/watch/accessibility/AccessibilitySettingViewModel;", "j", "Lcom/heytap/health/settings/watch/accessibility/AccessibilitySettingViewModel;", "Ha", "()Lcom/heytap/health/settings/watch/accessibility/AccessibilitySettingViewModel;", "Ka", "(Lcom/heytap/health/settings/watch/accessibility/AccessibilitySettingViewModel;)V", "viewModel", "k", "Ga", "()Ljava/lang/String;", "Ja", "(Ljava/lang/String;)V", "macAddress", "Landroidx/appcompat/app/AlertDialog;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/appcompat/app/AlertDialog;", "powerDialog", CmcdData.OBJECT_TYPE_MANIFEST, "I", "seekBarPreIndex", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AccessibilitySettingActivity extends BaseActivity implements vr5 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "AccessibilitySetting";

    /* renamed from: j, reason: from kotlin metadata */
    public AccessibilitySettingViewModel viewModel;

    /* renamed from: k, reason: from kotlin metadata */
    public String macAddress;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public AlertDialog powerDialog;

    /* renamed from: m, reason: from kotlin metadata */
    public int seekBarPreIndex;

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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/settings/watch/accessibility/AccessibilitySettingActivity$b", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements COUISwitch.d {
        public final /* synthetic */ COUISwitch a;
        public final /* synthetic */ AccessibilitySettingActivity b;

        public b(COUISwitch cOUISwitch, AccessibilitySettingActivity accessibilitySettingActivity) {
            this.a = cOUISwitch;
            this.b = accessibilitySettingActivity;
        }

        public static final Unit e(AccessibilitySettingActivity accessibilitySettingActivity, COUISwitch cOUISwitch) {
            Intrinsics.checkNotNull(cOUISwitch);
            accessibilitySettingActivity.Ua(cOUISwitch);
            return Unit.INSTANCE;
        }

        public static final Unit f(COUISwitch cOUISwitch) {
            Intrinsics.checkNotNull(cOUISwitch);
            COUISwitchExKt.a(cOUISwitch);
            return Unit.INSTANCE;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            if (this.a.isChecked()) {
                AccessibilitySettingActivity accessibilitySettingActivity = this.b;
                COUISwitch cOUISwitch = this.a;
                Intrinsics.checkNotNull(cOUISwitch);
                accessibilitySettingActivity.Ua(cOUISwitch);
                return;
            }
            final AccessibilitySettingActivity accessibilitySettingActivity2 = this.b;
            int i = R$string.device_settings_high_power_notice_zoom;
            final COUISwitch cOUISwitch2 = this.a;
            Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.jl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AccessibilitySettingActivity.b.e(accessibilitySettingActivity2, cOUISwitch2);
                }
            };
            final COUISwitch cOUISwitch3 = this.a;
            accessibilitySettingActivity2.Qa(i, function0, new Function0() { // from class: com.oplus.aiunit.vision.kl
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AccessibilitySettingActivity.b.f(cOUISwitch3);
                }
            });
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/settings/watch/accessibility/AccessibilitySettingActivity$c", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements COUISwitch.d {
        public final /* synthetic */ COUISwitch a;
        public final /* synthetic */ AccessibilitySettingActivity b;

        public c(COUISwitch cOUISwitch, AccessibilitySettingActivity accessibilitySettingActivity) {
            this.a = cOUISwitch;
            this.b = accessibilitySettingActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(AccessibilitySettingActivity accessibilitySettingActivity, COUISwitch cOUISwitch) {
            Intrinsics.checkNotNull(cOUISwitch);
            accessibilitySettingActivity.Ta(cOUISwitch);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(COUISwitch cOUISwitch) {
            Intrinsics.checkNotNull(cOUISwitch);
            COUISwitchExKt.a(cOUISwitch);
            return Unit.INSTANCE;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            if (this.a.isChecked()) {
                AccessibilitySettingActivity accessibilitySettingActivity = this.b;
                COUISwitch cOUISwitch = this.a;
                Intrinsics.checkNotNull(cOUISwitch);
                accessibilitySettingActivity.Ta(cOUISwitch);
                return;
            }
            final AccessibilitySettingActivity accessibilitySettingActivity2 = this.b;
            int i = R$string.device_settings_high_power_notice_talkback;
            final COUISwitch cOUISwitch2 = this.a;
            Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.ll
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AccessibilitySettingActivity.c.e(accessibilitySettingActivity2, cOUISwitch2);
                }
            };
            final COUISwitch cOUISwitch3 = this.a;
            accessibilitySettingActivity2.Qa(i, function0, new Function0() { // from class: com.oplus.aiunit.vision.ml
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AccessibilitySettingActivity.c.f(cOUISwitch3);
                }
            });
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"com/heytap/health/settings/watch/accessibility/AccessibilitySettingActivity$d", "Lcom/coui/appcompat/seekbar/COUISeekBar$l;", "Lcom/coui/appcompat/seekbar/COUISeekBar;", "p0", "", "index", "", "p2", "", "X6", "(Lcom/coui/appcompat/seekbar/COUISeekBar;IZ)V", "seekBar", "y6", "(Lcom/coui/appcompat/seekbar/COUISeekBar;)V", "z9", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements COUISeekBar.l {
        public d() {
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void X6(COUISeekBar p0, int index, boolean p2) {
            f2b.o(AccessibilitySettingActivity.this.TAG, "SeekBar onPositionChanged index=" + index);
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void y6(COUISeekBar seekBar) {
            f2b.o(AccessibilitySettingActivity.this.TAG, "SeekBar onStopTrackingTouch, preIndex=" + AccessibilitySettingActivity.this.seekBarPreIndex + " currentIndex=" + (seekBar != null ? Integer.valueOf(seekBar.getProgress()) : null));
            if (seekBar != null) {
                AccessibilitySettingActivity accessibilitySettingActivity = AccessibilitySettingActivity.this;
                if (accessibilitySettingActivity.seekBarPreIndex == seekBar.getProgress() || !(seekBar instanceof COUISectionSeekBar)) {
                    return;
                }
                accessibilitySettingActivity.Da((COUISectionSeekBar) seekBar);
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void z9(COUISeekBar seekBar) {
            f2b.o(AccessibilitySettingActivity.this.TAG, "SeekBar onStartTrackingTouch, preIndex=" + AccessibilitySettingActivity.this.seekBarPreIndex + " currentIndex=" + (seekBar != null ? Integer.valueOf(seekBar.getProgress()) : null));
        }
    }

    public static final Unit Ea(AccessibilitySettingActivity accessibilitySettingActivity, COUISectionSeekBar cOUISectionSeekBar) {
        accessibilitySettingActivity.Ha().B(accessibilitySettingActivity.Ga(), accessibilitySettingActivity.Ha().A(cOUISectionSeekBar.getProgress()));
        accessibilitySettingActivity.seekBarPreIndex = cOUISectionSeekBar.getProgress();
        return Unit.INSTANCE;
    }

    public static final Unit Fa(COUISectionSeekBar cOUISectionSeekBar, AccessibilitySettingActivity accessibilitySettingActivity) {
        cOUISectionSeekBar.setProgress(1);
        accessibilitySettingActivity.seekBarPreIndex = 1;
        return Unit.INSTANCE;
    }

    public static final void Ia(UserDeviceInfo userDeviceInfo, AccessibilitySettingActivity accessibilitySettingActivity) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null || !userDeviceInfoH.getMac().equals(userDeviceInfo.getMac())) {
            return;
        }
        accessibilitySettingActivity.La();
    }

    public static final DevicePageType Ma(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.s7();
    }

    public static final Unit Na(COUISwitch cOUISwitch, Boolean bool) {
        cOUISwitch.H();
        Intrinsics.checkNotNull(bool);
        cOUISwitch.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final Unit Oa(COUISwitch cOUISwitch, Boolean bool) {
        cOUISwitch.H();
        Intrinsics.checkNotNull(bool);
        cOUISwitch.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final Unit Pa(AccessibilitySettingActivity accessibilitySettingActivity, COUISectionSeekBar cOUISectionSeekBar, TextView textView, Float f) throws Resources.NotFoundException {
        if (f.floatValue() > 0.0f) {
            AccessibilitySettingViewModel accessibilitySettingViewModelHa = accessibilitySettingActivity.Ha();
            Intrinsics.checkNotNull(f);
            int iS = accessibilitySettingViewModelHa.s(f.floatValue());
            cOUISectionSeekBar.setProgress(iS);
            accessibilitySettingActivity.seekBarPreIndex = iS;
            String[] stringArray = accessibilitySettingActivity.getResources().getStringArray(R$array.settings_font_size_desc);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            if (stringArray.length > iS) {
                textView.setText(stringArray[iS]);
            }
        } else {
            f2b.g(accessibilitySettingActivity.TAG, "Read fontSize fail");
        }
        return Unit.INSTANCE;
    }

    public static final void Ra(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function0.invoke();
    }

    public static final void Sa(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function0.invoke();
    }

    public final void Da(final COUISectionSeekBar seekBar) {
        f2b.o(this.TAG, "Change font when SeekBar changed， index=" + seekBar.getProgress());
        float fA = Ha().A(seekBar.getProgress());
        if (Intrinsics.areEqual(fA, Ha().t().getValue())) {
            f2b.o(this.TAG, "On seekbar index changed, but fontSize is same");
            this.seekBarPreIndex = seekBar.getProgress();
            return;
        }
        if (!Intrinsics.areEqual(Ha().t().getValue(), 1.0f) || seekBar.getProgress() == 1) {
            Ha().B(Ga(), fA);
            this.seekBarPreIndex = seekBar.getProgress();
            return;
        }
        AlertDialog alertDialog = this.powerDialog;
        if (alertDialog != null) {
            Intrinsics.checkNotNull(alertDialog);
            if (alertDialog.isShowing()) {
                f2b.o(this.TAG, "Power dialog is showing");
                return;
            }
        }
        Qa(R$string.device_settings_high_power_notice_font, new Function0() { // from class: com.oplus.aiunit.vision.hl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AccessibilitySettingActivity.Ea(this.i, seekBar);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.il
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AccessibilitySettingActivity.Fa(seekBar, this);
            }
        });
    }

    @NotNull
    public final String Ga() {
        String str = this.macAddress;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("macAddress");
        return null;
    }

    @NotNull
    public final AccessibilitySettingViewModel Ha() {
        AccessibilitySettingViewModel accessibilitySettingViewModel = this.viewModel;
        if (accessibilitySettingViewModel != null) {
            return accessibilitySettingViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void Ja(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.macAddress = str;
    }

    public final void Ka(@NotNull AccessibilitySettingViewModel accessibilitySettingViewModel) {
        Intrinsics.checkNotNullParameter(accessibilitySettingViewModel, "<set-?>");
        this.viewModel = accessibilitySettingViewModel;
    }

    public final void La() {
        DevicePageLayout devicePageLayout = (DevicePageLayout) findViewById(R$id.dpl_layout);
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            devicePageLayout.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
            return;
        }
        if (userDeviceInfoH.isConnectBLE()) {
            devicePageLayout.setCurrentPageType((DevicePageType) ur5.b(userDeviceInfoH).a(new Function1() { // from class: com.oplus.aiunit.vision.al
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AccessibilitySettingActivity.Ma((uv5) obj);
                }
            }));
            f2b.o(this.TAG, "Device in sub module");
            return;
        }
        if (!lo4.devicePrimary.wearOsNodeApi.c()) {
            f2b.o(this.TAG, "Device not connect");
            devicePageLayout.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
            devicePageLayout.setExceptionTitle(getString(R$string.setting_wearos_bt_disconnected_title));
            devicePageLayout.setExceptionTipsVisibility(8);
            return;
        }
        f2b.o(this.TAG, "Device is connected");
        devicePageLayout.setCurrentPageType(DevicePageType.NORMAL);
        final COUISwitch cOUISwitch = (COUISwitch) findViewById(R$id.switch_zoom);
        cOUISwitch.setLoadingStyle(true);
        final COUISwitch cOUISwitch2 = (COUISwitch) findViewById(R$id.switch_talkback);
        cOUISwitch2.setLoadingStyle(true);
        final COUISectionSeekBar cOUISectionSeekBar = (COUISectionSeekBar) findViewById(R$id.font_size_seekbar);
        final TextView textView = (TextView) findViewById(R$id.font_size_text);
        cOUISectionSeekBar.setEnabled(true);
        cOUISectionSeekBar.setClickable(true);
        cOUISectionSeekBar.setMax(5);
        Ha().v().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.bl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AccessibilitySettingActivity.Na(cOUISwitch, (Boolean) obj);
            }
        }));
        Ha().u().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.cl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AccessibilitySettingActivity.Oa(cOUISwitch2, (Boolean) obj);
            }
        }));
        Ha().t().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.dl
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AccessibilitySettingActivity.Pa(this.i, cOUISectionSeekBar, textView, (Float) obj);
            }
        }));
        cOUISwitch.setOnLoadingStateChangedListener(new b(cOUISwitch, this));
        cOUISwitch2.setOnLoadingStateChangedListener(new c(cOUISwitch2, this));
        cOUISectionSeekBar.setOnSeekBarChangeListener(new d());
    }

    @Override // com.oplus.aiunit.vision.vr5
    public void M6(@NotNull final UserDeviceInfo info, int state) {
        Intrinsics.checkNotNullParameter(info, "info");
        f2b.o(this.TAG, "Connect state changed state=" + state + " thread=" + Thread.currentThread().getId());
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.gl
            @Override // java.lang.Runnable
            public final void run() {
                AccessibilitySettingActivity.Ia(info, this);
            }
        });
    }

    public final void Qa(int msgResId, final Function0<Unit> doConfirmed, final Function0<Unit> doCancel) {
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.settings_custom_content_dialog, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        ((TextView) viewInflate.findViewById(R$id.tv_content)).setText(msgResId);
        AlertDialog alertDialogCreate = new AlertDismissDialog.Builder(this.mContext, R$style.COUIAlertDialog_Custom).setView(viewInflate).setTitle(R$string.device_settings_high_power_notice).setCancelable(false).setPositiveButton(R$string.settings_sleep_user_habit_bottom_btn_desc, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.el
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AccessibilitySettingActivity.Ra(doConfirmed, dialogInterface, i);
            }
        }).setNegativeButton(R$string.settings_sleep_deleted_rest_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.fl
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AccessibilitySettingActivity.Sa(doCancel, dialogInterface, i);
            }
        }).create();
        this.powerDialog = alertDialogCreate;
        if (alertDialogCreate != null) {
            alertDialogCreate.show();
        }
    }

    public final void Ta(COUISwitch cOUISwitch) {
        boolean z = !cOUISwitch.isChecked();
        if (Ha().u().getValue() == null || Intrinsics.areEqual(Ha().u().getValue(), Boolean.valueOf(z))) {
            COUISwitchExKt.a(cOUISwitch);
        } else {
            Ha().C(Ga(), z);
        }
    }

    public final void Ua(COUISwitch cOUISwitch) {
        boolean z = !cOUISwitch.isChecked();
        if (Ha().v().getValue() == null || Intrinsics.areEqual(Ha().v().getValue(), Boolean.valueOf(z))) {
            COUISwitchExKt.a(cOUISwitch);
        } else {
            Ha().D(Ga(), z);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_accessibility);
        getWindow().getDecorView().setBackground(new ColorDrawable(getColor(R$color.lib_base_common_background_color)));
        String stringExtra = getIntent().getStringExtra("settingsDeviceMac");
        if (stringExtra == null || stringExtra.length() == 0) {
            finish();
            return;
        }
        Ja(stringExtra);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.settings_accessibility));
        initToolbar(this.mToolbar, true);
        Ka((AccessibilitySettingViewModel) new ViewModelProvider(this).get(AccessibilitySettingViewModel.class));
        Ha().w(Ga(), this);
        lo4.managerApi.q(this);
        La();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        lo4.managerApi.B(this);
    }
}
