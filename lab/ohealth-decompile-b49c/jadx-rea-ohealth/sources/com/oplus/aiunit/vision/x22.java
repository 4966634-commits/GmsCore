package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\rJ'\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH&¢\u0006\u0004\b\f\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u000eH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u000eH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u000eH&¢\u0006\u0004\b!\u0010\u001fJ\u0017\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u000eH&¢\u0006\u0004\b#\u0010\u001fJ\u0017\u0010$\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u000eH&¢\u0006\u0004\b$\u0010\u001fJ\u0017\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0013H&¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0013H&¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0013H&¢\u0006\u0004\b)\u0010'J\u000f\u0010+\u001a\u00020*H&¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0000H&¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0000H&¢\u0006\u0004\b/\u0010.J\u000f\u00101\u001a\u000200H&¢\u0006\u0004\b1\u00102R\u0014\u00104\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0005\u0082\u0001\u0002\u00035ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00066À\u0006\u0001"}, d2 = {"Lcom/oplus/aiunit/vision/x22;", "Lcom/oplus/aiunit/vision/ypi;", "Ljava/nio/channels/WritableByteChannel;", "Lcom/oplus/aiunit/vision/l22;", "b", "()Lcom/oplus/aiunit/vision/l22;", "Lokio/ByteString;", "byteString", ExifInterface.LONGITUDE_EAST, "(Lokio/ByteString;)Lcom/oplus/aiunit/vision/x22;", "", "source", "write", "([B)Lcom/oplus/aiunit/vision/x22;", "", TypedValues.CycleType.S_WAVE_OFFSET, "byteCount", "([BII)Lcom/oplus/aiunit/vision/x22;", "Lcom/oplus/aiunit/vision/ztj;", "", "R", "(Lcom/oplus/aiunit/vision/ztj;)J", "", TypedValues.Custom.S_STRING, "P", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/x22;", "beginIndex", "endIndex", "k", "(Ljava/lang/String;II)Lcom/oplus/aiunit/vision/x22;", "u", "(I)Lcom/oplus/aiunit/vision/x22;", CmcdData.STREAMING_FORMAT_SS, "b0", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "e", "t", "v", "f", "(J)Lcom/oplus/aiunit/vision/x22;", TtmlNode.TAG_P, "z", "", "flush", "()V", "J", "()Lcom/oplus/aiunit/vision/x22;", "M", "Ljava/io/OutputStream;", "i0", "()Ljava/io/OutputStream;", "getBuffer", "buffer", "Lcom/oplus/aiunit/vision/amf;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public interface x22 extends ypi, WritableByteChannel {
    @NotNull
    x22 E(@NotNull ByteString byteString) throws IOException;

    @NotNull
    x22 J() throws IOException;

    @NotNull
    x22 M() throws IOException;

    @NotNull
    x22 P(@NotNull String string) throws IOException;

    long R(@NotNull ztj source) throws IOException;

    @Deprecated(level = DeprecationLevel.WARNING, message = "moved to val: use getBuffer() instead", replaceWith = @ReplaceWith(expression = "buffer", imports = {}))
    @NotNull
    l22 b();

    @NotNull
    x22 b0(int s) throws IOException;

    @NotNull
    x22 e(int i) throws IOException;

    @NotNull
    x22 f(long v) throws IOException;

    @Override // com.oplus.aiunit.vision.ypi, java.io.Flushable
    void flush() throws IOException;

    @NotNull
    l22 getBuffer();

    @NotNull
    OutputStream i0();

    @NotNull
    x22 k(@NotNull String string, int beginIndex, int endIndex) throws IOException;

    @NotNull
    x22 p(long v) throws IOException;

    @NotNull
    x22 t(int i) throws IOException;

    @NotNull
    x22 u(int b) throws IOException;

    @NotNull
    x22 write(@NotNull byte[] source) throws IOException;

    @NotNull
    x22 write(@NotNull byte[] source, int offset, int byteCount) throws IOException;

    @NotNull
    x22 z(long v) throws IOException;
}
