package com.google.android.gms.internal.fitness;

import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.bnr;
import com.oplus.aiunit.vision.ckr;
import com.oplus.aiunit.vision.dlr;
import com.oplus.aiunit.vision.ikr;
import com.oplus.aiunit.vision.mnr;
import com.oplus.aiunit.vision.okr;
import com.oplus.aiunit.vision.qmr;
import com.oplus.aiunit.vision.qnr;
import com.oplus.aiunit.vision.xsr;
import com.oplus.aiunit.vision.z4s;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes3.dex */
public abstract class zzfx implements Serializable, Iterable<Byte> {
    public static final zzfx zzub = new zzgh(xsr.c);
    private static final bnr zzuc;
    private static final Comparator<zzfx> zzue;
    private int zzud = 0;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        okr okrVar = null;
        zzuc = ikr.a() ? new qnr(okrVar) : new qmr(okrVar);
        zzue = new dlr();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zza(byte b) {
        return b & 255;
    }

    public static int zzc(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(Consistents.SPLIT_DOS);
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(37);
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static zzfx zzk(String str) {
        return new zzgh(str.getBytes(xsr.a));
    }

    public static mnr zzl(int i) {
        return new mnr(i, null);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzb = this.zzud;
        if (iZzb == 0) {
            int size = size();
            iZzb = zzb(size, 0, size);
            if (iZzb == 0) {
                iZzb = 1;
            }
            this.zzud = iZzb;
        }
        return iZzb;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new okr(this);
    }

    public abstract int size();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), size() <= 50 ? z4s.a(this) : String.valueOf(z4s.a(zzd(0, 47))).concat("..."));
    }

    public abstract String zza(Charset charset);

    public abstract void zza(ckr ckrVar) throws IOException;

    public final String zzav() {
        return size() == 0 ? "" : zza(xsr.a);
    }

    public abstract boolean zzaw();

    public final int zzax() {
        return this.zzud;
    }

    public abstract int zzb(int i, int i2, int i3);

    public abstract zzfx zzd(int i, int i2);

    public abstract byte zzj(int i);

    public abstract byte zzk(int i);
}
