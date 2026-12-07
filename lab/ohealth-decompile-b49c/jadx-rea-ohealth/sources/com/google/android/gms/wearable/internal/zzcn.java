package com.google.android.gms.wearable.internal;

import com.google.android.gms.wearable.ChannelIOException;
import com.oplus.aiunit.vision.ise;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes3.dex */
public final class zzcn extends InputStream implements AutoCloseable {
    private final InputStream zza;
    private volatile zzby zzb;

    public zzcn(InputStream inputStream) {
        this.zza = (InputStream) ise.l(inputStream);
    }

    private final int zzb(int i) throws ChannelIOException {
        if (i != -1) {
            return i;
        }
        zzby zzbyVar = this.zzb;
        if (zzbyVar == null) {
            return -1;
        }
        throw new ChannelIOException("Channel closed unexpectedly before stream was finished", zzbyVar.zza, zzbyVar.zzb);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        return this.zza.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.close();
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.zza.mark(i);
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.zza.markSupported();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        int i = this.zza.read();
        zzb(i);
        return i;
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        this.zza.reset();
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        return this.zza.skip(j);
    }

    public final void zza(zzby zzbyVar) {
        this.zzb = (zzby) ise.l(zzbyVar);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i = this.zza.read(bArr);
        zzb(i);
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.zza.read(bArr, i, i2);
        zzb(i3);
        return i3;
    }
}
