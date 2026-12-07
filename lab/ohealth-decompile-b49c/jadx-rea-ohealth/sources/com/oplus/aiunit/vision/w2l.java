package com.oplus.aiunit.vision;

import android.media.AudioManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.media3.common.MimeTypes;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.session.MediaSessionService;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.R$raw;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes7.dex */
public class w2l {
    public MovingGoal a;
    public HandlerThread c;
    public c d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public AudioManager r;
    public LinkedBlockingQueue<iqo> b = new LinkedBlockingQueue<>();
    public Handler k = new Handler();
    public Runnable l = new a();
    public jqo m = null;
    public boolean n = true;
    public boolean o = true;
    public boolean p = false;
    public boolean q = false;
    public AudioManager.OnAudioFocusChangeListener s = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            w2l.this.n = true;
            if (w2l.this.o) {
                return;
            }
            w2l.this.G();
        }
    }

    public class b implements AudioManager.OnAudioFocusChangeListener {
        public b() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
        }
    }

    public class c extends Handler {
        public c(@NonNull Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws InterruptedException {
            iqo iqoVar;
            super.handleMessage(message);
            switch (message.what) {
                case 1:
                    jqo jqoVar = w2l.this.m;
                    w2l w2lVar = w2l.this;
                    jqoVar.b(w2lVar.t(w2lVar.e));
                    w2l w2lVar2 = w2l.this;
                    sendEmptyMessageDelayed(2, aqo.a(w2lVar2.t(w2lVar2.e)));
                    break;
                case 2:
                    if (w2l.this.e > 1) {
                        w2l.this.m.b(R$raw.sports_voice_kms_en);
                    } else {
                        w2l.this.m.b(R$raw.sports_voice_km_en);
                    }
                    sendEmptyMessageDelayed(3, aqo.a(R$raw.sports_voice_kms_en));
                    break;
                case 3:
                    w2l.this.m.b(R$raw.sports_voice_time_use_en);
                    if (w2l.this.f != 0) {
                        sendEmptyMessageDelayed(4, aqo.a(r1));
                        break;
                    } else {
                        sendEmptyMessageDelayed(6, aqo.a(r1));
                        break;
                    }
                case 4:
                    jqo jqoVar2 = w2l.this.m;
                    w2l w2lVar3 = w2l.this;
                    jqoVar2.b(w2lVar3.t(w2lVar3.f));
                    w2l w2lVar4 = w2l.this;
                    sendEmptyMessageDelayed(5, aqo.a(w2lVar4.t(w2lVar4.f)));
                    break;
                case 5:
                    if (w2l.this.f > 1) {
                        w2l.this.m.b(R$raw.sports_voice_hours_en);
                    } else {
                        w2l.this.m.b(R$raw.sports_voice_hour_en);
                    }
                    sendEmptyMessageDelayed(6, aqo.a(R$raw.sports_voice_hours_en));
                    break;
                case 6:
                    jqo jqoVar3 = w2l.this.m;
                    w2l w2lVar5 = w2l.this;
                    jqoVar3.b(w2lVar5.t(w2lVar5.g));
                    w2l w2lVar6 = w2l.this;
                    sendEmptyMessageDelayed(7, aqo.a(w2lVar6.t(w2lVar6.g)));
                    break;
                case 7:
                    if (w2l.this.g > 1) {
                        w2l.this.m.b(R$raw.sports_voice_minutes_en);
                    } else {
                        w2l.this.m.b(R$raw.sports_voice_minute_en);
                    }
                    sendEmptyMessageDelayed(17, aqo.a(R$raw.sports_voice_minutes_en));
                    break;
                case 8:
                    jqo jqoVar4 = w2l.this.m;
                    w2l w2lVar7 = w2l.this;
                    jqoVar4.b(w2lVar7.t(w2lVar7.h));
                    w2l w2lVar8 = w2l.this;
                    sendEmptyMessageDelayed(9, aqo.a(w2lVar8.t(w2lVar8.h)));
                    break;
                case 9:
                    if (w2l.this.h > 1) {
                        w2l.this.m.b(R$raw.sports_voice_seconds_en);
                    } else {
                        w2l.this.m.b(R$raw.sports_voice_second_en);
                    }
                    if (w2l.this.a.getSportMode() != 1 && w2l.this.i <= 60) {
                        sendEmptyMessageDelayed(10, aqo.a(R$raw.sports_voice_seconds_en));
                        break;
                    }
                    break;
                case 10:
                    w2l.this.m.b(R$raw.sports_voice_avg_pace_en);
                    sendEmptyMessageDelayed(11, aqo.a(r0));
                    break;
                case 11:
                    jqo jqoVar5 = w2l.this.m;
                    w2l w2lVar9 = w2l.this;
                    jqoVar5.b(w2lVar9.t(w2lVar9.i));
                    w2l w2lVar10 = w2l.this;
                    sendEmptyMessageDelayed(12, aqo.a(w2lVar10.t(w2lVar10.i)));
                    break;
                case 12:
                    if (w2l.this.i > 1) {
                        w2l.this.m.b(R$raw.sports_voice_minutes_en);
                    } else {
                        w2l.this.m.b(R$raw.sports_voice_minute_en);
                    }
                    sendEmptyMessageDelayed(18, aqo.a(R$raw.sports_voice_minutes_en));
                    break;
                case 13:
                    jqo jqoVar6 = w2l.this.m;
                    w2l w2lVar11 = w2l.this;
                    jqoVar6.b(w2lVar11.t(w2lVar11.j));
                    w2l w2lVar12 = w2l.this;
                    sendEmptyMessageDelayed(14, aqo.a(w2lVar12.t(w2lVar12.j)));
                    break;
                case 14:
                    if (w2l.this.j <= 1) {
                        w2l.this.m.b(R$raw.sports_voice_second_en);
                        break;
                    } else {
                        w2l.this.m.b(R$raw.sports_voice_seconds_en);
                        break;
                    }
                case 15:
                    w2l.this.B();
                    try {
                        w2l.this.q = true;
                        iqoVar = (iqo) w2l.this.b.take();
                    } catch (InterruptedException e) {
                        f2b.g("SportsSpeaker", e.getMessage());
                        iqoVar = null;
                    }
                    w2l.this.q = false;
                    w2l.this.C();
                    w2l.this.z(iqoVar);
                    if (iqoVar != null) {
                        if (!iqoVar.c()) {
                            sendEmptyMessageDelayed(15, iqoVar.a());
                            break;
                        } else {
                            sendEmptyMessageDelayed(16, iqoVar.a() + 500);
                            break;
                        }
                    }
                    break;
                case 16:
                    w2l.this.A();
                    break;
                case 17:
                    w2l.this.m.b(R$raw.sports_voice_and);
                    sendEmptyMessageDelayed(8, aqo.a(r0));
                    break;
                case 18:
                    w2l.this.m.b(R$raw.sports_voice_and);
                    sendEmptyMessageDelayed(13, aqo.a(r0));
                    break;
            }
        }
    }

    public w2l(MovingGoal movingGoal) {
        f2b.o("SportsSpeaker", "SportsSpeaker");
        this.a = movingGoal;
        w(movingGoal);
    }

    public final void A() throws InterruptedException {
        f2b.o("SportsSpeaker", "release");
        B();
        this.r = null;
        jqo jqoVar = this.m;
        if (jqoVar != null) {
            jqoVar.f();
        }
        HandlerThread handlerThread = this.c;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            try {
                this.c.join();
                this.c = null;
                this.d = null;
            } catch (InterruptedException e) {
                f2b.g("SportsSpeaker", e.getMessage());
            }
        }
    }

    public final void B() {
        this.r.abandonAudioFocus(this.s);
        f2b.o("SportsSpeaker", "releaseAudioFocus");
    }

    public final void C() {
        f2b.o("SportsSpeaker", "requestAudioFocus");
        this.r.requestAudioFocus(this.s, 3, 3);
    }

    public void D() {
        f2b.o("SportsSpeaker", "resume");
        if (this.a == null) {
            f2b.g("SportsSpeaker", "mMovingGoal == null");
        } else {
            this.b.add(new iqo(3, aqo.a(R$raw.sports_voice_run_resume_en)));
        }
    }

    public void E() {
        f2b.o("SportsSpeaker", TtmlNode.START);
        if (this.a == null) {
            f2b.g("SportsSpeaker", "mMovingGoal == null");
        } else {
            this.b.add(new iqo(1, aqo.a(R$raw.sports_voice_start_sport_en), true));
        }
    }

    public void F() {
        f2b.o("SportsSpeaker", "stop");
        Handler handler = this.k;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.k = null;
        }
        this.d.removeCallbacksAndMessages(null);
        if (this.a == null) {
            f2b.g("SportsSpeaker", "mMovingGoal == null");
        } else {
            if (this.q) {
                this.b.add(new iqo(4, aqo.a(R$raw.sports_voice_run_stop_en), true));
                return;
            }
            this.b.clear();
            this.b.add(new iqo(4, aqo.a(R$raw.sports_voice_run_stop_en), true));
            this.d.sendEmptyMessage(15);
        }
    }

    public void G() {
        f2b.g("SportsSpeaker", "weakGpsSignal");
        if (this.n) {
            this.n = false;
            this.o = false;
            Handler handler = this.k;
            if (handler != null) {
                handler.postDelayed(this.l, MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS);
            }
            this.b.add(new iqo(5, aqo.a(R$raw.sports_voice_gps_weak_en)));
            f2b.g("SportsSpeaker", "weakGpsSignal speak");
        }
    }

    public final long r() {
        long jA = (this.a.getSportMode() == 1 ? aqo.a(R$raw.sports_voice_walk_already_en) : aqo.a(R$raw.sports_voice_run_already_en)) + 500 + aqo.a(t(this.e)) + aqo.a(R$raw.sports_voice_kms_en) + aqo.a(R$raw.sports_voice_time_use_en);
        if (this.f != 0) {
            jA = jA + aqo.a(t(r0)) + aqo.a(R$raw.sports_voice_hours_en);
        }
        int i = R$raw.sports_voice_minutes_en;
        int i2 = R$raw.sports_voice_and;
        int i3 = R$raw.sports_voice_seconds_en;
        long jA2 = jA + aqo.a(t(this.g)) + aqo.a(i) + aqo.a(i2) + aqo.a(t(this.h)) + aqo.a(i3);
        return (this.a.getSportMode() == 1 || this.i > 60) ? jA2 : jA2 + aqo.a(R$raw.sports_voice_avg_pace_en) + aqo.a(t(this.i)) + aqo.a(i) + aqo.a(i2) + aqo.a(t(this.j)) + aqo.a(i3);
    }

    public void s(int i, int i2) {
        if (this.a.getSportMode() == 10) {
            return;
        }
        int i3 = i + 1;
        this.e = i3;
        if (i3 <= 60 && i2 < 216000) {
            if (i2 >= 3600) {
                int i4 = i2 / 3600;
                this.f = i4;
                int i5 = i2 - (i4 * 3600);
                this.g = i5 / 60;
                this.h = i5 % 60;
            } else {
                this.f = 0;
                this.g = i2 / 60;
                this.h = i2 % 60;
            }
            int i6 = i2 / i3;
            this.i = i6 / 60;
            this.j = i6 % 60;
            f2b.c("SportsSpeaker", "mKmCount: " + this.e);
            f2b.c("SportsSpeaker", "mDurationHour: " + this.f);
            f2b.c("SportsSpeaker", "mDurationMin: " + this.g);
            f2b.c("SportsSpeaker", "mDurationSec: " + this.h);
            f2b.c("SportsSpeaker", "mPaceMin: " + this.i);
            f2b.c("SportsSpeaker", "mPaceSec: " + this.j);
            this.b.add(new iqo(9, r()));
        }
    }

    public final int t(int i) {
        return v9k.a().getResources().getIdentifier("sports_voice_" + i + "_en", ResourcesUtil.ResourceType.RAW, v9k.a().getPackageName());
    }

    public void u(double d, int i) {
        if (this.a.getGoalType() == -1 || this.a.getSportMode() == 10) {
            return;
        }
        f2b.c("SportsSpeaker", "goalCompleted enter ");
        this.b.add(new iqo(8, aqo.a(R$raw.sports_voice_goal_complete_en)));
    }

    public void v() {
        if (this.a.getGoalType() == -1 || this.a.getSportMode() == 10) {
            return;
        }
        f2b.c("SportsSpeaker", "halfGoalCompleted enter ");
        this.b.add(new iqo(7, aqo.a(R$raw.sports_voice_half_goal_en)));
    }

    public final void w(MovingGoal movingGoal) {
        this.m = new jqo(v9k.a());
        this.a = movingGoal;
        HandlerThread handlerThread = new HandlerThread(System.currentTimeMillis() + "");
        this.c = handlerThread;
        handlerThread.start();
        this.d = new c(this.c.getLooper());
        this.p = true;
        this.r = (AudioManager) v9k.a().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.d.sendEmptyMessage(15);
    }

    public void x() {
        f2b.g("SportsSpeaker", "normalGps");
        if (this.o) {
            return;
        }
        this.o = true;
        this.n = true;
        Handler handler = this.k;
        if (handler != null) {
            handler.removeCallbacks(this.l);
        }
        f2b.g("SportsSpeaker", "normalGps speak");
        this.b.add(new iqo(6, aqo.a(R$raw.sports_voice_gps_recover_en)));
    }

    public void y() {
        f2b.o("SportsSpeaker", "pause");
        if (this.a == null) {
            f2b.g("SportsSpeaker", "mMovingGoal == null");
            return;
        }
        this.o = true;
        this.n = true;
        Handler handler = this.k;
        if (handler != null) {
            handler.removeCallbacks(this.l);
        }
        this.b.add(new iqo(2, aqo.a(R$raw.sports_voice_run_pause_en)));
    }

    public final void z(iqo iqoVar) {
        if (iqoVar == null) {
            return;
        }
        switch (iqoVar.b()) {
            case 1:
                this.m.b(R$raw.sports_voice_start_sport_en);
                break;
            case 2:
                if (this.a.getSportMode() != 1) {
                    this.m.b(R$raw.sports_voice_run_pause_en);
                    break;
                } else {
                    this.m.b(R$raw.sports_voice_walk_pause_en);
                    break;
                }
            case 3:
                if (this.a.getSportMode() != 1) {
                    this.m.b(R$raw.sports_voice_run_resume_en);
                    break;
                } else {
                    this.m.b(R$raw.sports_voice_walk_resume_en);
                    break;
                }
            case 4:
                if (this.a.getSportMode() != 1) {
                    this.m.b(R$raw.sports_voice_run_stop_en);
                    break;
                } else {
                    this.m.b(R$raw.sports_voice_walk_stop_en);
                    break;
                }
            case 5:
                this.m.b(R$raw.sports_voice_gps_weak_en);
                break;
            case 6:
                this.m.b(R$raw.sports_voice_gps_recover_en);
                break;
            case 7:
                f2b.c("SportsSpeaker", "halfGoalCompleted play");
                this.m.b(R$raw.sports_voice_half_goal_en);
                break;
            case 8:
                f2b.c("SportsSpeaker", "GoalCompleted play ");
                this.m.b(R$raw.sports_voice_goal_complete_en);
                break;
            case 9:
                if (this.a.getSportMode() != 1) {
                    this.m.b(R$raw.sports_voice_run_already_en);
                    this.d.sendEmptyMessageDelayed(1, aqo.a(r0));
                    break;
                } else {
                    this.m.b(R$raw.sports_voice_walk_already_en);
                    this.d.sendEmptyMessageDelayed(1, aqo.a(r0));
                    break;
                }
        }
    }
}
