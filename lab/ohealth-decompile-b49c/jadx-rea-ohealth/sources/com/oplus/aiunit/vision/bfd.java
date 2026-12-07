package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000X\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\u0005*\u00020\b¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\u0005¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000f\u001a\u00020\u000e*\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0018\u001a\u00020\u0017*\u00020\u0005¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001b\u001a\u00020\u000e*\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u001f\u001a\u00020\u001e*\u00020\u001d¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"", "k", "([B)[B", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/io/OutputStream;", "Lcom/oplus/aiunit/vision/ypi;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/io/OutputStream;)Lcom/oplus/aiunit/vision/ypi;", "Ljava/io/File;", "g", "(Ljava/io/File;)Lcom/oplus/aiunit/vision/ypi;", "Lcom/oplus/aiunit/vision/x22;", "c", "(Lcom/oplus/aiunit/vision/ypi;)Lcom/oplus/aiunit/vision/x22;", "Lcom/oplus/aiunit/vision/ztj;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/io/File;)Lcom/oplus/aiunit/vision/ztj;", "Lcom/oplus/aiunit/vision/bl8;", "f", "(Lcom/oplus/aiunit/vision/ztj;)Lcom/oplus/aiunit/vision/bl8;", "Lcom/oplus/aiunit/vision/y22;", "d", "(Lcom/oplus/aiunit/vision/ztj;)Lcom/oplus/aiunit/vision/y22;", "Lcom/oplus/aiunit/vision/al8;", "e", "(Lcom/oplus/aiunit/vision/ypi;)Lcom/oplus/aiunit/vision/al8;", "Ljava/io/InputStream;", "j", "(Ljava/io/InputStream;)Lcom/oplus/aiunit/vision/ztj;", "Lokio/ByteString;", "", "b", "(Lokio/ByteString;)I", "cloudconfig-proto"}, k = 2, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class bfd {
    @NotNull
    public static final byte[] a(@NotNull byte[] gzip) throws Throwable {
        Intrinsics.checkParameterIsNotNull(gzip, "$this$gzip");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(gzip.length);
        try {
            x22 x22VarC = c(e(h(byteArrayOutputStream)));
            try {
                x22VarC.write(gzip);
                x22VarC.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Intrinsics.checkExpressionValueIsNotNull(byteArray, "byteOutputStream.toByteArray()");
                return byteArray;
            } catch (Throwable th) {
                x22VarC.close();
                throw th;
            }
        } finally {
            byteArrayOutputStream.close();
        }
    }

    public static final int b(@NotNull ByteString sizes) {
        Intrinsics.checkParameterIsNotNull(sizes, "$this$sizes");
        return sizes.size();
    }

    @NotNull
    public static final x22 c(@NotNull ypi toBuffer) {
        Intrinsics.checkParameterIsNotNull(toBuffer, "$this$toBuffer");
        return xed.c(toBuffer);
    }

    @NotNull
    public static final y22 d(@NotNull ztj toBuffer) {
        Intrinsics.checkParameterIsNotNull(toBuffer, "$this$toBuffer");
        return xed.d(toBuffer);
    }

    @NotNull
    public static final al8 e(@NotNull ypi toGzip) {
        Intrinsics.checkParameterIsNotNull(toGzip, "$this$toGzip");
        return new al8(toGzip);
    }

    @NotNull
    public static final bl8 f(@NotNull ztj toGzip) {
        Intrinsics.checkParameterIsNotNull(toGzip, "$this$toGzip");
        return new bl8(toGzip);
    }

    @NotNull
    public static final ypi g(@NotNull File toSink) {
        Intrinsics.checkParameterIsNotNull(toSink, "$this$toSink");
        return yed.h(toSink, false, 1, null);
    }

    @NotNull
    public static final ypi h(@NotNull OutputStream toSkin) {
        Intrinsics.checkParameterIsNotNull(toSkin, "$this$toSkin");
        return xed.h(toSkin);
    }

    @NotNull
    public static final ztj i(@NotNull File toSource) {
        Intrinsics.checkParameterIsNotNull(toSource, "$this$toSource");
        return xed.k(toSource);
    }

    @NotNull
    public static final ztj j(@NotNull InputStream toSource) {
        Intrinsics.checkParameterIsNotNull(toSource, "$this$toSource");
        return xed.l(toSource);
    }

    @NotNull
    public static final byte[] k(@NotNull byte[] unGzip) throws Throwable {
        Intrinsics.checkParameterIsNotNull(unGzip, "$this$unGzip");
        y22 y22VarD = xed.d(new bl8(xed.l(new ByteArrayInputStream(unGzip))));
        byte[] bArrS = y22VarD.s();
        y22VarD.close();
        return bArrS;
    }
}
