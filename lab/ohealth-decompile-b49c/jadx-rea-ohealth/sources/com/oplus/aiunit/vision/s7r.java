package com.oplus.aiunit.vision;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;

/* loaded from: classes3.dex */
public final class s7r implements qtr {
    public final com.google.android.gms.internal.mlkit_vision_barcode_bundled.k a;

    public s7r(com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar) {
        Charset charset = pdr.a;
        this.a = kVar;
        kVar.a = this;
    }

    public static s7r B(com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar) {
        s7r s7rVar = kVar.a;
        return s7rVar != null ? s7rVar : new s7r(kVar);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void A(int i, Object obj, dnr dnrVar) throws IOException {
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar = this.a;
        kVar.u(i, 3);
        dnrVar.e((xir) obj, kVar.a);
        kVar.u(i, 4);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void a(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof o3r)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.h(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).getClass();
                i3++;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.g(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        o3r o3rVar = (o3r) list;
        if (!z) {
            while (i2 < o3rVar.size()) {
                this.a.h(i, o3rVar.b(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < o3rVar.size(); i6++) {
            o3rVar.b(i6);
            i5++;
        }
        this.a.w(i5);
        while (i2 < o3rVar.size()) {
            this.a.g(o3rVar.b(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void b(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof xbr)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xbr xbrVar = (xbr) list;
        if (!z) {
            while (i2 < xbrVar.size()) {
                this.a.j(i, xbrVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < xbrVar.size(); i6++) {
            xbrVar.a(i6);
            i5 += 4;
        }
        this.a.w(i5);
        while (i2 < xbrVar.size()) {
            this.a.k(xbrVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void c(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof xbr)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(((Integer) list.get(i3)).intValue());
            }
            this.a.w(iB);
            while (i2 < list.size()) {
                this.a.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xbr xbrVar = (xbr) list;
        if (!z) {
            while (i2 < xbrVar.size()) {
                this.a.n(i, xbrVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < xbrVar.size(); i4++) {
            iB2 += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(xbrVar.a(i4));
        }
        this.a.w(iB2);
        while (i2 < xbrVar.size()) {
            this.a.o(xbrVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void d(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof y7r)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.l(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                i3 += 8;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.m(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        y7r y7rVar = (y7r) list;
        if (!z) {
            while (i2 < y7rVar.size()) {
                this.a.l(i, Double.doubleToRawLongBits(y7rVar.a(i2)));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < y7rVar.size(); i6++) {
            y7rVar.a(i6);
            i5 += 8;
        }
        this.a.w(i5);
        while (i2 < y7rVar.size()) {
            this.a.m(Double.doubleToRawLongBits(y7rVar.a(i2)));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void e(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof chr)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.l(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.m(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        chr chrVar = (chr) list;
        if (!z) {
            while (i2 < chrVar.size()) {
                this.a.l(i, chrVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < chrVar.size(); i6++) {
            chrVar.a(i6);
            i5 += 8;
        }
        this.a.w(i5);
        while (i2 < chrVar.size()) {
            this.a.m(chrVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void f(int i, String str) throws IOException {
        this.a.t(i, str);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void g(int i, boolean z) throws IOException {
        this.a.h(i, z);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void h(int i, zzdf zzdfVar) throws IOException {
        this.a.i(i, zzdfVar);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void i(int i, long j) throws IOException {
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar = this.a;
        kVar.x(i, (j >> 63) ^ (j + j));
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void j(int i, int i2) throws IOException {
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar = this.a;
        kVar.v(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.oplus.aiunit.vision.qtr
    @Deprecated
    public final void k(int i) throws IOException {
        this.a.u(i, 3);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void l(int i, int i2) throws IOException {
        this.a.v(i, i2);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void m(int i, float f) throws IOException {
        this.a.j(i, Float.floatToRawIntBits(f));
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void n(int i, Object obj) throws IOException {
        boolean z = obj instanceof zzdf;
        com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar = this.a;
        if (z) {
            kVar.s(i, (zzdf) obj);
        } else {
            kVar.r(i, (xir) obj);
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void o(int i, long j) throws IOException {
        this.a.l(i, j);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void p(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof pfr)) {
            while (i2 < list.size()) {
                this.a.t(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        pfr pfrVar = (pfr) list;
        while (i2 < list.size()) {
            Object objZza = pfrVar.zza();
            if (objZza instanceof String) {
                this.a.t(i, (String) objZza);
            } else {
                this.a.i(i, (zzdf) objZza);
            }
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void q(int i, long j) throws IOException {
        this.a.x(i, j);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void r(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.a.i(i, (zzdf) list.get(i2));
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void s(int i, long j) throws IOException {
        this.a.x(i, j);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void t(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof xbr)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(((Integer) list.get(i3)).intValue());
            }
            this.a.w(iB);
            while (i2 < list.size()) {
                this.a.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xbr xbrVar = (xbr) list;
        if (!z) {
            while (i2 < xbrVar.size()) {
                this.a.n(i, xbrVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < xbrVar.size(); i4++) {
            iB2 += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(xbrVar.a(i4));
        }
        this.a.w(iB2);
        while (i2 < xbrVar.size()) {
            this.a.o(xbrVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void u(int i, int i2) throws IOException {
        this.a.n(i, i2);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void v(int i, int i2) throws IOException {
        this.a.j(i, i2);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void w(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof n9r)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.k(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        n9r n9rVar = (n9r) list;
        if (!z) {
            while (i2 < n9rVar.size()) {
                this.a.j(i, Float.floatToRawIntBits(n9rVar.a(i2)));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < n9rVar.size(); i6++) {
            n9rVar.a(i6);
            i5 += 4;
        }
        this.a.w(i5);
        while (i2 < n9rVar.size()) {
            this.a.k(Float.floatToRawIntBits(n9rVar.a(i2)));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void x(int i, Object obj, dnr dnrVar) throws IOException {
        this.a.q(i, (xir) obj, dnrVar);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void y(int i, long j) throws IOException {
        this.a.l(i, j);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void z(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof chr)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.x(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(((Long) list.get(i3)).longValue());
            }
            this.a.w(iB);
            while (i2 < list.size()) {
                this.a.y(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        chr chrVar = (chr) list;
        if (!z) {
            while (i2 < chrVar.size()) {
                this.a.x(i, chrVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < chrVar.size(); i4++) {
            iB2 += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(chrVar.a(i4));
        }
        this.a.w(iB2);
        while (i2 < chrVar.size()) {
            this.a.y(chrVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void zzA(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof chr)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.l(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.m(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        chr chrVar = (chr) list;
        if (!z) {
            while (i2 < chrVar.size()) {
                this.a.l(i, chrVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < chrVar.size(); i6++) {
            chrVar.a(i6);
            i5 += 8;
        }
        this.a.w(i5);
        while (i2 < chrVar.size()) {
            this.a.m(chrVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void zzC(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof xbr)) {
            if (!z) {
                while (i2 < list.size()) {
                    com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar = this.a;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    kVar.v(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iA += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            this.a.w(iA);
            while (i2 < list.size()) {
                com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar2 = this.a;
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                kVar2.w((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        xbr xbrVar = (xbr) list;
        if (!z) {
            while (i2 < xbrVar.size()) {
                com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar3 = this.a;
                int iA2 = xbrVar.a(i2);
                kVar3.v(i, (iA2 >> 31) ^ (iA2 + iA2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iA3 = 0;
        for (int i4 = 0; i4 < xbrVar.size(); i4++) {
            int iA4 = xbrVar.a(i4);
            iA3 += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a((iA4 >> 31) ^ (iA4 + iA4));
        }
        this.a.w(iA3);
        while (i2 < xbrVar.size()) {
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar4 = this.a;
            int iA5 = xbrVar.a(i2);
            kVar4.w((iA5 >> 31) ^ (iA5 + iA5));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void zzE(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof chr)) {
            if (!z) {
                while (i2 < list.size()) {
                    com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar = this.a;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    kVar.x(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iB += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            this.a.w(iB);
            while (i2 < list.size()) {
                com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar2 = this.a;
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                kVar2.y((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        chr chrVar = (chr) list;
        if (!z) {
            while (i2 < chrVar.size()) {
                com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar3 = this.a;
                long jA = chrVar.a(i2);
                kVar3.x(i, (jA >> 63) ^ (jA + jA));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < chrVar.size(); i4++) {
            long jA2 = chrVar.a(i4);
            iB2 += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b((jA2 >> 63) ^ (jA2 + jA2));
        }
        this.a.w(iB2);
        while (i2 < chrVar.size()) {
            com.google.android.gms.internal.mlkit_vision_barcode_bundled.k kVar4 = this.a;
            long jA3 = chrVar.a(i2);
            kVar4.y((jA3 >> 63) ^ (jA3 + jA3));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void zzJ(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof xbr)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.v(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(((Integer) list.get(i3)).intValue());
            }
            this.a.w(iA);
            while (i2 < list.size()) {
                this.a.w(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xbr xbrVar = (xbr) list;
        if (!z) {
            while (i2 < xbrVar.size()) {
                this.a.v(i, xbrVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < xbrVar.size(); i4++) {
            iA2 += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.a(xbrVar.a(i4));
        }
        this.a.w(iA2);
        while (i2 < xbrVar.size()) {
            this.a.w(xbrVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void zzL(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof chr)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.x(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(((Long) list.get(i3)).longValue());
            }
            this.a.w(iB);
            while (i2 < list.size()) {
                this.a.y(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        chr chrVar = (chr) list;
        if (!z) {
            while (i2 < chrVar.size()) {
                this.a.x(i, chrVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < chrVar.size(); i4++) {
            iB2 += com.google.android.gms.internal.mlkit_vision_barcode_bundled.k.b(chrVar.a(i4));
        }
        this.a.w(iB2);
        while (i2 < chrVar.size()) {
            this.a.y(chrVar.a(i2));
            i2++;
        }
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void zzf(int i, double d) throws IOException {
        this.a.l(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.oplus.aiunit.vision.qtr
    @Deprecated
    public final void zzh(int i) throws IOException {
        this.a.u(i, 4);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void zzi(int i, int i2) throws IOException {
        this.a.n(i, i2);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void zzk(int i, int i2) throws IOException {
        this.a.j(i, i2);
    }

    @Override // com.oplus.aiunit.vision.qtr
    public final void zzy(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof xbr)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.a.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            this.a.w(i3);
            while (i2 < list.size()) {
                this.a.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        xbr xbrVar = (xbr) list;
        if (!z) {
            while (i2 < xbrVar.size()) {
                this.a.j(i, xbrVar.a(i2));
                i2++;
            }
            return;
        }
        this.a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < xbrVar.size(); i6++) {
            xbrVar.a(i6);
            i5 += 4;
        }
        this.a.w(i5);
        while (i2 < xbrVar.size()) {
            this.a.k(xbrVar.a(i2));
            i2++;
        }
    }
}
