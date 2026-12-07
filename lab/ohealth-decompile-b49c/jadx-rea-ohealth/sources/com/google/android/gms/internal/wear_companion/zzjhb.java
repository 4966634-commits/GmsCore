package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.internal.wear_companion.zzjha;
import com.google.android.gms.internal.wear_companion.zzjhb;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class zzjhb<MessageType extends zzjhb<MessageType, BuilderType>, BuilderType extends zzjha<MessageType, BuilderType>> implements zzjlg {
    protected int zza = 0;

    public static void zzak(Iterable iterable, List list) {
        zzjha.zzL(iterable, list);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlg
    public final zzjhx zzag() {
        try {
            int iZzau = zzau();
            zzjhx zzjhxVar = zzjhx.zzb;
            byte[] bArr = new byte[iZzau];
            int i = zzjii.zzf;
            zzjif zzjifVar = new zzjif(bArr, 0, iZzau);
            zzaL(zzjifVar);
            return zzjhs.zza(zzjifVar, bArr);
        } catch (IOException e) {
            String name = this.getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjlg
    public final byte[] zzah() {
        try {
            int iZzau = zzau();
            byte[] bArr = new byte[iZzau];
            int i = zzjii.zzf;
            zzjif zzjifVar = new zzjif(bArr, 0, iZzau);
            zzaL(zzjifVar);
            zzjifVar.zzE();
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

    @Override // com.google.android.gms.internal.wear_companion.zzjlg
    public final void zzai(OutputStream outputStream) throws IOException {
        int iZzau = zzau();
        int i = zzjii.zzf;
        if (iZzau > 4096) {
            iZzau = 4096;
        }
        zzjih zzjihVar = new zzjih(outputStream, iZzau);
        zzaL(zzjihVar);
        zzjihVar.zzy();
    }

    public int zzaj(zzjlz zzjlzVar) {
        throw null;
    }
}
