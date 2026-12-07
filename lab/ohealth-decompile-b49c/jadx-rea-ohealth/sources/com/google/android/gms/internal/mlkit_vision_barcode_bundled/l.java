package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.oplus.aiunit.vision.gbr;
import com.oplus.aiunit.vision.m8r;
import com.oplus.aiunit.vision.qtr;
import com.oplus.aiunit.vision.zjr;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes3.dex */
public final class l extends m8r {
    @Override // com.oplus.aiunit.vision.m8r
    public final void a(Object obj) {
        ((n) obj).zzb.g();
    }

    @Override // com.oplus.aiunit.vision.m8r
    public final void b(qtr qtrVar, Map.Entry entry) throws IOException {
        gbr gbrVar = (gbr) entry.getKey();
        zzhf zzhfVar = zzhf.zza;
        switch (gbrVar.j.ordinal()) {
            case 0:
                qtrVar.zzf(gbrVar.i, ((Double) entry.getValue()).doubleValue());
                break;
            case 1:
                qtrVar.m(gbrVar.i, ((Float) entry.getValue()).floatValue());
                break;
            case 2:
                qtrVar.s(gbrVar.i, ((Long) entry.getValue()).longValue());
                break;
            case 3:
                qtrVar.q(gbrVar.i, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                qtrVar.u(gbrVar.i, ((Integer) entry.getValue()).intValue());
                break;
            case 5:
                qtrVar.o(gbrVar.i, ((Long) entry.getValue()).longValue());
                break;
            case 6:
                qtrVar.zzk(gbrVar.i, ((Integer) entry.getValue()).intValue());
                break;
            case 7:
                qtrVar.g(gbrVar.i, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 8:
                qtrVar.f(gbrVar.i, (String) entry.getValue());
                break;
            case 9:
                qtrVar.A(gbrVar.i, entry.getValue(), zjr.a().b(entry.getValue().getClass()));
                break;
            case 10:
                qtrVar.x(gbrVar.i, entry.getValue(), zjr.a().b(entry.getValue().getClass()));
                break;
            case 11:
                qtrVar.h(gbrVar.i, (zzdf) entry.getValue());
                break;
            case 12:
                qtrVar.l(gbrVar.i, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                qtrVar.u(gbrVar.i, ((Integer) entry.getValue()).intValue());
                break;
            case 14:
                qtrVar.v(gbrVar.i, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                qtrVar.y(gbrVar.i, ((Long) entry.getValue()).longValue());
                break;
            case 16:
                qtrVar.j(gbrVar.i, ((Integer) entry.getValue()).intValue());
                break;
            case 17:
                qtrVar.i(gbrVar.i, ((Long) entry.getValue()).longValue());
                break;
        }
    }
}
