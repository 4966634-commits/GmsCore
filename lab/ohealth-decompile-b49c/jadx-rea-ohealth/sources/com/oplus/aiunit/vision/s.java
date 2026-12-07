package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/s;", "", "<init>", "()V", "", "encryptedData", "key", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B[B)[B", "", TypedValues.CycleType.S_WAVE_OFFSET, "len", "Ljava/security/spec/AlgorithmParameterSpec;", "b", "([BII)Ljava/security/spec/AlgorithmParameterSpec;", "", "Ljava/lang/String;", "GCM", "common_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class s {
    public static final s b = new s();

    /* renamed from: a, reason: from kotlin metadata */
    public static final String GCM = "AES/GCM/NoPadding";

    @NotNull
    public final byte[] a(@NotNull byte[] encryptedData, @NotNull byte[] key) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(encryptedData, "encryptedData");
        Intrinsics.checkNotNullParameter(key, "key");
        if (encryptedData.length < 28) {
            throw new IllegalArgumentException();
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(key, "AES");
            AlgorithmParameterSpec algorithmParameterSpecB = b(encryptedData, 0, 12);
            Cipher cipher = Cipher.getInstance(GCM);
            cipher.init(2, secretKeySpec, algorithmParameterSpecB);
            byte[] bArrDoFinal = cipher.doFinal(encryptedData, 12, encryptedData.length - 12);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "cipher.doFinal(encrypted… encryptedData.size - 12)");
            return bArrDoFinal;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public final AlgorithmParameterSpec b(byte[] encryptedData, int offset, int len) {
        return new GCMParameterSpec(128, encryptedData, offset, len);
    }
}
