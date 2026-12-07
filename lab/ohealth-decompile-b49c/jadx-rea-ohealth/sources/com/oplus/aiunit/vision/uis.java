package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.google.android.gms.internal.measurement.zzjt;

/* loaded from: classes3.dex */
public final class uis {
    public static /* synthetic */ void a(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) throws zzjt {
        if (e(b2) || (((b << 28) + (b2 + 112)) >> 30) != 0 || e(b3) || e(b4)) {
            throw zzjt.zzd();
        }
        int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
        cArr[i] = (char) ((i2 >>> 10) + 55232);
        cArr[i + 1] = (char) ((i2 & AnalyticsListener.EVENT_DRM_KEYS_LOADED) + 56320);
    }

    public static /* synthetic */ void b(byte b, byte b2, byte b3, char[] cArr, int i) throws zzjt {
        if (e(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || e(b3)))) {
            throw zzjt.zzd();
        }
        cArr[i] = (char) (((b & 15) << 12) | ((b2 & 63) << 6) | (b3 & 63));
    }

    public static /* synthetic */ void c(byte b, byte b2, char[] cArr, int i) throws zzjt {
        if (b < -62 || e(b2)) {
            throw zzjt.zzd();
        }
        cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
    }

    public static /* synthetic */ void d(byte b, char[] cArr, int i) {
        cArr[i] = (char) b;
    }

    public static boolean e(byte b) {
        return b > -65;
    }
}
