package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.SavedStateHandle;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device.entity.DeviceParam;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.SleepSettingViewModel;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.oplus.aiunit.vision.apk;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.yok;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\n*\u0001J\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J8\u0010\u001d\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u001c\u0010\u001c\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001aH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\u001f\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0096@¢\u0006\u0004\b\u001f\u0010 J.\u0010\"\u001a\u00020\t2\u001c\u0010!\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001aH\u0086@¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\t¢\u0006\u0004\b$\u0010\u000bJ\u0017\u0010&\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u0004H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0014H\u0014¢\u0006\u0004\b(\u0010\u0016J\u000f\u0010)\u001a\u00020\u0014H\u0002¢\u0006\u0004\b)\u0010\u0016R\u001a\u0010/\u001a\u00020*8\u0004X\u0084D¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u00108\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u0010.R\u0016\u0010;\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\bB\u00102\u001a\u0004\bC\u0010DR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020G0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u00102R\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020G8DX\u0084\u0084\u0002¢\u0006\f\u001a\u0004\bN\u0010O*\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "D", "Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "Landroidx/lifecycle/Observer;", "", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "m0", "()Z", "v0", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "Lcom/oplus/aiunit/vision/yok;", "h0", "()Lcom/oplus/aiunit/vision/yok;", "", "k0", "()V", "K", "", "resultCode", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "data", "B0", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A0", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "run", "l0", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s0", "value", "onChanged", "(Ljava/lang/Object;)V", "onCleared", "u0", "", TtmlNode.TAG_P, "Ljava/lang/String;", "r0", "()Ljava/lang/String;", "TAG", "Lcom/heytap/health/device/entity/DeviceParam;", "q", "Lkotlin/Lazy;", "n0", "()Lcom/heytap/health/device/entity/DeviceParam;", "deviceParam", "r", "o0", IDeviceEvent.FLAG_MAC, CmcdData.STREAMING_FORMAT_SS, "Z", "hasLoadedOnDemandSettings", "t", "waitingFirstPaint", "u", "Ljava/util/Set;", "onDemandItems", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingViewModel;", "v", "p0", "()Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingViewModel;", "settingViewModel", "Lkotlin/Lazy;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepSettingViewModel;", "w", "sleepSettingViewModelDelegate", "com/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel$a", "x", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel$a;", "handle", "q0", "()Lcom/heytap/health/settings/watch/sporthealthsettings2/sleepsetting/ui/SleepSettingViewModel;", "getSleepSettingViewModel$delegate", "(Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;)Ljava/lang/Object;", "sleepSettingViewModel", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSHSettingBaseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SHSettingBaseViewModel.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
/* loaded from: classes11.dex */
public abstract class SHSettingBaseViewModel<D> extends BasicStateViewModel<D> implements Observer<Object> {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy deviceParam;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final String mac;

    /* renamed from: s, reason: from kotlin metadata */
    public boolean hasLoadedOnDemandSettings;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean waitingFirstPaint;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public Set<? extends SportHealthSetting> onDemandItems;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy settingViewModel;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Lazy<SleepSettingViewModel> sleepSettingViewModelDelegate;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final a handle;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel$a", "Landroid/os/Handler;", "Landroid/os/Message;", NotificationCompat.CATEGORY_MESSAGE, "", "handleMessage", "(Landroid/os/Message;)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends Handler {
        public final /* synthetic */ SHSettingBaseViewModel<D> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SHSettingBaseViewModel<D> sHSettingBaseViewModel, Looper looper) {
            super(looper);
            this.a = sHSettingBaseViewModel;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            f2b.o(this.a.getTAG(), "doRequestSHData --> ");
            this.a.k0();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHSettingBaseViewModel(@NotNull final SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        this.TAG = "Sleep-Setting";
        this.deviceParam = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.igh
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SHSettingBaseViewModel.j0(stateHandle);
            }
        });
        String deviceMac = n0().deviceMac;
        Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
        this.mac = deviceMac;
        this.onDemandItems = SetsKt.emptySet();
        this.settingViewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jgh
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SHSettingBaseViewModel.y0(this.i);
            }
        });
        this.sleepSettingViewModelDelegate = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.kgh
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SHSettingBaseViewModel.z0(this.i);
            }
        });
        this.handle = new a(this, Looper.getMainLooper());
    }

    public static /* synthetic */ <D> Object C0(SHSettingBaseViewModel<D> sHSettingBaseViewModel, Integer num, Continuation<? super Boolean> continuation) {
        return sHSettingBaseViewModel.B0(num, new SHSettingBaseViewModel$updateResultOrNot$4(sHSettingBaseViewModel, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ <D> Object D0(SHSettingBaseViewModel<D> sHSettingBaseViewModel, Integer num, Function1<? super Continuation<? super D>, ? extends Object> function1, Continuation<? super Boolean> continuation) {
        SHSettingBaseViewModel$updateResultOrNot$1 sHSettingBaseViewModel$updateResultOrNot$1;
        if (continuation instanceof SHSettingBaseViewModel$updateResultOrNot$1) {
            sHSettingBaseViewModel$updateResultOrNot$1 = (SHSettingBaseViewModel$updateResultOrNot$1) continuation;
            int i = sHSettingBaseViewModel$updateResultOrNot$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sHSettingBaseViewModel$updateResultOrNot$1.label = i - Integer.MIN_VALUE;
            } else {
                sHSettingBaseViewModel$updateResultOrNot$1 = new SHSettingBaseViewModel$updateResultOrNot$1(sHSettingBaseViewModel, continuation);
            }
        }
        SHSettingBaseViewModel$updateResultOrNot$1 sHSettingBaseViewModel$updateResultOrNot$12 = sHSettingBaseViewModel$updateResultOrNot$1;
        Object objC = sHSettingBaseViewModel$updateResultOrNot$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sHSettingBaseViewModel$updateResultOrNot$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objC);
            SHSettingBaseViewModel$updateResultOrNot$2 sHSettingBaseViewModel$updateResultOrNot$2 = new SHSettingBaseViewModel$updateResultOrNot$2(sHSettingBaseViewModel, num, function1, null);
            sHSettingBaseViewModel$updateResultOrNot$12.L$0 = SpillingKt.nullOutSpilledVariable(sHSettingBaseViewModel);
            sHSettingBaseViewModel$updateResultOrNot$12.L$1 = SpillingKt.nullOutSpilledVariable(num);
            sHSettingBaseViewModel$updateResultOrNot$12.L$2 = SpillingKt.nullOutSpilledVariable(function1);
            sHSettingBaseViewModel$updateResultOrNot$12.label = 1;
            objC = BasicStateViewModel.C(sHSettingBaseViewModel, null, sHSettingBaseViewModel$updateResultOrNot$2, sHSettingBaseViewModel$updateResultOrNot$12, 1, null);
            if (objC == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objC);
        }
        Boolean bool = (Boolean) objC;
        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
    }

    public static final DeviceParam j0(SavedStateHandle savedStateHandle) {
        if (savedStateHandle.contains("setting_device_params")) {
            Object obj = savedStateHandle.get("setting_device_params");
            Intrinsics.checkNotNull(obj);
            return (DeviceParam) obj;
        }
        if (savedStateHandle.contains("sleep_setting_bundle_key")) {
            Object obj2 = savedStateHandle.get("sleep_setting_bundle_key");
            Intrinsics.checkNotNull(obj2);
            Parcelable parcelable = ((Bundle) obj2).getParcelable("setting_device_params");
            Intrinsics.checkNotNull(parcelable);
            return (DeviceParam) parcelable;
        }
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        String mac = (String) savedStateHandle.get("currentMac");
        String firmwareVersion = null;
        if (mac == null) {
            mac = userDeviceInfoH != null ? userDeviceInfoH.getMac() : null;
        }
        String model = (String) savedStateHandle.get("model");
        if (model == null) {
            model = userDeviceInfoH != null ? userDeviceInfoH.getModel() : null;
        }
        String str = (String) savedStateHandle.get("softVersion");
        if (str != null) {
            firmwareVersion = str;
        } else if (userDeviceInfoH != null) {
            firmwareVersion = userDeviceInfoH.getFirmwareVersion();
        }
        if (!TextUtils.isEmpty(mac) && !TextUtils.isEmpty(model) && !TextUtils.isEmpty(firmwareVersion)) {
            DeviceParam deviceParam = new DeviceParam();
            deviceParam.deviceMac = mac;
            deviceParam.deviceModel = model;
            deviceParam.deviceVersion = firmwareVersion;
            return deviceParam;
        }
        throw new IllegalArgumentException("Setting page need device params, mac=" + d7b.a(mac) + " model=" + model + "  version=" + firmwareVersion);
    }

    public static final boolean t0(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.F7();
    }

    public static final void x0(SHSettingBaseViewModel sHSettingBaseViewModel) {
        sHSettingBaseViewModel.p0().y().observeForever(sHSettingBaseViewModel);
        sHSettingBaseViewModel.p0().w().observeForever(sHSettingBaseViewModel);
        boolean zV0 = sHSettingBaseViewModel.v0();
        if (zV0) {
            sHSettingBaseViewModel.q0().y().observeForever(sHSettingBaseViewModel);
        }
        if (!sHSettingBaseViewModel.m0()) {
            Set<SportHealthSetting> setW0 = sHSettingBaseViewModel.w0();
            sHSettingBaseViewModel.onDemandItems = setW0;
            if (setW0.isEmpty()) {
                sHSettingBaseViewModel.k0();
                return;
            } else if (sHSettingBaseViewModel.p0().A()) {
                sHSettingBaseViewModel.u0();
                sHSettingBaseViewModel.k0();
                return;
            } else {
                sHSettingBaseViewModel.waitingFirstPaint = true;
                sHSettingBaseViewModel.u0();
                return;
            }
        }
        boolean zA = sHSettingBaseViewModel.p0().A();
        boolean zA2 = zV0 ? sHSettingBaseViewModel.q0().A() : true;
        f2b.o(sHSettingBaseViewModel.TAG, "doRequestSHData --> observeForever allSettingLoaded:" + zA + " - " + zA2);
        if (zA && zA2) {
            sHSettingBaseViewModel.k0();
        }
    }

    public static final SHSettingViewModel y0(SHSettingBaseViewModel sHSettingBaseViewModel) {
        SHSettingViewModel sHSettingViewModel = new SHSettingViewModel();
        sHSettingViewModel.z(sHSettingBaseViewModel.n0());
        if (sHSettingBaseViewModel.m0() && !sHSettingViewModel.A()) {
            sHSettingViewModel.E();
        }
        return sHSettingViewModel;
    }

    public static final SleepSettingViewModel z0(SHSettingBaseViewModel sHSettingBaseViewModel) {
        SleepSettingViewModel sleepSettingViewModel = new SleepSettingViewModel();
        sleepSettingViewModel.V(sHSettingBaseViewModel.n0());
        sleepSettingViewModel.E();
        return sleepSettingViewModel;
    }

    @Nullable
    public Object A0(@Nullable Integer num, @NotNull Continuation<? super Boolean> continuation) {
        return C0(this, num, continuation);
    }

    @Nullable
    public Object B0(@Nullable Integer num, @NotNull Function1<? super Continuation<? super D>, ? extends Object> function1, @NotNull Continuation<? super Boolean> continuation) {
        return D0(this, num, function1, continuation);
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    public void K() {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.lgh
            @Override // java.lang.Runnable
            public final void run() {
                SHSettingBaseViewModel.x0(this.i);
            }
        });
    }

    @NotNull
    public final yok h0() {
        return apk.a(n0().deviceMac);
    }

    public final void k0() {
        super.L(false);
    }

    @Nullable
    public final Object l0(@NotNull Function1<? super Continuation<? super Boolean>, ? extends Object> function1, @NotNull Continuation<? super Boolean> continuation) {
        if (wrc.e()) {
            return function1.invoke(continuation);
        }
        xt7.l(R$string.settings_device_network_disconnect);
        return Boxing.boxBoolean(false);
    }

    public boolean m0() {
        return true;
    }

    @NotNull
    public final DeviceParam n0() {
        return (DeviceParam) this.deviceParam.getValue();
    }

    @NotNull
    /* renamed from: o0, reason: from getter */
    public String getMac() {
        return this.mac;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(@NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        f2b.o(this.TAG, "onChanged --> " + value);
        if (!this.waitingFirstPaint || ((!(value instanceof Boolean) || !((Boolean) value).booleanValue()) && (!(value instanceof SportHealthSetting) || !this.onDemandItems.contains(value)))) {
            this.handle.removeMessages(1);
            this.handle.sendEmptyMessageDelayed(1, 300L);
        } else {
            this.waitingFirstPaint = false;
            this.handle.removeMessages(1);
            f2b.o(this.TAG, "first paint ready, doRequestSHData immediately");
            k0();
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.handle.removeCallbacksAndMessages(null);
        if (this.sleepSettingViewModelDelegate.isInitialized()) {
            q0().y().removeObserver(this);
        }
        p0().y().removeObserver(this);
        p0().w().removeObserver(this);
    }

    @NotNull
    public final SHSettingViewModel p0() {
        return (SHSettingViewModel) this.settingViewModel.getValue();
    }

    @NotNull
    public final SleepSettingViewModel q0() {
        return this.sleepSettingViewModelDelegate.getValue();
    }

    @NotNull
    /* renamed from: r0, reason: from getter */
    public final String getTAG() {
        return this.TAG;
    }

    public final boolean s0() {
        return ((Boolean) ur5.e(n0().deviceModel).a(new Function1() { // from class: com.oplus.aiunit.vision.hgh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SHSettingBaseViewModel.t0((DeviceModel) obj));
            }
        })).booleanValue();
    }

    public final void u0() {
        if (this.hasLoadedOnDemandSettings) {
            return;
        }
        this.hasLoadedOnDemandSettings = true;
        SHSettingViewModel sHSettingViewModelP0 = p0();
        Set<? extends SportHealthSetting> setW0 = this.onDemandItems;
        if (setW0.isEmpty()) {
            setW0 = w0();
        }
        sHSettingViewModelP0.F(setW0);
    }

    public boolean v0() {
        return false;
    }

    @NotNull
    public Set<SportHealthSetting> w0() {
        return SetsKt.emptySet();
    }
}
