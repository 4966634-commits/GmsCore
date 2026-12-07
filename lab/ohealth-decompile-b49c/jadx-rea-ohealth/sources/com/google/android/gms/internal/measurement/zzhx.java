package com.google.android.gms.internal.measurement;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.gzr;
import com.oplus.aiunit.vision.jgs;
import com.oplus.aiunit.vision.lyr;
import com.oplus.aiunit.vision.p4s;
import com.oplus.aiunit.vision.pwr;
import com.oplus.aiunit.vision.txr;
import com.oplus.aiunit.vision.uwr;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes3.dex */
public abstract class zzhx implements Serializable, Iterable<Byte> {
    public static final zzhx zza = new zzik(p4s.b);
    private static final lyr zzb = new gzr();
    private int zzc = 0;

    static {
        new uwr();
    }

    public static /* synthetic */ int zza(byte b) {
        return b & 255;
    }

    public static zzhx zzb(byte[] bArr) {
        return new zzik(bArr);
    }

    public static q1 zzc(int i) {
        return new q1(i);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzb = this.zzc;
        if (iZzb == 0) {
            int iZzb2 = zzb();
            iZzb = zzb(iZzb2, 0, iZzb2);
            if (iZzb == 0) {
                iZzb = 1;
            }
            this.zzc = iZzb;
        }
        return iZzb;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new txr(this);
    }

    public final String toString() {
        String strA;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        Integer numValueOf = Integer.valueOf(zzb());
        if (zzb() <= 50) {
            strA = jgs.a(this);
        } else {
            strA = jgs.a(zza(0, 47)) + "...";
        }
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", hexString, numValueOf, strA);
    }

    public abstract byte zza(int i);

    public abstract zzhx zza(int i, int i2);

    public abstract void zza(pwr pwrVar) throws IOException;

    public abstract byte zzb(int i);

    public abstract int zzb();

    public abstract int zzb(int i, int i2, int i3);

    public static int zza(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i + " < 0");
        }
        if (i2 < i) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i + Consistents.SPLIT_DOS + i2);
        }
        throw new IndexOutOfBoundsException("End index: " + i2 + " >= " + i3);
    }

    public final int zza() {
        return this.zzc;
    }

    public static zzhx zza(byte[] bArr) {
        return zza(bArr, 0, bArr.length);
    }

    public static zzhx zza(byte[] bArr, int i, int i2) {
        zza(i, i + i2, bArr.length);
        return new zzik(zzb.a(bArr, i, i2));
    }

    public static zzhx zza(String str) {
        return new zzik(str.getBytes(p4s.a));
    }
}
