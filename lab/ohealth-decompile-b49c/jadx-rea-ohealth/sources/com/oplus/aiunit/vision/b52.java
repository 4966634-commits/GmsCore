package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.utils.Logger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a)\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\n\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "", "key", "Lkotlin/Pair;", "c", "([BLjava/lang/String;)Lkotlin/Pair;", "transformation", "b", "([BLjava/lang/String;Ljava/lang/String;)Lkotlin/Pair;", "byte", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B[B)[B", "core-statistics_release"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class b52 {
    @Nullable
    public static final byte[] a(@NotNull byte[] byteMerger, @NotNull byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(byteMerger, "$this$byteMerger");
        Intrinsics.checkParameterIsNotNull(bArr, "byte");
        byte[] bArr2 = new byte[byteMerger.length + bArr.length];
        System.arraycopy(byteMerger, 0, bArr2, 0, byteMerger.length);
        System.arraycopy(bArr, 0, bArr2, byteMerger.length, bArr.length);
        return bArr2;
    }

    @Nullable
    public static final Pair<byte[], String> b(@NotNull byte[] getAES, @NotNull String key, @NotNull String transformation) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkParameterIsNotNull(getAES, "$this$getAES");
        Intrinsics.checkParameterIsNotNull(key, "key");
        Intrinsics.checkParameterIsNotNull(transformation, "transformation");
        if (key.length() == 0 || getAES.length == 0) {
            return new Pair<>(new byte[0], "");
        }
        try {
            Cipher cipher = Cipher.getInstance(transformation);
            byte[] bytes = key.getBytes(Charsets.UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            byte[] bArr = new byte[16];
            for (int i = 0; i < bytes.length && i < 16; i++) {
                bArr[i] = bytes[i];
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            byte[] bArr2 = new byte[16];
            new SecureRandom().nextBytes(bArr2);
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr2));
            return new Pair<>(cipher.doFinal(getAES), jpl.c(bArr2));
        } catch (Exception e) {
            Logger.d(upn.b(), "TrackExt", "getAES， " + upn.c(e), null, null, 12, null);
            return null;
        }
    }

    @Nullable
    public static final Pair<byte[], String> c(@NotNull byte[] getAESWithCBCPKCS5Padding, @NotNull String key) {
        Intrinsics.checkParameterIsNotNull(getAESWithCBCPKCS5Padding, "$this$getAESWithCBCPKCS5Padding");
        Intrinsics.checkParameterIsNotNull(key, "key");
        return b(getAESWithCBCPKCS5Padding, key, "AES/CBC/PKCS5Padding");
    }
}
