package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0017\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", IpInfo.COLUMN_IP, "", "b", "(Ljava/lang/String;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "ipAddr", "c", "src", "", "d", "(Ljava/lang/String;)[B", "common_release"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class ypl {
    public static final boolean a(@Nullable String str) {
        if (str == null) {
            return false;
        }
        return iga.e.b().matcher(new Regex("\\s").replace(str, "")).matches();
    }

    public static final boolean b(@Nullable String str) {
        return a(str) || c(str);
    }

    public static final boolean c(@Nullable String str) {
        if (str == null) {
            return false;
        }
        return iga.e.a().matcher(str).matches();
    }

    @Nullable
    public static final byte[] d(@NotNull String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        byte[] bArr = new byte[4];
        int length = src.length();
        if (length != 0 && length <= 15) {
            long j = 0;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = src.charAt(i2);
                if (cCharAt != '.') {
                    int iDigit = Character.digit(cCharAt, 10);
                    if (iDigit < 0) {
                        return null;
                    }
                    j = (j * 10) + iDigit;
                } else {
                    if (j < 0 || j > 255 || i == 3) {
                        return null;
                    }
                    bArr[i] = (byte) (j & 255);
                    j = 0;
                    i++;
                }
            }
            if (j >= 0 && j < (1 << ((4 - i) * 8))) {
                if (i == 0) {
                    bArr[0] = (byte) ((j >> 24) & 255);
                    bArr[1] = (byte) ((j >> 16) & 255);
                    bArr[2] = (byte) ((j >> 8) & 255);
                    bArr[3] = (byte) (j & 255);
                    return bArr;
                }
                if (i == 1) {
                    bArr[1] = (byte) ((j >> 16) & 255);
                    bArr[2] = (byte) ((j >> 8) & 255);
                    bArr[3] = (byte) (j & 255);
                    return bArr;
                }
                if (i == 2) {
                    bArr[2] = (byte) ((j >> 8) & 255);
                    bArr[3] = (byte) (j & 255);
                    return bArr;
                }
                if (i != 3) {
                    return bArr;
                }
                bArr[3] = (byte) (j & 255);
                return bArr;
            }
        }
        return null;
    }
}
