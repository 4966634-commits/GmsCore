package com.google.android.gms.internal.wearable_oem;

import com.heytap.sporthealth.blib.Consistents;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
final class zzbb extends AbstractList implements RandomAccess, Serializable {
    final float[] zza;
    final int zzb;
    final int zzc;

    public zzbb(float[] fArr, int i, int i2) {
        this.zza = fArr;
        this.zzb = i;
        this.zzc = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return (obj instanceof Float) && zzbc.zzb(this.zza, ((Float) obj).floatValue(), this.zzb, this.zzc) != -1;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzbb)) {
            return super.equals(obj);
        }
        zzbb zzbbVar = (zzbb) obj;
        int i = this.zzc;
        int i2 = this.zzb;
        int i3 = zzbbVar.zzc;
        int i4 = zzbbVar.zzb;
        int i5 = i - i2;
        if (i3 - i4 != i5) {
            return false;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.zza[i2 + i6] != zzbbVar.zza[i4 + i6]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        int i2 = this.zzc;
        int i3 = this.zzb;
        zzai.zza(i, i2 - i3, "index");
        return Float.valueOf(this.zza[i3 + i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iHashCode = 1;
        for (int i = this.zzb; i < this.zzc; i++) {
            iHashCode = (iHashCode * 31) + Float.hashCode(this.zza[i]);
        }
        return iHashCode;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float[] fArr = this.zza;
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.zzb;
        int iZzb = zzbc.zzb(fArr, fFloatValue, i, this.zzc);
        if (iZzb >= 0) {
            return iZzb - i;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Float) {
            float[] fArr = this.zza;
            float fFloatValue = ((Float) obj).floatValue();
            int i = this.zzb;
            int i2 = this.zzc - 1;
            while (true) {
                if (i2 < i) {
                    i2 = -1;
                    break;
                }
                if (fArr[i2] == fFloatValue) {
                    break;
                }
                i2--;
            }
            if (i2 >= 0) {
                return i2 - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int i2 = this.zzc;
        int i3 = this.zzb;
        Float f = (Float) obj;
        zzai.zza(i, i2 - i3, "index");
        float[] fArr = this.zza;
        int i4 = i3 + i;
        float f2 = fArr[i4];
        f.getClass();
        fArr[i4] = f.floatValue();
        return Float.valueOf(f2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc - this.zzb;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        int i3 = this.zzc;
        int i4 = this.zzb;
        zzai.zzc(i, i2, i3 - i4);
        return i == i2 ? Collections.EMPTY_LIST : new zzbb(this.zza, i + i4, i4 + i2);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        int i = this.zzc;
        int i2 = this.zzb;
        StringBuilder sb = new StringBuilder((i - i2) * 12);
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        float[] fArr = this.zza;
        sb.append(fArr[i2]);
        while (true) {
            i2++;
            if (i2 >= i) {
                sb.append(AbstractJsonLexerKt.END_LIST);
                return sb.toString();
            }
            sb.append(Consistents.SPLIT_DOS);
            sb.append(fArr[i2]);
        }
    }
}
