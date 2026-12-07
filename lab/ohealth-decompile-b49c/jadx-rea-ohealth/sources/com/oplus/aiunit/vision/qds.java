package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzlf;

/* loaded from: classes3.dex */
public final class qds implements x9s {
    public final jas a;
    public final String b;
    public final Object[] c;
    public final int d;

    public qds(jas jasVar, String str, Object[] objArr) {
        this.a = jasVar;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    public final String a() {
        return this.b;
    }

    public final Object[] b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.x9s
    public final jas zza() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.x9s
    public final zzlf zzb() {
        int i = this.d;
        return (i & 1) != 0 ? zzlf.PROTO2 : (i & 4) == 4 ? zzlf.EDITIONS : zzlf.PROTO3;
    }

    @Override // com.oplus.aiunit.vision.x9s
    public final boolean zzc() {
        return (this.d & 2) == 2;
    }
}
