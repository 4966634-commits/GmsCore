package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.text.TextUtils;
import com.heytap.health.band.data.TimeZoneCityProperty;
import com.heytap.health.bandface.data.BandFace$deleteWatchface;
import com.heytap.health.bandface.data.BandFace$pushStatus;
import com.heytap.health.bandface.data.BandFace$summary;
import com.heytap.health.bandface.data.BandFace$syncChoosedWatchface;
import com.heytap.health.bandface.data.BandFace$watchface;
import com.heytap.health.bandface.data.BandFace$watchface_req;
import com.heytap.health.watchpair.controller.BTDevice;
import com.op.proto.ErrorCode;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class u11 {
    public static final HashMap<String, u11> l = new HashMap<>();
    public static final String m = u11.class.getSimpleName();
    public t11 c;
    public String d;
    public final String f;
    public volatile boolean g;
    public AtomicInteger e = new AtomicInteger();
    public ConcurrentSkipListSet<WeakReference<r11>> h = new ConcurrentSkipListSet<>(new a());
    public t5c i = new b();
    public lz0 j = new c();
    public BroadcastReceiver k = new d();
    public final j11 a = k11.a();
    public final Context b = jf8.a();

    public class a implements Comparator<WeakReference<r11>> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(WeakReference<r11> weakReference, WeakReference<r11> weakReference2) {
            return weakReference.get() == weakReference2.get() ? 0 : 1;
        }
    }

    public class b extends t5c {

        public class a implements Runnable {
            public final /* synthetic */ int i;
            public final /* synthetic */ byte[] j;

            public a(int i, byte[] bArr) {
                this.i = i;
                this.j = bArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                u11.this.A(this.i, this.j);
            }
        }

        public b() {
        }

        @Override // com.oplus.aiunit.vision.t5c, com.oplus.aiunit.vision.agd
        public void a(int i, int i2, byte[] bArr) {
            super.a(i, i2, bArr);
            if (i != 13) {
                return;
            }
            u11 u11Var = u11.this;
            if (u11Var.B(u11Var.f)) {
                to8.b(new a(i2, bArr));
            }
        }

        @Override // com.oplus.aiunit.vision.t5c, com.oplus.aiunit.vision.agd
        public void b(int i, int i2, byte[] bArr) {
            super.b(i, i2, bArr);
            u11 u11Var = u11.this;
            if (u11Var.B(u11Var.f) && i == 13) {
                if (i2 == 6 || i2 == 7) {
                    u11.this.F(2, 5);
                }
                if (i2 == 11) {
                    u11.this.F(3, 5);
                }
                if (i2 == 9 || i2 == 10) {
                    u11.this.F(4, 5);
                }
                u11.this.F(1, 5);
            }
        }
    }

    public class c implements lz0 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.lz0
        public void a(BTDevice bTDevice) {
        }

        @Override // com.oplus.aiunit.vision.lz0
        public void b(BTDevice bTDevice) {
            u11.this.F(0, 2);
        }
    }

    public class d extends BroadcastReceiver {
        public d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction()) && intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1) == 10) {
                u11.this.F(0, 3);
            }
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ int i;
        public final /* synthetic */ int j;

        public e(int i, int i2) {
            this.i = i;
            this.j = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = u11.this.h.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() != null) {
                    ((r11) weakReference.get()).f(u11.this.f, this.i, this.j);
                }
            }
        }
    }

    public class f implements c0i {
        public f() {
        }

        @Override // com.oplus.aiunit.vision.c0i
        public void a(yn7 yn7Var) {
            inp.d("BandBtClientImpl", "onSendComplete,code=" + yn7Var.a() + ";progress=" + yn7Var.f());
            if (yn7Var.a() == 0) {
                u11.this.I();
            } else {
                u11.this.F(4, 6);
            }
        }

        @Override // com.oplus.aiunit.vision.c0i
        public void b(yn7 yn7Var) {
            u11.this.G(yn7Var);
            inp.d("BandBtClientImpl", "onProgressChanged,code=" + yn7Var.a() + ";progress=" + yn7Var.f());
        }
    }

    public u11(String str) {
        this.f = str;
        this.c = new t11(str);
        j();
    }

    public static u11 p() {
        return v(k11.a().j());
    }

    public static u11 v(String str) {
        HashMap<String, u11> map = l;
        if (map.get(str) != null) {
            return map.get(str);
        }
        u11 u11Var = new u11(str);
        map.put(str, u11Var);
        return u11Var;
    }

    public final void A(int i, byte[] bArr) {
        if (i == 14) {
            try {
                O(BandFace$syncChoosedWatchface.parseFrom(bArr).getChoosedID());
            } catch (Exception e2) {
                inp.b(m, e2.getMessage());
                F(9, 9);
                return;
            }
        }
        if (i == 6) {
            BandFace$summary from = BandFace$summary.parseFrom(bArr);
            this.c.y(from);
            r(from);
        }
        if (i == 7) {
            this.c.w(BandFace$watchface.parseFrom(bArr));
            this.e.getAndDecrement();
            if (this.e.get() == 0) {
                u(this.c.f(), this.e.get());
            }
        }
        if (i == 8) {
            if (this.g) {
                h();
            } else {
                N();
            }
        }
        if (i == 9) {
            ErrorCode.Code from2 = ErrorCode.Code.parseFrom(bArr);
            if (from2.getCode() != 100000) {
                F(4, from2.getCode());
            } else if (!TextUtils.isEmpty(this.c.l())) {
                J(this.c.l());
            }
        }
        if (i == 11) {
            ErrorCode.Code from3 = ErrorCode.Code.parseFrom(bArr);
            if (from3.getCode() == 100000) {
                o();
            } else {
                F(3, from3.getCode());
            }
        }
        if (i == 10) {
            int status = BandFace$pushStatus.parseFrom(bArr).getStatus();
            inp.d(m, "addWatchStatus ; code = " + status);
            if (status != 6 && status != 3) {
                if (status == 5) {
                    K();
                    return;
                }
                return;
            }
            F(4, status);
        }
    }

    public boolean B(String str) {
        List<BTDevice> listA;
        BTDevice bTDevice;
        if (!TextUtils.isEmpty(str) && (listA = this.a.a()) != null && !listA.isEmpty()) {
            for (int i = 0; i < listA.size() && (bTDevice = listA.get(i)) != null; i++) {
                if (TextUtils.equals(str, bTDevice.getMac())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean C() {
        return this.c.p();
    }

    public boolean D(String str) {
        return this.c.q(str);
    }

    public boolean E() {
        return this.c.r();
    }

    public final void F(int i, int i2) {
        to8.b(new e(i, i2));
    }

    public final void G(yn7 yn7Var) {
        Iterator<WeakReference<r11>> it = this.h.iterator();
        while (it.hasNext()) {
            WeakReference<r11> next = it.next();
            if (next.get() != null) {
                next.get().h(this.f, yn7Var.a(), yn7Var.f());
            }
        }
    }

    public void H(r11 r11Var) {
        try {
            Iterator<WeakReference<r11>> it = this.h.iterator();
            while (it.hasNext()) {
                WeakReference<r11> next = it.next();
                if (next.get() == r11Var) {
                    this.h.remove(next);
                }
            }
        } catch (Exception e2) {
            inp.e(m, "removeCallBack Exception " + e2);
        }
    }

    public final void I() {
        this.a.b(new MessageEvent(13, 10, this.c.g().toByteArray()));
    }

    public final void J(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strF = this.a.f("band_watchface_file_LS", str, 13, new f());
        this.d = strF;
        if (strF == null) {
            inp.b("BandBtClientImpl", "send Fail error");
            F(4, 6);
        }
    }

    public final void K() {
        this.d = null;
        String strK = this.c.k();
        this.c.t();
        if (TextUtils.isEmpty(strK)) {
            h();
            return;
        }
        this.g = true;
        this.c.B(strK);
        R();
        inp.d("BandBtClientImpl", "addFaceCompleltesyncCurrentKey = " + strK);
    }

    public void L(String str, r11 r11Var) {
        this.h.add(new WeakReference<>(r11Var));
        if (!B(this.f)) {
            F(1, 1);
            return;
        }
        this.g = false;
        this.c.B(str);
        R();
    }

    public void M() {
        String strC = rdn.c();
        TimeZoneCityProperty.TimeZoneCity timeZoneCityBuild = TimeZoneCityProperty.TimeZoneCity.newBuilder().setCityNameEn(strC).build();
        inp.a(m, "setFaceTimeZoneName  = " + strC);
        this.a.b(new MessageEvent(13, 12, timeZoneCityBuild.toByteArray()));
    }

    public final void N() {
        this.c.z();
        List<cto> listF = this.c.f();
        Iterator<WeakReference<r11>> it = this.h.iterator();
        while (it.hasNext()) {
            WeakReference<r11> next = it.next();
            if (next.get() != null) {
                next.get().e(this.f, listF);
            }
        }
    }

    public final void O(String str) {
        this.c.u(str);
        List<cto> listF = this.c.f();
        Iterator<WeakReference<r11>> it = this.h.iterator();
        while (it.hasNext()) {
            WeakReference<r11> next = it.next();
            if (next.get() != null) {
                next.get().g(this.f, listF);
            }
        }
    }

    public void P(String str, List<String> list, r11 r11Var) {
        this.h.add(new WeakReference<>(r11Var));
        if (!B(this.f)) {
            F(1, 1);
            return;
        }
        this.g = false;
        this.c.C(str, list);
        R();
    }

    public void Q(List<String> list, r11 r11Var) {
        P(this.c.c(), list, r11Var);
    }

    public final void R() {
        try {
            this.a.b(new MessageEvent(13, 8, this.c.m().toByteArray()));
        } catch (Exception e2) {
            inp.e(m, "syncWatchFaceByBle Exception " + e2);
        }
    }

    public void g(cto ctoVar, r11 r11Var) {
        this.h.add(new WeakReference<>(r11Var));
        if (!B(this.f)) {
            F(4, 1);
        } else if (this.c.A(ctoVar)) {
            k();
        } else {
            F(1, 8);
        }
    }

    public final void h() {
        List<cto> listF = this.c.f();
        Iterator<WeakReference<r11>> it = this.h.iterator();
        while (it.hasNext()) {
            WeakReference<r11> next = it.next();
            if (next.get() != null) {
                inp.a("BandBtClientImpl", "addFaceComplelte callback = " + next.get().toString());
                next.get().b(this.f, listF);
            }
        }
    }

    public void i(r11 r11Var) {
        this.h.add(new WeakReference<>(r11Var));
    }

    public final void j() {
        this.a.c(13, this.i);
        this.a.l(this.j);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        orf.a(this.b, this.k, intentFilter, 2);
    }

    public final void k() {
        this.a.b(new MessageEvent(13, 9, this.c.b().toByteArray()));
    }

    public boolean l() {
        if (TextUtils.isEmpty(this.d)) {
            return false;
        }
        m();
        return this.a.cancelFile(this.d);
    }

    public final void m() {
        this.a.b(new MessageEvent(13, 10, this.c.e().toByteArray()));
    }

    public void n(ArrayList<String> arrayList, r11 r11Var) {
        this.h.add(new WeakReference<>(r11Var));
        if (!B(this.f)) {
            F(1, 1);
            return;
        }
        this.c.D(arrayList);
        this.a.b(new MessageEvent(13, 11, BandFace$deleteWatchface.newBuilder().addAllWatchDialId(arrayList).build().toByteArray()));
    }

    public final void o() {
        this.c.v();
        List<cto> listF = this.c.f();
        Iterator<WeakReference<r11>> it = this.h.iterator();
        while (it.hasNext()) {
            WeakReference<r11> next = it.next();
            if (next.get() != null) {
                next.get().c(this.f, listF);
            }
        }
    }

    public int q() {
        return this.c.o();
    }

    public void r(BandFace$summary bandFace$summary) {
        if (bandFace$summary == null) {
            F(2, 7);
            return;
        }
        this.e.set(bandFace$summary.getWatchDialIdsList().size());
        Iterator<String> it = bandFace$summary.getWatchDialIdsList().iterator();
        while (it.hasNext()) {
            this.a.b(new MessageEvent(13, 7, BandFace$watchface_req.newBuilder().setWatchDialId(it.next()).build().toByteArray()));
        }
    }

    public List<cto> s() {
        return this.c.f();
    }

    public Rect t() {
        return new Rect(0, 0, this.c.n(), this.c.h());
    }

    public final void u(List<cto> list, int i) {
        Iterator<WeakReference<r11>> it = this.h.iterator();
        while (it.hasNext()) {
            WeakReference<r11> next = it.next();
            if (next.get() != null) {
                next.get().d(this.f, list, i);
            }
        }
    }

    public int w() {
        return this.c.i();
    }

    public void x(r11 r11Var) {
        this.h.add(new WeakReference<>(r11Var));
        inp.d(m, "getFacelist start");
        if (C()) {
            r11Var.a(this.f, this.c.f());
        }
        if (B(this.f)) {
            z();
        } else {
            F(2, 1);
        }
    }

    public List<cto> y() {
        return this.c.f();
    }

    public final void z() {
        this.a.b(new MessageEvent(13, 6, new byte[0]));
    }
}
