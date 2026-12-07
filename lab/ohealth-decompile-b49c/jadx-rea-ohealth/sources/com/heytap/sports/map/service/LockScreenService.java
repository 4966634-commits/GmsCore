package com.heytap.sports.map.service;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import android.os.Build;
import android.os.IBinder;
import androidx.core.os.BuildCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.common.C;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.health.sport.services.PhoneSportCastNotificationService;
import com.heytap.sports.R$string;
import com.heytap.sports.map.ui.activity.SportLockScreenActivity;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fwk;
import com.oplus.aiunit.vision.g8k;
import com.oplus.aiunit.vision.jge;
import com.oplus.aiunit.vision.l0b;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.uyk;
import com.oplus.aiunit.vision.v9k;
import com.oplus.aiunit.vision.vyk;
import com.oplus.aiunit.vision.yyk;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes7.dex */
public class LockScreenService extends Service {
    public l0b i;
    public Intent j;
    public int o;
    public int p;
    public vyk q;
    public PhoneSportCastNotificationService r;
    public DecimalFormat t;
    public String k = "0.00";
    public String l = "0:00";
    public String m = "0:00";
    public String n = "0";
    public final Function0<Unit> s = new Function0() { // from class: com.oplus.aiunit.vision.n0b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.i.s();
        }
    };
    public BroadcastReceiver u = new a();
    public g8k.b v = new b();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws PendingIntent.CanceledException {
            f2b.c("LockScreenService", "mScreenOffReceiver onReceive()");
            if (intent == null || intent.getAction() == null) {
                return;
            }
            if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
                f2b.c("LockScreenService", "mScreenOffReceiver");
                g8k.c0().addSportDataChangeListener(LockScreenService.this.v);
                if (LockScreenService.this.t()) {
                    LockScreenService.this.y();
                } else {
                    LockScreenService.this.w(context);
                }
            }
            if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
                g8k.c0().removeSportDataChangeListener(LockScreenService.this.v);
            }
            if (intent.getAction().equals("com.heytap.sports.phone.ACTION_REFRESH_FGS_NOTIFICATION")) {
                LockScreenService.this.y();
            }
        }
    }

    public class b implements g8k.b {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.g8k.b
        public void B3(int i, vyk vykVar) {
            MovingGoal movingGoal;
            LockScreenService.this.o = i;
            LockScreenService.this.q = vykVar;
            LockScreenService.this.l = yyk.r(i);
            double dDoubleValue = fwk.c(Double.valueOf(vykVar.b())).doubleValue();
            LockScreenService.this.p(dDoubleValue);
            LockScreenService lockScreenService = LockScreenService.this;
            lockScreenService.k = lockScreenService.t.format(dDoubleValue);
            if (LockScreenService.this.j != null && (movingGoal = (MovingGoal) LockScreenService.this.j.getParcelableExtra("EXTRA_KEY_MOVEMENT_GOAL")) != null && movingGoal.getSportMode() == 1) {
                LockScreenService.this.n = yyk.i((int) vykVar.d());
            }
            LockScreenService.this.y();
        }

        @Override // com.oplus.aiunit.vision.g8k.b
        public void I9() {
        }

        @Override // com.oplus.aiunit.vision.g8k.b
        public void J2() {
        }

        @Override // com.oplus.aiunit.vision.g8k.b
        public void L5() {
        }

        @Override // com.oplus.aiunit.vision.g8k.b
        public void Q8() {
        }

        @Override // com.oplus.aiunit.vision.g8k.b
        public void o7(Location location) {
        }

        @Override // com.oplus.aiunit.vision.g8k.b
        public void onGpsStatusChanged(int i) {
        }

        @Override // com.oplus.aiunit.vision.g8k.b
        public void q7(int i) {
            f2b.o("LockScreenService", "onPaceUpdated:" + i);
            LockScreenService.this.p = i;
            LockScreenService.this.m = yyk.q(i);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        f2b.o("LockScreenService", "onBind:");
        this.j = intent;
        l0b l0bVar = this.i;
        if (l0bVar == null || intent == null) {
            return null;
        }
        l0bVar.d((MovingGoal) intent.getParcelableExtra("EXTRA_KEY_MOVEMENT_GOAL"));
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        f2b.o("LockScreenService", " onCreate");
        super.onCreate();
        q();
        r();
        this.m = getString(R$string.sports_pace_none);
        g8k.c0().addSportDataChangeListener(this.v);
        this.i = new l0b(this);
        jge.a.a(this.s);
        u();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f2b.o("LockScreenService", "onDestroy");
        g8k.c0().removeSportDataChangeListener(this.v);
        jge.a.c(this.s);
        unregisterReceiver(this.u);
        v();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        f2b.o("LockScreenService", "onStartCommand");
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        f2b.o("LockScreenService", "onUnbind:");
        return super.onUnbind(intent);
    }

    public final void p(double d) {
        if (d >= 100.0d) {
            this.t.setMinimumFractionDigits(1);
            this.t.setMaximumFractionDigits(1);
        } else {
            this.t.setMinimumFractionDigits(2);
            this.t.setMaximumFractionDigits(2);
        }
    }

    public final void q() {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance();
        this.t = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.t.setMaximumFractionDigits(2);
        this.t.setRoundingMode(RoundingMode.DOWN);
    }

    public final void r() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("com.heytap.sports.phone.ACTION_REFRESH_FGS_NOTIFICATION");
        orf.a(this, this.u, intentFilter, 2);
    }

    public final /* synthetic */ Unit s() {
        y();
        return Unit.INSTANCE;
    }

    public final boolean t() {
        return this.i.c();
    }

    public final void u() {
        Intent intent = new Intent();
        intent.setAction("local_broad_start_sport");
        LocalBroadcastManager.getInstance(v9k.a()).sendBroadcast(intent);
    }

    public final void v() {
        Intent intent = new Intent();
        intent.setAction("local_broad_stop_sport");
        LocalBroadcastManager.getInstance(v9k.a()).sendBroadcast(intent);
    }

    public final void w(Context context) throws PendingIntent.CanceledException {
        if (this.j != null) {
            Intent intent = new Intent(context, (Class<?>) SportLockScreenActivity.class);
            intent.putExtra("EXTRA_KEY_MOVEMENT_GOAL", (MovingGoal) this.j.getParcelableExtra("EXTRA_KEY_MOVEMENT_GOAL"));
            intent.addFlags(268435456);
            PendingIntent activity = PendingIntent.getActivity(context, UUID.randomUUID().hashCode(), intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
            if (activity == null) {
                f2b.g("LockScreenService", "startMovingActivity pendingIntent is null");
                return;
            }
            try {
                activity.send();
            } catch (PendingIntent.CanceledException e) {
                f2b.g("LockScreenService", e.getMessage());
            }
        }
    }

    public final boolean x(int i, boolean z) {
        if (this.q == null) {
            return false;
        }
        if (this.r == null) {
            Object objNavigation = u1.c().a("/sport_cast/PhoneSportCastNotificationService").navigation();
            if (objNavigation instanceof PhoneSportCastNotificationService) {
                this.r = (PhoneSportCastNotificationService) objNavigation;
            }
        }
        if (this.r == null) {
            return false;
        }
        uyk uykVar = new uyk(this.q.d(), this.q.b(), this.q.a(), this.q.e(), this.o);
        Intent intent = this.j;
        Notification notificationC1 = this.r.C1(this, uykVar, this.p, i, z, intent == null ? null : (MovingGoal) intent.getParcelableExtra("EXTRA_KEY_MOVEMENT_GOAL"));
        if (notificationC1 == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(2, notificationC1, 256);
            return true;
        }
        startForeground(2, notificationC1);
        return true;
    }

    public final void y() {
        if (this.j != null) {
            boolean isPause = g8k.c0().getIsPause();
            MovingGoal movingGoal = (MovingGoal) this.j.getParcelableExtra("EXTRA_KEY_MOVEMENT_GOAL");
            if (movingGoal == null || !x(movingGoal.getSportMode(), isPause)) {
                if (movingGoal == null || movingGoal.getSportMode() != 1) {
                    this.i.g(this.k, this.l, this.m, isPause);
                } else {
                    this.i.h(this.k, this.l, this.n, isPause);
                }
                this.i.e();
            }
        }
    }
}
