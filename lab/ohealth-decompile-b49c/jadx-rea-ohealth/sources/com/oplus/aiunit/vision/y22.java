package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H&¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH&¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\tH&¢\u0006\u0004\b\u001f\u0010\u001cJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b \u0010\rJ\u000f\u0010\"\u001a\u00020!H&¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&H&¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H&¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020*2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020*H&¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\t2\u0006\u0010/\u001a\u000204H&¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H&¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u0002072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u000207H&¢\u0006\u0004\b<\u00109J\u0017\u0010>\u001a\u0002072\u0006\u0010=\u001a\u00020\tH&¢\u0006\u0004\b>\u0010;J\u0017\u0010A\u001a\u0002072\u0006\u0010@\u001a\u00020?H&¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\t2\u0006\u0010C\u001a\u00020!H&¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020\t2\u0006\u0010F\u001a\u00020!H&¢\u0006\u0004\bG\u0010EJ\u001f\u0010I\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\t2\u0006\u0010C\u001a\u00020!H&¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u0000H&¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u00020MH&¢\u0006\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0005\u0082\u0001\u0002\u0003Rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006SÀ\u0006\u0001"}, d2 = {"Lcom/oplus/aiunit/vision/y22;", "Lcom/oplus/aiunit/vision/ztj;", "Ljava/nio/channels/ReadableByteChannel;", "Lcom/oplus/aiunit/vision/l22;", "b", "()Lcom/oplus/aiunit/vision/l22;", "", "c0", "()Z", "", "byteCount", "", "a0", "(J)V", "request", "(J)Z", "", "readByte", "()B", "", "readShort", "()S", CmcdData.OBJECT_TYPE_MANIFEST, "", "readInt", "()I", "h0", "readLong", "()J", "n", "d0", "G", "skip", "Lokio/ByteString;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lokio/ByteString;", "r", "(J)Lokio/ByteString;", "Lcom/oplus/aiunit/vision/opd;", "options", "Q", "(Lcom/oplus/aiunit/vision/opd;)I", "", CmcdData.STREAMING_FORMAT_SS, "()[B", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(J)[B", "sink", "readFully", "([B)V", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/l22;J)V", "Lcom/oplus/aiunit/vision/ypi;", "X", "(Lcom/oplus/aiunit/vision/ypi;)J", "", "D", "()Ljava/lang/String;", "q", "(J)Ljava/lang/String;", "U", "limit", "N", "Ljava/nio/charset/Charset;", "charset", "x", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "bytes", "g", "(Lokio/ByteString;)J", "targetBytes", CmcdData.OBJECT_TYPE_INIT_SEGMENT, TypedValues.CycleType.S_WAVE_OFFSET, "j", "(JLokio/ByteString;)Z", "peek", "()Lcom/oplus/aiunit/vision/y22;", "Ljava/io/InputStream;", "j0", "()Ljava/io/InputStream;", "getBuffer", "buffer", "Lcom/oplus/aiunit/vision/bmf;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public interface y22 extends ztj, ReadableByteChannel {
    @NotNull
    ByteString A() throws IOException;

    @NotNull
    String D() throws IOException;

    long G() throws IOException;

    @NotNull
    String N(long limit) throws IOException;

    int Q(@NotNull opd options) throws IOException;

    @NotNull
    String U() throws IOException;

    @NotNull
    byte[] V(long byteCount) throws IOException;

    long X(@NotNull ypi sink) throws IOException;

    void a0(long byteCount) throws IOException;

    @Deprecated(level = DeprecationLevel.WARNING, message = "moved to val: use getBuffer() instead", replaceWith = @ReplaceWith(expression = "buffer", imports = {}))
    @NotNull
    l22 b();

    boolean c0() throws IOException;

    long d0() throws IOException;

    long g(@NotNull ByteString bytes) throws IOException;

    @NotNull
    l22 getBuffer();

    int h0() throws IOException;

    long i(@NotNull ByteString targetBytes) throws IOException;

    boolean j(long offset, @NotNull ByteString bytes) throws IOException;

    @NotNull
    InputStream j0();

    void l(@NotNull l22 sink, long byteCount) throws IOException;

    short m() throws IOException;

    long n() throws IOException;

    @NotNull
    y22 peek();

    @NotNull
    String q(long byteCount) throws IOException;

    @NotNull
    ByteString r(long byteCount) throws IOException;

    byte readByte() throws IOException;

    void readFully(@NotNull byte[] sink) throws IOException;

    int readInt() throws IOException;

    long readLong() throws IOException;

    short readShort() throws IOException;

    boolean request(long byteCount) throws IOException;

    @NotNull
    byte[] s() throws IOException;

    void skip(long byteCount) throws IOException;

    @NotNull
    String x(@NotNull Charset charset) throws IOException;
}
