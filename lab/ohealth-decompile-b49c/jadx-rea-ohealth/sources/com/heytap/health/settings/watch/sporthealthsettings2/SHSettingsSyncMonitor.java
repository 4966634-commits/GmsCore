package com.heytap.health.settings.watch.sporthealthsettings2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.menstrual.data.CycleSetting;
import com.heytap.health.menstrual.inter.MenstrualService;
import com.heytap.health.protocol.menstrualcycle.MenstrualCycle$CycleSetting;
import com.heytap.health.settings.watch.sporthealthsettings.activity.customize.utils.EcgActiveStateUtils;
import com.heytap.health.settings.watch.sporthealthsettings.utils.research.ResearchProjectUtils;
import com.heytap.health.settings.watch.sporthealthsettings2.SHSettingManager;
import com.heytap.health.settings.watch.sporthealthsettings2.SHSettingsSyncMonitor;
import com.oplus.aiunit.vision.apk;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jz0;
import com.oplus.aiunit.vision.kjc;
import com.oplus.aiunit.vision.l2m;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mji;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.u1;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J#\u0010\f\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/SHSettingsSyncMonitor;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "deviceMac", "o", "(Ljava/lang/String;)V", "n", "switchType", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)Lcom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager;", "f", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SHSettingsSyncMonitor {

    @NotNull
    public static final SHSettingsSyncMonitor a;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/heytap/health/settings/watch/sporthealthsettings2/SHSettingsSyncMonitor$a", "Lcom/oplus/aiunit/vision/mji;", "", "Q6", "()V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends mji {
        @Override // com.oplus.aiunit.vision.xs9
        public void Q6() {
            f2b.o("SHS-SHSettingManager", "onLoginSuccess, syncDeviceJoinProjectState");
            ResearchProjectUtils.INSTANCE.I(1000L);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public b(Function1 function) {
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

    static {
        SHSettingsSyncMonitor sHSettingsSyncMonitor = new SHSettingsSyncMonitor();
        a = sHSettingsSyncMonitor;
        sHSettingsSyncMonitor.i();
    }

    public static final void g(CycleSetting cycleSetting, MenstrualService menstrualService, kjc.a result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (!result.d()) {
            f2b.o("SHS-SHSettingManager", "getMenstrualCycleSettingsData result :" + result.b());
            return;
        }
        try {
            MenstrualCycle$CycleSetting from = MenstrualCycle$CycleSetting.parseFrom(result.c().getData());
            f2b.o("SHS-SHSettingManager", "on message received menstrual cycle setting data = " + o1e.c(from));
            if (from == null || from.getModifiedTime() * 1000 <= cycleSetting.getModifiedTime()) {
                return;
            }
            f2b.o("SHS-SHSettingManager", "device cycle setting modifiedTime is large than local");
            menstrualService.s2(new CycleSetting(from.getUserPeriodDur(), from.getUserCycleDur(), from.getUserLastPeriod() * 1000, cycleSetting.getCreateTime(), from.getModifiedTime() * 1000));
            Intent intent = new Intent("action_menstrual_symptom_changed");
            Context contextA = jf8.a();
            intent.setPackage(contextA.getPackageName());
            contextA.sendBroadcast(intent);
        } catch (Exception e) {
            f2b.o("SHS-SHSettingManager", "parseFrom MenstrualCycleSettingsData error :" + e.getMessage());
        }
    }

    public static final void j() {
        lo4.devicePrimary.nodeApi.c().observeForever(new b(new Function1() { // from class: com.oplus.aiunit.vision.qmh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SHSettingsSyncMonitor.k((OobeStatusBean) obj);
            }
        }));
        bm.a().w(new a());
    }

    public static final Unit k(final OobeStatusBean statusBean) {
        Intrinsics.checkNotNullParameter(statusBean, "statusBean");
        f2b.o("SHS-SHSettingManager", "OOBE status changed mac=" + d7b.a(statusBean.getMac()) + ", isConnect=" + statusBean.isConnect() + ", isFinish=" + statusBean.isOobeFinish());
        if (statusBean.isConnect() && statusBean.isOobeFinish()) {
            ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.rmh
                @Override // java.lang.Runnable
                public final void run() {
                    SHSettingsSyncMonitor.l(statusBean);
                }
            });
        }
        if (statusBean.isConnect() && statusBean.isOobeFinish() && apk.a(statusBean.getMac()).y()) {
            EcgActiveStateUtils.INSTANCE.E();
        }
        return Unit.INSTANCE;
    }

    public static final void l(OobeStatusBean oobeStatusBean) {
        SHSettingsSyncMonitor sHSettingsSyncMonitor = a;
        String mac = oobeStatusBean.getMac();
        Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
        sHSettingsSyncMonitor.o(mac);
        ResearchProjectUtils.INSTANCE.I(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        sHSettingsSyncMonitor.f();
        l2m.INSTANCE.b();
        sHSettingsSyncMonitor.n();
    }

    public final void f() {
        Object objNavigation = u1.c().a("/menstrual/MenstrualService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.menstrual.inter.MenstrualService");
        final MenstrualService menstrualService = (MenstrualService) objNavigation;
        final CycleSetting cycleSettingU1 = menstrualService.U1();
        long j = 1000;
        MenstrualCycle$CycleSetting menstrualCycle$CycleSettingBuild = MenstrualCycle$CycleSetting.newBuilder().setUserCycleDur(cycleSettingU1.getCycleDays()).setUserPeriodDur(cycleSettingU1.getPeriodDays()).setUserLastPeriod((int) (cycleSettingU1.getLatestDay() / j)).setModifiedTime((int) (cycleSettingU1.getModifiedTime() / j)).build();
        Intrinsics.checkNotNullExpressionValue(menstrualCycle$CycleSettingBuild, "build(...)");
        jz0.n().A(new MessageEvent(5, 248, menstrualCycle$CycleSettingBuild.toByteArray()), 5000, new kjc() { // from class: com.oplus.aiunit.vision.smh
            @Override // com.oplus.aiunit.vision.kjc
            public final void a(kjc.a aVar) {
                SHSettingsSyncMonitor.g(cycleSettingU1, menstrualService, aVar);
            }
        });
    }

    public final SHSettingManager h(String deviceMac) {
        f2b.o("SHS-SHSettingManager", " getShsManager =" + d7b.a(deviceMac));
        UserDeviceInfo boundDeviceInfoByMac = lo4.managerApi.getBoundDeviceInfoByMac(deviceMac);
        SHSettingManager.Companion companion = SHSettingManager.INSTANCE;
        SHSettingManager sHSettingManagerA = companion.a(deviceMac);
        if (sHSettingManagerA != null || boundDeviceInfoByMac == null) {
            return sHSettingManagerA;
        }
        String model = boundDeviceInfoByMac.getModel();
        Intrinsics.checkNotNull(model);
        return companion.b(deviceMac, model);
    }

    public final void i() {
        Context contextA = jf8.a();
        Intrinsics.checkNotNull(contextA);
        if (c0f.b(contextA)) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.pmh
                @Override // java.lang.Runnable
                public final void run() {
                    SHSettingsSyncMonitor.j();
                }
            });
            f2b.o("SHS-SHSettingManager", "Register shs change receiver");
            orf.a(contextA, new BroadcastReceiver() { // from class: com.heytap.health.settings.watch.sporthealthsettings2.SHSettingsSyncMonitor$initSyncSettingTask$shsChangeReceiver$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (intent == null) {
                        return;
                    }
                    String stringExtra = intent.getStringExtra("device_mac");
                    String stringExtra2 = intent.getStringExtra("type");
                    f2b.o("SHS-SHSettingManager", "On receive device shs changed broadcast, mac=" + d7b.a(stringExtra) + " type=" + stringExtra2);
                    if (TextUtils.isEmpty(stringExtra)) {
                        return;
                    }
                    SHSettingsSyncMonitor.a.m(stringExtra, stringExtra2);
                }
            }, new IntentFilter("action_device_shs_changed"), 4);
        }
    }

    public final void m(String deviceMac, String switchType) {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (currentConnectId == null || !Intrinsics.areEqual(currentConnectId, deviceMac)) {
            f2b.o("SHS-SHSettingManager", "Device is not connect, sync shs fail");
            return;
        }
        SHSettingManager sHSettingManagerH = h(deviceMac);
        if (sHSettingManagerH == null) {
            f2b.g("SHS-SHSettingManager", "Device info is null, create shs manager fail");
            return;
        }
        int localSettingLoadState = sHSettingManagerH.getLocalSettingLoadState();
        if (localSettingLoadState == 1) {
            f2b.o("SHS-SHSettingManager", "SHS is loading");
            return;
        }
        if (localSettingLoadState != 2) {
            sHSettingManagerH.A();
        } else if (switchType != null) {
            sHSettingManagerH.B(switchType);
        } else {
            sHSettingManagerH.B(SHSettingManager.n);
        }
    }

    public final void n() {
        Object objNavigation = u1.c().a("/menstrual/MenstrualService").navigation();
        Intrinsics.checkNotNull(objNavigation, "null cannot be cast to non-null type com.heytap.health.menstrual.inter.MenstrualService");
        MenstrualService menstrualService = (MenstrualService) objNavigation;
        if (menstrualService.l2()) {
            f2b.o("SHS-SHSettingManager", "clear period data already sent to device, skip resend on reconnect");
        } else {
            menstrualService.t0();
        }
    }

    public final void o(String deviceMac) {
        f2b.o("SHS-SHSettingManager", " syncSettingToDevice =" + d7b.a(deviceMac));
        SHSettingManager sHSettingManagerH = h(deviceMac);
        if (sHSettingManagerH != null) {
            sHSettingManagerH.K();
        } else {
            f2b.g("SHS-SHSettingManager", "Device info is null, create shs manager fail");
        }
    }
}
