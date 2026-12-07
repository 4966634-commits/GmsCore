package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.c;
import com.oplus.aiunit.vision.ff8;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.h0h;
import com.oplus.aiunit.vision.nka;
import com.oplus.aiunit.vision.rcc;
import java.io.File;
import java.util.List;

/* loaded from: classes9.dex */
public class j implements c, fy4.a<Object> {
    public final c.a i;
    public final d<?> j;
    public int k;
    public int l = -1;
    public nka m;
    public List<rcc<File, ?>> n;
    public int o;
    public volatile rcc.a<?> p;
    public File q;
    public h0h r;

    public j(d<?> dVar, c.a aVar) {
        this.j = dVar;
        this.i = aVar;
    }

    private boolean a() {
        return this.o < this.n.size();
    }

    @Override // com.bumptech.glide.load.engine.c
    public boolean b() {
        ff8.a("ResourceCacheGenerator.startNext");
        try {
            List<nka> listC = this.j.c();
            boolean z = false;
            if (listC.isEmpty()) {
                return false;
            }
            List<Class<?>> listM = this.j.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.j.r())) {
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.j.i() + " to " + this.j.r());
            }
            while (true) {
                if (this.n != null && a()) {
                    this.p = null;
                    while (!z && a()) {
                        List<rcc<File, ?>> list = this.n;
                        int i = this.o;
                        this.o = i + 1;
                        this.p = list.get(i).a(this.q, this.j.t(), this.j.f(), this.j.k());
                        if (this.p != null && this.j.u(this.p.c.a())) {
                            this.p.c.e(this.j.l(), this);
                            z = true;
                        }
                    }
                    return z;
                }
                int i2 = this.l + 1;
                this.l = i2;
                if (i2 >= listM.size()) {
                    int i3 = this.k + 1;
                    this.k = i3;
                    if (i3 >= listC.size()) {
                        return false;
                    }
                    this.l = 0;
                }
                nka nkaVar = listC.get(this.k);
                Class<?> cls = listM.get(this.l);
                this.r = new h0h(this.j.b(), nkaVar, this.j.p(), this.j.t(), this.j.f(), this.j.s(cls), cls, this.j.k());
                File fileA = this.j.d().a(this.r);
                this.q = fileA;
                if (fileA != null) {
                    this.m = nkaVar;
                    this.n = this.j.j(fileA);
                    this.o = 0;
                }
            }
        } finally {
            ff8.e();
        }
    }

    @Override // com.oplus.aiunit.vision.fy4.a
    public void c(Object obj) {
        this.i.c(this.m, obj, this.p.c, DataSource.RESOURCE_DISK_CACHE, this.r);
    }

    @Override // com.bumptech.glide.load.engine.c
    public void cancel() {
        rcc.a<?> aVar = this.p;
        if (aVar != null) {
            aVar.c.cancel();
        }
    }

    @Override // com.oplus.aiunit.vision.fy4.a
    public void d(@NonNull Exception exc) {
        this.i.a(this.r, exc, this.p.c, DataSource.RESOURCE_DISK_CACHE);
    }
}
