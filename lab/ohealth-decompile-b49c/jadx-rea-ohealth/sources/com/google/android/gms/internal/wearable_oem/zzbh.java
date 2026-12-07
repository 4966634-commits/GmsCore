package com.google.android.gms.internal.wearable_oem;

import com.google.android.gms.internal.wearable_oem.zzbg;
import com.google.android.gms.internal.wearable_oem.zzbh;
import java.io.IOException;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class zzbh<MessageType extends zzbh<MessageType, BuilderType>, BuilderType extends zzbg<MessageType, BuilderType>> implements zzdx {
    protected int zza = 0;

    public static void zzK(Iterable iterable, List list) {
        zzbg.zzp(iterable, list);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzdx
    public final zzbu zzH() {
        try {
            int iZzT = zzT();
            zzbu zzbuVar = zzbu.zzb;
            byte[] bArr = new byte[iZzT];
            int i = zzbz.zzb;
            zzbx zzbxVar = new zzbx(bArr, 0, iZzT);
            zzS(zzbxVar);
            zzbxVar.zzy();
            return new zzbt(bArr);
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public final byte[] zzI() {
        try {
            int iZzT = zzT();
            byte[] bArr = new byte[iZzT];
            int i = zzbz.zzb;
            zzbx zzbxVar = new zzbx(bArr, 0, iZzT);
            zzS(zzbxVar);
            zzbxVar.zzy();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public int zzJ(zzei zzeiVar) {
        throw null;
    }
}
