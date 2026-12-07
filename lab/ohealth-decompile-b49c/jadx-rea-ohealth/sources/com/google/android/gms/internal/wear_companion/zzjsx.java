package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.yla;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
final class zzjsx extends InputStream implements yla {
    private zzjlg zza;
    private final zzjlo zzb;
    private ByteArrayInputStream zzc;

    public zzjsx(zzjlg zzjlgVar, zzjlo zzjloVar) {
        this.zza = zzjlgVar;
        this.zzb = zzjloVar;
    }

    @Override // java.io.InputStream
    public final int available() {
        zzjlg zzjlgVar = this.zza;
        if (zzjlgVar != null) {
            return zzjlgVar.zzau();
        }
        ByteArrayInputStream byteArrayInputStream = this.zzc;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    public final int drainTo(OutputStream outputStream) throws IOException {
        zzjlg zzjlgVar = this.zza;
        if (zzjlgVar != null) {
            int iZzau = zzjlgVar.zzau();
            this.zza.zzai(outputStream);
            this.zza = null;
            return iZzau;
        }
        ByteArrayInputStream byteArrayInputStream = this.zzc;
        if (byteArrayInputStream == null) {
            return 0;
        }
        int i = zzjsz.zzb;
        jse.t(byteArrayInputStream, "inputStream cannot be null!");
        jse.t(outputStream, "outputStream cannot be null!");
        byte[] bArr = new byte[8192];
        long j = 0;
        while (true) {
            int i2 = byteArrayInputStream.read(bArr);
            if (i2 == -1) {
                int i3 = (int) j;
                this.zzc = null;
                return i3;
            }
            outputStream.write(bArr, 0, i2);
            j += i2;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        zzjlg zzjlgVar = this.zza;
        if (zzjlgVar != null) {
            this.zzc = new ByteArrayInputStream(zzjlgVar.zzah());
            this.zza = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.zzc;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    public final zzjlg zza() {
        zzjlg zzjlgVar = this.zza;
        if (zzjlgVar != null) {
            return zzjlgVar;
        }
        throw new IllegalStateException("message not available");
    }

    public final zzjlo zzb() {
        return this.zzb;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        zzjlg zzjlgVar = this.zza;
        if (zzjlgVar != null) {
            int iZzau = zzjlgVar.zzau();
            if (iZzau == 0) {
                this.zza = null;
                this.zzc = null;
                return -1;
            }
            if (i2 >= iZzau) {
                zzjii zzjiiVarZzz = zzjii.zzz(bArr, i, iZzau);
                this.zza.zzaL(zzjiiVarZzz);
                zzjiiVarZzz.zzE();
                this.zza = null;
                this.zzc = null;
                return iZzau;
            }
            this.zzc = new ByteArrayInputStream(this.zza.zzah());
            this.zza = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.zzc;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i, i2);
        }
        return -1;
    }
}
