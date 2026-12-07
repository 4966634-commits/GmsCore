package com.oplus.aiunit.vision;

import android.content.Context;
import android.location.Location;
import android.os.Message;
import android.os.SystemClock;
import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.video.AudioStats;
import com.google.android.gms.maps.model.LatLng;
import com.heytap.health.sport.model.MovingGoal;
import com.heytap.sports.map.model.TrackPoint;
import com.oplus.aiunit.vision.hz;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class m0f extends vxk implements hz.a {
    public float A;
    public double B;
    public final int C;
    public xae D;
    public rs9<Location> E;
    public final int c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public double i;
    public double j;
    public double k;
    public double l;
    public boolean m;
    public boolean n;
    public int o;
    public boolean p;
    public yd5 q;
    public boolean r;
    public hz s;
    public boolean t;
    public boolean u;
    public int v;
    public List<TrackPoint> w;
    public b x;
    public LatLng y;
    public double z;

    public class a implements rs9<Location> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.rs9
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Location location) {
            m0f.this.l(location);
        }
    }

    public interface b {
        void a(double d);

        void b(vyk vykVar, long j);

        void c();

        void d(Location location);

        void e();

        void f(TrackPoint trackPoint);
    }

    public m0f(Context context, MovingGoal movingGoal) throws NumberFormatException {
        super(context);
        this.c = 3;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.h = 0L;
        this.i = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.j = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.k = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.l = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.m = false;
        this.n = false;
        this.p = false;
        this.r = false;
        this.t = false;
        this.v = 0;
        this.w = new ArrayList();
        this.z = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.A = 0.0f;
        this.B = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.C = 20;
        this.E = new a();
        this.o = movingGoal.getSportMode();
        this.t = n();
        this.q = bdl.i().j().b();
        e(this.o);
        this.u = hnh.l().h("open_phone_step_counter", true);
        hz hzVar = new hz();
        this.s = hzVar;
        this.r = hzVar.a();
        double d = Double.parseDouble(hnh.l().u("home_rank_latitude", GLUtils.VERSION_UNKNOWN));
        double d2 = Double.parseDouble(hnh.l().u("home_rank_longtitude", GLUtils.VERSION_UNKNOWN));
        if (d <= AudioStats.AUDIO_AMPLITUDE_NONE || d2 <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            return;
        }
        this.y = new LatLng(d, d2);
    }

    public void A(int i) {
        f2b.o("ProfessionalMode", "stopSport : step = " + i);
        this.q.R();
        this.m = true;
        if (this.o != 10) {
            j0b.a().b().X3(0);
            j0b.a().b().M0(this.E);
        }
        if (this.r) {
            this.s.b();
        }
        if (this.a.hasMessages(313)) {
            this.a.removeMessages(313);
        }
    }

    public void B(int i) {
        f2b.c("ProfessionalMode", "stopSport : step = " + i);
        this.m = true;
        this.q.R();
        if (this.o != 10) {
            j0b.a().b().X3(0);
            j0b.a().b().M0(this.E);
        }
        if (this.r) {
            this.s.b();
        }
    }

    public final void C(int i, int i2, long j) {
        f2b.c("ProfessionalMode", "updateData endter step = " + i + "， mCurrStep = " + this.e + "， mOffsetStep = " + this.d);
        long j2 = (long) i;
        this.f = j2;
        if (this.d == 0 && i > 1) {
            this.d = i - 1;
        }
        if (this.m) {
            if (this.u) {
                this.q.U((int) j2, i2);
            }
            if (j2 - this.d > 0) {
                synchronized (this) {
                    try {
                        if (this.p) {
                            this.p = false;
                            p();
                        }
                    } finally {
                    }
                }
            }
        } else {
            long j3 = j2 - this.d;
            this.e += j3;
            this.h = (this.h + System.currentTimeMillis()) - this.g;
            this.g = System.currentTimeMillis();
            f2b.c("ProfessionalMode", "updateData step = " + i + "， mCurrStep = " + this.e + "， mOffsetStep = " + this.d);
            h(j3, i2, j);
        }
        this.d = j2;
    }

    @Override // com.oplus.aiunit.vision.hz.a
    public void a(double d) {
        f2b.c("onAltitudeChanged", d + "");
        b bVar = this.x;
        if (bVar != null) {
            bVar.a(d);
        }
    }

    @Override // com.oplus.aiunit.vision.vxk
    public void b(Message message) {
        f2b.c("ProfessionalMode", "handleMessage = " + message.what);
        switch (message.what) {
            case 311:
                f2b.c("ProfessionalMode", "handleMessage = CHANGE_GPS_STATUS_NO_GPS");
                x(false);
                this.z = this.j;
                break;
            case 312:
                f2b.c("ProfessionalMode", "handleMessage = CHANGE_GPS_STATUS_RECOVER_GPS");
                x(true);
                double d = this.j - this.z;
                double d2 = this.B;
                if (d < d2) {
                    this.l += d2 - d;
                }
                this.B = AudioStats.AUDIO_AMPLITUDE_NONE;
                this.z = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case 313:
                f2b.c("ProfessionalMode", "handleMessage = CPS_STATUS_CHECK");
                if (this.n) {
                    x(false);
                    this.z = this.j;
                }
                b bVar = this.x;
                if (bVar != null) {
                    bVar.c();
                    break;
                }
                break;
        }
    }

    @Override // com.oplus.aiunit.vision.vxk
    public void c(int i, int i2, long j) {
        super.c(i, i2, j);
        f2b.c("ProfessionalMode", "update: step = " + i + "， state = " + i2);
        C(i, i2, j);
    }

    public final void e(int i) {
        this.A = 25.0f;
    }

    public final double f(Location location) {
        f2b.c("ProfessionalMode", "calGpsDistance enter");
        LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
        if (this.w.size() <= 3) {
            TrackPoint trackPoint = new TrackPoint(latLng, SystemClock.elapsedRealtime(), location.getSpeed(), location.getBearing(), o());
            this.w.add(trackPoint);
            r(trackPoint);
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        float fA = fi8.a(this.w.get(r0.size() - 1).getLocation(), latLng);
        if (i(fA)) {
            f2b.c("ProfessionalMode", "calGpsDistance return for distanceFilter, distance =" + fA);
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        f2b.c("ProfessionalMode", "calGpsDistance distance =" + fA);
        ArrayList arrayList = new ArrayList();
        for (int i = 3; i >= 0; i--) {
            if (i != 0) {
                List<TrackPoint> list = this.w;
                arrayList.add(list.get(list.size() - i).getLocation());
            } else {
                arrayList.add(latLng);
            }
        }
        List<LatLng> listG = this.D.g(arrayList);
        if (listG.size() != 0) {
            f2b.c("ProfessionalMode", "calGpsDistance save point =" + this.w.size());
            TrackPoint trackPoint2 = new TrackPoint(listG.get(listG.size() + (-1)), SystemClock.elapsedRealtime(), location.getSpeed(), location.getBearing(), false);
            this.w.add(trackPoint2);
            r(trackPoint2);
            if (this.w.size() > 21) {
                this.w.remove(0);
            }
        } else {
            f2b.c("ProfessionalMode", "calGpsDistance save point error");
        }
        LatLng location2 = this.w.get(r12.size() - 2).getLocation();
        List<TrackPoint> list2 = this.w;
        return fi8.a(location2, list2.get(list2.size() - 1).getLocation());
    }

    public final void g(Location location) {
        m0f m0fVar;
        f2b.c("ProfessionalMode", "checkAccuracy enter");
        if (location.getAccuracy() >= 35.0f) {
            if (this.n || !this.a.hasMessages(311)) {
                f2b.c("ProfessionalMode", "checkAccuracy >35 send msg no gps");
                this.a.sendEmptyMessageDelayed(311, 10000L);
                return;
            }
            return;
        }
        f2b.c("ProfessionalMode", "checkAccuracy <35 mMapDistance :" + this.l + ", mDistance:" + this.j);
        this.l = this.j;
        double dF = f(location);
        this.B = dF / 1000.0d;
        f2b.c("ProfessionalMode", "checkAccuracy mMapIncrease: " + this.B);
        if (dF <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            f2b.c("ProfessionalMode", "calGpsDistance distance incer is 0,send msg no gps Delayed");
            this.a.sendEmptyMessageDelayed(311, 10000L);
            return;
        }
        if (this.n) {
            this.j += this.B;
            m0fVar = this;
            m0fVar.h(0L, this.o, 0L);
        } else {
            this.a.sendEmptyMessage(312);
            f2b.c("ProfessionalMode", "checkAccuracy send recover gps");
            m0fVar = this;
        }
        f2b.c("ProfessionalMode", "checkAccuracy <35 after calGpsDistance mMapDistance :" + m0fVar.l + ", mDistance:" + m0fVar.j);
        if (m0fVar.a.hasMessages(311)) {
            m0fVar.a.removeMessages(311);
            f2b.c("ProfessionalMode", "checkAccuracy send remove no gps");
        }
    }

    public final void h(long j, int i, long j2) {
        double dF;
        f2b.c("ProfessionalMode", "distanceAndCalories  increment:" + j);
        if ((this.n || i == 3) && this.t) {
            f2b.c("ProfessionalMode", "distanceAndCalories  mDistance:" + this.j + "  mLastTimeCalcDistance:" + this.k);
            dF = this.j - this.k;
            if (dF < AudioStats.AUDIO_AMPLITUDE_NONE) {
                dF = 0.0d;
            }
        } else {
            f2b.c("ProfessionalMode", "distanceAndCalories noGpsSignal mDistance:" + this.j);
            dF = kel.f(j, i);
            this.j = this.j + dF;
            f2b.c("ProfessionalMode", "distanceAndCalories noGpsSignal mDistance:" + this.j);
        }
        f2b.c("ProfessionalMode", "distanceAndCalories  disIncrement:" + dF);
        this.k = this.j;
        this.i = this.i + kel.d(dF, i, AudioStats.AUDIO_AMPLITUDE_NONE);
        if (this.u) {
            this.q.a0((int) this.f, i, dF);
        }
        if (this.x != null) {
            this.x.b(new vyk(this.e, this.j, this.i), j2);
        }
    }

    public final boolean i(double d) {
        if (d < 0.5d) {
            f2b.v("ProfessionalMode", "ProfessionalMode distanceFilter distance is small than 0.5.");
            return true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        List<TrackPoint> list = this.w;
        return ((float) (d / (((double) (jElapsedRealtime - list.get(list.size() - 1).getTimeStamp())) / 1000.0d))) >= this.A;
    }

    public int j() {
        return this.w.size();
    }

    public int k() {
        if (this.m) {
            return 0;
        }
        return this.o;
    }

    public final void l(Location location) {
        if (location == null) {
            f2b.v("ProfessionalMode", "[handleNewLocation] location is null!");
            return;
        }
        f2b.c("ProfessionalMode", "handleNewLocation location = " + location);
        if (this.m) {
            return;
        }
        if (this.a.hasMessages(313)) {
            this.a.removeMessages(313);
        }
        this.a.sendEmptyMessageDelayed(313, 15000L);
        g(location);
        q(location);
    }

    public final void m(int i) {
        f2b.o("ProfessionalMode", "init : step = " + i);
        this.g = System.currentTimeMillis();
        long j = (long) i;
        this.d = j;
        this.f = j;
        xae xaeVar = new xae();
        this.D = xaeVar;
        xaeVar.k(3);
        this.m = false;
    }

    public final boolean n() {
        int i = this.o;
        return i == 1 || i == 2 || i == 3;
    }

    public boolean o() {
        return this.m;
    }

    public final void p() {
        f2b.c("ProfessionalMode", "notifyMovementDataChanged listener  is null");
        b bVar = this.x;
        if (bVar != null) {
            bVar.e();
        } else {
            f2b.c("ProfessionalMode", "notifyAutoPauseRecover listener  is null");
        }
    }

    public final void q(Location location) {
        f2b.c("ProfessionalMode", "notifyMovementDataChanged size  enter");
        b bVar = this.x;
        if (bVar != null) {
            bVar.d(location);
        } else {
            f2b.c("ProfessionalMode", "notifyMovementDataChanged listener  is null");
        }
    }

    public final void r(TrackPoint trackPoint) {
        f2b.c("ProfessionalMode", "notifyNewTrackPoint listener  enter");
        b bVar = this.x;
        if (bVar != null) {
            bVar.f(trackPoint);
        } else {
            f2b.c("ProfessionalMode", "notifyNewTrackPoint listener  is null");
        }
    }

    public void s() {
        f2b.c("ProfessionalMode", "onStepCounterClean");
        this.d = 0L;
    }

    public void setProfessionalModeListener(b bVar) {
        this.x = bVar;
    }

    public final void t() {
        this.w.clear();
        x(false);
        f2b.c("ProfessionalMode", "pauseGPSCalDistance clear mCoordinateLists");
    }

    public void u(int i) {
        this.m = true;
        this.q.K();
        f2b.o("ProfessionalMode", "pauseSport : step = " + i);
        t();
        this.e = (this.e + ((long) i)) - this.d;
        this.h = (this.h + System.currentTimeMillis()) - this.g;
        f2b.c("DURATION_BUG mShowDuration", this.v + "");
    }

    public void v(int i) {
        f2b.o("ProfessionalMode", "recoverSport : step = " + i);
        this.q.Q();
        this.m = false;
        this.d = (long) i;
        this.g = System.currentTimeMillis();
        if (this.o != 10) {
            this.a.sendEmptyMessageDelayed(313, 15000L);
        }
        this.a.removeMessages(2);
        this.a.sendEmptyMessageDelayed(2, this.h - (((int) (r1 / 60000)) * 60000));
    }

    public void w(List<TrackPoint> list) {
        this.w = list;
    }

    public void x(boolean z) {
        f2b.c("ProfessionalMode", "setGpsSignal : " + z);
        this.n = z;
    }

    public synchronized void y(boolean z) {
        this.p = z;
    }

    public void z(int i) {
        f2b.o("ProfessionalMode", "startSport : step = " + i);
        m(i);
        this.q.Q();
        if (this.o != 10) {
            j0b.a().b().N2(this.E);
        }
        if (this.r) {
            this.s.registerListener(this);
        }
    }
}
