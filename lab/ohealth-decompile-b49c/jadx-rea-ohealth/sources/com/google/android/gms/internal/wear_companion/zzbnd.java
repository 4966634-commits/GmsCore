package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbnd extends Writer implements AutoCloseable {
    private final Writer zza;
    private final char[] zzb;
    private int zzc;
    private final int zzd;
    private char[] zze;
    private int zzf;
    private boolean zzg;
    private int zzh;

    public zzbnd(Writer writer, char[] singleIndent, int i, int i2) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(singleIndent, "singleIndent");
        this.zza = writer;
        this.zzb = singleIndent;
        this.zzc = 0;
        this.zzd = i2;
        this.zze = singleIndent;
        zzb(0);
    }

    private final boolean zzc() {
        int i = this.zzd;
        return i > 0 && this.zzh >= i - this.zzf;
    }

    private final int zzd(char[] cArr, int i, int i2) throws IOException {
        int i3 = 1;
        if (i2 != 1) {
            zze();
            i3 = i2;
        } else if (cArr[i] != '\n') {
            i2 = 1;
            zze();
            i3 = i2;
        }
        this.zza.write(cArr, i, i3);
        this.zzg = false;
        return i + i3;
    }

    private final void zze() throws IOException {
        if (this.zzg) {
            return;
        }
        this.zzg = true;
        int i = this.zzf;
        if (i != 0) {
            if (i > this.zze.length) {
                zzf();
            }
            this.zza.write(this.zze, 0, this.zzf);
        }
    }

    private final void zzf() {
        int iMax;
        char[] cArr = this.zze;
        int length = cArr.length;
        char[] cArr2 = this.zzb;
        if (cArr == cArr2) {
            int length2 = cArr2.length << 3;
            int i = this.zzf;
            iMax = Math.max(length2, i + i);
        } else {
            iMax = length + length;
            int i2 = this.zzf;
            if (iMax < i2) {
                iMax = i2 + i2;
            }
        }
        char[] cArrCopyOf = Arrays.copyOf(this.zze, iMax);
        Intrinsics.checkNotNullExpressionValue(cArrCopyOf, "copyOf(...)");
        this.zze = cArrCopyOf;
        int i3 = length;
        while (true) {
            int length3 = this.zze.length;
            if (i3 >= length3) {
                return;
            }
            int iMin = Math.min(length, length3 - i3);
            char[] cArr3 = this.zze;
            ArraysKt.copyInto(cArr3, cArr3, i3, 0, iMin);
            i3 += iMin;
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.close();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() throws IOException {
        this.zza.flush();
    }

    @Override // java.io.Writer
    public final void write(int i) throws IOException {
        if (i != 10) {
            zze();
            this.zza.write(i);
            this.zzh++;
            if (i != 10 && !zzc()) {
                return;
            }
        }
        this.zza.write(10);
        this.zzh = 0;
        this.zzg = false;
    }

    public final int zza() {
        return this.zzc;
    }

    public final void zzb(int i) {
        int i2 = this.zzd;
        if (i2 > 0) {
            int length = this.zzb.length;
            if (i * length >= i2) {
                i = (i2 - 1) / length;
            }
        }
        this.zzc = i;
        this.zzf = i * this.zzb.length;
    }

    @Override // java.io.Writer
    public final void write(char[] buff, int i, int i2) throws IOException {
        Intrinsics.checkNotNullParameter(buff, "buff");
        int i3 = i;
        int iZzd = i3;
        while (i3 < i + i2) {
            int i4 = i3 + 1;
            if (buff[i3] == '\n') {
                iZzd = zzd(buff, iZzd, i4 - iZzd);
                this.zzh = 0;
            } else if (zzc()) {
                int i5 = i4 - iZzd;
                if (this.zzg) {
                    this.zza.write(10);
                    this.zzg = false;
                    this.zzh = i5;
                } else {
                    int iZzd2 = zzd(buff, iZzd, i5 - 1);
                    this.zza.write(10);
                    this.zzg = false;
                    this.zzh = 1;
                    iZzd = iZzd2;
                }
            } else {
                this.zzh++;
            }
            i3 = i4;
        }
        if (iZzd != i3) {
            zze();
            this.zza.write(buff, iZzd, i3 - iZzd);
        }
    }
}
