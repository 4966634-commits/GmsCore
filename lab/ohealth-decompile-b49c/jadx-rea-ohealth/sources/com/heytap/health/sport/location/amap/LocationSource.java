package com.heytap.health.sport.location.amap;

import android.content.Context;
import android.location.Location;
import androidx.annotation.GuardedBy;
import com.heytap.health.sport.location.ILocationSource;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i0b;
import com.oplus.aiunit.vision.qs9;
import com.oplus.aiunit.vision.rs9;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public class LocationSource implements ILocationSource {
    public Context j;
    public com.heytap.health.sport.location.amap.a m;
    public b n;
    public volatile boolean i = false;
    public CopyOnWriteArrayList<rs9> k = new CopyOnWriteArrayList<>();
    public CopyOnWriteArrayList<qs9> l = new CopyOnWriteArrayList<>();

    public interface a {
        void a(Location location);
    }

    public LocationSource(Context context) {
        this.j = context;
    }

    @Override // com.heytap.health.sport.location.ILocationSource
    public void F3() {
        if (this.i) {
            this.i = false;
        } else {
            f2b.c("LocationSource", "[unInit] has unit");
        }
    }

    @Override // com.heytap.health.sport.location.ILocationSource
    public void H1(qs9 qs9Var) {
        if (qs9Var == null) {
            throw new IllegalArgumentException("locationGlobalListener is null");
        }
        if (this.l.contains(qs9Var)) {
            return;
        }
        this.l.add(qs9Var);
    }

    @Override // com.heytap.health.sport.location.ILocationSource
    public void I3() {
        f2b.o("LocationSource", "LocationSource stopLocation");
        com.heytap.health.sport.location.amap.a aVar = this.m;
        if (aVar != null) {
            aVar.e();
        }
        b bVar = this.n;
        if (bVar != null) {
            bVar.e();
        }
    }

    @Override // com.heytap.health.sport.location.ILocationSource
    public void M0(rs9 rs9Var) {
        if (rs9Var == null) {
            throw new IllegalArgumentException("locationListener is null");
        }
        this.k.remove(rs9Var);
    }

    @Override // com.heytap.health.sport.location.ILocationSource
    public void N2(rs9 rs9Var) {
        if (rs9Var == null) {
            throw new IllegalArgumentException("locationListener is null");
        }
        if (this.k.contains(rs9Var)) {
            return;
        }
        this.k.add(rs9Var);
    }

    @GuardedBy("this")
    public void R(Location location) {
        f2b.c("LocationSource", "LocationSource notifyLocationChanged");
        Iterator<rs9> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().a(location);
        }
    }

    @Override // com.heytap.health.sport.location.ILocationSource
    public void X3(int i) {
        f2b.o("LocationSource", "LocationSource changeLocationFrequency type = " + i);
        if (i == 0) {
            b bVar = this.n;
            if (bVar != null) {
                bVar.e();
                return;
            }
            return;
        }
        I3();
        if (this.n == null) {
            this.n = new b(this.j, new i0b(this));
        }
        this.n.d();
    }

    @Override // com.heytap.health.sport.location.ILocationSource
    public void a0(qs9 qs9Var) {
        if (qs9Var == null) {
            throw new IllegalArgumentException("locationGlobalListener is null");
        }
        this.l.remove(qs9Var);
    }

    @Override // com.heytap.health.sport.location.ILocationSource
    public void h(boolean z) {
        f2b.c("LocationSource", "init");
        if (this.i) {
            f2b.c("LocationSource", "[init] has already init");
        } else {
            this.m = new com.heytap.health.sport.location.amap.a(this.j, new i0b(this));
            this.i = true;
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        this.j = context;
    }

    @Override // com.heytap.health.sport.location.ILocationSource
    public void l() {
        f2b.o("LocationSource", "LocationSource startLocation");
        com.heytap.health.sport.location.amap.a aVar = this.m;
        if (aVar != null) {
            aVar.d();
        }
    }

    @Override // com.heytap.health.sport.location.ILocationSource
    public void setPriority(int i) {
        com.heytap.health.sport.location.amap.a aVar = this.m;
        if (aVar != null) {
            aVar.c(i);
        }
    }
}
