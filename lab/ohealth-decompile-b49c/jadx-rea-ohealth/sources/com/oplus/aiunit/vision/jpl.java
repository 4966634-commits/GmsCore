package com.oplus.aiunit.vision;

import android.util.Base64;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a!\u0010\u0007\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0002\u001a\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0012\u001a\u00020\u0010*\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0015\u001a\u00020\u0014*\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Ljava/lang/String;", "f", "", "data", "key", "d", "([BLjava/lang/String;)Ljava/lang/String;", "e", "bytes", "g", "([B)Ljava/lang/String;", "c", "b", "(Ljava/lang/String;)[B", "", "default", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;I)I", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;J)J", "core-statistics_release"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class jpl {
    @NotNull
    public static final String a(@NotNull String base64Decode) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(base64Decode, "$this$base64Decode");
        if (base64Decode.length() == 0) {
            return "";
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            byte[] bArrDecode = Base64.decode(base64Decode, 0);
            Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(this, Base64.DEFAULT)");
            Charset charset = StandardCharsets.UTF_8;
            Intrinsics.checkExpressionValueIsNotNull(charset, "StandardCharsets.UTF_8");
            objM4889constructorimpl = Result.m4889constructorimpl(new String(bArrDecode, charset));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            Logger.d(upn.b(), "TrackExt", upn.c(thM4892exceptionOrNullimpl), null, null, 12, null);
        }
        return (String) (Result.m4895isFailureimpl(objM4889constructorimpl) ? "" : objM4889constructorimpl);
    }

    @NotNull
    public static final byte[] b(@NotNull String compress) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Intrinsics.checkParameterIsNotNull(compress, "$this$compress");
        if (compress.length() == 0) {
            byte[] bytes = "".getBytes(Charsets.UTF_8);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            return bytes;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            Result.Companion companion = Result.INSTANCE;
            try {
                byte[] bytes2 = compress.getBytes(Charsets.UTF_8);
                Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes2);
                try {
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = byteArrayInputStream.read(bArr);
                            if (i <= 0) {
                                break;
                            }
                            gZIPOutputStream.write(bArr, 0, i);
                            gZIPOutputStream.flush();
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(byteArrayInputStream, null);
                        objM4889constructorimpl2 = Result.m4889constructorimpl(unit);
                    } finally {
                    }
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
                    objM4889constructorimpl2 = null;
                }
                Unit unit2 = (Unit) objM4889constructorimpl2;
                CloseableKt.closeFinally(gZIPOutputStream, null);
                objM4889constructorimpl = Result.m4889constructorimpl(unit2);
            } finally {
            }
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m4895isFailureimpl(objM4889constructorimpl);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkExpressionValueIsNotNull(byteArray, "outputStream.toByteArray()");
        return byteArray;
    }

    @NotNull
    public static final String c(@NotNull byte[] data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        StringBuilder sb = new StringBuilder("");
        int length = data.length;
        for (int i = 0; i < length; i++) {
            int i2 = data[i];
            if (i2 < 0) {
                i2 += 256;
            }
            if (i2 < 16) {
                sb.append("0");
            }
            sb.append(Integer.toHexString(i2));
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "buf.toString()");
        return string;
    }

    @Nullable
    public static final String d(@NotNull byte[] data, @NotNull String key) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Intrinsics.checkParameterIsNotNull(key, "key");
        try {
            Mac mac = Mac.getInstance("HmacSHA1");
            Intrinsics.checkExpressionValueIsNotNull(mac, "Mac.getInstance(\"HmacSHA1\")");
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkExpressionValueIsNotNull(charsetForName, "Charset.forName(charsetName)");
            byte[] bytes = key.getBytes(charsetForName);
            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            mac.init(new SecretKeySpec(bytes, mac.getAlgorithm()));
            byte[] bArrDoFinal = mac.doFinal(data);
            Intrinsics.checkExpressionValueIsNotNull(bArrDoFinal, "mac.doFinal(data)");
            return c(bArrDoFinal);
        } catch (Exception e) {
            Logger.d(upn.b(), "TrackExt", "HMAC-SHA1 encode error: " + e, null, null, 12, null);
            return null;
        }
    }

    @NotNull
    public static final String e(@NotNull String makeSecretKey) {
        Intrinsics.checkParameterIsNotNull(makeSecretKey, "$this$makeSecretKey");
        if (makeSecretKey.length() <= 16) {
            for (int i = 0; i < 16; i++) {
                makeSecretKey = makeSecretKey + '=';
            }
        }
        return makeSecretKey;
    }

    @NotNull
    public static final String f(@NotNull String md5) {
        Object objM4889constructorimpl;
        Intrinsics.checkParameterIsNotNull(md5, "$this$md5");
        if (md5.length() == 0) {
            return "";
        }
        byte[] bytes = md5.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        try {
            Result.Companion companion = Result.INSTANCE;
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            Intrinsics.checkExpressionValueIsNotNull(bArrDigest, "messageDigest.digest()");
            objM4889constructorimpl = Result.m4889constructorimpl(c(bArrDigest));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m4892exceptionOrNullimpl(objM4889constructorimpl) != null) {
            objM4889constructorimpl = String.valueOf(new String(bytes, Charsets.UTF_8).hashCode());
        }
        return (String) objM4889constructorimpl;
    }

    @Nullable
    public static final String g(@NotNull byte[] bytes) throws NoSuchAlgorithmException {
        Intrinsics.checkParameterIsNotNull(bytes, "bytes");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            Intrinsics.checkExpressionValueIsNotNull(bArrDigest, "md.digest()");
            String strC = c(bArrDigest);
            Locale locale = Locale.getDefault();
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.getDefault()");
            if (strC == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            String lowerCase = strC.toLowerCase(locale);
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            return lowerCase;
        } catch (Exception e) {
            Logger.d(upn.b(), "TrackExt", "SHA encode error: " + e, null, null, 12, null);
            return null;
        }
    }

    public static final int h(@Nullable String str, int i) {
        Object objM4889constructorimpl;
        Integer intOrNull;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf((str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null) ? i : intOrNull.intValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Integer numValueOf = Integer.valueOf(i);
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = numValueOf;
        }
        return ((Number) objM4889constructorimpl).intValue();
    }

    public static final long i(@Nullable String str, long j) {
        Object objM4889constructorimpl;
        Long longOrNull;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(Long.valueOf((str == null || (longOrNull = StringsKt.toLongOrNull(str)) == null) ? j : longOrNull.longValue()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Long lValueOf = Long.valueOf(j);
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = lValueOf;
        }
        return ((Number) objM4889constructorimpl).longValue();
    }
}
