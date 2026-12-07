package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.c;
import com.oplus.aiunit.vision.ff8;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.nka;
import com.oplus.aiunit.vision.rcc;
import com.oplus.aiunit.vision.sv4;
import java.io.File;
import java.util.List;

/* loaded from: classes9.dex */
public class b implements c, fy4.a<Object> {
    public final List<nka> i;
    public final d<?> j;
    public final c.a k;
    public int l;
    public nka m;
    public List<rcc<File, ?>> n;
    public int o;
    public volatile rcc.a<?> p;
    public File q;

    public b(d<?> dVar, c.a aVar) {
        this(dVar.c(), dVar, aVar);
    }

    private boolean a() {
        return this.o < this.n.size();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (a() == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        r0 = r7.n;
        r3 = r7.o;
        r7.o = r3 + 1;
        r7.p = r0.get(r3).a(r7.q, r7.j.t(), r7.j.f(), r7.j.k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        if (r7.p == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0057, code lost:
    
        if (r7.j.u(r7.p.c.a()) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        r7.p.c.e(r7.j.l(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0012, code lost:
    
        r7.p = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        if (r2 != false) goto L39;
     */
    @Override // com.bumptech.glide.load.engine.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean b() {
        ff8.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z = false;
                if (this.n != null && a()) {
                    break;
                }
                int i = this.l + 1;
                this.l = i;
                if (i >= this.i.size()) {
                    return false;
                }
                nka nkaVar = this.i.get(this.l);
                File fileA = this.j.d().a(new sv4(nkaVar, this.j.p()));
                this.q = fileA;
                if (fileA != null) {
                    this.m = nkaVar;
                    this.n = this.j.j(fileA);
                    this.o = 0;
                }
            } finally {
                ff8.e();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.fy4.a
    public void c(Object obj) {
        this.k.c(this.m, obj, this.p.c, DataSource.DATA_DISK_CACHE, this.m);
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
        this.k.a(this.m, exc, this.p.c, DataSource.DATA_DISK_CACHE);
    }

    public b(List<nka> list, d<?> dVar, c.a aVar) {
        this.l = -1;
        this.i = list;
        this.j = dVar;
        this.k = aVar;
    }
}
