package com.google.android.gms.internal.wear_companion;

import com.heytap.sporthealth.blib.Consistents;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes3.dex */
public abstract class zzjhx implements Serializable, Iterable {
    public static final zzjhx zzb = new zzjhu(zzjkh.zzd);
    private static final Comparator zzc;
    private static final zzjhw zzd;
    private int zza = 0;

    static {
        int i = zzjhf.zza;
        zzd = new zzjhw(null);
        zzc = new zzjho();
    }

    private static zzjhx zzd(Iterator it, int i) {
        if (i <= 0) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(i)));
        }
        if (i == 1) {
            return (zzjhx) it.next();
        }
        int i2 = i >>> 1;
        zzjhx zzjhxVarZzd = zzd(it, i2);
        zzjhx zzjhxVarZzd2 = zzd(it, i - i2);
        if (Integer.MAX_VALUE - zzjhxVarZzd.zzc() >= zzjhxVarZzd2.zzc()) {
            return zzjly.zzd(zzjhxVarZzd, zzjhxVarZzd2);
        }
        int iZzc = zzjhxVarZzd.zzc();
        int iZzc2 = zzjhxVarZzd2.zzc();
        StringBuilder sb = new StringBuilder(String.valueOf(iZzc).length() + 31 + String.valueOf(iZzc2).length());
        sb.append("ByteString would be too long: ");
        sb.append(iZzc);
        sb.append("+");
        sb.append(iZzc2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static zzjhx zzp(byte[] bArr, int i, int i2) {
        zzw(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new zzjhu(bArr2);
    }

    public static zzjhx zzq(Iterable iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? zzb : zzd(iterable.iterator(), size);
    }

    public static zzjhv zzt() {
        return new zzjhv(128);
    }

    public static void zzv(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 11);
                sb.append("Index < 0: ");
                sb.append(i);
                throw new ArrayIndexOutOfBoundsException(sb.toString());
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 18 + String.valueOf(i2).length());
            sb2.append("Index > length: ");
            sb2.append(i);
            sb2.append(Consistents.SPLIT_DOS);
            sb2.append(i2);
            throw new ArrayIndexOutOfBoundsException(sb2.toString());
        }
    }

    public static int zzw(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(Consistents.SPLIT_DOS);
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length());
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzl = this.zza;
        if (iZzl == 0) {
            int iZzc = zzc();
            iZzl = zzl(iZzc, 0, iZzc);
            if (iZzl == 0) {
                iZzl = 1;
            }
            this.zza = iZzl;
        }
        return iZzl;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(zzc()), zzc() <= 50 ? zzjmn.zza(this) : zzjmn.zza(zzi(0, 47)).concat("..."));
    }

    public abstract byte zza(int i);

    public abstract byte zzb(int i);

    public abstract int zzc();

    public abstract void zze(byte[] bArr, int i, int i2, int i3);

    public abstract int zzf();

    public abstract boolean zzg();

    public abstract zzjhx zzi(int i, int i2);

    public abstract ByteBuffer zzj();

    public abstract void zzk(zzjhm zzjhmVar) throws IOException;

    public abstract int zzl(int i, int i2, int i3);

    public abstract zzjib zzm();

    @Override // java.lang.Iterable
    /* renamed from: zzn, reason: merged with bridge method [inline-methods] */
    public zzjhr iterator() {
        return new zzjhn(this);
    }

    public final boolean zzo() {
        return zzc() == 0;
    }

    @Deprecated
    public final void zzr(byte[] bArr, int i, int i2, int i3) {
        zzw(0, i3, zzc());
        zzw(i2, i2 + i3, bArr.length);
        if (i3 > 0) {
            zze(bArr, 0, i2, i3);
        }
    }

    public final byte[] zzs() {
        int iZzc = zzc();
        if (iZzc == 0) {
            return zzjkh.zzd;
        }
        byte[] bArr = new byte[iZzc];
        zze(bArr, 0, 0, iZzc);
        return bArr;
    }

    public final int zzu() {
        return this.zza;
    }
}
