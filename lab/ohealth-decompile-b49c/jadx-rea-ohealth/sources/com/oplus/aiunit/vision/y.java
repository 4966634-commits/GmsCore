package com.oplus.aiunit.vision;

import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.utils.Logger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\bJ)\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0014\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0014\u0010\fR\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/y;", "", "<init>", "()V", "", "source", "key", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "encryptType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "", "f", "()[B", "c", "iv", "e", "(Ljava/lang/String;Ljava/lang/String;[B)Ljava/lang/String;", "b", "Ljava/nio/charset/Charset;", "Ljava/nio/charset/Charset;", "CHARSET_UTF_8", "CHARSET_ISO_8859_1", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class y {
    public static final y c = new y();

    /* renamed from: a, reason: from kotlin metadata */
    public static final Charset CHARSET_UTF_8 = Charsets.UTF_8;

    /* renamed from: b, reason: from kotlin metadata */
    public static final Charset CHARSET_ISO_8859_1 = Charsets.ISO_8859_1;

    @Nullable
    public final String a(@NotNull String source, @NotNull String key, int encryptType) {
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(key, "key");
        String strB = b(source, key, encryptType);
        return (strB == null || strB.length() == 0) ? c(source, key) : strB;
    }

    @VisibleForTesting(otherwise = 2)
    @Nullable
    public final String b(@Nullable String source, @NotNull String key, int encryptType) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(key, "key");
        if (source == null || source.length() == 0 || key.length() == 0) {
            return source;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            byte[] bytes = key.getBytes(Charsets.UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            byte[] bArrCopyOfRange = new byte[16];
            for (int i = 0; i < bytes.length && i < 16; i++) {
                bArrCopyOfRange[i] = bytes[i];
            }
            byte[] input = Base64.decode(source, 2);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrCopyOfRange, "AES");
            boolean z = encryptType == 1;
            if (z) {
                Intrinsics.checkExpressionValueIsNotNull(input, "input");
                bArrCopyOfRange = ArraysKt.copyOfRange(input, 0, 16);
            }
            if (z) {
                Intrinsics.checkExpressionValueIsNotNull(input, "input");
                input = ArraysKt.copyOfRange(input, 16, input.length);
            }
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrCopyOfRange);
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            Intrinsics.checkExpressionValueIsNotNull(cipher, "Cipher.getInstance(TRANSFORMATION_CTR_NO_PADDING)");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            byte[] original = cipher.doFinal(input);
            Intrinsics.checkExpressionValueIsNotNull(original, "original");
            objM4889constructorimpl = Result.m4889constructorimpl(new String(original, CHARSET_UTF_8));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.b(upn.b(), "AESUtils", "decryptWithBase64: error=" + upn.c(thM4892exceptionOrNullimpl), null, null, 12, null);
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (String) objM4889constructorimpl;
    }

    @VisibleForTesting(otherwise = 2)
    @Nullable
    public final String c(@NotNull String source, @NotNull String key) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(key, "key");
        if (source.length() == 0 || key.length() == 0) {
            return source;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            byte[] bytes = source.getBytes(CHARSET_ISO_8859_1);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            byte[] bytes2 = key.getBytes(Charsets.UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
            byte[] bArr = new byte[16];
            for (int i = 0; i < bytes2.length && i < 16; i++) {
                bArr[i] = bytes2[i];
            }
            cipher.init(2, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArr));
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            Intrinsics.checkExpressionValueIsNotNull(bArrDoFinal, "cipher.doFinal(data)");
            objM4889constructorimpl = Result.m4889constructorimpl(new String(bArrDoFinal, CHARSET_ISO_8859_1));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.b(upn.b(), "AESUtils", "decryptWithISO8859: error=" + upn.c(thM4892exceptionOrNullimpl), null, null, 12, null);
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (String) objM4889constructorimpl;
    }

    @Nullable
    public final String d(@NotNull String source, @NotNull String key) {
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(key, "key");
        return e(source, key, f());
    }

    @VisibleForTesting(otherwise = 2)
    @Nullable
    public final String e(@NotNull String source, @NotNull String key, @NotNull byte[] iv) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(source, "source");
        Intrinsics.checkParameterIsNotNull(key, "key");
        Intrinsics.checkParameterIsNotNull(iv, "iv");
        if (source.length() == 0 || key.length() == 0) {
            return source;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            byte[] bytes = key.getBytes(Charsets.UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            byte[] bArr = new byte[16];
            for (int i = 0; i < bytes.length && i < 16; i++) {
                bArr[i] = bytes[i];
            }
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(iv);
            Cipher cipher = Cipher.getInstance("AES/CTR/NoPadding");
            Intrinsics.checkExpressionValueIsNotNull(cipher, "Cipher.getInstance(TRANSFORMATION_CTR_NO_PADDING)");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            byte[] bytes2 = source.getBytes(CHARSET_UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
            byte[] bArrDoFinal = cipher.doFinal(bytes2);
            Intrinsics.checkExpressionValueIsNotNull(bArrDoFinal, "cipher.doFinal(source.toByteArray(CHARSET_UTF_8))");
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iv.length + bArrDoFinal.length);
            byteBufferAllocate.put(iv);
            byteBufferAllocate.put(bArrDoFinal);
            objM4889constructorimpl = Result.m4889constructorimpl(Base64.encodeToString(byteBufferAllocate.array(), 2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.b(upn.b(), "AESUtils", "encryptWithBase64: error=" + upn.c(thM4892exceptionOrNullimpl), null, null, 12, null);
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = null;
        }
        return (String) objM4889constructorimpl;
    }

    @VisibleForTesting(otherwise = 2)
    @NotNull
    public final byte[] f() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }
}
