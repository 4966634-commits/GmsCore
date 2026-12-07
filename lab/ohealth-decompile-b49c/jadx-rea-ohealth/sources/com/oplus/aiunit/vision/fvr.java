package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.n1;
import com.google.android.gms.internal.measurement.zzjt;
import com.oplus.aiunit.vision.fvr;

/* loaded from: classes3.dex */
public abstract class fvr<MessageType extends com.google.android.gms.internal.measurement.n1<MessageType, BuilderType>, BuilderType extends fvr<MessageType, BuilderType>> implements tas {
    @Override // com.oplus.aiunit.vision.tas
    public final /* synthetic */ tas Y(byte[] bArr, com.google.android.gms.internal.measurement.r1 r1Var) throws zzjt {
        return i(bArr, 0, bArr.length, r1Var);
    }

    public abstract /* synthetic */ Object clone() throws CloneNotSupportedException;

    public abstract BuilderType g(byte[] bArr, int i, int i2) throws zzjt;

    public abstract BuilderType i(byte[] bArr, int i, int i2, com.google.android.gms.internal.measurement.r1 r1Var) throws zzjt;

    @Override // com.oplus.aiunit.vision.tas
    public final /* synthetic */ tas zza(byte[] bArr) throws zzjt {
        return g(bArr, 0, bArr.length);
    }
}
