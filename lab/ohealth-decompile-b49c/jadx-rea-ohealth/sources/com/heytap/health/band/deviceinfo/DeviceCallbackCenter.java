package com.heytap.health.band.deviceinfo;

import com.heytap.health.band.bean.DeviceVersionBean;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j66;
import com.oplus.aiunit.vision.lx5;
import com.oplus.aiunit.vision.m2o;
import com.oplus.aiunit.vision.to8;
import com.oplus.aiunit.vision.w06;
import com.oplus.aiunit.vision.xv5;
import heytap.health.device.protocol.ota.OTAProto$Ota;
import java.lang.ref.WeakReference;
import java.util.Comparator;
import java.util.Iterator;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes8.dex */
public class DeviceCallbackCenter {
    public ConcurrentSkipListSet<xv5> a;
    public ConcurrentSkipListSet<WeakReference<j66>> b;
    public ConcurrentSkipListSet<WeakReference<m2o>> c;
    public ConcurrentSkipListSet<w06> d;

    public class DeviceList<T> extends ConcurrentSkipListSet<WeakReference<T>> {
        public DeviceList() {
        }

        @Override // java.util.concurrent.ConcurrentSkipListSet, java.util.SortedSet
        public Comparator<? super WeakReference<T>> comparator() {
            return super.comparator();
        }
    }

    public class a implements Comparator<xv5> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(xv5 xv5Var, xv5 xv5Var2) {
            return xv5Var == xv5Var2 ? 0 : 1;
        }
    }

    public class b implements Comparator<WeakReference<j66>> {
        public b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(WeakReference<j66> weakReference, WeakReference<j66> weakReference2) {
            return weakReference.get() == weakReference2.get() ? 0 : 1;
        }
    }

    public class c implements Comparator<WeakReference<m2o>> {
        public c() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(WeakReference<m2o> weakReference, WeakReference<m2o> weakReference2) {
            return weakReference.get() == weakReference2.get() ? 0 : 1;
        }
    }

    public class d implements Comparator<w06> {
        public d() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(w06 w06Var, w06 w06Var2) {
            return w06Var == w06Var2 ? 0 : 1;
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ String i;
        public final /* synthetic */ OTAProto$Ota j;

        public e(String str, OTAProto$Ota oTAProto$Ota) {
            this.i = str;
            this.j = oTAProto$Ota;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = DeviceCallbackCenter.this.d.iterator();
            while (it.hasNext()) {
                ((w06) it.next()).Y7(this.i, this.j);
            }
        }
    }

    public static class f {
        public static final DeviceCallbackCenter a = new DeviceCallbackCenter();
    }

    public static DeviceCallbackCenter f() {
        return f.a;
    }

    public void b(xv5 xv5Var) {
        if (xv5Var == null) {
            return;
        }
        this.a.add(xv5Var);
        f2b.c(lx5.l, "addInfoCallback size = " + this.a.size() + Consistents.CONTACT_DOS + xv5Var.toString());
    }

    public void c(w06 w06Var) {
        this.d.add(w06Var);
    }

    public void d(m2o m2oVar) {
        if (m2oVar == null) {
            return;
        }
        this.c.add(new WeakReference<>(m2oVar));
        f2b.c(lx5.l, "addUpdateCallback size = " + this.c.size());
    }

    public void e(j66 j66Var) {
        if (j66Var == null) {
            return;
        }
        this.b.add(new WeakReference<>(j66Var));
        f2b.c(lx5.l, "addVersionCallback size = " + this.b.size() + Consistents.CONTACT_DOS + j66Var.toString());
    }

    public void g(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo) {
        Iterator<xv5> it = this.a.iterator();
        while (it.hasNext()) {
            xv5 next = it.next();
            if (next != null) {
                next.a(dMProto$ConnectDeviceInfo);
            }
            f2b.c(lx5.l, "notifyInfoCallBack");
        }
        this.a.clear();
    }

    public void h(String str, OTAProto$Ota oTAProto$Ota) {
        to8.b(new e(str, oTAProto$Ota));
    }

    public void i(DMProto$ConnectDeviceInfo dMProto$ConnectDeviceInfo, DeviceVersionBean deviceVersionBean) {
        Iterator<WeakReference<j66>> it = this.b.iterator();
        while (it.hasNext()) {
            WeakReference<j66> next = it.next();
            if (next.get() != null) {
                next.get().a(dMProto$ConnectDeviceInfo, deviceVersionBean);
                f2b.c(lx5.l, "notifyVersionCallBack==" + next.get());
            }
            f2b.c(lx5.l, "notifyVersionCallBack");
        }
        this.b.clear();
    }

    public void j(Float f2) {
        Iterator<WeakReference<m2o>> it = this.c.iterator();
        while (it.hasNext()) {
            WeakReference<m2o> next = it.next();
            if (next.get() != null) {
                next.get().a(f2.floatValue());
            } else {
                f2b.c(lx5.l, "onDownlaodProgress is null");
            }
        }
    }

    public void k(int i) {
        Iterator<WeakReference<m2o>> it = this.c.iterator();
        while (it.hasNext()) {
            WeakReference<m2o> next = it.next();
            if (next.get() != null) {
                next.get().b(i);
            } else {
                f2b.c(lx5.l, "onSendFileProgress is null");
            }
        }
    }

    public void l(w06 w06Var) {
        this.d.remove(w06Var);
    }

    public void m(m2o m2oVar) {
        Iterator<WeakReference<m2o>> it = this.c.iterator();
        while (it.hasNext()) {
            WeakReference<m2o> next = it.next();
            if (m2oVar == next.get()) {
                this.c.remove(next);
            } else {
                f2b.c(lx5.l, "removeUpdateListener is null");
            }
        }
    }

    public DeviceCallbackCenter() {
        this.a = new ConcurrentSkipListSet<>(new a());
        this.b = new ConcurrentSkipListSet<>(new b());
        this.c = new ConcurrentSkipListSet<>(new c());
        this.d = new ConcurrentSkipListSet<>(new d());
    }
}
