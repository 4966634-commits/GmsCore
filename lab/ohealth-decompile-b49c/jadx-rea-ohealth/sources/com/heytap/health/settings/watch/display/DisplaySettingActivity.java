package com.heytap.health.settings.watch.display;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.R$color;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.protocol.dm.DMProto$AodSetting;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$plurals;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.display.DisplaySettingActivity;
import com.heytap.health.settings.watch.widget.OplusNearTimePicker;
import com.heytap.sporthealth.blib.weiget.COUISwitchExKt;
import com.oplus.aiunit.vision.b36;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.n1e;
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
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0013\u001a\u00020\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u001f\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0014¢\u0006\u0004\b%\u0010\u0004J\u001f\u0010)\u001a\u00020\t2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u001d8\u0002X\u0082D¢\u0006\u0006\n\u0004\b+\u0010,R\"\u00103\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b.\u0010,\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010:R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010FR\u0016\u0010K\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010FR\u0016\u0010M\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010FR\u0016\u0010O\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010FR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010R¨\u0006T"}, d2 = {"Lcom/heytap/health/settings/watch/display/DisplaySettingActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Lcom/oplus/aiunit/vision/vr5;", "<init>", "()V", "", "isStartTime", "", "timeInMinutes", "", "Wa", "(ZI)V", "hour", "minute", "Ka", "(ZII)V", "Lkotlin/Function0;", "doConfirmed", "doCancel", "Qa", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "initView", "newState", "Fa", "(Z)V", "Ma", "Ua", "Lcom/heytap/health/protocol/dm/DMProto$AodSetting;", "aodSetting", "", TypedValues.TransitionType.S_FROM, "Za", "(Lcom/heytap/health/protocol/dm/DMProto$AodSetting;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "info", "state", "M6", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "j", "Ga", "()Ljava/lang/String;", "La", "(Ljava/lang/String;)V", "macAddress", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "k", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "devicePageLayout", "Lcom/coui/appcompat/couiswitch/COUISwitch;", CmcdData.STREAM_TYPE_LIVE, "Lcom/coui/appcompat/couiswitch/COUISwitch;", "aodSwitch", CmcdData.OBJECT_TYPE_MANIFEST, "timeRangeSwitch", "Landroid/widget/TextView;", "n", "Landroid/widget/TextView;", "startTimeText", "o", "endTimeText", "Landroid/view/View;", TtmlNode.TAG_P, "Landroid/view/View;", "timeRangeLayout", "q", "startTimeLayout", "r", "endTimeLayout", CmcdData.STREAMING_FORMAT_SS, "divider1", "t", "divider2", "Lcom/heytap/health/settings/watch/display/DisplaySettingViewModel;", "u", "Lcom/heytap/health/settings/watch/display/DisplaySettingViewModel;", "viewModel", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DisplaySettingActivity extends BaseActivity implements vr5 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "AodSetting";

    /* renamed from: j, reason: from kotlin metadata */
    public String macAddress;

    /* renamed from: k, reason: from kotlin metadata */
    public DevicePageLayout devicePageLayout;

    /* renamed from: l, reason: from kotlin metadata */
    public COUISwitch aodSwitch;

    /* renamed from: m, reason: from kotlin metadata */
    public COUISwitch timeRangeSwitch;

    /* renamed from: n, reason: from kotlin metadata */
    public TextView startTimeText;

    /* renamed from: o, reason: from kotlin metadata */
    public TextView endTimeText;

    /* renamed from: p, reason: from kotlin metadata */
    public View timeRangeLayout;

    /* renamed from: q, reason: from kotlin metadata */
    public View startTimeLayout;

    /* renamed from: r, reason: from kotlin metadata */
    public View endTimeLayout;

    /* renamed from: s, reason: from kotlin metadata */
    public View divider1;

    /* renamed from: t, reason: from kotlin metadata */
    public View divider2;

    /* renamed from: u, reason: from kotlin metadata */
    public DisplaySettingViewModel viewModel;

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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/settings/watch/display/DisplaySettingActivity$b", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements COUISwitch.d {
        public b() {
        }

        public static final Unit e(DisplaySettingActivity displaySettingActivity) {
            displaySettingActivity.Fa(true);
            return Unit.INSTANCE;
        }

        public static final Unit f(DisplaySettingActivity displaySettingActivity) {
            COUISwitch cOUISwitch = displaySettingActivity.aodSwitch;
            if (cOUISwitch == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aodSwitch");
                cOUISwitch = null;
            }
            COUISwitchExKt.a(cOUISwitch);
            return Unit.INSTANCE;
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            COUISwitch cOUISwitch = DisplaySettingActivity.this.aodSwitch;
            if (cOUISwitch == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aodSwitch");
                cOUISwitch = null;
            }
            if (cOUISwitch.isChecked()) {
                DisplaySettingActivity.this.Fa(false);
                return;
            }
            final DisplaySettingActivity displaySettingActivity = DisplaySettingActivity.this;
            Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.yb6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DisplaySettingActivity.b.e(displaySettingActivity);
                }
            };
            final DisplaySettingActivity displaySettingActivity2 = DisplaySettingActivity.this;
            displaySettingActivity.Qa(function0, new Function0() { // from class: com.oplus.aiunit.vision.zb6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DisplaySettingActivity.b.f(displaySettingActivity2);
                }
            });
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/settings/watch/display/DisplaySettingActivity$c", "Lcom/coui/appcompat/couiswitch/COUISwitch$d;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements COUISwitch.d {
        public c() {
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void a() {
            COUISwitch cOUISwitch = DisplaySettingActivity.this.timeRangeSwitch;
            COUISwitch cOUISwitch2 = null;
            DisplaySettingViewModel displaySettingViewModel = null;
            if (cOUISwitch == null) {
                Intrinsics.throwUninitializedPropertyAccessException("timeRangeSwitch");
                cOUISwitch = null;
            }
            boolean z = !cOUISwitch.isChecked();
            DisplaySettingViewModel displaySettingViewModel2 = DisplaySettingActivity.this.viewModel;
            if (displaySettingViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                displaySettingViewModel2 = null;
            }
            DMProto$AodSetting value = displaySettingViewModel2.u().getValue();
            if (value == null || value.getTimeRangeEnable() == z) {
                COUISwitch cOUISwitch3 = DisplaySettingActivity.this.timeRangeSwitch;
                if (cOUISwitch3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("timeRangeSwitch");
                } else {
                    cOUISwitch2 = cOUISwitch3;
                }
                COUISwitchExKt.a(cOUISwitch2);
                return;
            }
            DMProto$AodSetting dMProto$AodSettingBuild = value.toBuilder().setTimeRangeEnable(z).build();
            DisplaySettingViewModel displaySettingViewModel3 = DisplaySettingActivity.this.viewModel;
            if (displaySettingViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                displaySettingViewModel = displaySettingViewModel3;
            }
            String strGa = DisplaySettingActivity.this.Ga();
            Intrinsics.checkNotNull(dMProto$AodSettingBuild);
            displaySettingViewModel.t(strGa, dMProto$AodSettingBuild);
        }

        @Override // com.coui.appcompat.couiswitch.COUISwitch.d
        public void b() {
        }
    }

    public static final void Ha(DisplaySettingActivity displaySettingActivity, View view) {
        DisplaySettingViewModel displaySettingViewModel = displaySettingActivity.viewModel;
        if (displaySettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            displaySettingViewModel = null;
        }
        DMProto$AodSetting value = displaySettingViewModel.u().getValue();
        if (value != null) {
            displaySettingActivity.Wa(false, value.getEndTime());
        }
    }

    public static final void Ia(DisplaySettingActivity displaySettingActivity, View view) {
        DisplaySettingViewModel displaySettingViewModel = displaySettingActivity.viewModel;
        if (displaySettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            displaySettingViewModel = null;
        }
        DMProto$AodSetting value = displaySettingViewModel.u().getValue();
        if (value != null) {
            displaySettingActivity.Wa(true, value.getStartTime());
        }
    }

    public static final void Ja(UserDeviceInfo userDeviceInfo, DisplaySettingActivity displaySettingActivity) {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null || !userDeviceInfoH.getMac().equals(userDeviceInfo.getMac())) {
            return;
        }
        displaySettingActivity.Ma();
    }

    @SuppressLint({"SetTextI18n"})
    private final void Ma() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        DevicePageLayout devicePageLayout = null;
        DevicePageLayout devicePageLayout2 = null;
        DisplaySettingViewModel displaySettingViewModel = null;
        if (userDeviceInfoH == null || userDeviceInfoH.isDisconnectedByOppo()) {
            DevicePageLayout devicePageLayout3 = this.devicePageLayout;
            if (devicePageLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            } else {
                devicePageLayout = devicePageLayout3;
            }
            devicePageLayout.setCurrentPageType(DevicePageType.DEVICE_CONNECT_ERROR);
            return;
        }
        if (!b36.a(userDeviceInfoH.getMac()).Y5() && userDeviceInfoH.isConnectBLE()) {
            DevicePageLayout devicePageLayout4 = this.devicePageLayout;
            if (devicePageLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            } else {
                devicePageLayout2 = devicePageLayout4;
            }
            devicePageLayout2.setCurrentPageType((DevicePageType) ur5.b(userDeviceInfoH).a(new Function1() { // from class: com.oplus.aiunit.vision.mb6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DisplaySettingActivity.Na((uv5) obj);
                }
            }));
            return;
        }
        DevicePageLayout devicePageLayout5 = this.devicePageLayout;
        if (devicePageLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePageLayout");
            devicePageLayout5 = null;
        }
        devicePageLayout5.setCurrentPageType(DevicePageType.NORMAL);
        DisplaySettingViewModel displaySettingViewModel2 = this.viewModel;
        if (displaySettingViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            displaySettingViewModel2 = null;
        }
        displaySettingViewModel2.y(Ga());
        COUISwitch cOUISwitch = this.aodSwitch;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aodSwitch");
            cOUISwitch = null;
        }
        cOUISwitch.setOnLoadingStateChangedListener(new b());
        COUISwitch cOUISwitch2 = this.timeRangeSwitch;
        if (cOUISwitch2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeRangeSwitch");
            cOUISwitch2 = null;
        }
        cOUISwitch2.setOnLoadingStateChangedListener(new c());
        DisplaySettingViewModel displaySettingViewModel3 = this.viewModel;
        if (displaySettingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            displaySettingViewModel3 = null;
        }
        displaySettingViewModel3.u().removeObservers(this);
        DisplaySettingViewModel displaySettingViewModel4 = this.viewModel;
        if (displaySettingViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            displaySettingViewModel4 = null;
        }
        displaySettingViewModel4.u().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.pb6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisplaySettingActivity.Oa(this.i, (DMProto$AodSetting) obj);
            }
        }));
        DisplaySettingViewModel displaySettingViewModel5 = this.viewModel;
        if (displaySettingViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            displaySettingViewModel5 = null;
        }
        displaySettingViewModel5.v().removeObservers(this);
        DisplaySettingViewModel displaySettingViewModel6 = this.viewModel;
        if (displaySettingViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            displaySettingViewModel = displaySettingViewModel6;
        }
        displaySettingViewModel.v().observe(this, new a(new Function1() { // from class: com.oplus.aiunit.vision.qb6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisplaySettingActivity.Pa(this.i, (Integer) obj);
            }
        }));
    }

    public static final DevicePageType Na(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.s7();
    }

    public static final Unit Oa(DisplaySettingActivity displaySettingActivity, DMProto$AodSetting dMProto$AodSetting) {
        Intrinsics.checkNotNull(dMProto$AodSetting);
        displaySettingActivity.Za(dMProto$AodSetting, "watch");
        return Unit.INSTANCE;
    }

    public static final Unit Pa(DisplaySettingActivity displaySettingActivity, Integer num) throws Resources.NotFoundException {
        f2b.c(displaySettingActivity.TAG, "errorCodeLiveData result:" + num);
        if (num != null && num.intValue() == 100001) {
            displaySettingActivity.Ua();
        }
        return Unit.INSTANCE;
    }

    public static final String Ra(DisplaySettingActivity displaySettingActivity, uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        if (!applyInfo.S5() || applyInfo.u8() || applyInfo.o8()) {
            return displaySettingActivity.getResources().getQuantityString(R$plurals.device_settings_high_power_notice_aod, 2, applyInfo.a8() ? "1-1.5" : "2-2.5");
        }
        return displaySettingActivity.getResources().getString(R$string.device_settings_high_power_notice_aod_new);
    }

    public static final void Sa(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function0.invoke();
    }

    public static final void Ta(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function0.invoke();
    }

    public static final void Va(DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static final void Xa(COUIBottomSheetDialog cOUIBottomSheetDialog, View view) {
        cOUIBottomSheetDialog.dismiss();
    }

    public static final void Ya(int i, OplusNearTimePicker oplusNearTimePicker, int i2, DisplaySettingActivity displaySettingActivity, boolean z, COUIBottomSheetDialog cOUIBottomSheetDialog, View view) {
        Integer currentMinute;
        Integer currentHour = oplusNearTimePicker.getCurrentHour();
        if (currentHour != null && i == currentHour.intValue() && (currentMinute = oplusNearTimePicker.getCurrentMinute()) != null && i2 == currentMinute.intValue()) {
            f2b.o(displaySettingActivity.TAG, "Same time ignore");
        } else {
            f2b.o(displaySettingActivity.TAG, "OnTime selected changed, hour=" + oplusNearTimePicker.getCurrentHour() + " minute=" + oplusNearTimePicker.getCurrentMinute());
            Integer currentHour2 = oplusNearTimePicker.getCurrentHour();
            Intrinsics.checkNotNullExpressionValue(currentHour2, "getCurrentHour(...)");
            int iIntValue = currentHour2.intValue();
            Integer currentMinute2 = oplusNearTimePicker.getCurrentMinute();
            Intrinsics.checkNotNullExpressionValue(currentMinute2, "getCurrentMinute(...)");
            displaySettingActivity.Ka(z, iIntValue, currentMinute2.intValue());
        }
        cOUIBottomSheetDialog.dismiss();
    }

    private final void initView() {
        UserDeviceInfo userDeviceInfoH;
        View viewFindViewById = findViewById(R$id.dpl_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.devicePageLayout = (DevicePageLayout) viewFindViewById;
        ip4 ip4Var = lo4.managerApi;
        boolean zY5 = b36.a(ip4Var.getCurrActiveMac()).Y5();
        TextView textView = (TextView) findViewById(R$id.tv_title_aod);
        boolean z = zY5 && (userDeviceInfoH = ip4Var.h()) != null && userDeviceInfoH.isConnectBLE();
        textView.setText(z ? R$string.settings_always_on_display_small : R$string.settings_always_on_display);
        ((TextView) findViewById(R$id.tv_tips_aod)).setText(z ? R$string.settings_always_on_display_desc_small : R$string.settings_always_on_display_desc);
        View viewFindViewById2 = findViewById(R$id.switch_display);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        COUISwitch cOUISwitch = (COUISwitch) viewFindViewById2;
        this.aodSwitch = cOUISwitch;
        DisplaySettingViewModel displaySettingViewModel = null;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aodSwitch");
            cOUISwitch = null;
        }
        cOUISwitch.setLoadingStyle(true);
        COUISwitch cOUISwitch2 = this.aodSwitch;
        if (cOUISwitch2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aodSwitch");
            cOUISwitch2 = null;
        }
        cOUISwitch2.setEnabled(true);
        COUISwitch cOUISwitch3 = this.aodSwitch;
        if (cOUISwitch3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aodSwitch");
            cOUISwitch3 = null;
        }
        cOUISwitch3.setClickable(true);
        View viewFindViewById3 = findViewById(R$id.switch_aod_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        COUISwitch cOUISwitch4 = (COUISwitch) viewFindViewById3;
        this.timeRangeSwitch = cOUISwitch4;
        if (cOUISwitch4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeRangeSwitch");
            cOUISwitch4 = null;
        }
        cOUISwitch4.setLoadingStyle(true);
        COUISwitch cOUISwitch5 = this.timeRangeSwitch;
        if (cOUISwitch5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeRangeSwitch");
            cOUISwitch5 = null;
        }
        cOUISwitch5.setEnabled(true);
        COUISwitch cOUISwitch6 = this.timeRangeSwitch;
        if (cOUISwitch6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeRangeSwitch");
            cOUISwitch6 = null;
        }
        cOUISwitch6.setClickable(true);
        View viewFindViewById4 = findViewById(R$id.layout_time_range_switch);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.timeRangeLayout = viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_start_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.startTimeText = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.tv_end_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.endTimeText = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.layout_start_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.startTimeLayout = viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.layout_end_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.endTimeLayout = viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.divider1);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.divider1 = viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.divider2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.divider2 = viewFindViewById10;
        View view = this.startTimeLayout;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startTimeLayout");
            view = null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rb6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DisplaySettingActivity.Ia(this.i, view2);
            }
        });
        View view2 = this.endTimeLayout;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endTimeLayout");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sb6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                DisplaySettingActivity.Ha(this.i, view3);
            }
        });
        DisplaySettingViewModel displaySettingViewModel2 = this.viewModel;
        if (displaySettingViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            displaySettingViewModel = displaySettingViewModel2;
        }
        DMProto$AodSetting dMProto$AodSettingZ = displaySettingViewModel.z(Ga());
        if (dMProto$AodSettingZ != null) {
            Za(dMProto$AodSettingZ, "local");
        }
    }

    public final void Fa(boolean newState) {
        DisplaySettingViewModel displaySettingViewModel = this.viewModel;
        COUISwitch cOUISwitch = null;
        DisplaySettingViewModel displaySettingViewModel2 = null;
        if (displaySettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            displaySettingViewModel = null;
        }
        DMProto$AodSetting value = displaySettingViewModel.u().getValue();
        if (value == null || value.getAodEnable() == newState) {
            COUISwitch cOUISwitch2 = this.aodSwitch;
            if (cOUISwitch2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aodSwitch");
            } else {
                cOUISwitch = cOUISwitch2;
            }
            COUISwitchExKt.a(cOUISwitch);
            return;
        }
        DMProto$AodSetting dMProto$AodSettingBuild = value.toBuilder().setAodEnable(newState).build();
        DisplaySettingViewModel displaySettingViewModel3 = this.viewModel;
        if (displaySettingViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            displaySettingViewModel2 = displaySettingViewModel3;
        }
        String strGa = Ga();
        Intrinsics.checkNotNull(dMProto$AodSettingBuild);
        displaySettingViewModel2.t(strGa, dMProto$AodSettingBuild);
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

    public final void Ka(boolean isStartTime, int hour, int minute) {
        int i = (hour * 60) + minute;
        DisplaySettingViewModel displaySettingViewModel = this.viewModel;
        DisplaySettingViewModel displaySettingViewModel2 = null;
        if (displaySettingViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            displaySettingViewModel = null;
        }
        DMProto$AodSetting value = displaySettingViewModel.u().getValue();
        if (value != null) {
            DMProto$AodSetting.Builder builder = value.toBuilder();
            if (isStartTime) {
                builder.setStartTime(i);
            } else {
                builder.setEndTime(i);
            }
            if (builder.getStartTime() != builder.getEndTime()) {
                DisplaySettingViewModel displaySettingViewModel3 = this.viewModel;
                if (displaySettingViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    displaySettingViewModel2 = displaySettingViewModel3;
                }
                String strGa = Ga();
                DMProto$AodSetting dMProto$AodSettingBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(dMProto$AodSettingBuild, "build(...)");
                displaySettingViewModel2.t(strGa, dMProto$AodSettingBuild);
                return;
            }
            iin.d(getResources().getString(R$string.settings_always_on_display_time_equal_notice));
            if (b36.a(lo4.managerApi.getCurrActiveMac()).Y5()) {
                builder.setEndTime(builder.getStartTime() + 1);
                if (builder.getEndTime() >= 1440) {
                    builder.setEndTime(builder.getEndTime() - 1440);
                }
                DisplaySettingViewModel displaySettingViewModel4 = this.viewModel;
                if (displaySettingViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    displaySettingViewModel2 = displaySettingViewModel4;
                }
                String strGa2 = Ga();
                DMProto$AodSetting dMProto$AodSettingBuild2 = builder.build();
                Intrinsics.checkNotNullExpressionValue(dMProto$AodSettingBuild2, "build(...)");
                displaySettingViewModel2.t(strGa2, dMProto$AodSettingBuild2);
            }
        }
    }

    public final void La(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.macAddress = str;
    }

    @Override // com.oplus.aiunit.vision.vr5
    public void M6(@NotNull final UserDeviceInfo info, int state) {
        Intrinsics.checkNotNullParameter(info, "info");
        runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.nb6
            @Override // java.lang.Runnable
            public final void run() {
                DisplaySettingActivity.Ja(info, this);
            }
        });
    }

    public final void Qa(final Function0<Unit> doConfirmed, final Function0<Unit> doCancel) {
        Object objA = ur5.b(lo4.managerApi.h()).a(new Function1() { // from class: com.oplus.aiunit.vision.vb6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisplaySettingActivity.Ra(this.i, (uv5) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(objA, "applyInfo(...)");
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this).setTitle(R$string.device_settings_high_power_notice).setMessage((String) objA).setCancelable(false).setPositiveButton(R$string.settings_bluetooth_dialog_positive, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.wb6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DisplaySettingActivity.Sa(doConfirmed, dialogInterface, i);
            }
        }).setNegativeButton(R$string.settings_sleep_deleted_rest_dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.xb6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DisplaySettingActivity.Ta(doCancel, dialogInterface, i);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.show();
    }

    public final void Ua() throws Resources.NotFoundException {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this, R$style.COUIAlertDialog_Bottom);
        cOUIAlertDialogBuilder.setTitle(getString(R$string.settings_open_fail));
        cOUIAlertDialogBuilder.setMessage(getString(R$string.settings_aod_open_fail_low_battery));
        cOUIAlertDialogBuilder.setNegativeButton(getString(com.heytap.health.base.R$string.lib_base_dialog_confirm), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ob6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DisplaySettingActivity.Va(dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.show();
    }

    public final void Wa(final boolean isStartTime, int timeInMinutes) {
        final int i = timeInMinutes / 60;
        final int i2 = timeInMinutes % 60;
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.settings_time_select_picker, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R$id.normal_bottom_sheet_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUIToolbar cOUIToolbar = (COUIToolbar) viewFindViewById;
        cOUIToolbar.setTitle(getResources().getString(isStartTime ? R$string.settings_always_on_display_start_time : R$string.settings_always_on_display_end_time));
        cOUIToolbar.setNavigationIcon((Drawable) null);
        cOUIToolbar.setNavigationIcon((Drawable) null);
        cOUIToolbar.setIsTitleCenterStyle(true);
        final OplusNearTimePicker oplusNearTimePicker = (OplusNearTimePicker) viewInflate.findViewById(R$id.time_picker);
        oplusNearTimePicker.setTextVisibility(false);
        oplusNearTimePicker.setIs24HourView(Boolean.valueOf(DateFormat.is24HourFormat(this)));
        final COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(this, com.support.panel.R$style.DefaultBottomSheetDialog);
        cOUIBottomSheetDialog.setCancelable(false);
        cOUIBottomSheetDialog.setContentView(viewInflate);
        cOUIBottomSheetDialog.hideDragView();
        cOUIBottomSheetDialog.setBottomButtonBar(false, getString(com.heytap.health.base.R$string.lib_base_share_dialog_cancel), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tb6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DisplaySettingActivity.Xa(cOUIBottomSheetDialog, view);
            }
        }, getString(com.heytap.health.base.R$string.lib_base_dialog_confirm), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ub6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DisplaySettingActivity.Ya(i, oplusNearTimePicker, i2, this, isStartTime, cOUIBottomSheetDialog, view);
            }
        }, null, null);
        oplusNearTimePicker.q(0, 59);
        cOUIBottomSheetDialog.getBehavior().setDraggable(false);
        oplusNearTimePicker.setCurrentHour(Integer.valueOf(i));
        oplusNearTimePicker.setCurrentMinute(Integer.valueOf(i2));
        cOUIBottomSheetDialog.show();
    }

    public final void Za(DMProto$AodSetting aodSetting, String from) {
        f2b.o(this.TAG, "Update aod setting UI from " + from + ", aod=" + n1e.a(aodSetting));
        COUISwitch cOUISwitch = this.aodSwitch;
        TextView textView = null;
        if (cOUISwitch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aodSwitch");
            cOUISwitch = null;
        }
        cOUISwitch.H();
        COUISwitch cOUISwitch2 = this.aodSwitch;
        if (cOUISwitch2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aodSwitch");
            cOUISwitch2 = null;
        }
        cOUISwitch2.setChecked(aodSetting.getAodEnable());
        COUISwitch cOUISwitch3 = this.timeRangeSwitch;
        if (cOUISwitch3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeRangeSwitch");
            cOUISwitch3 = null;
        }
        cOUISwitch3.H();
        COUISwitch cOUISwitch4 = this.timeRangeSwitch;
        if (cOUISwitch4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeRangeSwitch");
            cOUISwitch4 = null;
        }
        cOUISwitch4.setChecked(aodSetting.getTimeRangeEnable());
        View view = this.timeRangeLayout;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeRangeLayout");
            view = null;
        }
        int i = 8;
        view.setVisibility(aodSetting.getAodEnable() ? 0 : 8);
        if (aodSetting.getAodEnable() && aodSetting.getTimeRangeEnable()) {
            i = 0;
        }
        View view2 = this.startTimeLayout;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startTimeLayout");
            view2 = null;
        }
        view2.setVisibility(i);
        View view3 = this.endTimeLayout;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endTimeLayout");
            view3 = null;
        }
        view3.setVisibility(i);
        View view4 = this.divider1;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("divider1");
            view4 = null;
        }
        view4.setVisibility(i);
        View view5 = this.divider2;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("divider2");
            view5 = null;
        }
        view5.setVisibility(i);
        TextView textView2 = this.startTimeText;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startTimeText");
            textView2 = null;
        }
        textView2.setText(DisplaySettingRepositoryKt.b(aodSetting.getStartTime(), false));
        if (aodSetting.getEndTime() > aodSetting.getStartTime()) {
            TextView textView3 = this.endTimeText;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endTimeText");
            } else {
                textView = textView3;
            }
            textView.setText(DisplaySettingRepositoryKt.b(aodSetting.getEndTime(), false));
            return;
        }
        TextView textView4 = this.endTimeText;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endTimeText");
        } else {
            textView = textView4;
        }
        textView.setText(DisplaySettingRepositoryKt.b(aodSetting.getEndTime(), true));
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_display);
        getWindow().getDecorView().setBackground(new ColorDrawable(getColor(R$color.lib_base_common_background_color)));
        String stringExtra = getIntent().getStringExtra("settingsDeviceMac");
        if (stringExtra == null || stringExtra.length() == 0) {
            finish();
            return;
        }
        La(stringExtra);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getResources().getString(R$string.settings_display_setting));
        initToolbar(this.mToolbar, true);
        lo4.managerApi.q(this);
        this.viewModel = (DisplaySettingViewModel) new ViewModelProvider(this).get(DisplaySettingViewModel.class);
        initView();
        Ma();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        lo4.managerApi.B(this);
    }
}
