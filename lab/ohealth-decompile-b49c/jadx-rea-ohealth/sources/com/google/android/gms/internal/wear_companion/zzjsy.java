package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.yla;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
final class zzjsy implements MethodDescriptor.c {
    private static final ThreadLocal zza = new ThreadLocal();
    private final zzjlo zzb;
    private final zzjlg zzc;

    public zzjsy(zzjlg zzjlgVar, int i) {
        this.zzc = (zzjlg) jse.t(zzjlgVar, "defaultInstance cannot be null");
        this.zzb = zzjlgVar.zzan();
    }

    public final Class getMessageClass() {
        return this.zzc.getClass();
    }

    public final /* synthetic */ Object getMessagePrototype() {
        return this.zzc;
    }

    @Override // io.grpc.MethodDescriptor.c
    public final /* synthetic */ Object parse(InputStream inputStream) throws IOException {
        byte[] bArr;
        if (inputStream instanceof zzjsx) {
            zzjsx zzjsxVar = (zzjsx) inputStream;
            if (zzjsxVar.zzb() == this.zzb) {
                try {
                    return zzjsxVar.zza();
                } catch (IllegalStateException unused) {
                }
            }
        }
        try {
            zzjib zzjibVarZzF = null;
            if (inputStream instanceof yla) {
                int iAvailable = inputStream.available();
                if (iAvailable > 0 && iAvailable <= 4194304) {
                    ThreadLocal threadLocal = zza;
                    Reference reference = (Reference) threadLocal.get();
                    if (reference == null || (bArr = (byte[]) reference.get()) == null || bArr.length < iAvailable) {
                        bArr = new byte[iAvailable];
                        threadLocal.set(new WeakReference(bArr));
                    }
                    int i = iAvailable;
                    while (i > 0) {
                        int i2 = inputStream.read(bArr, iAvailable - i, i);
                        if (i2 == -1) {
                            break;
                        }
                        i -= i2;
                    }
                    if (i != 0) {
                        int i3 = iAvailable - i;
                        StringBuilder sb = new StringBuilder(String.valueOf(iAvailable).length() + 21 + String.valueOf(i3).length());
                        sb.append("size inaccurate: ");
                        sb.append(iAvailable);
                        sb.append(" != ");
                        sb.append(i3);
                        throw new RuntimeException(sb.toString());
                    }
                    zzjibVarZzF = zzjib.zzG(bArr, 0, iAvailable);
                } else if (iAvailable == 0) {
                    return this.zzc;
                }
            }
            if (zzjibVarZzF == null) {
                zzjibVarZzF = zzjib.zzF(inputStream, 4096);
            }
            zzjibVarZzF.zzL(Integer.MAX_VALUE);
            try {
                zzjlg zzjlgVar = (zzjlg) this.zzb.zzb(zzjibVarZzF, zzjsz.zza);
                try {
                    zzjibVarZzF.zzb(0);
                    return zzjlgVar;
                } catch (zzjkj e) {
                    e.zza(zzjlgVar);
                    throw e;
                }
            } catch (zzjkj e2) {
                throw Status.s.r("Invalid protobuf byte sequence").q(e2).d();
            }
        } catch (IOException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // io.grpc.MethodDescriptor.c
    public final /* synthetic */ InputStream stream(Object obj) {
        return new zzjsx((zzjlg) obj, this.zzb);
    }
}
