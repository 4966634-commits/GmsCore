package com.google.android.gms.internal.wear_companion;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watch.commonnotification.NTFCmdId;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
final class zzjly extends zzjhx {
    static final int[] zza = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, NTFCmdId.CID_NTF_SYNC_NEED_ICON_VALUE, FitnessProto$FitnessCmdId.CMD_MENSTRUAL_PERIOD_DATA_VALUE, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private final int zzc;
    private final zzjhx zzd;
    private final zzjhx zze;
    private final int zzf;
    private final int zzg;

    public /* synthetic */ zzjly(zzjhx zzjhxVar, zzjhx zzjhxVar2, byte[] bArr) {
        this(zzjhxVar, zzjhxVar2);
    }

    public static zzjhx zzd(zzjhx zzjhxVar, zzjhx zzjhxVar2) {
        if (zzjhxVar2.zzc() == 0) {
            return zzjhxVar;
        }
        if (zzjhxVar.zzc() == 0) {
            return zzjhxVar2;
        }
        int iZzc = zzjhxVar.zzc() + zzjhxVar2.zzc();
        if (iZzc < 128) {
            return zzz(zzjhxVar, zzjhxVar2);
        }
        if (zzjhxVar instanceof zzjly) {
            zzjly zzjlyVar = (zzjly) zzjhxVar;
            zzjhx zzjhxVar3 = zzjlyVar.zze;
            if (zzjhxVar3.zzc() + zzjhxVar2.zzc() < 128) {
                return new zzjly(zzjlyVar.zzd, zzz(zzjhxVar3, zzjhxVar2));
            }
            zzjhx zzjhxVar4 = zzjlyVar.zzd;
            if (zzjhxVar4.zzf() > zzjhxVar3.zzf() && zzjlyVar.zzg > zzjhxVar2.zzf()) {
                return new zzjly(zzjhxVar4, new zzjly(zzjhxVar3, zzjhxVar2));
            }
        }
        return iZzc >= zzh(Math.max(zzjhxVar.zzf(), zzjhxVar2.zzf()) + 1) ? new zzjly(zzjhxVar, zzjhxVar2) : zzjlw.zza(zzjhxVar, zzjhxVar2, new ArrayDeque());
    }

    public static int zzh(int i) {
        int[] iArr = zza;
        int length = iArr.length;
        if (i >= 47) {
            return Integer.MAX_VALUE;
        }
        return iArr[i];
    }

    private static zzjhx zzz(zzjhx zzjhxVar, zzjhx zzjhxVar2) {
        int iZzc = zzjhxVar.zzc();
        int iZzc2 = zzjhxVar2.zzc();
        byte[] bArr = new byte[iZzc + iZzc2];
        zzjhxVar.zzr(bArr, 0, 0, iZzc);
        zzjhxVar2.zzr(bArr, 0, iZzc, iZzc2);
        return new zzjhu(bArr);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzjhx)) {
            return false;
        }
        zzjhx zzjhxVar = (zzjhx) obj;
        int i = this.zzc;
        if (i != zzjhxVar.zzc()) {
            return false;
        }
        if (i == 0) {
            return true;
        }
        int iZzu = zzu();
        int iZzu2 = zzjhxVar.zzu();
        if (iZzu != 0 && iZzu2 != 0 && iZzu != iZzu2) {
            return false;
        }
        byte[] bArr = null;
        zzjlx zzjlxVar = new zzjlx(this, bArr);
        zzjht zzjhtVarZza = zzjlxVar.next();
        zzjlx zzjlxVar2 = new zzjlx(zzjhxVar, bArr);
        zzjht zzjhtVarZza2 = zzjlxVar2.next();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int iZzc = zzjhtVarZza.zzc() - i2;
            int iZzc2 = zzjhtVarZza2.zzc() - i3;
            int iMin = Math.min(iZzc, iZzc2);
            if (!(i2 == 0 ? zzjhtVarZza.zzh(zzjhtVarZza2, i3, iMin) : zzjhtVarZza2.zzh(zzjhtVarZza, i2, iMin))) {
                return false;
            }
            i4 += iMin;
            if (i4 >= i) {
                if (i4 == i) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == iZzc) {
                i2 = 0;
                zzjhtVarZza = zzjlxVar.next();
            } else {
                i2 += iMin;
                zzjhtVarZza = zzjhtVarZza;
            }
            if (iMin == iZzc2) {
                zzjhtVarZza2 = zzjlxVar2.next();
                i3 = 0;
            } else {
                i3 += iMin;
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new zzjlv(this);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final byte zza(int i) {
        zzjhx.zzv(i, this.zzc);
        return zzb(i);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final byte zzb(int i) {
        int i2 = this.zzf;
        return i < i2 ? this.zzd.zzb(i) : this.zze.zzb(i - i2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        int i4 = i + i3;
        int i5 = this.zzf;
        if (i4 <= i5) {
            this.zzd.zze(bArr, i, i2, i3);
        } else {
            if (i >= i5) {
                this.zze.zze(bArr, i - i5, i2, i3);
                return;
            }
            int i6 = i5 - i;
            this.zzd.zze(bArr, i, i2, i6);
            this.zze.zze(bArr, 0, i2 + i6, i3 - i6);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final int zzf() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final boolean zzg() {
        return this.zzc >= zzh(this.zzg);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final zzjhx zzi(int i, int i2) {
        int i3 = this.zzc;
        int iZzw = zzjhx.zzw(i, i2, i3);
        if (iZzw == 0) {
            return zzjhx.zzb;
        }
        if (iZzw == i3) {
            return this;
        }
        int i4 = this.zzf;
        if (i2 <= i4) {
            return this.zzd.zzi(i, i2);
        }
        int i5 = i2 - i4;
        if (i >= i4) {
            return this.zze.zzi(i - i4, i5);
        }
        zzjhx zzjhxVar = this.zzd;
        return new zzjly(zzjhxVar.zzi(i, zzjhxVar.zzc()), this.zze.zzi(0, i5));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final ByteBuffer zzj() {
        return ByteBuffer.wrap(zzs()).asReadOnlyBuffer();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final void zzk(zzjhm zzjhmVar) throws IOException {
        this.zzd.zzk(zzjhmVar);
        this.zze.zzk(zzjhmVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final int zzl(int i, int i2, int i3) {
        int i4 = i2 + i3;
        int i5 = this.zzf;
        if (i4 <= i5) {
            return this.zzd.zzl(i, i2, i3);
        }
        if (i2 >= i5) {
            return this.zze.zzl(i, i2 - i5, i3);
        }
        int i6 = i5 - i2;
        return this.zze.zzl(this.zzd.zzl(i, i2, i6), 0, i3 - i6);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    public final zzjib zzm() {
        boolean z = true;
        ArrayList<ByteBuffer> arrayList = new ArrayList();
        byte[] bArr = null;
        zzjlx zzjlxVar = new zzjlx(this, bArr);
        while (zzjlxVar.hasNext()) {
            arrayList.add(zzjlxVar.next().zzj());
        }
        int i = zzjib.zzf;
        int i2 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : arrayList) {
            iRemaining += byteBuffer.remaining();
            i2 = byteBuffer.hasArray() ? i2 | 1 : byteBuffer.isDirect() ? i2 | 2 : i2 | 4;
        }
        return i2 == 2 ? new zzjhz(arrayList, iRemaining, z, bArr) : zzjib.zzF(new zzjkk(arrayList), 4096);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhx
    /* renamed from: zzn */
    public final zzjhr iterator() {
        return new zzjlv(this);
    }

    public final /* synthetic */ zzjhx zzx() {
        return this.zzd;
    }

    public final /* synthetic */ zzjhx zzy() {
        return this.zze;
    }

    private zzjly(zzjhx zzjhxVar, zzjhx zzjhxVar2) {
        this.zzd = zzjhxVar;
        this.zze = zzjhxVar2;
        int iZzc = zzjhxVar.zzc();
        this.zzf = iZzc;
        this.zzc = iZzc + zzjhxVar2.zzc();
        this.zzg = Math.max(zzjhxVar.zzf(), zzjhxVar2.zzf()) + 1;
    }
}
