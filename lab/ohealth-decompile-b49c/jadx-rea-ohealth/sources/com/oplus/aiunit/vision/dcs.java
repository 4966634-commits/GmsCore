package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.mlkit_vision_barcode.zzqi;
import com.google.android.gms.internal.mlkit_vision_barcode.zzra;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrb;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrc;
import com.google.mlkit.common.MlKitException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public final class dcs extends w6b {
    public static final o4a j = o4a.b();

    @VisibleForTesting
    public static boolean k = true;
    public final b31 d;
    public final ugs e;
    public final s4t f;
    public final u4t g;
    public final xm1 h = new xm1();
    public boolean i;

    public dcs(hac hacVar, b31 b31Var, ugs ugsVar, s4t s4tVar) {
        ise.m(hacVar, "MlKitContext can not be null");
        ise.m(b31Var, "BarcodeScannerOptions can not be null");
        this.d = b31Var;
        this.e = ugsVar;
        this.f = s4tVar;
        this.g = u4t.a(hacVar.b());
    }

    @Override // com.oplus.aiunit.vision.adc
    @WorkerThread
    public final synchronized void b() throws MlKitException {
        this.i = this.e.zzc();
    }

    @Override // com.oplus.aiunit.vision.adc
    @WorkerThread
    public final synchronized void d() {
        try {
            this.e.zzb();
            k = true;
            uvs uvsVar = new uvs();
            zzra zzraVar = this.i ? zzra.TYPE_THICK : zzra.TYPE_THIN;
            s4t s4tVar = this.f;
            uvsVar.e(zzraVar);
            ews ewsVar = new ews();
            ewsVar.i(asq.c(this.d));
            uvsVar.g(ewsVar.j());
            s4tVar.d(v4t.d(uvsVar), zzrc.ON_DEVICE_BARCODE_CLOSE);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final /* synthetic */ h4t j(long j2, zzrb zzrbVar, w1r w1rVar, w1r w1rVar2, r7a r7aVar) {
        ews ewsVar = new ews();
        tus tusVar = new tus();
        tusVar.c(Long.valueOf(j2));
        tusVar.d(zzrbVar);
        tusVar.e(Boolean.valueOf(k));
        Boolean bool = Boolean.TRUE;
        tusVar.a(bool);
        tusVar.b(bool);
        ewsVar.h(tusVar.f());
        ewsVar.i(asq.c(this.d));
        ewsVar.e(w1rVar.g());
        ewsVar.f(w1rVar2.g());
        int iF = r7aVar.f();
        int iC = j.c(r7aVar);
        nus nusVar = new nus();
        nusVar.a(iF != -1 ? iF != 35 ? iF != 842094169 ? iF != 16 ? iF != 17 ? zzqi.UNKNOWN_FORMAT : zzqi.NV21 : zzqi.NV16 : zzqi.YV12 : zzqi.YUV_420_888 : zzqi.BITMAP);
        nusVar.b(Integer.valueOf(iC));
        ewsVar.g(nusVar.d());
        uvs uvsVar = new uvs();
        uvsVar.e(this.i ? zzra.TYPE_THICK : zzra.TYPE_THIN);
        uvsVar.g(ewsVar.j());
        return v4t.d(uvsVar);
    }

    public final /* synthetic */ h4t k(xjr xjrVar, int i, jus jusVar) {
        uvs uvsVar = new uvs();
        uvsVar.e(this.i ? zzra.TYPE_THICK : zzra.TYPE_THIN);
        mjr mjrVar = new mjr();
        mjrVar.a(Integer.valueOf(i));
        mjrVar.c(xjrVar);
        mjrVar.b(jusVar);
        uvsVar.d(mjrVar.e());
        return v4t.d(uvsVar);
    }

    @Override // com.oplus.aiunit.vision.w6b
    @WorkerThread
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final synchronized List i(@NonNull r7a r7aVar) throws Throwable {
        dcs dcsVar;
        r7a r7aVar2;
        try {
            try {
                xm1 xm1Var = this.h;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                xm1Var.a(r7aVar);
                try {
                    List listA = this.e.a(r7aVar);
                    dcsVar = this;
                    r7aVar2 = r7aVar;
                    try {
                        dcsVar.m(zzrb.NO_ERROR, jElapsedRealtime, r7aVar2, listA);
                        k = false;
                        return listA;
                    } catch (MlKitException e) {
                        e = e;
                        MlKitException mlKitException = e;
                        dcsVar.m(mlKitException.getErrorCode() == 14 ? zzrb.MODEL_NOT_DOWNLOADED : zzrb.UNKNOWN_ERROR, jElapsedRealtime, r7aVar2, null);
                        throw mlKitException;
                    }
                } catch (MlKitException e2) {
                    e = e2;
                    dcsVar = this;
                    r7aVar2 = r7aVar;
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        throw th;
    }

    @WorkerThread
    public final void m(final zzrb zzrbVar, long j2, @NonNull final r7a r7aVar, @Nullable List list) {
        final w1r w1rVar = new w1r();
        final w1r w1rVar2 = new w1r();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                x21 x21Var = (x21) it.next();
                w1rVar.e(asq.a(x21Var.b()));
                w1rVar2.e(asq.b(x21Var.d()));
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j2;
        this.f.f(new r4t() { // from class: com.oplus.aiunit.vision.y1s
            @Override // com.oplus.aiunit.vision.r4t
            public final h4t zza() {
                return this.a.j(jElapsedRealtime, zzrbVar, w1rVar, w1rVar2, r7aVar);
            }
        }, zzrc.ON_DEVICE_BARCODE_DETECT);
        pjr pjrVar = new pjr();
        pjrVar.e(zzrbVar);
        pjrVar.f(Boolean.valueOf(k));
        pjrVar.g(asq.c(this.d));
        pjrVar.c(w1rVar.g());
        pjrVar.d(w1rVar2.g());
        final xjr xjrVarH = pjrVar.h();
        final e7s e7sVar = new e7s(this);
        final s4t s4tVar = this.f;
        final zzrc zzrcVar = zzrc.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
        com.google.mlkit.common.sdkinternal.a.d().execute(new Runnable() { // from class: com.oplus.aiunit.vision.q4t
            @Override // java.lang.Runnable
            public final void run() {
                s4tVar.h(zzrcVar, xjrVarH, jElapsedRealtime, e7sVar);
            }
        });
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.g.c(true != this.i ? 24301 : 24302, zzrbVar.zza(), jCurrentTimeMillis - jElapsedRealtime, jCurrentTimeMillis);
    }
}
