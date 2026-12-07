package com.heytap.health.settings.watch.display;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.seekbar.COUISectionSeekBar;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.dialog.BaseNearBottomSheetDialog;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$array;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$plurals;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.accessibility.AccessibilitySettingViewModel;
import com.heytap.health.settings.watch.display.DisPlayAndBrightnessActivity;
import com.heytap.health.ui.widget.listselector.BaseSelectPicker;
import com.heytap.sporthealth.blib.weiget.COUISwitchExKt;
import com.oplus.aiunit.vision.b36;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f46;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.vr5;
import com.support.panel.R$style;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ3\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001f\u0010\u0005J\u0015\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\u0005J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u0005R\u0014\u0010,\u001a\u00020)8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u0010+R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010=R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lcom/heytap/health/settings/watch/display/DisPlayAndBrightnessActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Landroid/view/View$OnClickListener;", "Lcom/oplus/aiunit/vision/vr5;", "<init>", "()V", "Lcom/coui/appcompat/seekbar/COUISectionSeekBar;", "seekBar", "", "Ea", "(Lcom/coui/appcompat/seekbar/COUISectionSeekBar;)V", "", "msgResId", "Lkotlin/Function0;", "doConfirmed", "doCancel", "Pa", "(ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "v", "onClick", "(Landroid/view/View;)V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "info", "state", "M6", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "onDestroy", "value", "Sa", "(I)V", "Ja", "Lcom/coui/appcompat/couiswitch/COUISwitch;", "switch", "Va", "(Lcom/coui/appcompat/couiswitch/COUISwitch;)V", "Ha", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Lcom/heytap/health/settings/watch/display/DisPlayAndBrightnessViewModel;", "j", "Lcom/heytap/health/settings/watch/display/DisPlayAndBrightnessViewModel;", "viewModel", "Lcom/heytap/health/settings/watch/accessibility/AccessibilitySettingViewModel;", "k", "Lcom/heytap/health/settings/watch/accessibility/AccessibilitySettingViewModel;", "viewModelFontSize", CmcdData.STREAM_TYPE_LIVE, "macAddress", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "devicePageLayout", "Landroid/widget/RelativeLayout;", "n", "Landroid/widget/RelativeLayout;", "screenTimeLayout", "o", "aodLayout", "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", TtmlNode.TAG_P, "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", "screenOffTimeOutDialog", "q", "I", "seekBarPreIndex", "Landroidx/appcompat/app/AlertDialog;", "r", "Landroidx/appcompat/app/AlertDialog;", "powerDialog", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisPlayAndBrightnessActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisPlayAndBrightnessActivity.kt\ncom/heytap/health/settings/watch/display/DisPlayAndBrightnessActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,325:1\n1#2:326\n1869#3,2:327\n200#4:329\n*S KotlinDebug\n*F\n+ 1 DisPlayAndBrightnessActivity.kt\ncom/heytap/health/settings/watch/display/DisPlayAndBrightnessActivity\n*L\n139#1:327,2\n250#1:329\n*E\n"})
/* loaded from: classes11.dex */
public final class DisPlayAndBrightnessActivity extends BaseActivity implements View.OnClickListener, vr5 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "DisPlayBrightness";

    /* renamed from: j, reason: from kotlin metadata */
    public DisPlayAndBrightnessViewModel viewModel;

    /* renamed from: k, reason: from kotlin metadata */
    public AccessibilitySettingViewModel viewModelFontSize;

    /* renamed from: l, reason: from kotlin metadata */
    public String macAddress;

    /* renamed from: m, reason: from kotlin metadata */
    public DevicePageLayout devicePageLayout;

    /* renamed from: n, reason: from kotlin metadata */
    public RelativeLayout screenTimeLayout;

    /* renamed from: o, reason: from kotlin metadata */
    public RelativeLayout aodLayout;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialog screenOffTimeOutDialog;

    /* renamed from: q, reason: from kotlin metadata */
    public int seekBarPreIndex;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public AlertDialog powerDialog;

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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/settings/watch/display/DisPlayAndBrightnessActivity$b", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements COUISwitch.d {
        public final /* synthetic */ COUISwitch b;

        public b(COUISwitch cOUISwitch) {
            this.b = cOUISwitch;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            DisPlayAndBrightnessActivity disPlayAndBrightnessActivity = DisPlayAndBrightnessActivity.this;
            COUISwitch cOUISwitch = this.b;
            Intrinsics.checkNotNull(cOUISwitch);
            disPlayAndBrightnessActivity.Va(cOUISwitch);
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"com/heytap/health/settings/watch/display/DisPlayAndBrightnessActivity$c", "Lcom/coui/appcompat/seekbar/COUISeekBar$l;", "Lcom/coui/appcompat/seekbar/COUISeekBar;", "p0", "", "index", "", "p2", "", "X6", "(Lcom/coui/appcompat/seekbar/COUISeekBar;IZ)V", "seekBar", "y6", "(Lcom/coui/appcompat/seekbar/COUISeekBar;)V", "z9", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements COUISeekBar.l {
        public c() {
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void X6(COUISeekBar p0, int index, boolean p2) {
            f2b.o(DisPlayAndBrightnessActivity.this.TAG, "SeekBar onPositionChanged index=" + index);
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void y6(COUISeekBar seekBar) {
            int iC = f46.a(lo4.managerApi.getCurrActiveMac()).C(true);
            if (iC != -1) {
                iin.e(DisPlayAndBrightnessActivity.this.getString(iC));
                if (seekBar != null) {
                    seekBar.setProgress(DisPlayAndBrightnessActivity.this.seekBarPreIndex);
                    return;
                }
                return;
            }
            f2b.o(DisPlayAndBrightnessActivity.this.TAG, "SeekBar onStopTrackingTouch, preIndex=" + DisPlayAndBrightnessActivity.this.seekBarPreIndex + " currentIndex=" + (seekBar != null ? Integer.valueOf(seekBar.getProgress()) : null));
            if (seekBar != null) {
                DisPlayAndBrightnessActivity disPlayAndBrightnessActivity = DisPlayAndBrightnessActivity.this;
                if (disPlayAndBrightnessActivity.seekBarPreIndex == seekBar.getProgress() || !(seekBar instanceof COUISectionSeekBar)) {
                    return;
                }
                disPlayAndBrightnessActivity.Ea((COUISectionSeekBar) seekBar);
            }
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void z9(COUISeekBar seekBar) {
            f2b.o(DisPlayAndBrightnessActivity.this.TAG, "SeekBar onStartTrackingTouch, preIndex=" + DisPlayAndBrightnessActivity.this.seekBarPreIndex + " currentIndex=" + (seekBar != null ? Integer.valueOf(seekBar.getProgress()) : null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ea(final COUISectionSeekBar seekBar) {
        f2b.o(this.TAG, "Change font when SeekBar changed， index=" + seekBar.getProgress());
        AccessibilitySettingViewModel accessibilitySettingViewModel = this.viewModelFontSize;
        String str = null;
        if (accessibilitySettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelFontSize");
            accessibilitySettingViewModel = null;
        }
        float fA = accessibilitySettingViewModel.A(seekBar.getProgress());
        AccessibilitySettingViewModel accessibilitySettingViewModel2 = this.viewModelFontSize;
        if (accessibilitySettingViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelFontSize");
            accessibilitySettingViewModel2 = null;
        }
        if (Intrinsics.areEqual(fA, accessibilitySettingViewModel2.t().getValue())) {
            f2b.o(this.TAG, "On seekbar index changed, but fontSize is same");
            this.seekBarPreIndex = seekBar.getProgress();
            return;
        }
        AccessibilitySettingViewModel accessibilitySettingViewModel3 = this.viewModelFontSize;
        if (accessibilitySettingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelFontSize");
            accessibilitySettingViewModel3 = null;
        }
        if (Intrinsics.areEqual(accessibilitySettingViewModel3.t().getValue(), 1.0f) && seekBar.getProgress() != 1) {
            AlertDialog alertDialog = this.powerDialog;
            if (alertDialog != null) {
                Intrinsics.checkNotNull(alertDialog);
                if (alertDialog.isShowing()) {
                    f2b.o(this.TAG, "Power dialog is showing");
                    return;
                }
            }
            Pa(R$string.device_settings_high_power_notice_font, new Function0() { // from class: com.oplus.aiunit.vision.ba6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DisPlayAndBrightnessActivity.Fa(this.i, seekBar);
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.ca6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DisPlayAndBrightnessActivity.Ga(seekBar, this);
                }
            });
            return;
        }
        AccessibilitySettingViewModel accessibilitySettingViewModel4 = this.viewModelFontSize;
        if (accessibilitySettingViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelFontSize");
            accessibilitySettingViewModel4 = null;
        }
        String str2 = this.macAddress;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("macAddress");
        } else {
            str = str2;
        }
        accessibilitySettingViewModel4.B(str, fA);
        this.seekBarPreIndex = seekBar.getProgress();
    }

    public static final Unit Fa(DisPlayAndBrightnessActivity disPlayAndBrightnessActivity, COUISectionSeekBar cOUISectionSeekBar) {
        AccessibilitySettingViewModel accessibilitySettingViewModel = disPlayAndBrightnessActivity.viewModelFontSize;
        AccessibilitySettingViewModel accessibilitySettingViewModel2 = null;
        if (accessibilitySettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelFontSize");
            accessibilitySettingViewModel = null;
        }
        String str = disPlayAndBrightnessActivity.macAddress;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("macAddress");
            str = null;
        }
        AccessibilitySettingViewModel accessibilitySettingViewModel3 = disPlayAndBrightnessActivity.viewModelFontSize;
        if (accessibilitySettingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelFontSize");
        } else {
            accessibilitySettingViewModel2 = accessibilitySettingViewModel3;
        }
        accessibilitySettingViewModel.B(str, accessibilitySettingViewModel2.A(cOUISectionSeekBar.getProgress()));
        disPlayAndBrightnessActivity.seekBarPreIndex = cOUISectionSeekBar.getProgress();
        return Unit.INSTANCE;
    }

    public static final Unit Ga(COUISectionSeekBar cOUISectionSeekBar, DisPlayAndBrightnessActivity disPlayAndBrightnessActivity) {
        cOUISectionSeekBar.setProgress(1);
        disPlayAndBrightnessActivity.seekBarPreIndex = 1;
        return Unit.INSTANCE;
    }

    public static final void Ia(UserDeviceInfo userDeviceInfo, DisPlayAndBrightnessActivity disPlayAndBrightnessActivity) throws Resources.NotFoundException {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null || !userDeviceInfoH.getMac().equals(userDeviceInfo.getMac())) {
            return;
        }
        disPlayAndBrightnessActivity.Ja();
    }

    public static final DevicePageType Ka(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.s7();
    }

    public static final boolean La(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.a9() && b36.a(lo4.managerApi.getCurrActiveMac()).Y5();
    }

    public static final Unit Ma(COUISwitch cOUISwitch, Boolean bool) {
        cOUISwitch.H();
        Intrinsics.checkNotNull(bool);
        cOUISwitch.setChecked(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public static final Unit Na(TextView textView, String str, Integer num) {
        textView.setText(num + str);
        return Unit.INSTANCE;
    }

    public static final Unit Oa(DisPlayAndBrightnessActivity disPlayAndBrightnessActivity, COUISectionSeekBar cOUISectionSeekBar, TextView textView, Float f) throws Resources.NotFoundException {
        if (f.floatValue() > 0.0f) {
            AccessibilitySettingViewModel accessibilitySettingViewModel = disPlayAndBrightnessActivity.viewModelFontSize;
            if (accessibilitySettingViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModelFontSize");
                accessibilitySettingViewModel = null;
            }
            Intrinsics.checkNotNull(f);
            int iS = accessibilitySettingViewModel.s(f.floatValue());
            cOUISectionSeekBar.setProgress(iS);
            disPlayAndBrightnessActivity.seekBarPreIndex = iS;
            String[] stringArray = disPlayAndBrightnessActivity.getResources().getStringArray(R$array.settings_font_size_desc);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            if (stringArray.length > iS) {
                textView.setText(stringArray[iS]);
            }
        } else {
            f2b.g(disPlayAndBrightnessActivity.TAG, "Read fontSize fail");
        }
        return Unit.INSTANCE;
    }

    private final void Pa(int msgResId, final Function0<Unit> doConfirmed, final Function0<Unit> doCancel) {
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.settings_custom_content_dialog, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        ((TextView) viewInflate.findViewById(R$id.tv_content)).setText(msgResId);
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this).setView(viewInflate).setTitle(R$string.device_settings_high_power_notice).setCancelable(false).setPositiveButton(R$string.settings_sleep_user_habit_bottom_btn_desc, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.s96
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DisPlayAndBrightnessActivity.Qa(doConfirmed, dialogInterface, i);
            }
        }).setNegativeButton(R$string.settings_sleep_deleted_rest_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.t96
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DisPlayAndBrightnessActivity.Ra(doCancel, dialogInterface, i);
            }
        }).create();
        this.powerDialog = alertDialogCreate;
        if (alertDialogCreate != null) {
            alertDialogCreate.show();
        }
    }

    public static final void Qa(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function0.invoke();
    }

    public static final void Ra(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function0.invoke();
    }

    public static final void Ta(BaseSelectPicker baseSelectPicker, DisPlayAndBrightnessActivity disPlayAndBrightnessActivity, View view) {
        int selectedData = baseSelectPicker.getSelectedData() * 1000;
        DisPlayAndBrightnessViewModel disPlayAndBrightnessViewModel = disPlayAndBrightnessActivity.viewModel;
        String str = null;
        if (disPlayAndBrightnessViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            disPlayAndBrightnessViewModel = null;
        }
        String str2 = disPlayAndBrightnessActivity.macAddress;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("macAddress");
        } else {
            str = str2;
        }
        disPlayAndBrightnessViewModel.w(str, selectedData);
        disPlayAndBrightnessActivity.Ha();
    }

    public static final void Ua(DisPlayAndBrightnessActivity disPlayAndBrightnessActivity, View view) {
        disPlayAndBrightnessActivity.Ha();
    }

    public final void Ha() {
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.screenOffTimeOutDialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
        }
        this.screenOffTimeOutDialog = null;
    }

    public final void Ja() throws Resources.NotFoundException {
        ip4 ip4Var = lo4.managerApi;
        UserDeviceInfo userDeviceInfoH = ip4Var.h();
        AccessibilitySettingViewModel accessibilitySettingViewModel = null;
        if (userDeviceInfoH == null || userDeviceInfoH.isDisconnectedByOppo()) {
            DevicePageLayout devicePageLayout = this.devicePageLayout;
            if (devicePageLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
                devicePageLayout = null;
            }
            devicePageLayout.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
        } else if (b36.a(userDeviceInfoH.getMac()).Y5() || !userDeviceInfoH.isConnectBLE()) {
            DevicePageLayout devicePageLayout2 = this.devicePageLayout;
            if (devicePageLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
                devicePageLayout2 = null;
            }
            devicePageLayout2.setCurrentPageType(DevicePageType.NORMAL);
        } else {
            DevicePageLayout devicePageLayout3 = this.devicePageLayout;
            if (devicePageLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
                devicePageLayout3 = null;
            }
            devicePageLayout3.setCurrentPageType((DevicePageType) ur5.b(userDeviceInfoH).a(new Function1() { // from class: com.oplus.aiunit.vision.v96
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DisPlayAndBrightnessActivity.Ka((uv5) obj);
                }
            }));
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R$id.root_raise);
        View viewFindViewById = findViewById(R$id.line_raise);
        ViewGroup viewGroup2 = (ViewGroup) findViewById(R$id.root_size);
        View viewFindViewById2 = findViewById(R$id.rll_screen_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.screenTimeLayout = (RelativeLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.line_screen_time);
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(viewGroup);
        arrayList.add(viewGroup);
        Intrinsics.checkNotNull(viewFindViewById);
        arrayList.add(viewFindViewById);
        Intrinsics.checkNotNull(viewGroup2);
        arrayList.add(viewGroup2);
        RelativeLayout relativeLayout = this.screenTimeLayout;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenTimeLayout");
            relativeLayout = null;
        }
        arrayList.add(relativeLayout);
        Intrinsics.checkNotNull(viewFindViewById3);
        arrayList.add(viewFindViewById3);
        boolean zBooleanValue = ((Boolean) ur5.d(ip4Var.getCurrActiveMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.w96
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DisPlayAndBrightnessActivity.La((uv5) obj));
            }
        })).booleanValue();
        if (zBooleanValue) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(8);
            }
        }
        View viewFindViewById4 = findViewById(R$id.rll_aod);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.aodLayout = (RelativeLayout) viewFindViewById4;
        RelativeLayout relativeLayout2 = this.screenTimeLayout;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenTimeLayout");
            relativeLayout2 = null;
        }
        relativeLayout2.setOnClickListener(this);
        RelativeLayout relativeLayout3 = this.aodLayout;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aodLayout");
            relativeLayout3 = null;
        }
        relativeLayout3.setOnClickListener(this);
        final COUISwitch cOUISwitch = (COUISwitch) findViewById(R$id.switch_brighten_screen);
        cOUISwitch.setLoadingStyle(true);
        final TextView textView = (TextView) findViewById(R$id.tv_desc_screen_time);
        final COUISectionSeekBar cOUISectionSeekBar = (COUISectionSeekBar) findViewById(R$id.font_size_seekbar);
        final TextView textView2 = (TextView) findViewById(R$id.font_size_text);
        cOUISectionSeekBar.setEnabled(true);
        cOUISectionSeekBar.setClickable(true);
        cOUISectionSeekBar.setMax(5);
        cOUISwitch.setClickable(true);
        cOUISwitch.setEnabled(true);
        if (!zBooleanValue) {
            DisPlayAndBrightnessViewModel disPlayAndBrightnessViewModel = this.viewModel;
            if (disPlayAndBrightnessViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                disPlayAndBrightnessViewModel = null;
            }
            disPlayAndBrightnessViewModel.s().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.x96
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DisPlayAndBrightnessActivity.Ma(cOUISwitch, (Boolean) obj);
                }
            }));
            final String quantityString = getResources().getQuantityString(R$plurals.settings_second_time_unit, 5, 5);
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            DisPlayAndBrightnessViewModel disPlayAndBrightnessViewModel2 = this.viewModel;
            if (disPlayAndBrightnessViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                disPlayAndBrightnessViewModel2 = null;
            }
            disPlayAndBrightnessViewModel2.r().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.y96
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DisPlayAndBrightnessActivity.Na(textView, quantityString, (Integer) obj);
                }
            }));
            AccessibilitySettingViewModel accessibilitySettingViewModel2 = this.viewModelFontSize;
            if (accessibilitySettingViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModelFontSize");
            } else {
                accessibilitySettingViewModel = accessibilitySettingViewModel2;
            }
            accessibilitySettingViewModel.t().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.z96
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DisPlayAndBrightnessActivity.Oa(this.i, cOUISectionSeekBar, textView2, (Float) obj);
                }
            }));
        }
        cOUISwitch.setOnLoadingStateChangedListener(new b(cOUISwitch));
        cOUISectionSeekBar.setOnSeekBarChangeListener(new c());
    }

    @Override // com.oplus.aiunit.vision.vr5
    public void M6(@NotNull final UserDeviceInfo info, int state) {
        Intrinsics.checkNotNullParameter(info, "info");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.aa6
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                DisPlayAndBrightnessActivity.Ia(info, this);
            }
        });
    }

    public final void Sa(int value) {
        BottomSheetBehavior<FrameLayout> behavior;
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.screenOffTimeOutDialog;
        if (cOUIBottomSheetDialog == null || cOUIBottomSheetDialog == null || !cOUIBottomSheetDialog.isShowing()) {
            View viewInflate = LayoutInflater.from(this.mContext).inflate(com.heytap.health.ui.R$layout.lib_core_list_select_dialog_view, (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(R$id.picker);
            final BaseSelectPicker baseSelectPicker = (BaseSelectPicker) (viewFindViewById instanceof BaseSelectPicker ? viewFindViewById : null);
            Intrinsics.checkNotNull(baseSelectPicker);
            baseSelectPicker.initBasicDataInfo(this.mContext.getResources().getIntArray(com.heytap.health.ui.R$array.lib_core_screen_time_for_selector), jf8.a().getResources().getQuantityString(R$plurals.settings_second_time_unit, 5, 5));
            baseSelectPicker.setSelectedData(value);
            BaseNearBottomSheetDialog baseNearBottomSheetDialog = new BaseNearBottomSheetDialog(this, R$style.DefaultBottomSheetDialog);
            this.screenOffTimeOutDialog = baseNearBottomSheetDialog;
            baseNearBottomSheetDialog.setContentView(viewInflate);
            COUIBottomSheetDialog cOUIBottomSheetDialog2 = this.screenOffTimeOutDialog;
            if (cOUIBottomSheetDialog2 != null) {
                cOUIBottomSheetDialog2.setTitle(R$string.settings_screen_time);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog3 = this.screenOffTimeOutDialog;
            if (cOUIBottomSheetDialog3 != null) {
                cOUIBottomSheetDialog3.setBottomButtonBar(false, getString(R$string.settings_cancel), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.r96
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DisPlayAndBrightnessActivity.Ua(this.i, view);
                    }
                }, null, null, getString(R$string.settings_save), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.u96
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DisPlayAndBrightnessActivity.Ta(baseSelectPicker, this, view);
                    }
                });
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog4 = this.screenOffTimeOutDialog;
            if (cOUIBottomSheetDialog4 != null) {
                cOUIBottomSheetDialog4.setCanceledOnTouchOutside(true);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog5 = this.screenOffTimeOutDialog;
            if (cOUIBottomSheetDialog5 != null && (behavior = cOUIBottomSheetDialog5.getBehavior()) != null) {
                behavior.setDraggable(false);
            }
            COUIBottomSheetDialog cOUIBottomSheetDialog6 = this.screenOffTimeOutDialog;
            if (cOUIBottomSheetDialog6 != null) {
                cOUIBottomSheetDialog6.show();
            }
        }
    }

    public final void Va(COUISwitch cOUISwitch) {
        boolean z = !cOUISwitch.isChecked();
        DisPlayAndBrightnessViewModel disPlayAndBrightnessViewModel = this.viewModel;
        String str = null;
        if (disPlayAndBrightnessViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            disPlayAndBrightnessViewModel = null;
        }
        if (disPlayAndBrightnessViewModel.s().getValue() != null) {
            DisPlayAndBrightnessViewModel disPlayAndBrightnessViewModel2 = this.viewModel;
            if (disPlayAndBrightnessViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                disPlayAndBrightnessViewModel2 = null;
            }
            if (!Intrinsics.areEqual(disPlayAndBrightnessViewModel2.s().getValue(), Boolean.valueOf(z))) {
                DisPlayAndBrightnessViewModel disPlayAndBrightnessViewModel3 = this.viewModel;
                if (disPlayAndBrightnessViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    disPlayAndBrightnessViewModel3 = null;
                }
                String str2 = this.macAddress;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("macAddress");
                } else {
                    str = str2;
                }
                disPlayAndBrightnessViewModel3.x(str, z);
                return;
            }
        }
        COUISwitchExKt.a(cOUISwitch);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        RelativeLayout relativeLayout = this.screenTimeLayout;
        String str = null;
        DisPlayAndBrightnessViewModel disPlayAndBrightnessViewModel = null;
        if (relativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenTimeLayout");
            relativeLayout = null;
        }
        if (Intrinsics.areEqual(v, relativeLayout)) {
            int iC = f46.a(lo4.managerApi.getCurrActiveMac()).C(true);
            if (iC != -1) {
                iin.e(getString(iC));
                return;
            }
            DisPlayAndBrightnessViewModel disPlayAndBrightnessViewModel2 = this.viewModel;
            if (disPlayAndBrightnessViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                disPlayAndBrightnessViewModel = disPlayAndBrightnessViewModel2;
            }
            Integer value = disPlayAndBrightnessViewModel.r().getValue();
            if (value != null) {
                Sa(value.intValue());
                return;
            }
            return;
        }
        RelativeLayout relativeLayout2 = this.aodLayout;
        if (relativeLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aodLayout");
            relativeLayout2 = null;
        }
        if (Intrinsics.areEqual(v, relativeLayout2)) {
            Intent intent = new Intent(this.mContext, (Class<?>) DisplaySettingActivity.class);
            String str2 = this.macAddress;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("macAddress");
            } else {
                str = str2;
            }
            intent.putExtra("settingsDeviceMac", str);
            this.mContext.startActivity(intent);
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Resources.NotFoundException {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_display_and_brightness);
        getWindow().getDecorView().setBackground(new ColorDrawable(getColor(R$color.lib_base_common_background_color)));
        String stringExtra = getIntent().getStringExtra("settingsDeviceMac");
        if (stringExtra == null || stringExtra.length() == 0) {
            finish();
            return;
        }
        this.macAddress = stringExtra;
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.settings_display_and_brightness));
        initToolbar(this.mToolbar, true);
        lo4.managerApi.q(this);
        this.viewModel = (DisPlayAndBrightnessViewModel) new ViewModelProvider(this).get(DisPlayAndBrightnessViewModel.class);
        this.viewModelFontSize = (AccessibilitySettingViewModel) new ViewModelProvider(this).get(AccessibilitySettingViewModel.class);
        DisPlayAndBrightnessViewModel disPlayAndBrightnessViewModel = this.viewModel;
        String str = null;
        if (disPlayAndBrightnessViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            disPlayAndBrightnessViewModel = null;
        }
        String str2 = this.macAddress;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("macAddress");
            str2 = null;
        }
        disPlayAndBrightnessViewModel.t(str2, this);
        AccessibilitySettingViewModel accessibilitySettingViewModel = this.viewModelFontSize;
        if (accessibilitySettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelFontSize");
            accessibilitySettingViewModel = null;
        }
        String str3 = this.macAddress;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("macAddress");
        } else {
            str = str3;
        }
        accessibilitySettingViewModel.w(str, this);
        View viewFindViewById = findViewById(R$id.dpl_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.devicePageLayout = (DevicePageLayout) viewFindViewById;
        Ja();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        lo4.managerApi.B(this);
    }
}
