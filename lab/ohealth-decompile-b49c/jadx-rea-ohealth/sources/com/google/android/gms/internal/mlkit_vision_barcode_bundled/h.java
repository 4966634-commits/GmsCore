package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.h;
import com.oplus.aiunit.vision.dnr;
import com.oplus.aiunit.vision.x1r;
import com.oplus.aiunit.vision.xir;
import java.io.IOException;

/* loaded from: classes3.dex */
public abstract class h<MessageType extends h<MessageType, BuilderType>, BuilderType extends x1r<MessageType, BuilderType>> implements xir {
    protected int zza = 0;

    public int d(dnr dnrVar) {
        throw null;
    }

    public final byte[] e() {
        try {
            int iZzF = zzF();
            byte[] bArr = new byte[iZzF];
            j jVar = new j(bArr, 0, iZzF);
            c(jVar);
            jVar.c();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    @Override // com.oplus.aiunit.vision.xir
    public final zzdf zzC() {
        try {
            int iZzF = zzF();
            zzdf zzdfVar = zzdf.zzb;
            byte[] bArr = new byte[iZzF];
            j jVar = new j(bArr, 0, iZzF);
            c(jVar);
            jVar.c();
            return new zzde(bArr);
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
        }
    }
}
