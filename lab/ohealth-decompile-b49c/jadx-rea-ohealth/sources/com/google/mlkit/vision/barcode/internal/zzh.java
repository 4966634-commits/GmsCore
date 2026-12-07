package com.google.mlkit.vision.barcode.internal;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.mlkit_vision_barcode.zzra;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrc;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.common.internal.MobileVisionBase;
import com.oplus.aiunit.vision.asq;
import com.oplus.aiunit.vision.b31;
import com.oplus.aiunit.vision.dcs;
import com.oplus.aiunit.vision.ews;
import com.oplus.aiunit.vision.hac;
import com.oplus.aiunit.vision.hws;
import com.oplus.aiunit.vision.ipd;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.ntl;
import com.oplus.aiunit.vision.r7a;
import com.oplus.aiunit.vision.s4t;
import com.oplus.aiunit.vision.uvs;
import com.oplus.aiunit.vision.v4t;
import com.oplus.aiunit.vision.x21;
import com.oplus.aiunit.vision.x5t;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public final class zzh extends MobileVisionBase implements BarcodeScanner {
    public static final b31 t = new b31.a().a();
    public final boolean o;
    public final b31 p;

    @VisibleForTesting
    public final x5t q;
    public int r;
    public boolean s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @VisibleForTesting
    public zzh(@NonNull b31 b31Var, @NonNull dcs dcsVar, @NonNull Executor executor, @NonNull s4t s4tVar, @NonNull hac hacVar) {
        super(dcsVar, executor);
        b31Var.b();
        this.p = b31Var;
        boolean zF = asq.f();
        this.o = zF;
        ews ewsVar = new ews();
        ewsVar.i(asq.c(b31Var));
        hws hwsVarJ = ewsVar.j();
        uvs uvsVar = new uvs();
        uvsVar.e(zF ? zzra.TYPE_THICK : zzra.TYPE_THIN);
        uvsVar.g(hwsVarJ);
        s4tVar.d(v4t.e(uvsVar, 1), zzrc.ON_DEVICE_BARCODE_CREATE);
        this.q = null;
    }

    public final /* synthetic */ nkm S(int i, int i2, List list) throws Exception {
        return mmm.f(list);
    }

    public final nkm T(@NonNull nkm nkmVar, final int i, final int i2) {
        return nkmVar.q(new ntl() { // from class: com.oplus.aiunit.vision.kgr
            @Override // com.oplus.aiunit.vision.ntl
            public final nkm a(Object obj) {
                return this.a.S(i, i2, (List) obj);
            }
        });
    }

    @Override // com.google.mlkit.vision.common.internal.MobileVisionBase, java.io.Closeable, java.lang.AutoCloseable, com.google.mlkit.vision.barcode.BarcodeScanner
    public final synchronized void close() {
        super.close();
    }

    @Override // com.google.mlkit.vision.barcode.BarcodeScanner
    @NonNull
    public final nkm<List<x21>> e0(@NonNull r7a r7aVar) {
        return T(super.v(r7aVar), r7aVar.k(), r7aVar.g());
    }

    @Override // com.oplus.aiunit.vision.hpd
    public final Feature[] h() {
        return this.o ? ipd.a : new Feature[]{ipd.b};
    }
}
