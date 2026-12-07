package com.heytap.health.wearos;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.work.PeriodicWorkRequest;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.init.requirements.SdkRequirements;
import com.google.android.libraries.wear.companion.setup.AppInstallSetupStep;
import com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerDiscoverySetupStep;
import com.google.android.libraries.wear.companion.setup.CompanionDeviceManagerSetupStep;
import com.google.android.libraries.wear.companion.setup.DisableBatteryOptimizationSetupStep;
import com.google.android.libraries.wear.companion.setup.ExitSetupStep;
import com.google.android.libraries.wear.companion.setup.GoogleAccountsSetupStep;
import com.google.android.libraries.wear.companion.setup.LockScreenSetupStep;
import com.google.android.libraries.wear.companion.setup.NotificationAccessSetupStep;
import com.google.android.libraries.wear.companion.setup.PermissionSetupStep;
import com.google.android.libraries.wear.companion.setup.SetupApi;
import com.google.android.libraries.wear.companion.setup.SetupEngine;
import com.google.android.libraries.wear.companion.setup.SetupEngineBuilder;
import com.google.android.libraries.wear.companion.setup.SetupStep;
import com.google.android.libraries.wear.companion.setup.StepType;
import com.google.android.libraries.wear.companion.setup.TermsOfServiceSetupStep;
import com.google.android.libraries.wear.companion.setup.WatchConnectionSetupStep;
import com.google.android.libraries.wear.companion.setup.WatchDiscoverySetupStep;
import com.google.android.libraries.wear.companion.setup.WatchPairingSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.assistant.GoogleAssistantSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.cdmpermissionsync.CdmPermissionSyncConsentStep;
import com.google.android.libraries.wear.companion.setup.steps.emulator.EmulatorConnectionSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.factoryresetprotection.FactoryResetProtectionSetupStep;
import com.google.android.libraries.wear.companion.setup.steps.phoneswitching.PhoneSwitchingSetupStep;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.common.base.Optional;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.watchpair.setting.ui.ConnectErrorActivity;
import com.heytap.health.watchpair.setting.wearos.BaseWearosOobeActivity;
import com.heytap.health.watchpair.setting.wearos.appinstall.WearosAppinstallActivity;
import com.heytap.health.watchpair.setting.wearos.assistant.WearosAssistantActivity;
import com.heytap.health.watchpair.setting.wearos.cdmpermission.WearosCDMPermissionActivity;
import com.heytap.health.watchpair.setting.wearos.conenct.WearosConnectActivity;
import com.heytap.health.watchpair.setting.wearos.disablebattery.WearosDisableBatteryActivity;
import com.heytap.health.watchpair.setting.wearos.frp.WearosFrpActivity;
import com.heytap.health.watchpair.setting.wearos.googleaccount.WearosOobeGoogleAccountActivity;
import com.heytap.health.watchpair.setting.wearos.lock.WearosLockActivity;
import com.heytap.health.watchpair.setting.wearos.notify.WearosNotifyActivity;
import com.heytap.health.watchpair.setting.wearos.singlepermission.WearosSinglePermissionActivity;
import com.heytap.health.watchpair.setting.wearos.sync.WearosSyncActivity;
import com.heytap.health.watchpair.setting.wearos.tos.WearosTOSActivity;
import com.heytap.health.watchpair.setting.wearos.transfer.WearosTransferActivity;
import com.heytap.health.wearos.SetupNavigator;
import com.oplus.aiunit.vision.bt;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j5d;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.lo8;
import com.oplus.aiunit.vision.psc;
import com.oplus.aiunit.vision.rzh;
import com.oplus.aiunit.vision.s4l;
import com.oplus.aiunit.vision.t73;
import com.oplus.aiunit.vision.yd1;
import com.oplus.aiunit.vision.z87;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \\2\u00020\u0001:\u0001]B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J]\u0010\u0011\u001a\u00020\u000f2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\t2\u001e\b\u0002\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0014J\u0019\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001c\u0010\u0014J\u000f\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u0014J7\u0010$\u001a\u00020\u000f2\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001e2\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000f\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001c\u00102\u001a\b\u0012\u0004\u0012\u0002000/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u00101R\u001a\u00105\u001a\b\u0012\u0004\u0012\u000200038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00104R\u0016\u00108\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R8\u0010G\u001a\u0018\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010IR\"\u0010R\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0014\u0010U\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010TR$\u0010X\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010V\u001a\u0004\b*\u0010\u0017\"\u0004\bW\u0010\u001bR\u0018\u0010[\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010Z¨\u0006^"}, d2 = {"Lcom/heytap/health/wearos/SetupNavigator;", "Ljava/lang/Runnable;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "deviceMac", "deviceModel", "", "skipPair", ServiceNodeBundleKeys.DEVICE_NAME, "isTransfer", "Lkotlin/Function2;", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "", "result", "t", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLkotlin/jvm/functions/Function2;)V", "run", "()V", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "d", "setup", CmcdData.STREAM_TYPE_LIVE, "(Lcom/google/android/libraries/wear/companion/setup/SetupStep;)V", CmcdData.STREAMING_FORMAT_SS, "u", "Ljava/lang/Class;", "Lcom/heytap/health/base/BaseOobeActivity;", "clazz", "Lkotlin/Function1;", "Landroid/content/Intent;", "block", "q", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function1;)V", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/Context;", "Lcom/google/android/libraries/wear/companion/setup/SetupApi;", "j", "Lkotlin/Lazy;", "k", "()Lcom/google/android/libraries/wear/companion/setup/SetupApi;", "setupApi", "Landroidx/lifecycle/LiveData;", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine$SetupStepChange;", "Landroidx/lifecycle/LiveData;", "currentStepLiveData", "Landroidx/lifecycle/Observer;", "Landroidx/lifecycle/Observer;", "setupStepChangeObserver", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine;", "Lcom/google/android/libraries/wear/companion/setup/SetupEngine;", "setupEngine", "", "n", "I", "getIndex", "()I", "setIndex", "(I)V", "index", "o", "Lkotlin/jvm/functions/Function2;", "getResultCallback", "()Lkotlin/jvm/functions/Function2;", "setResultCallback", "(Lkotlin/jvm/functions/Function2;)V", "resultCallback", TtmlNode.TAG_P, "Ljava/lang/String;", "currPairMac", "currPairModel", "r", "Z", "g", "()Z", "setCurrIsTransfer", "(Z)V", "currIsTransfer", "", "J", "SETUP_TIMEOUT", "Lcom/google/android/libraries/wear/companion/setup/SetupStep;", "setPreSetup", "preSetup", "", "Ljava/lang/Object;", "setupTimeoutTask", "v", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSetupNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetupNavigator.kt\ncom/heytap/health/wearos/SetupNavigator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,402:1\n1869#2,2:403\n*S KotlinDebug\n*F\n+ 1 SetupNavigator.kt\ncom/heytap/health/wearos/SetupNavigator\n*L\n307#1:403,2\n*E\n"})
/* loaded from: classes2.dex */
public final class SetupNavigator implements Runnable {

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static SetupNavigator w;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy setupApi;

    /* renamed from: k, reason: from kotlin metadata */
    public LiveData<SetupEngine.SetupStepChange> currentStepLiveData;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Observer<SetupEngine.SetupStepChange> setupStepChangeObserver;

    /* renamed from: m, reason: from kotlin metadata */
    public SetupEngine setupEngine;

    /* renamed from: n, reason: from kotlin metadata */
    public int index;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public Function2<? super Boolean, ? super Watch, Unit> resultCallback;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public String currPairMac;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public String currPairModel;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean currIsTransfer;

    /* renamed from: s, reason: from kotlin metadata */
    public final long SETUP_TIMEOUT;

    /* renamed from: t, reason: from kotlin metadata */
    @Nullable
    public SetupStep preSetup;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public Object setupTimeoutTask;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/wearos/SetupNavigator$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/wearos/SetupNavigator;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Lcom/heytap/health/wearos/SetupNavigator;", "", "TAG", "Ljava/lang/String;", "instance", "Lcom/heytap/health/wearos/SetupNavigator;", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.wearos.SetupNavigator$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final SetupNavigator a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            SetupNavigator setupNavigator = SetupNavigator.w;
            if (setupNavigator != null) {
                return setupNavigator;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            SetupNavigator setupNavigator2 = new SetupNavigator(applicationContext, null);
            SetupNavigator.w = setupNavigator2;
            return setupNavigator2;
        }

        public Companion() {
        }
    }

    public /* synthetic */ SetupNavigator(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @JvmStatic
    @NotNull
    public static final SetupNavigator i(@NotNull Context context) {
        return INSTANCE.a(context);
    }

    public static final void n(SetupNavigator setupNavigator, DialogInterface dialogInterface, int i) {
        setupNavigator.s();
    }

    public static final SetupApi o() {
        return CompanionSdk.INSTANCE.getApiProvider().getSetupApi();
    }

    public static final void p(SetupNavigator setupNavigator, SetupEngine.SetupStepChange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        setupNavigator.l(it.getCurrentStep());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void r(SetupNavigator setupNavigator, Class cls, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = null;
        }
        setupNavigator.q(cls, function1);
    }

    public final void d() {
        if (this.setupEngine == null) {
            f2b.g("SetupNavigator", "abort setupEngine not init");
            return;
        }
        u();
        SetupEngine setupEngine = null;
        this.preSetup = null;
        f2b.o("SetupNavigator", "abort");
        SetupEngine setupEngine2 = this.setupEngine;
        if (setupEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setupEngine");
        } else {
            setupEngine = setupEngine2;
        }
        setupEngine.abort(false);
    }

    /* renamed from: g, reason: from getter */
    public final boolean getCurrIsTransfer() {
        return this.currIsTransfer;
    }

    @Nullable
    public final SetupStep h() {
        SetupEngine setupEngine = this.setupEngine;
        if (setupEngine == null) {
            f2b.g("SetupNavigator", "getCurrentStep setupEngine not init");
            return null;
        }
        if (setupEngine == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setupEngine");
            setupEngine = null;
        }
        SetupEngine.SetupStepChange currentValue = setupEngine.getCurrentStep().getCurrentValue();
        f2b.o("SetupNavigator", "getCurrentStep: " + (currentValue != null ? currentValue.getCurrentStep() : null));
        if (currentValue != null) {
            return currentValue.getCurrentStep();
        }
        return null;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final SetupStep getPreSetup() {
        return this.preSetup;
    }

    public final SetupApi k() {
        return (SetupApi) this.setupApi.getValue();
    }

    public final void l(final SetupStep setup) {
        Object objM4889constructorimpl;
        Optional<String> macAddress;
        Object objM4889constructorimpl2;
        int i = this.index;
        this.index = i + 1;
        f2b.c("SetupNavigator", "step " + i + " " + setup + " preSetup:" + this.preSetup);
        if (setup != null && !Intrinsics.areEqual(setup, this.preSetup)) {
            this.preSetup = setup;
            s();
        }
        if (setup instanceof FactoryResetProtectionSetupStep) {
            f2b.o("SetupNavigator", "FactoryResetProtectionSetupStep");
            r(this, WearosFrpActivity.class, null, 2, null);
            return;
        }
        if (setup instanceof PhoneSwitchingSetupStep) {
            f2b.o("SetupNavigator", "PhoneSwitchingSetupStep");
            r(this, WearosTransferActivity.class, null, 2, null);
            return;
        }
        if (setup instanceof CompanionDeviceManagerDiscoverySetupStep) {
            f2b.c("SetupNavigator", "CdmDiscoveryFragment");
            return;
        }
        if (setup instanceof DisableBatteryOptimizationSetupStep) {
            f2b.c("SetupNavigator", "DisableBatteryOptimizationSetupStep");
            r(this, WearosDisableBatteryActivity.class, null, 2, null);
            return;
        }
        if (setup instanceof EmulatorConnectionSetupStep) {
            f2b.c("SetupNavigator", "EmulatorConnectionFragment");
            return;
        }
        if (setup instanceof NotificationAccessSetupStep) {
            f2b.c("SetupNavigator", "NotificationAccessSetupStep");
            r(this, WearosNotifyActivity.class, null, 2, null);
            return;
        }
        if (setup instanceof WatchDiscoverySetupStep) {
            f2b.c("SetupNavigator", "WatchDiscoveryFragment");
            return;
        }
        if (setup instanceof WatchPairingSetupStep) {
            f2b.c("SetupNavigator", "WatchPairingFragment");
            return;
        }
        if (setup instanceof CompanionDeviceManagerSetupStep) {
            f2b.c("SetupNavigator", "CompanionDeviceManagerFragment");
            if (Build.VERSION.SDK_INT >= 31) {
                r(this, WearosCDMPermissionActivity.class, null, 2, null);
                return;
            }
            CompanionDeviceManagerSetupStep companionDeviceManagerSetupStep = (CompanionDeviceManagerSetupStep) setup;
            companionDeviceManagerSetupStep.startAssociation();
            final LiveData<CompanionDeviceManagerSetupStep.Status> liveData = companionDeviceManagerSetupStep.getStatus().toLiveData();
            liveData.observeForever(new Observer<CompanionDeviceManagerSetupStep.Status>() { // from class: com.heytap.health.wearos.SetupNavigator$navigate$1
                @Override // androidx.lifecycle.Observer
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onChanged(CompanionDeviceManagerSetupStep.Status status) {
                    Intrinsics.checkNotNullParameter(status, "status");
                    if (status instanceof CompanionDeviceManagerSetupStep.Status.Failed) {
                        liveData.removeObserver(this);
                        ((CompanionDeviceManagerSetupStep) setup).skip();
                    }
                    if (status instanceof CompanionDeviceManagerSetupStep.Status.Success) {
                        liveData.removeObserver(this);
                        ((CompanionDeviceManagerSetupStep) setup).finish();
                    }
                }
            });
            return;
        }
        if (setup instanceof ExitSetupStep) {
            f2b.c("SetupNavigator", "ExitWatchSetup");
            r(this, WearosSyncActivity.class, null, 2, null);
            return;
        }
        if (setup instanceof GoogleAccountsSetupStep) {
            f2b.c("SetupNavigator", "GoogleAccountSyncFragment");
            r(this, WearosOobeGoogleAccountActivity.class, null, 2, null);
            return;
        }
        if (setup instanceof LockScreenSetupStep) {
            f2b.c("SetupNavigator", "LockScreenSetupStep");
            r(this, WearosLockActivity.class, null, 2, null);
            return;
        }
        if (setup instanceof PermissionSetupStep) {
            f2b.c("SetupNavigator", "PermissionSetupStep " + setup);
            if (Build.VERSION.SDK_INT >= 31) {
                ((PermissionSetupStep) setup).skip();
                return;
            } else {
                r(this, WearosSinglePermissionActivity.class, null, 2, null);
                return;
            }
        }
        if (setup instanceof TermsOfServiceSetupStep) {
            f2b.c("SetupNavigator", "TermsOfServiceFragment");
            r(this, WearosTOSActivity.class, null, 2, null);
            return;
        }
        if (setup instanceof WatchConnectionSetupStep) {
            f2b.c("SetupNavigator", "WatchConnectionFragment");
            r(this, WearosConnectActivity.class, null, 2, null);
            return;
        }
        if (setup instanceof GoogleAssistantSetupStep) {
            f2b.c("SetupNavigator", "GoogleAssistantSetupStep");
            r(this, WearosAssistantActivity.class, null, 2, null);
            return;
        }
        if (setup instanceof AppInstallSetupStep) {
            f2b.c("SetupNavigator", "AppInstallSetupStep");
            r(this, WearosAppinstallActivity.class, null, 2, null);
            return;
        }
        if (setup instanceof yd1) {
            f2b.o("SetupNavigator", "customize setup:" + ((yd1) setup).c());
            return;
        }
        if (setup instanceof CdmPermissionSyncConsentStep) {
            f2b.c("SetupNavigator", "CdmPermissionSyncConsentStep");
            try {
                Result.Companion companion = Result.INSTANCE;
                ((CdmPermissionSyncConsentStep) setup).skip();
                objM4889constructorimpl2 = Result.m4889constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl2);
            if (thM4892exceptionOrNullimpl != null) {
                f2b.g("SetupNavigator", "CdmPermissionSyncConsentStep error " + thM4892exceptionOrNullimpl.getMessage());
            }
            Result.m4888boximpl(objM4889constructorimpl2);
            return;
        }
        if (setup == null) {
            this.preSetup = null;
            u();
            m();
            Watch watchQ = WearOsHelper.a.q(this.currPairMac);
            OobeStatusBean value = lo4.devicePrimary.nodeApi.c().getValue();
            f2b.o("SetupNavigator", "Setup step is done watch:" + d7b.a((watchQ == null || (macAddress = watchQ.getMacAddress()) == null) ? null : macAddress.orNull()) + " " + value);
            boolean z = TextUtils.equals(this.currPairMac, value != null ? value.getMac() : null) && value != null && value.isOobeFinish();
            Function2<? super Boolean, ? super Watch, Unit> function2 = this.resultCallback;
            if (function2 != null) {
                function2.invoke(Boolean.valueOf(z), watchQ);
                return;
            }
            return;
        }
        SetupStep setupStepH = h();
        f2b.o("SetupNavigator", "customize setup:" + setup + " currentStep:" + setupStepH);
        try {
            Result.Companion companion3 = Result.INSTANCE;
            if (setupStepH != null) {
                setupStepH.getClass().getDeclaredMethod("skip", null).invoke(setupStepH, null);
            }
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM4892exceptionOrNullimpl2 = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl2 != null) {
            f2b.g("SetupNavigator", "invoke skip fail " + thM4892exceptionOrNullimpl2.getMessage());
        }
        Result.m4888boximpl(objM4889constructorimpl);
    }

    public final void m() {
        LiveData<SetupEngine.SetupStepChange> liveData = this.currentStepLiveData;
        if (liveData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentStepLiveData");
            liveData = null;
        }
        liveData.removeObserver(this.setupStepChangeObserver);
    }

    public final void q(Class<? extends BaseOobeActivity> clazz, Function1<? super Intent, Unit> block) {
        Context context = this.context;
        Intent intent = new Intent(this.context, clazz);
        intent.addFlags(268435456);
        if (block != null) {
            block.invoke(intent);
        }
        context.startActivity(intent);
    }

    @Override // java.lang.Runnable
    public void run() {
        f2b.g("SetupNavigator", h() + " setup timeout!!!!");
        Activity activityL = bt.j().l();
        if (activityL != null && (activityL instanceof ConnectErrorActivity)) {
            f2b.g("SetupNavigator", "curr top is error,filter");
            s();
        } else {
            if (activityL == null || !(activityL instanceof BaseWearosOobeActivity)) {
                return;
            }
            BaseWearosOobeActivity.Hb((BaseWearosOobeActivity) activityL, null, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.g8i
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    SetupNavigator.n(this.i, dialogInterface, i);
                }
            }, 1, null);
        }
    }

    public final void s() {
        u();
        f2b.o("SetupNavigator", "startSetupTimeout");
        this.setupTimeoutTask = ThreadUtils.doInUiThread(this, this.SETUP_TIMEOUT);
    }

    public final void t(@NotNull String deviceMac, @NotNull String deviceModel, boolean skipPair, @NotNull String deviceName, boolean isTransfer, @Nullable Function2<? super Boolean, ? super Watch, Unit> result) {
        Intrinsics.checkNotNullParameter(deviceMac, "deviceMac");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        boolean zIsInitialized = CompanionSdk.INSTANCE.isInitialized();
        CompanionSdk.getRequirements();
        boolean zAllRequirementsPass = SdkRequirements.allRequirementsPass(this.context);
        if (!zIsInitialized || !zAllRequirementsPass) {
            f2b.g("SetupNavigator", "startWatchSetup error,initialized:" + zIsInitialized + " allRequirementsPass:" + zAllRequirementsPass);
            return;
        }
        LiveData<SetupEngine.SetupStepChange> liveData = this.currentStepLiveData;
        SetupEngine setupEngine = null;
        if (liveData != null) {
            if (liveData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentStepLiveData");
                liveData = null;
            }
            liveData.removeObserver(this.setupStepChangeObserver);
        }
        if (this.setupEngine != null) {
            this.resultCallback = null;
            d();
        }
        this.currPairMac = deviceMac;
        this.currPairModel = deviceModel;
        this.currIsTransfer = isTransfer;
        this.resultCallback = result;
        BluetoothDevice remoteDevice = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(deviceMac);
        SetupApi setupApiK = k();
        Intrinsics.checkNotNull(remoteDevice);
        SetupEngineBuilder setupEngineBuilderCreateSetupEngineBuilder = setupApiK.createSetupEngineBuilder(remoteDevice);
        setupEngineBuilderCreateSetupEngineBuilder.setDataItemSyncDelayEnabled(true);
        ArrayList arrayList = new ArrayList();
        if (!skipPair) {
            arrayList.add(new s4l(deviceMac, deviceModel, deviceName, isTransfer));
        }
        if (!isTransfer) {
            arrayList.add(new t73(deviceMac, deviceModel));
            arrayList.add(new z87(deviceMac, deviceModel));
            arrayList.add(new lo8(deviceMac, deviceModel));
            arrayList.add(new rzh(deviceMac, deviceModel));
        }
        if (!arrayList.isEmpty()) {
            SetupEngineBuilder.StepsBuilder stepsBuilderAddAfter = setupEngineBuilderCreateSetupEngineBuilder.addAfter(StepType.TERMS_OF_SERVICE);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                stepsBuilderAddAfter.step((yd1) it.next());
            }
            setupEngineBuilderCreateSetupEngineBuilder = stepsBuilderAddAfter.buildSteps();
        }
        SetupEngineBuilder setupEngineBuilderBuildSteps = setupEngineBuilderCreateSetupEngineBuilder.addAfter(StepType.NOTIFICATION_ACCESS).step(new j5d(deviceMac, deviceModel)).step(new psc(deviceMac, deviceModel)).buildSteps().addAfter(StepType.WATCH_CONNECTION).step(StepType.FACTORY_RESET_PROTECTION).buildSteps();
        if (isTransfer) {
            setupEngineBuilderBuildSteps = setupEngineBuilderBuildSteps.addAfter(StepType.PHONE_SWITCHING).step(new t73(deviceMac, deviceModel)).step(new lo8(deviceMac, deviceModel), false).buildSteps();
        }
        SetupEngine setupEngineBuild = setupEngineBuilderBuildSteps.enableWear3GoogleAssistantStep().setPhoneSwitching(isTransfer).build();
        this.setupEngine = setupEngineBuild;
        this.preSetup = null;
        if (setupEngineBuild == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setupEngine");
            setupEngineBuild = null;
        }
        LiveData<SetupEngine.SetupStepChange> liveData2 = setupEngineBuild.getCurrentStep().toLiveData();
        this.currentStepLiveData = liveData2;
        if (liveData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentStepLiveData");
            liveData2 = null;
        }
        liveData2.observeForever(this.setupStepChangeObserver);
        f2b.o("SetupNavigator", "startWatchSetup mac:" + d7b.a(deviceMac) + " model:" + deviceModel + " isTransfer:" + isTransfer);
        SetupEngine setupEngine2 = this.setupEngine;
        if (setupEngine2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("setupEngine");
        } else {
            setupEngine = setupEngine2;
        }
        setupEngine.start();
    }

    public final void u() {
        f2b.o("SetupNavigator", "stopSetupTimeout");
        Object obj = this.setupTimeoutTask;
        if (obj != null) {
            ThreadUtils.removeTask(obj);
        }
    }

    public SetupNavigator(Context context) {
        this.context = context;
        this.setupApi = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.h8i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SetupNavigator.o();
            }
        });
        this.setupStepChangeObserver = new Observer() { // from class: com.oplus.aiunit.vision.i8i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                SetupNavigator.p(this.i, (SetupEngine.SetupStepChange) obj);
            }
        };
        this.currPairMac = "";
        this.currPairModel = "";
        this.SETUP_TIMEOUT = PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS;
    }
}
