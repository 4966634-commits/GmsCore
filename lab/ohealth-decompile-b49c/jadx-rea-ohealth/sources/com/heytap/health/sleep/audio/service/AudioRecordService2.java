package com.heytap.health.sleep.audio.service;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.session.MediaSessionService;
import androidx.work.WorkRequest;
import com.heytap.health.base.base.BaseService;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.SleepHistoryActivity;
import com.heytap.health.sleep.audio.service.AudioRecordService2;
import com.heytap.health.sleep.snore.arithmetic.OsaProcess;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.j1d;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ly8;
import com.oplus.aiunit.vision.n5d;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.pt0;
import com.oplus.aiunit.vision.tmf;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 42\u00020\u0001:\u000278B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u0003J)\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ5\u0010#\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020\t2\b\b\u0002\u0010!\u001a\u00020\t2\b\b\u0002\u0010\"\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u0003J\u0017\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010\u001aR\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u00101\u001a\b\u0018\u00010.R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u00106\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u00103\u001a\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/heytap/health/sleep/audio/service/AudioRecordService2;", "Lcom/heytap/health/base/base/BaseService;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "onUnbind", "(Landroid/content/Intent;)Z", "", "onCreate", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "onDestroy", "startAlarm", "x", "(Z)Z", "w", "outSleep", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Z)V", "k", "(I)V", "o", "v", "actionType", "startRecordResult", "audioState", "audioSaveCode", "t", "(IZZI)V", CmcdData.STREAMING_FORMAT_SS, "B", "r", "postDelayed", "z", "Lcom/oplus/aiunit/vision/pt0;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/pt0;", "audioSnoreControl", "Lcom/heytap/health/sleep/audio/service/AudioRecordService2$AudioMonitorReceiver;", "j", "Lcom/heytap/health/sleep/audio/service/AudioRecordService2$AudioMonitorReceiver;", "broadcastReceiver", "Landroid/os/Handler;", "Lkotlin/Lazy;", CmcdData.STREAM_TYPE_LIVE, "()Landroid/os/Handler;", "handler", "AudioMonitorReceiver", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AudioRecordService2 extends BaseService {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int m = 8;
    public static volatile int n = Integer.MIN_VALUE;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public pt0 audioSnoreControl;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public AudioMonitorReceiver broadcastReceiver;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy handler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ss0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AudioRecordService2.m(this.i);
        }
    });

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/sleep/audio/service/AudioRecordService2$AudioMonitorReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "(Lcom/heytap/health/sleep/audio/service/AudioRecordService2;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "f", "()V", "Lcom/oplus/aiunit/vision/tmf;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", "c", "()Lcom/oplus/aiunit/vision/tmf;", "realTimeTask", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class AudioMonitorReceiver extends BroadcastReceiver {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Lazy realTimeTask = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ys0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AudioRecordService2.AudioMonitorReceiver.e();
            }
        });

        public AudioMonitorReceiver() {
        }

        public static final Unit d(AudioRecordService2 audioRecordService2) {
            f2b.o("AudioRecordService2", "realTimeTask startTask");
            audioRecordService2.A(false);
            return Unit.INSTANCE;
        }

        public static final tmf e() {
            return new tmf();
        }

        public final tmf c() {
            return (tmf) this.realTimeTask.getValue();
        }

        public final void f() {
            c().b();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(@Nullable Context context, @Nullable Intent intent) {
            String action;
            int hour;
            if (intent == null || (action = intent.getAction()) == null) {
                return;
            }
            final AudioRecordService2 audioRecordService2 = AudioRecordService2.this;
            int iHashCode = action.hashCode();
            if (iHashCode == -2128145023) {
                if (action.equals("android.intent.action.SCREEN_OFF")) {
                    f2b.c("AudioRecordService2", "SCREEN_OFF");
                    c().b();
                    return;
                }
                return;
            }
            if (iHashCode != -1454123155) {
                if (iHashCode == 1385219113 && action.equals("action_broadcast_device_sleep_wakeup")) {
                    audioRecordService2.o();
                    return;
                }
                return;
            }
            if (action.equals("android.intent.action.SCREEN_ON")) {
                pt0 pt0Var = audioRecordService2.audioSnoreControl;
                Boolean boolValueOf = pt0Var != null ? Boolean.valueOf(pt0Var.n()) : null;
                pt0 pt0Var2 = audioRecordService2.audioSnoreControl;
                long j = pt0Var2 != null ? pt0Var2.j() : 0L;
                f2b.c("AudioRecordService2", "SCREEN_ON isRecording:" + boolValueOf + " ,durationTime:" + j);
                if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || j < 10800000 || 5 > (hour = LocalDateTime.ofInstant(Instant.ofEpochMilli(System.currentTimeMillis()), ZoneId.systemDefault()).getHour()) || hour >= 13) {
                    return;
                }
                c().a(new Function0() { // from class: com.oplus.aiunit.vision.xs0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AudioRecordService2.AudioMonitorReceiver.d(audioRecordService2);
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\u0003R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011R\u0014\u0010\u0019\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000eR\u0014\u0010\u001a\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000eR\u0014\u0010\u001b\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001c\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0011R\u0014\u0010\u001d\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u000eR\u0014\u0010\u001e\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0011R\u0014\u0010\u001f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u000eR\u0014\u0010 \u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0011R\u0014\u0010!\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u000e¨\u0006\""}, d2 = {"Lcom/heytap/health/sleep/audio/service/AudioRecordService2$a;", "", "<init>", "()V", "", "startAlarm", "", "c", "(Z)V", "e", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "", "TAG", "Ljava/lang/String;", "", "REQUEST_ID", "I", "KEY", "KEY_START_ALARM", "STATE_START", "STATE_STOP", "STATE_CHECK", "STATE_AUTOMATIC_STOP2", "STATE_DEFAULT", "BROADCAST_AUDIO", "ACTION_TYPE", "ACTION_TYPE_DEFAULT", "BROADCAST_START_RECORD_RESULT", "BROADCAST_START_RECORD_RESULT_VALUE", "BROADCAST_AUDIO_STATE", "BROADCAST_AUDIO_STATE_VALUE", "BROADCAST_STOP_RECORD_RESULT", "BROADCAST_STOP_RECORD_RESULT_VALUE", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.sleep.audio.service.AudioRecordService2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void d(Companion companion, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            companion.c(z);
        }

        public final void a() {
            Context contextA = jf8.a();
            Intent intent = new Intent(contextA, (Class<?>) AudioRecordService2.class);
            intent.putExtra("AUDIO_RECORD_KEY", 4);
            contextA.startService(intent);
        }

        public final void b() {
            Context contextA = jf8.a();
            Intent intent = new Intent(contextA, (Class<?>) AudioRecordService2.class);
            intent.putExtra("AUDIO_RECORD_KEY", 2);
            contextA.startService(intent);
        }

        public final void c(boolean startAlarm) {
            f2b.o("AudioRecordService2", "startRecord()");
            Context contextA = jf8.a();
            Intent intent = new Intent(contextA, (Class<?>) AudioRecordService2.class);
            intent.putExtra("AUDIO_RECORD_KEY", 0);
            intent.putExtra("KEY_START_ALARM", startAlarm);
            contextA.startService(intent);
        }

        public final void e() {
            Context contextA = jf8.a();
            Intent intent = new Intent(contextA, (Class<?>) AudioRecordService2.class);
            intent.putExtra("AUDIO_RECORD_KEY", 1);
            contextA.startService(intent);
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T, R> implements g98 {
        public static final b<T, R> i = new b<>();

        @Override // com.oplus.aiunit.vision.g98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer apply(Throwable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            f2b.o("AudioRecordService2", "stopRecord error:" + it.getMessage());
            return -3;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ boolean j;

        public c(boolean z) {
            this.j = z;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Integer it) {
            Intrinsics.checkNotNullParameter(it, "it");
            pt0 pt0Var = AudioRecordService2.this.audioSnoreControl;
            boolean zN = pt0Var != null ? pt0Var.n() : false;
            f2b.o("AudioRecordService2", "stopRecord code:" + it + " ,isRecording:" + zN);
            AudioRecordService2.u(AudioRecordService2.this, 3, false, zN, it.intValue(), 2, null);
            if (it.intValue() != 0) {
                AudioRecordService2.this.z(false);
                return;
            }
            OsaProcess.INSTANCE.a().g(System.currentTimeMillis() - 120000, System.currentTimeMillis());
            if (this.j) {
                iin.e(jf8.a().getString(R$string.health_sleep_snore_tips_out_sleep));
            }
            AudioRecordService2.this.z(true);
        }
    }

    public static final Handler m(final AudioRecordService2 audioRecordService2) {
        return new n5d().a("xxx", new Function1() { // from class: com.oplus.aiunit.vision.vs0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AudioRecordService2.n(this.i, (Message) obj);
            }
        });
    }

    public static final Unit n(AudioRecordService2 audioRecordService2, Message it) {
        Intrinsics.checkNotNullParameter(it, "it");
        audioRecordService2.stopSelf();
        return Unit.INSTANCE;
    }

    public static final void p(final AudioRecordService2 audioRecordService2, final boolean z) {
        f2b.o("AudioRecordService2", "isConnectDevicesAutoStopSnoringRiskEnable:" + z);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ws0
            @Override // java.lang.Runnable
            public final void run() {
                AudioRecordService2.q(z, audioRecordService2);
            }
        });
    }

    public static final void q(boolean z, AudioRecordService2 audioRecordService2) {
        if (!z) {
            pqc.d().a("moduleid", 3).a("position1", 2).a("element", 0).b();
        } else {
            audioRecordService2.A(true);
            pqc.d().a("moduleid", 3).a("position1", 2).a("element", 1).b();
        }
    }

    public static /* synthetic */ void u(AudioRecordService2 audioRecordService2, int i, boolean z, boolean z2, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        if ((i3 & 8) != 0) {
            i2 = -3;
        }
        audioRecordService2.t(i, z, z2, i2);
    }

    public static final void y(AudioRecordService2 audioRecordService2) {
        f2b.o("AudioRecordService2", "alarm callBack");
        audioRecordService2.A(false);
    }

    @SuppressLint({"CheckResult"})
    public final void A(boolean outSleep) {
        pt0 pt0Var = this.audioSnoreControl;
        if (pt0Var != null) {
            if (!pt0Var.n()) {
                stopSelf();
            } else {
                stopForeground(1);
                pt0Var.A().h0(oc0.b()).n0(b.i).d(new c(outSleep));
            }
        }
    }

    public final void B() {
        AudioMonitorReceiver audioMonitorReceiver = this.broadcastReceiver;
        if (audioMonitorReceiver != null) {
            unregisterReceiver(audioMonitorReceiver);
            AudioMonitorReceiver audioMonitorReceiver2 = this.broadcastReceiver;
            if (audioMonitorReceiver2 != null) {
                audioMonitorReceiver2.f();
            }
            this.broadcastReceiver = null;
        }
    }

    public final void k(int startId) {
        pt0 pt0Var = this.audioSnoreControl;
        boolean zN = pt0Var != null ? pt0Var.n() : false;
        f2b.o("AudioRecordService2", "checkRecordState isRecording:" + zN);
        u(this, 2, false, zN, 0, 10, null);
        if (zN) {
            return;
        }
        z(false);
    }

    public final Handler l() {
        return (Handler) this.handler.getValue();
    }

    public final void o() {
        pt0 pt0Var = this.audioSnoreControl;
        if (!(pt0Var != null ? pt0Var.n() : false)) {
            f2b.o("AudioRecordService2", "outSleep, recording is not enabled!");
            z(false);
            return;
        }
        boolean zG = ly8.g();
        f2b.o("AudioRecordService2", "out of sleep:" + zG + ", code:" + hashCode());
        if (zG) {
            pqc.d().a("moduleid", 3).a("position1", 2).a("element", 0).b();
        } else {
            ly8.n(new ci3() { // from class: com.oplus.aiunit.vision.us0
                @Override // com.oplus.aiunit.vision.ci3
                public final void onResult(Object obj) {
                    AudioRecordService2.p(this.a, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        f2b.o("AudioRecordService2", "onBind():" + hashCode());
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        f2b.o("AudioRecordService2", "onCreate():" + hashCode());
        pt0 pt0VarA = pt0.INSTANCE.a();
        this.audioSnoreControl = pt0VarA;
        if (pt0VarA != null) {
            pt0VarA.k();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f2b.o("AudioRecordService2", "onDestroy():" + hashCode());
        pt0 pt0Var = this.audioSnoreControl;
        if (pt0Var != null) {
            pt0Var.o();
        }
        B();
    }

    @Override // com.heytap.health.base.base.BaseService, android.app.Service
    public int onStartCommand(@Nullable Intent intent, int flags, int startId) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("AUDIO_RECORD_KEY", -100);
            f2b.o("AudioRecordService2", "onStartCommand() commandId:" + intExtra + " ,code:" + Integer.hashCode(intExtra));
            if (intExtra == 0) {
                x(intent.getBooleanExtra("KEY_START_ALARM", true));
            } else if (intExtra == 1) {
                A(false);
            } else if (intExtra == 2) {
                k(startId);
            } else if (intExtra == 4) {
                v(startId);
            }
        }
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(@Nullable Intent intent) {
        f2b.o("AudioRecordService2", "onUnbind():" + hashCode());
        return super.onUnbind(intent);
    }

    public final void r() {
        if (l().hasMessages(7)) {
            l().removeMessages(7);
        }
    }

    public final void s() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("action_broadcast_device_sleep_wakeup");
        AudioMonitorReceiver audioMonitorReceiver = new AudioMonitorReceiver();
        this.broadcastReceiver = audioMonitorReceiver;
        orf.a(this, audioMonitorReceiver, intentFilter, 4);
    }

    public final void t(int actionType, boolean startRecordResult, boolean audioState, int audioSaveCode) {
        Intent intent = new Intent("com.heytap.health.sleep.broadcast.audio");
        intent.setPackage(getPackageName());
        intent.putExtra("action_type", actionType);
        intent.putExtra("broadcast_start_record_result_value", startRecordResult);
        intent.putExtra("broadcast_audio_state_value", audioState);
        intent.putExtra("broadcast_stop_record_result_value", audioSaveCode);
        sendBroadcast(intent);
    }

    public final void v(int startId) {
        pt0 pt0Var = this.audioSnoreControl;
        Boolean boolValueOf = pt0Var != null ? Boolean.valueOf(pt0Var.n()) : null;
        pt0 pt0Var2 = this.audioSnoreControl;
        long j = pt0Var2 != null ? pt0Var2.j() : 0L;
        f2b.o("AudioRecordService2", "shortWakeStopRecord isRecording:" + boolValueOf + " ,durationTime:" + j);
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && j >= WorkRequest.MAX_BACKOFF_MILLIS) {
            A(false);
        } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            z(false);
        }
    }

    public final void w() {
        j1d j1dVar = j1d.a;
        String string = getString(R$string.health_sleep_snore_record_notification_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R$string.health_sleep_snore_record_notification_content);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        Notification notificationA = j1dVar.a(string, string2, SleepHistoryActivity.class);
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(j1d.SLEEP_AUDIO_NOTIFY_ID_FOREGROUND, notificationA, 128);
        } else {
            startForeground(j1d.SLEEP_AUDIO_NOTIFY_ID_FOREGROUND, notificationA);
        }
    }

    public final boolean x(boolean startAlarm) {
        pt0 pt0Var = this.audioSnoreControl;
        if (pt0Var != null ? pt0Var.n() : false) {
            f2b.o("AudioRecordService2", "recording has been started!");
            return false;
        }
        pt0 pt0Var2 = this.audioSnoreControl;
        boolean z = pt0Var2 != null ? pt0Var2.z() : false;
        pt0 pt0Var3 = this.audioSnoreControl;
        u(this, 1, z, pt0Var3 != null ? pt0Var3.n() : false, 0, 8, null);
        if (!z) {
            f2b.o("AudioRecordService2", "startRecord fail!");
            stopSelf();
            return z;
        }
        f2b.o("AudioRecordService2", "startRecord success! startAlarm:" + startAlarm);
        if (startAlarm) {
            Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.ts0
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRecordService2.y(this.i);
                }
            };
            pt0 pt0Var4 = this.audioSnoreControl;
            if (pt0Var4 != null) {
                pt0Var4.w(runnable);
            }
        }
        s();
        w();
        r();
        return z;
    }

    public final void z(boolean postDelayed) {
        f2b.o("AudioRecordService2", "stopAntiFreeze postDelayed:" + postDelayed + ", REQUEST_ID:" + n);
        if (n == Integer.MIN_VALUE) {
            stopSelf();
            return;
        }
        l().removeMessages(7);
        if (postDelayed) {
            l().sendEmptyMessageDelayed(7, MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS);
        } else {
            l().sendEmptyMessage(7);
        }
    }
}
