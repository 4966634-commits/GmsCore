package com.heytap.health.menstrual_period.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual_period.device.CycleDeviceApi;
import com.heytap.health.menstrual_period.notify.MenstrualAlarmImpl;
import com.heytap.health.menstrual_period.receiver.CycleUpdateReceiver;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.orf;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0003R\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/menstrual_period/receiver/CycleUpdateReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "g", "d", "Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "f", "()Lcom/heytap/health/menstrual_period/device/CycleDeviceApi;", "cycleDeviceApi", "Lcom/heytap/health/menstrual/inter/MenstrualAlarmService;", "b", "getAlarmService", "()Lcom/heytap/health/menstrual/inter/MenstrualAlarmService;", "alarmService", "c", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CycleUpdateReceiver extends BroadcastReceiver {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleDeviceApi;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy alarmService;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/menstrual_period/receiver/CycleUpdateReceiver$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/menstrual_period/receiver/CycleUpdateReceiver;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Lcom/heytap/health/menstrual_period/receiver/CycleUpdateReceiver;", "receiver", "", "b", "(Landroid/content/Context;Lcom/heytap/health/menstrual_period/receiver/CycleUpdateReceiver;)V", "", "TAG", "Ljava/lang/String;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.menstrual_period.receiver.CycleUpdateReceiver$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final CycleUpdateReceiver a(@Nullable Context context) {
            f2b.o("CycleUpdateReceiver", "initReceiver context:" + context);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (context == null) {
                return null;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("action_menstrual_symptom_changed");
            intentFilter.addAction("action_menstrual_cycle_changed");
            CycleUpdateReceiver cycleUpdateReceiver = new CycleUpdateReceiver(defaultConstructorMarker);
            orf.a(context, cycleUpdateReceiver, intentFilter, 4);
            return cycleUpdateReceiver;
        }

        @JvmStatic
        public final void b(@Nullable Context context, @Nullable CycleUpdateReceiver receiver) {
            f2b.o("CycleUpdateReceiver", "unRegisterReceiver");
            if (receiver == null || context == null) {
                return;
            }
            try {
                context.unregisterReceiver(receiver);
            } catch (IllegalArgumentException e) {
                f2b.g("CycleUpdateReceiver", "unRegisterReceiver error:" + e.getMessage());
            }
        }

        public Companion() {
        }
    }

    public /* synthetic */ CycleUpdateReceiver(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final MenstrualAlarmImpl c() {
        return new MenstrualAlarmImpl();
    }

    public static final CycleDeviceApi e() {
        return new CycleDeviceApi();
    }

    public final void d() {
        f2b.o("CycleUpdateReceiver", "askDeviceCycleData");
        f().m0();
    }

    public final CycleDeviceApi f() {
        return (CycleDeviceApi) this.cycleDeviceApi.getValue();
    }

    public final void g() {
        f2b.o("CycleUpdateReceiver", "syncDeviceSymptomData");
        f().n0(false);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        String action;
        if (intent == null || (action = intent.getAction()) == null) {
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode == -1597836424) {
            if (action.equals("action_menstrual_cycle_changed")) {
                f2b.o("CycleUpdateReceiver", "obtain device cycle changed notify");
                d();
                return;
            }
            return;
        }
        if (iHashCode == 174965371 && action.equals("action_menstrual_symptom_changed")) {
            f2b.o("CycleUpdateReceiver", "obtain device symptom change");
            g();
        }
    }

    private CycleUpdateReceiver() {
        this.cycleDeviceApi = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ql4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CycleUpdateReceiver.e();
            }
        });
        this.alarmService = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rl4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CycleUpdateReceiver.c();
            }
        });
    }
}
