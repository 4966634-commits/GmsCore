package com.oplus.aiunit.vision;

import androidx.autofill.HintConstants;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/rv;", "", "<init>", "()V", "Ljava/io/OutputStream;", "outputStream", "", HintConstants.AUTOFILL_HINT_PASSWORD, "Ljavax/crypto/CipherOutputStream;", "b", "(Ljava/io/OutputStream;Ljava/lang/String;)Ljavax/crypto/CipherOutputStream;", "Ljava/io/InputStream;", "inputStream", "Ljavax/crypto/CipherInputStream;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/io/InputStream;Ljava/lang/String;)Ljavax/crypto/CipherInputStream;", "", "c", "()[B", "[B", "IV", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class rv {

    @NotNull
    public static final rv a;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final byte[] IV;

    static {
        rv rvVar = new rv();
        a = rvVar;
        IV = rvVar.c();
    }

    @NotNull
    public final CipherInputStream a(@Nullable InputStream inputStream, @NotNull String password) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(password, "password");
        if (inputStream instanceof CipherInputStream) {
            return (CipherInputStream) inputStream;
        }
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = password.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, secretKeySpec, new GCMParameterSpec(128, IV));
        f2b.c("DataStoreRepository", "convertCipherInputStream() called with: inputStream = " + inputStream + ", password = " + password);
        return new CipherInputStream(inputStream, cipher);
    }

    @NotNull
    public final CipherOutputStream b(@Nullable OutputStream outputStream, @NotNull String password) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(password, "password");
        if (outputStream instanceof CipherOutputStream) {
            return (CipherOutputStream) outputStream;
        }
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = password.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, secretKeySpec, new GCMParameterSpec(128, IV));
        f2b.c("DataStoreRepository", "convertCipherOutputStream() called with: outputStream = " + outputStream + ", password = " + password);
        return new CipherOutputStream(outputStream, cipher);
    }

    public final byte[] c() {
        byte[] bArr = new byte[16];
        for (int i = 0; i < 16; i++) {
            bArr[i] = (byte) i;
        }
        f2b.c("DataStoreRepository", "generateSecureBytes() called with:" + new String(bArr, Charsets.UTF_8));
        return bArr;
    }
}
