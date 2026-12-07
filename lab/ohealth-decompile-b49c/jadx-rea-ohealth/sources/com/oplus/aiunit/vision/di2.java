package com.oplus.aiunit.vision;

import androidx.media3.datasource.cache.CacheDataSink;
import androidx.work.Data;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.zip.Checksum;

/* loaded from: classes9.dex */
public class di2 implements Checksum {
    public static final int[] b = {0, 52225, 55297, 5120, 61441, ScreenMirrorSportProto.ScreenMirrorLimit.SCREEN_MIRROR_LIMIT_STATS_DATA_BYTES_MAX_VALUE, Data.MAX_DATA_BYTES, 58369, 40961, 27648, 30720, 46081, CacheDataSink.DEFAULT_BUFFER_SIZE, 39937, 34817, 17408};
    public int a;

    public di2() {
        reset();
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        return this.a;
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        this.a = 0;
    }

    @Override // java.util.zip.Checksum
    public void update(int i) {
        int[] iArr = b;
        int i2 = this.a;
        int i3 = iArr[i2 & 15];
        int i4 = (i2 >> 4) & 4095;
        this.a = i4;
        int i5 = (i4 ^ i3) ^ iArr[i & 15];
        this.a = i5;
        int i6 = iArr[i5 & 15];
        int i7 = (i5 >> 4) & 4095;
        this.a = i7;
        this.a = iArr[(i >> 4) & 15] ^ (i7 ^ i6);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] bArr, int i, int i2) {
        while (i < i2) {
            update(bArr[i]);
            i++;
        }
    }
}
