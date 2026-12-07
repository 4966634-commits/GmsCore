package com.google.android.gms.internal.wear_companion;

import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes3.dex */
final class zzh {
    int zza;
    int zzb;
    int zzg;
    int zzh;
    int zzi;
    int zzm;
    private final int zzo;
    private final int zzp;
    private final byte[] zzq;
    private final int zzr;
    private int zzs;
    private int zzt;
    final int[] zzc = new int[PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED];
    final int[] zzd = new int[PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED];
    int zze = 0;
    boolean zzf = false;
    int zzj = 0;
    int zzk = 0;
    final int[] zzl = {0, 1, 3, 7, 15, 31, 63, 127, 255, 511, AnalyticsListener.EVENT_DRM_KEYS_LOADED, 2047, 4095, 8191, 16383, 32767, 65535};
    final byte[] zzn = new byte[256];

    public zzh(int i, int i2, byte[] bArr, int i3) {
        this.zzo = i;
        this.zzp = i2;
        this.zzq = bArr;
        this.zzr = Math.max(2, i3);
    }

    private final int zzg() {
        int i = this.zzs;
        if (i == 0) {
            return -1;
        }
        this.zzs = i - 1;
        byte[] bArr = this.zzq;
        int i2 = this.zzt;
        this.zzt = i2 + 1;
        return bArr[i2] & 255;
    }

    public final void zza(byte b, OutputStream outputStream) throws IOException {
        int i = this.zzm;
        int i2 = i + 1;
        this.zzm = i2;
        this.zzn[i] = b;
        if (i2 >= 254) {
            zzd(outputStream);
        }
    }

    public final void zzb(int i) {
        for (int i2 = 0; i2 < 5003; i2++) {
            this.zzc[i2] = -1;
        }
    }

    public final void zzc(OutputStream outputStream) throws IOException {
        int i;
        int i2 = this.zzr;
        outputStream.write(i2);
        this.zzs = this.zzo * this.zzp;
        this.zzt = 0;
        int i3 = i2 + 1;
        this.zzg = i3;
        this.zzf = false;
        this.zza = i3;
        this.zzb = zze(i3);
        int i4 = 1 << i2;
        this.zzh = i4;
        this.zzi = i4 + 1;
        this.zze = i4 + 2;
        this.zzm = 0;
        int iZzg = zzg();
        int i5 = 0;
        int i6 = 5003;
        while (i6 < 65536) {
            i6 += i6;
            i5++;
        }
        int i7 = 8 - i5;
        zzb(PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED);
        zzf(this.zzh, outputStream);
        while (true) {
            int iZzg2 = zzg();
            if (iZzg2 == -1) {
                zzf(iZzg, outputStream);
                zzf(this.zzi, outputStream);
                outputStream.write(0);
                return;
            }
            int i8 = (iZzg2 << 12) + iZzg;
            int i9 = (iZzg2 << i7) ^ iZzg;
            int[] iArr = this.zzc;
            int i10 = iArr[i9];
            if (i10 == i8) {
                iZzg = this.zzd[i9];
            } else {
                if (i10 >= 0) {
                    int i11 = 5003 - i9;
                    if (i9 == 0) {
                        i11 = 1;
                    }
                    do {
                        i9 -= i11;
                        if (i9 < 0) {
                            i9 += PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED;
                        }
                        i = iArr[i9];
                        if (i == i8) {
                            iZzg = this.zzd[i9];
                            break;
                        }
                    } while (i >= 0);
                }
                zzf(iZzg, outputStream);
                int i12 = this.zze;
                if (i12 < 4096) {
                    int[] iArr2 = this.zzd;
                    this.zze = i12 + 1;
                    iArr2[i9] = i12;
                    iArr[i9] = i8;
                } else {
                    zzb(PlaybackException.ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED);
                    int i13 = this.zzh;
                    this.zze = i13 + 2;
                    this.zzf = true;
                    zzf(i13, outputStream);
                }
                iZzg = iZzg2;
            }
        }
    }

    public final void zzd(OutputStream outputStream) throws IOException {
        int i = this.zzm;
        if (i > 0) {
            outputStream.write(i);
            outputStream.write(this.zzn, 0, this.zzm);
            this.zzm = 0;
        }
    }

    public final int zze(int i) {
        return (1 << i) - 1;
    }

    public final void zzf(int i, OutputStream outputStream) throws IOException {
        int[] iArr = this.zzl;
        int i2 = this.zzj;
        int i3 = this.zzk;
        int i4 = iArr[i3] & i2;
        if (i3 > 0) {
            this.zzj = i4 | (i << i3);
        } else {
            this.zzj = i;
        }
        this.zzk = i3 + this.zza;
        while (this.zzk >= 8) {
            zza((byte) (this.zzj & 255), outputStream);
            this.zzj >>= 8;
            this.zzk -= 8;
        }
        if (this.zze > this.zzb || this.zzf) {
            if (this.zzf) {
                int i5 = this.zzg;
                this.zza = i5;
                this.zzb = zze(i5);
                this.zzf = false;
            } else {
                int i6 = this.zza + 1;
                this.zza = i6;
                this.zzb = i6 == 12 ? 4096 : zze(i6);
            }
        }
        if (i == this.zzi) {
            while (this.zzk > 0) {
                zza((byte) (this.zzj & 255), outputStream);
                this.zzj >>= 8;
                this.zzk -= 8;
            }
            zzd(outputStream);
        }
    }
}
