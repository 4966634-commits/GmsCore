package com.google.android.gms.wearable.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.wearable.CapabilityInfo;
import com.google.android.gms.wearable.Node;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.xoh;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
public final class zzbb extends AbstractSafeParcelable implements CapabilityInfo {
    public static final Parcelable.Creator<zzbb> CREATOR = new zzbc();
    private final String zzb;
    private final List zzc;
    private final Object zza = new Object();
    private Set zzd = null;

    public zzbb(String str, List list) {
        this.zzb = str;
        this.zzc = list;
        ise.l(str);
        ise.l(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzbb.class != obj.getClass()) {
            return false;
        }
        zzbb zzbbVar = (zzbb) obj;
        String str = this.zzb;
        if (str == null ? zzbbVar.zzb != null : !str.equals(zzbbVar.zzb)) {
            return false;
        }
        List list = this.zzc;
        return list == null ? zzbbVar.zzc == null : list.equals(zzbbVar.zzc);
    }

    @Override // com.google.android.gms.wearable.CapabilityInfo
    public final String getName() {
        return this.zzb;
    }

    @Override // com.google.android.gms.wearable.CapabilityInfo
    public final Set<Node> getNodes() {
        Set<Node> set;
        synchronized (this.zza) {
            try {
                if (this.zzd == null) {
                    this.zzd = new HashSet(this.zzc);
                }
                set = this.zzd;
            } catch (Throwable th) {
                throw th;
            }
        }
        return set;
    }

    public final int hashCode() {
        String str = this.zzb;
        int iHashCode = str != null ? str.hashCode() : 0;
        List list = this.zzc;
        return ((iHashCode + 31) * 31) + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzc);
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 17 + strValueOf.length() + 1);
        sb.append("CapabilityInfo{");
        sb.append(str);
        sb.append(Consistents.SPLIT_DOS);
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zzb;
        int iA = xoh.a(parcel);
        xoh.H(parcel, 2, str, false);
        xoh.L(parcel, 3, this.zzc, false);
        xoh.b(parcel, iA);
    }
}
