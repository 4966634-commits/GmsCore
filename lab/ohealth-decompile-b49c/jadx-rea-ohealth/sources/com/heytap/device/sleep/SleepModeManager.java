package com.heytap.device.sleep;

import android.content.Context;
import android.content.IntentFilter;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.SleepModelSettings;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.device.sleep.SleepModeBTRepository;
import com.heytap.device.sleep.SleepModeManager;
import com.heytap.device.sleep.SleepModeRepository;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.devicemanager.processor.bean.OobeStatusBean;
import com.heytap.health.protocol.fitness.FitnessProto$SleepModelSetting;
import com.oplus.aiunit.vision.eu;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.pcj;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.concurrent.ExecutorService;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u001d\u0010\u000e\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u0017\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u001d\u0010(\u001a\u00020\u00042\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040\fH\u0002¢\u0006\u0004\b(\u0010\u000fR\u0014\u0010+\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u00100\u001a\n -*\u0004\u0018\u00010,0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/heytap/device/sleep/SleepModeManager;", "", "<init>", "()V", "", "r", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", NotificationCompat.CATEGORY_MESSAGE, "x", "(Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;)V", CmcdData.STREAMING_FORMAT_SS, CmcdData.STREAM_TYPE_LIVE, "Lkotlin/Function0;", "block", "C", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/heytap/device/sleep/a;", "q", "()Lcom/heytap/device/sleep/a;", "Lcom/heytap/databaseengine/model/SleepModelSettings;", "deviceSetting", "w", "(Lcom/heytap/databaseengine/model/SleepModelSettings;)V", "", "sleepModeChangeTime", "", "t", "(I)Z", "v", UserInfo.SEX_FEMALE, "isOpen", "updateTime", "u", "(ZI)V", ExifInterface.LONGITUDE_EAST, "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "type", "B", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;)V", Constants.EXTRA_INTENT_ACTION, "o", "b", "Lcom/heytap/device/sleep/a;", "allAppSetting", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "c", "Ljava/util/concurrent/ExecutorService;", "taskExecutor", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class SleepModeManager {

    @NotNull
    public static final SleepModeManager a;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final com.heytap.device.sleep.a allAppSetting;

    /* renamed from: c, reason: from kotlin metadata */
    public static final ExecutorService taskExecutor;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            try {
                iArr[SportHealthSetting.SLEEP_MODEL_SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportHealthSetting.USER_REST_NEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportHealthSetting.SLEEP_GOAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportHealthSetting.BED_TIME_SWITCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SportHealthSetting.BED_TIME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SportHealthSetting.CLOSE_MUSIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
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
        SleepModeManager sleepModeManager = new SleepModeManager();
        a = sleepModeManager;
        allAppSetting = new com.heytap.device.sleep.a();
        taskExecutor = iw8.e("SleepMode");
        f2b.o("SleepModeManager", "SleepModeManager init");
        sleepModeManager.l();
        eu.a(jf8.a());
        sleepModeManager.s();
    }

    public static final Unit A(SleepModelSettings sleepModelSettings) {
        a.w(sleepModelSettings);
        return Unit.INSTANCE;
    }

    public static final void D(Function0 function0) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            function0.invoke();
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl == null) {
            return;
        }
        f2b.o("SleepModeManager", "Sleep mode run task error:" + thM4892exceptionOrNullimpl);
    }

    public static final Unit G() {
        f2b.o("SleepModeManager", "Start sync all setting to device, device support sleep mode");
        com.heytap.device.sleep.a aVarQ = a.q();
        SleepModeBTRepository.Companion companion = SleepModeBTRepository.INSTANCE;
        companion.r(aVarQ.getBedTimeRemind());
        if (pcj.v()) {
            companion.w(aVarQ.getStayUpRemind());
        }
        companion.q(aVarQ.getIsCloseMusic());
        companion.v(aVarQ.getUserRestSetting());
        if (pcj.p()) {
            companion.u(aVarQ.getSleepGoal());
        }
        return Unit.INSTANCE;
    }

    public static final void m() {
        lo4.devicePrimary.nodeApi.c().observeForever(new b(new Function1() { // from class: com.oplus.aiunit.vision.f7j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SleepModeManager.n((OobeStatusBean) obj);
            }
        }));
    }

    public static final Unit n(OobeStatusBean oobeStatusBean) {
        f2b.o("SleepModeManager", "Oobe status = " + oobeStatusBean);
        if (oobeStatusBean.isOobeFinish() && (pcj.t() || pcj.s())) {
            SleepModeManager sleepModeManager = a;
            sleepModeManager.F();
            if (pcj.t()) {
                sleepModeManager.E();
            }
            SleepRemindManager.q().z();
        }
        return Unit.INSTANCE;
    }

    public static final void p(Function0 function0) {
        function0.invoke();
    }

    public static final Unit y(SleepModelSettings sleepModelSettings) {
        SleepModeBTRepository.Companion companion = SleepModeBTRepository.INSTANCE;
        if (companion.m()) {
            f2b.o("SleepModeManager", "Send resp msg to watch free for cid=73");
            companion.s();
        }
        a.w(sleepModelSettings);
        return Unit.INSTANCE;
    }

    public static final Unit z(SleepModelSettings sleepModelSettings) {
        if (!SleepModeBTRepository.INSTANCE.m()) {
            a.w(sleepModelSettings);
        }
        return Unit.INSTANCE;
    }

    public final void B(SportHealthSetting type) {
        boolean z = pcj.t() || pcj.s();
        f2b.o("SleepModeManager", "On sleep setting changed, type=" + type + ", needSync=" + z);
        switch (a.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                q().l();
                if (pcj.t()) {
                    E();
                    break;
                }
                break;
            case 2:
                q().n();
                if (z || pcj.n()) {
                    SleepModeBTRepository.INSTANCE.v(q().getUserRestSetting());
                }
                SleepRemindManager.q().z();
                break;
            case 3:
                q().k();
                if (z && pcj.p()) {
                    SleepModeBTRepository.INSTANCE.u(q().getSleepGoal());
                    break;
                }
                break;
            case 4:
            case 5:
                q().i();
                if (z) {
                    SleepModeBTRepository.INSTANCE.r(q().getBedTimeRemind());
                }
                SleepRemindManager.q().z();
                break;
            case 6:
                q().j();
                if (z) {
                    SleepModeBTRepository.INSTANCE.q(q().getIsCloseMusic());
                    break;
                }
                break;
        }
    }

    public final void C(final Function0<Unit> block) {
        taskExecutor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.l7j
            @Override // java.lang.Runnable
            public final void run() {
                SleepModeManager.D(block);
            }
        });
    }

    public final void E() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new SleepModeManager$syncAccordRestOrLinkageZenModeSetting$1(null), 3, null);
    }

    public final void F() {
        C(new Function0() { // from class: com.oplus.aiunit.vision.h7j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SleepModeManager.G();
            }
        });
    }

    public final void l() {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.e7j
            @Override // java.lang.Runnable
            public final void run() {
                SleepModeManager.m();
            }
        });
    }

    public final void o(final Function0<Unit> action) {
        ThreadUtils.doInBackground("SleepSetSync", new Runnable() { // from class: com.oplus.aiunit.vision.g7j
            @Override // java.lang.Runnable
            public final void run() {
                SleepModeManager.p(action);
            }
        });
    }

    public final com.heytap.device.sleep.a q() {
        com.heytap.device.sleep.a aVar = allAppSetting;
        aVar.g();
        return aVar;
    }

    public final void r() {
        f2b.o("SleepModeManager", "Call init sleep mode manager");
    }

    public final void s() {
        Context contextA = jf8.a();
        SleepModeManager$initSleepSettingChangeReceiver$receiver$1 sleepModeManager$initSleepSettingChangeReceiver$receiver$1 = new SleepModeManager$initSleepSettingChangeReceiver$receiver$1();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.heytap.health.ACTION_SLEEP_SETTING_CHANGED");
        orf.a(contextA, sleepModeManager$initSleepSettingChangeReceiver$receiver$1, intentFilter, 4);
    }

    public final boolean t(int sleepModeChangeTime) {
        return hnh.l().o("sleep_mode_linked_phone_zen_mode_time") == sleepModeChangeTime;
    }

    public final void u(boolean isOpen, int updateTime) {
        f2b.o("SleepModeManager", "Sleep mode linkage phone zen mode，isOpen=" + isOpen + " updateTime=" + updateTime);
        DoNotDisturbManager.i.p(isOpen, updateTime, true);
    }

    public final void v(SleepModelSettings deviceSetting) {
        boolean z;
        SleepModelSettings sleepModelSettingsC = q().getSleepModeSetting();
        f2b.c("SleepModeManager", "mergeSleepSetting appSetting:" + sleepModelSettingsC + "\ndeviceSetting:" + deviceSetting);
        boolean z2 = true;
        if (sleepModelSettingsC.getStartNow() != deviceSetting.getStartNow()) {
            sleepModelSettingsC.setStartNow(deviceSetting.getStartNow());
            z = true;
        } else {
            z = false;
        }
        if (sleepModelSettingsC.getStateSyncUpdateTime() > deviceSetting.getStateSyncUpdateTime() || sleepModelSettingsC.getStateSync() == deviceSetting.getStateSync()) {
            z2 = z;
        } else {
            sleepModelSettingsC.setStateSync(deviceSetting.getStateSync());
            sleepModelSettingsC.setStateSyncUpdateTime(deviceSetting.getStateSyncUpdateTime());
            SleepModeRepository.INSTANCE.o(deviceSetting.getStateSyncUpdateTime());
        }
        if (z2) {
            SleepModeRepository.Companion companion = SleepModeRepository.INSTANCE;
            companion.p(sleepModelSettingsC);
            companion.q(SportHealthSetting.SLEEP_MODEL_SETTINGS, "com.heytap.health.ACTION_SLEEP_SETTING_CHANGED_FROM_TP");
        }
    }

    public final void w(SleepModelSettings deviceSetting) {
        v(deviceSetting);
        if (!q().getSleepModeSetting().isSyncSleepMode()) {
            f2b.o("SleepModeManager", "On device sleep mode data, but sync zenMode is close");
            return;
        }
        f2b.o("SleepModeManager", "Linkage phone zen mode, enable=" + deviceSetting.isStartNow() + ", time=" + ((int) deviceSetting.getTimestamp()));
        int timestamp = (int) deviceSetting.getTimestamp();
        if (DoNotDisturbRepository.INSTANCE.f()) {
            u(deviceSetting.isStartNow(), timestamp);
            return;
        }
        if (!t(timestamp)) {
            u(deviceSetting.isStartNow(), timestamp);
            hnh.l().z("sleep_mode_linked_phone_zen_mode_time", timestamp);
        } else {
            f2b.o("SleepModeManager", "Device sleep mode already changed phone zen mode, changeTime=" + timestamp);
        }
    }

    public final void x(@NotNull MessageEvent msg) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(msg, "msg");
        FitnessProto$SleepModelSetting from = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            from = FitnessProto$SleepModelSetting.parseFrom(msg.getData());
            f2b.o("SleepModeManager", "On receive sleep mode msg, cid=" + msg.getCommandId() + ", data=" + o1e.c(from));
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            f2b.o("SleepModeManager", "On receive sleep mode msg, parse fail:" + thM4892exceptionOrNullimpl);
            return;
        }
        if (from == null) {
            return;
        }
        final SleepModelSettings sleepModelSettingsA = SleepModeRepository.INSTANCE.a(from);
        int commandId = msg.getCommandId();
        if (commandId != 73) {
            if (commandId != 74) {
                if (commandId == 79 || commandId == 209) {
                    C(new Function0() { // from class: com.oplus.aiunit.vision.k7j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SleepModeManager.A(sleepModelSettingsA);
                        }
                    });
                    return;
                } else if (commandId != 204) {
                    if (commandId != 205) {
                        return;
                    }
                }
            }
            C(new Function0() { // from class: com.oplus.aiunit.vision.j7j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SleepModeManager.z(sleepModelSettingsA);
                }
            });
            return;
        }
        C(new Function0() { // from class: com.oplus.aiunit.vision.i7j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SleepModeManager.y(sleepModelSettingsA);
            }
        });
    }
}
