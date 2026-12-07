package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.common.C;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.dataShare.StravaActivity;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Typography;
import okhttp3.internal.connection.RealConnection;
import okio.ByteString;
import okio.SegmentedByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002¸\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0011¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0018\u0010'\u001a\u00020#2\u0006\u0010&\u001a\u00020\u0011H\u0087\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0011H\u0016¢\u0006\u0004\b/\u0010\"J\u000f\u00100\u001a\u00020)H\u0016¢\u0006\u0004\b0\u0010+J\u000f\u00101\u001a\u00020,H\u0016¢\u0006\u0004\b1\u0010.J\u000f\u00102\u001a\u00020\u0011H\u0016¢\u0006\u0004\b2\u0010\"J\u000f\u00103\u001a\u00020\u0011H\u0016¢\u0006\u0004\b3\u0010\"J\u000f\u00104\u001a\u00020\u0011H\u0016¢\u0006\u0004\b4\u0010\"J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u0002052\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020,2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u001f\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020\u00112\u0006\u0010>\u001a\u00020AH\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020D2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020D2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u001f\u0010M\u001a\u00020D2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020DH\u0016¢\u0006\u0004\bO\u0010FJ\u0017\u0010Q\u001a\u00020D2\u0006\u0010P\u001a\u00020\u0011H\u0016¢\u0006\u0004\bQ\u0010HJ\u000f\u0010R\u001a\u00020,H\u0016¢\u0006\u0004\bR\u0010.J\u000f\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020S2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\u00132\u0006\u0010>\u001a\u00020SH\u0016¢\u0006\u0004\bX\u0010YJ'\u0010Z\u001a\u00020,2\u0006\u0010>\u001a\u00020S2\u0006\u0010\u001e\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020,H\u0016¢\u0006\u0004\bZ\u0010[J\u0017\u0010Z\u001a\u00020,2\u0006\u0010>\u001a\u00020\\H\u0016¢\u0006\u0004\bZ\u0010]J\r\u0010^\u001a\u00020\u0013¢\u0006\u0004\b^\u0010\u0006J\u0017\u0010_\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b_\u0010\u0015J\u0017\u0010a\u001a\u00020\u00002\u0006\u0010`\u001a\u000205H\u0016¢\u0006\u0004\ba\u0010bJ\u0017\u0010d\u001a\u00020\u00002\u0006\u0010c\u001a\u00020DH\u0016¢\u0006\u0004\bd\u0010eJ'\u0010h\u001a\u00020\u00002\u0006\u0010c\u001a\u00020D2\u0006\u0010f\u001a\u00020,2\u0006\u0010g\u001a\u00020,H\u0016¢\u0006\u0004\bh\u0010iJ\u0017\u0010k\u001a\u00020\u00002\u0006\u0010j\u001a\u00020,H\u0016¢\u0006\u0004\bk\u0010lJ\u001f\u0010m\u001a\u00020\u00002\u0006\u0010c\u001a\u00020D2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bm\u0010nJ/\u0010o\u001a\u00020\u00002\u0006\u0010c\u001a\u00020D2\u0006\u0010f\u001a\u00020,2\u0006\u0010g\u001a\u00020,2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bo\u0010pJ\u0017\u0010r\u001a\u00020\u00002\u0006\u0010q\u001a\u00020SH\u0016¢\u0006\u0004\br\u0010sJ'\u0010t\u001a\u00020\u00002\u0006\u0010q\u001a\u00020S2\u0006\u0010\u001e\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020,H\u0016¢\u0006\u0004\bt\u0010uJ\u0017\u0010v\u001a\u00020,2\u0006\u0010q\u001a\u00020\\H\u0016¢\u0006\u0004\bv\u0010]J\u0017\u0010x\u001a\u00020\u00112\u0006\u0010q\u001a\u00020wH\u0016¢\u0006\u0004\bx\u0010yJ\u001f\u0010z\u001a\u00020\u00002\u0006\u0010q\u001a\u00020w2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bz\u0010{J\u0017\u0010|\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020,H\u0016¢\u0006\u0004\b|\u0010lJ\u0017\u0010}\u001a\u00020\u00002\u0006\u0010T\u001a\u00020,H\u0016¢\u0006\u0004\b}\u0010lJ\u0017\u0010\u007f\u001a\u00020\u00002\u0006\u0010~\u001a\u00020,H\u0016¢\u0006\u0004\b\u007f\u0010lJ\u0019\u0010\u0080\u0001\u001a\u00020\u00002\u0006\u0010~\u001a\u00020,H\u0016¢\u0006\u0005\b\u0080\u0001\u0010lJ\u001a\u0010\u0081\u0001\u001a\u00020\u00002\u0006\u0010^\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001a\u0010\u0083\u0001\u001a\u00020\u00002\u0006\u0010^\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0083\u0001\u0010\u0082\u0001J\u001a\u0010\u0084\u0001\u001a\u00020\u00002\u0006\u0010^\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0082\u0001J\u001a\u0010\u0085\u0001\u001a\u00020\u00002\u0006\u0010^\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0082\u0001J\u001c\u0010\u0088\u0001\u001a\u00030\u0087\u00012\u0007\u0010\u0086\u0001\u001a\u00020,H\u0000¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001f\u0010v\u001a\u00020\u00132\u0006\u0010q\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\bv\u0010@J \u0010Z\u001a\u00020\u00112\u0006\u0010>\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0005\bZ\u0010\u008a\u0001J,\u0010\u008d\u0001\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020#2\u0007\u0010\u008b\u0001\u001a\u00020\u00112\u0007\u0010\u008c\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001b\u0010\u0090\u0001\u001a\u00020\u00112\u0007\u0010\u008f\u0001\u001a\u000205H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J$\u0010\u0092\u0001\u001a\u00020\u00112\u0007\u0010\u008f\u0001\u001a\u0002052\u0007\u0010\u008b\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0019\u0010~\u001a\u00020\u00112\u0007\u0010\u0094\u0001\u001a\u000205H\u0016¢\u0006\u0005\b~\u0010\u0091\u0001J$\u0010\u0095\u0001\u001a\u00020\u00112\u0007\u0010\u0094\u0001\u001a\u0002052\u0007\u0010\u008b\u0001\u001a\u00020\u0011H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0093\u0001J#\u0010\u0096\u0001\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00112\u0007\u0010\u008f\u0001\u001a\u000205H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J4\u0010\u0099\u0001\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u00112\u0007\u0010\u008f\u0001\u001a\u0002052\u0007\u0010\u0098\u0001\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020,H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\u0011\u0010\u009b\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u009b\u0001\u0010\u0006J\u0011\u0010\u009c\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u009c\u0001\u0010\u0010J\u0011\u0010\u009d\u0001\u001a\u00020\u0013H\u0016¢\u0006\u0005\b\u009d\u0001\u0010\u0006J\u0013\u0010\u009f\u0001\u001a\u00030\u009e\u0001H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001f\u0010£\u0001\u001a\u00020\u000e2\n\u0010¢\u0001\u001a\u0005\u0018\u00010¡\u0001H\u0096\u0002¢\u0006\u0006\b£\u0001\u0010¤\u0001J\u0011\u0010¥\u0001\u001a\u00020,H\u0016¢\u0006\u0005\b¥\u0001\u0010.J\u0011\u0010¦\u0001\u001a\u00020DH\u0016¢\u0006\u0005\b¦\u0001\u0010FJ\u000f\u0010§\u0001\u001a\u00020\u0000¢\u0006\u0005\b§\u0001\u0010\bJ\u0011\u0010¨\u0001\u001a\u00020\u0000H\u0016¢\u0006\u0005\b¨\u0001\u0010\bJ\u000f\u0010©\u0001\u001a\u000205¢\u0006\u0005\b©\u0001\u00107J\u0018\u0010ª\u0001\u001a\u0002052\u0006\u0010\u0012\u001a\u00020,¢\u0006\u0006\bª\u0001\u0010«\u0001J\u001f\u0010®\u0001\u001a\u00030¬\u00012\n\b\u0002\u0010\u00ad\u0001\u001a\u00030¬\u0001H\u0007¢\u0006\u0006\b®\u0001\u0010¯\u0001R\u001b\u0010±\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u0007\n\u0005\b~\u0010°\u0001R0\u0010´\u0001\u001a\u00020\u00112\u0007\u0010²\u0001\u001a\u00020\u00118G@@X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0096\u0001\u0010³\u0001\u001a\u0005\b´\u0001\u0010\"\"\u0005\bµ\u0001\u0010\u0015R\u0016\u0010·\u0001\u001a\u00020\u00008VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010\b¨\u0006¹\u0001"}, d2 = {"Lcom/oplus/aiunit/vision/l22;", "Lcom/oplus/aiunit/vision/y22;", "Lcom/oplus/aiunit/vision/x22;", "", "Ljava/nio/channels/ByteChannel;", "<init>", "()V", "b", "()Lcom/oplus/aiunit/vision/l22;", "Ljava/io/OutputStream;", "i0", "()Ljava/io/OutputStream;", "n0", "m0", "", "c0", "()Z", "", "byteCount", "", "a0", "(J)V", "request", "(J)Z", "peek", "()Lcom/oplus/aiunit/vision/y22;", "Ljava/io/InputStream;", "j0", "()Ljava/io/InputStream;", "out", TypedValues.CycleType.S_WAVE_OFFSET, "l0", "(Lcom/oplus/aiunit/vision/l22;JJ)Lcom/oplus/aiunit/vision/l22;", "f0", "()J", "", "readByte", "()B", CityBean.POS, "o0", "(J)B", "", "readShort", "()S", "", "readInt", "()I", "readLong", CmcdData.OBJECT_TYPE_MANIFEST, "h0", "n", "d0", "G", "Lokio/ByteString;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lokio/ByteString;", "r", "(J)Lokio/ByteString;", "Lcom/oplus/aiunit/vision/opd;", "options", "Q", "(Lcom/oplus/aiunit/vision/opd;)I", "sink", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/l22;J)V", "Lcom/oplus/aiunit/vision/ypi;", "X", "(Lcom/oplus/aiunit/vision/ypi;)J", "", "D", "()Ljava/lang/String;", "q", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "x", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "v0", "(JLjava/nio/charset/Charset;)Ljava/lang/String;", "U", "limit", "N", "w0", "", CmcdData.STREAMING_FORMAT_SS, "()[B", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(J)[B", "readFully", "([B)V", StravaActivity.READ_SCOPE, "([BII)I", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)I", "v", "skip", "byteString", "C0", "(Lokio/ByteString;)Lcom/oplus/aiunit/vision/l22;", TypedValues.Custom.S_STRING, "P0", "(Ljava/lang/String;)Lcom/oplus/aiunit/vision/l22;", "beginIndex", "endIndex", "Q0", "(Ljava/lang/String;II)Lcom/oplus/aiunit/vision/l22;", "codePoint", "R0", "(I)Lcom/oplus/aiunit/vision/l22;", "O0", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lcom/oplus/aiunit/vision/l22;", "N0", "(Ljava/lang/String;IILjava/nio/charset/Charset;)Lcom/oplus/aiunit/vision/l22;", "source", "D0", "([B)Lcom/oplus/aiunit/vision/l22;", "E0", "([BII)Lcom/oplus/aiunit/vision/l22;", "write", "Lcom/oplus/aiunit/vision/ztj;", "R", "(Lcom/oplus/aiunit/vision/ztj;)J", "B0", "(Lcom/oplus/aiunit/vision/ztj;J)Lcom/oplus/aiunit/vision/l22;", "F0", "M0", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I0", "J0", "K0", "(J)Lcom/oplus/aiunit/vision/l22;", "L0", "G0", "H0", "minimumCapacity", "Lcom/oplus/aiunit/vision/zvh;", "A0", "(I)Lcom/oplus/aiunit/vision/zvh;", "(Lcom/oplus/aiunit/vision/l22;J)J", "fromIndex", "toIndex", "p0", "(BJJ)J", "bytes", "g", "(Lokio/ByteString;)J", "q0", "(Lokio/ByteString;J)J", "targetBytes", "r0", "j", "(JLokio/ByteString;)Z", "bytesOffset", "s0", "(JLokio/ByteString;II)Z", "flush", "isOpen", "close", "Lcom/oplus/aiunit/vision/yhn;", "timeout", "()Lcom/oplus/aiunit/vision/yhn;", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "g0", "C", "y0", "z0", "(I)Lokio/ByteString;", "Lcom/oplus/aiunit/vision/l22$a;", "unsafeCursor", "t0", "(Lcom/oplus/aiunit/vision/l22$a;)Lcom/oplus/aiunit/vision/l22$a;", "Lcom/oplus/aiunit/vision/zvh;", TtmlNode.TAG_HEAD, "<set-?>", "J", "size", "x0", "getBuffer", "buffer", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 Buffer.kt\nokio/internal/-Buffer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,641:1\n89#2:642\n86#2:675\n86#2:677\n74#2:737\n74#2:763\n83#2:802\n77#2:813\n89#2:1003\n74#2:1018\n86#2:1122\n89#2:1615\n244#3,32:643\n279#3,10:678\n292#3,18:688\n414#3,2:706\n112#3:708\n416#3:709\n114#3,18:710\n313#3,9:728\n322#3,15:738\n340#3,10:753\n350#3,3:764\n348#3,25:767\n376#3,10:792\n386#3:803\n384#3,9:804\n393#3,7:814\n391#3,20:821\n682#3,60:841\n745#3,56:901\n803#3:957\n806#3:958\n807#3,6:960\n817#3,7:966\n827#3,6:973\n835#3,5:979\n867#3,6:984\n877#3:990\n878#3,11:992\n889#3,5:1004\n898#3,9:1009\n908#3,61:1019\n633#3:1080\n636#3:1081\n637#3,5:1083\n644#3:1088\n647#3,7:1089\n656#3,20:1096\n420#3:1116\n423#3,5:1117\n428#3,10:1123\n439#3,7:1133\n444#3,2:1140\n973#3:1142\n974#3,87:1144\n1064#3,48:1231\n603#3:1279\n610#3,21:1280\n1115#3,7:1301\n1125#3,7:1308\n1135#3,4:1315\n1142#3,8:1319\n1153#3,10:1327\n1166#3,14:1337\n449#3,91:1351\n543#3,40:1442\n586#3:1482\n588#3,13:1484\n1183#3:1497\n1234#3:1498\n1235#3,39:1500\n1276#3,2:1539\n1278#3,4:1542\n1285#3,3:1546\n1289#3,4:1550\n112#3:1554\n1293#3,22:1555\n114#3,18:1577\n1319#3,2:1595\n1321#3,3:1598\n112#3:1601\n1324#3,13:1602\n1337#3,13:1616\n114#3,18:1629\n1354#3,2:1647\n1357#3:1650\n112#3:1651\n1358#3,50:1652\n114#3,18:1702\n1417#3,14:1720\n1434#3,32:1734\n1469#3,12:1766\n1484#3,18:1778\n1506#3:1796\n1507#3:1798\n1512#3,34:1799\n1#4:676\n1#4:959\n1#4:991\n1#4:1082\n1#4:1143\n1#4:1483\n1#4:1499\n1#4:1541\n1#4:1549\n1#4:1597\n1#4:1649\n1#4:1797\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer\n*L\n167#1:642\n197#1:675\n235#1:677\n261#1:737\n264#1:763\n267#1:802\n267#1:813\n335#1:1003\n338#1:1018\n374#1:1122\n483#1:1615\n181#1:643,32\n252#1:678,10\n255#1:688,18\n258#1:706,2\n258#1:708\n258#1:709\n258#1:710,18\n261#1:728,9\n261#1:738,15\n264#1:753,10\n264#1:764,3\n264#1:767,25\n267#1:792,10\n267#1:803\n267#1:804,9\n267#1:814,7\n267#1:821,20\n279#1:841,60\n282#1:901,56\n284#1:957\n287#1:958\n287#1:960,6\n289#1:966,7\n292#1:973,6\n295#1:979,5\n329#1:984,6\n335#1:990\n335#1:992,11\n335#1:1004,5\n338#1:1009,9\n338#1:1019,61\n340#1:1080\n343#1:1081\n343#1:1083,5\n345#1:1088\n348#1:1089,7\n351#1:1096,20\n371#1:1116\n374#1:1117,5\n374#1:1123,10\n376#1:1133,7\n379#1:1140,2\n384#1:1142\n384#1:1144,87\n387#1:1231,48\n410#1:1279\n416#1:1280,21\n437#1:1301,7\n441#1:1308,7\n443#1:1315,4\n445#1:1319,8\n449#1:1327,10\n453#1:1337,14\n457#1:1351,91\n460#1:1442,40\n463#1:1482\n463#1:1484,13\n465#1:1497\n465#1:1498\n465#1:1500,39\n467#1:1539,2\n467#1:1542,4\n477#1:1546,3\n477#1:1550,4\n477#1:1554\n477#1:1555,22\n477#1:1577,18\n483#1:1595,2\n483#1:1598,3\n483#1:1601\n483#1:1602,13\n483#1:1616,13\n483#1:1629,18\n488#1:1647,2\n488#1:1650\n488#1:1651\n488#1:1652,50\n488#1:1702,18\n498#1:1720,14\n568#1:1734,32\n570#1:1766,12\n578#1:1778,18\n586#1:1796\n586#1:1798\n588#1:1799,34\n287#1:959\n335#1:991\n343#1:1082\n384#1:1143\n463#1:1483\n465#1:1499\n467#1:1541\n477#1:1549\n483#1:1597\n488#1:1649\n586#1:1797\n*E\n"})
/* loaded from: classes12.dex */
public final class l22 implements y22, x22, Cloneable, ByteChannel, AutoCloseable {

    /* renamed from: i, reason: from kotlin metadata */
    @JvmField
    @Nullable
    public zvh head;

    /* renamed from: j, reason: from kotlin metadata */
    public long size;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0012\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0003R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b)\u0010'¨\u0006+"}, d2 = {"Lcom/oplus/aiunit/vision/l22$a;", "Ljava/io/Closeable;", "<init>", "()V", "", "v", "()I", "", TypedValues.CycleType.S_WAVE_OFFSET, "C", "(J)I", "newSize", "B", "(J)J", "", "close", "Lcom/oplus/aiunit/vision/l22;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/oplus/aiunit/vision/l22;", "buffer", "", "j", "Z", "readWrite", "Lcom/oplus/aiunit/vision/zvh;", "k", "Lcom/oplus/aiunit/vision/zvh;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/zvh;", "S", "(Lcom/oplus/aiunit/vision/zvh;)V", "segment", CmcdData.STREAM_TYPE_LIVE, "J", "", CmcdData.OBJECT_TYPE_MANIFEST, "[B", "data", "n", "I", TtmlNode.START, "o", TtmlNode.END, "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n+ 2 Buffer.kt\nokio/internal/-Buffer\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,641:1\n1567#2:642\n1568#2:644\n1572#2:645\n1573#2,68:647\n1644#2:715\n1645#2,32:717\n1677#2,18:750\n1698#2:768\n1699#2,18:770\n1721#2:788\n1723#2,7:790\n1#3:643\n1#3:646\n1#3:716\n1#3:769\n1#3:789\n86#4:749\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n*L\n628#1:642\n628#1:644\n630#1:645\n630#1:647,68\n632#1:715\n632#1:717,32\n632#1:750,18\n634#1:768\n634#1:770,18\n637#1:788\n637#1:790,7\n628#1:643\n630#1:646\n632#1:716\n634#1:769\n637#1:789\n632#1:749\n*E\n"})
    public static final class a implements Closeable, AutoCloseable {

        /* renamed from: i, reason: from kotlin metadata */
        @JvmField
        @Nullable
        public l22 buffer;

        /* renamed from: j, reason: from kotlin metadata */
        @JvmField
        public boolean readWrite;

        /* renamed from: k, reason: from kotlin metadata */
        @Nullable
        public zvh segment;

        /* renamed from: m, reason: from kotlin metadata */
        @JvmField
        @Nullable
        public byte[] data;

        /* renamed from: l, reason: from kotlin metadata */
        @JvmField
        public long offset = -1;

        /* renamed from: n, reason: from kotlin metadata */
        @JvmField
        public int start = -1;

        /* renamed from: o, reason: from kotlin metadata */
        @JvmField
        public int end = -1;

        public final long B(long newSize) {
            l22 l22Var = this.buffer;
            if (l22Var == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.readWrite) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long size = l22Var.getSize();
            if (newSize <= size) {
                if (newSize < 0) {
                    throw new IllegalArgumentException(("newSize < 0: " + newSize).toString());
                }
                long j = size - newSize;
                while (true) {
                    if (j <= 0) {
                        break;
                    }
                    zvh zvhVar = l22Var.head;
                    Intrinsics.checkNotNull(zvhVar);
                    zvh zvhVar2 = zvhVar.prev;
                    Intrinsics.checkNotNull(zvhVar2);
                    int i = zvhVar2.limit;
                    long j2 = i - zvhVar2.pos;
                    if (j2 > j) {
                        zvhVar2.limit = i - ((int) j);
                        break;
                    }
                    l22Var.head = zvhVar2.b();
                    vyh.b(zvhVar2);
                    j -= j2;
                }
                S(null);
                this.offset = newSize;
                this.data = null;
                this.start = -1;
                this.end = -1;
            } else if (newSize > size) {
                long j3 = newSize - size;
                boolean z = true;
                while (j3 > 0) {
                    zvh zvhVarA0 = l22Var.A0(1);
                    int iMin = (int) Math.min(j3, 8192 - zvhVarA0.limit);
                    zvhVarA0.limit += iMin;
                    j3 -= iMin;
                    if (z) {
                        S(zvhVarA0);
                        this.offset = size;
                        this.data = zvhVarA0.data;
                        int i2 = zvhVarA0.limit;
                        this.start = i2 - iMin;
                        this.end = i2;
                        z = false;
                    }
                }
            }
            l22Var.x0(newSize);
            return size;
        }

        public final int C(long offset) {
            zvh zvhVarC;
            l22 l22Var = this.buffer;
            if (l22Var == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (offset < -1 || offset > l22Var.getSize()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + offset + " > size=" + l22Var.getSize());
            }
            if (offset == -1 || offset == l22Var.getSize()) {
                S(null);
                this.offset = offset;
                this.data = null;
                this.start = -1;
                this.end = -1;
                return -1;
            }
            long size = l22Var.getSize();
            zvh segment = l22Var.head;
            long j = 0;
            if (getSegment() != null) {
                long j2 = this.offset;
                int i = this.start;
                Intrinsics.checkNotNull(getSegment());
                long j3 = j2 - (i - r9.pos);
                if (j3 > offset) {
                    zvhVarC = segment;
                    segment = getSegment();
                    size = j3;
                } else {
                    zvhVarC = getSegment();
                    j = j3;
                }
            } else {
                zvhVarC = segment;
            }
            if (size - offset > offset - j) {
                while (true) {
                    Intrinsics.checkNotNull(zvhVarC);
                    int i2 = zvhVarC.limit;
                    int i3 = zvhVarC.pos;
                    if (offset < (i2 - i3) + j) {
                        break;
                    }
                    j += i2 - i3;
                    zvhVarC = zvhVarC.next;
                }
            } else {
                while (size > offset) {
                    Intrinsics.checkNotNull(segment);
                    segment = segment.prev;
                    Intrinsics.checkNotNull(segment);
                    size -= segment.limit - segment.pos;
                }
                j = size;
                zvhVarC = segment;
            }
            if (this.readWrite) {
                Intrinsics.checkNotNull(zvhVarC);
                if (zvhVarC.shared) {
                    zvh zvhVarF = zvhVarC.f();
                    if (l22Var.head == zvhVarC) {
                        l22Var.head = zvhVarF;
                    }
                    zvhVarC = zvhVarC.c(zvhVarF);
                    zvh zvhVar = zvhVarC.prev;
                    Intrinsics.checkNotNull(zvhVar);
                    zvhVar.b();
                }
            }
            S(zvhVarC);
            this.offset = offset;
            Intrinsics.checkNotNull(zvhVarC);
            this.data = zvhVarC.data;
            int i4 = zvhVarC.pos + ((int) (offset - j));
            this.start = i4;
            int i5 = zvhVarC.limit;
            this.end = i5;
            return i5 - i4;
        }

        public final void S(@Nullable zvh zvhVar) {
            this.segment = zvhVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.buffer == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.buffer = null;
            S(null);
            this.offset = -1L;
            this.data = null;
            this.start = -1;
            this.end = -1;
        }

        @Nullable
        /* renamed from: h, reason: from getter */
        public final zvh getSegment() {
            return this.segment;
        }

        public final int v() {
            long j = this.offset;
            l22 l22Var = this.buffer;
            Intrinsics.checkNotNull(l22Var);
            if (j == l22Var.getSize()) {
                throw new IllegalStateException("no more bytes");
            }
            long j2 = this.offset;
            return C(j2 == -1 ? 0L : j2 + (this.end - this.start));
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"com/oplus/aiunit/vision/l22$c", "Ljava/io/OutputStream;", "", "b", "", "write", "(I)V", "", "data", TypedValues.CycleType.S_WAVE_OFFSET, "byteCount", "([BII)V", "flush", "()V", "close", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class c extends OutputStream implements AutoCloseable {
        public c() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        @NotNull
        public String toString() {
            return l22.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int b) {
            l22.this.u(b);
        }

        @Override // java.io.OutputStream
        public void write(@NotNull byte[] data, int offset, int byteCount) {
            Intrinsics.checkNotNullParameter(data, "data");
            l22.this.write(data, offset, byteCount);
        }
    }

    public static /* synthetic */ a u0(l22 l22Var, a aVar, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = e.d();
        }
        return l22Var.t0(aVar);
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public ByteString A() {
        return r(getSize());
    }

    @NotNull
    public final zvh A0(int minimumCapacity) {
        if (minimumCapacity < 1 || minimumCapacity > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        zvh zvhVar = this.head;
        if (zvhVar != null) {
            Intrinsics.checkNotNull(zvhVar);
            zvh zvhVar2 = zvhVar.prev;
            Intrinsics.checkNotNull(zvhVar2);
            return (zvhVar2.limit + minimumCapacity > 8192 || !zvhVar2.owner) ? zvhVar2.c(vyh.c()) : zvhVar2;
        }
        zvh zvhVarC = vyh.c();
        this.head = zvhVarC;
        zvhVarC.prev = zvhVarC;
        zvhVarC.next = zvhVarC;
        return zvhVarC;
    }

    @NotNull
    public l22 B0(@NotNull ztj source, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        while (byteCount > 0) {
            long j = source.read(this, byteCount);
            if (j == -1) {
                throw new EOFException();
            }
            byteCount -= j;
        }
        return this;
    }

    @NotNull
    /* renamed from: C, reason: merged with bridge method [inline-methods] */
    public l22 clone() {
        return g0();
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: C0, reason: merged with bridge method [inline-methods] */
    public l22 E(@NotNull ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(this, 0, byteString.size());
        return this;
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public String D() {
        return v0(this.size, Charsets.UTF_8);
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: D0, reason: merged with bridge method [inline-methods] */
    public l22 write(@NotNull byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return write(source, 0, source.length);
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public l22 write(@NotNull byte[] source, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j = byteCount;
        e.b(source.length, offset, j);
        int i = byteCount + offset;
        while (offset < i) {
            zvh zvhVarA0 = A0(1);
            int iMin = Math.min(i - offset, 8192 - zvhVarA0.limit);
            int i2 = offset + iMin;
            ArraysKt.copyInto(source, zvhVarA0.data, zvhVarA0.limit, offset, i2);
            zvhVarA0.limit += iMin;
            offset = i2;
        }
        x0(getSize() + j);
        return this;
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: F0, reason: merged with bridge method [inline-methods] */
    public l22 u(int b2) {
        zvh zvhVarA0 = A0(1);
        byte[] bArr = zvhVarA0.data;
        int i = zvhVarA0.limit;
        zvhVarA0.limit = i + 1;
        bArr[i] = (byte) b2;
        x0(getSize() + 1);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7 A[EDGE_INSN: B:43:0x00a7->B:37:0x00a7 BREAK  A[LOOP:0: B:5:0x000d->B:45:?], SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.y22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long G() throws EOFException {
        int i;
        if (getSize() == 0) {
            throw new EOFException();
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            zvh zvhVar = this.head;
            Intrinsics.checkNotNull(zvhVar);
            byte[] bArr = zvhVar.data;
            int i3 = zvhVar.pos;
            int i4 = zvhVar.limit;
            while (i3 < i4) {
                byte b2 = bArr[i3];
                if (b2 >= 48 && b2 <= 57) {
                    i = b2 - 48;
                } else if (b2 >= 97 && b2 <= 102) {
                    i = b2 - 87;
                } else if (b2 >= 65 && b2 <= 70) {
                    i = b2 - 55;
                } else {
                    if (i2 == 0) {
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + e.k(b2));
                    }
                    z = true;
                    if (i3 != i4) {
                        this.head = zvhVar.b();
                        vyh.b(zvhVar);
                    } else {
                        zvhVar.pos = i3;
                    }
                    if (!z) {
                        break;
                    }
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new l22().z(j).u(b2).D());
                }
                j = (j << 4) | i;
                i3++;
                i2++;
            }
            if (i3 != i4) {
            }
            if (!z) {
            }
        } while (this.head != null);
        x0(getSize() - i2);
        return j;
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public l22 p(long v) {
        boolean z;
        if (v == 0) {
            return u(48);
        }
        int i = 1;
        if (v < 0) {
            v = -v;
            if (v < 0) {
                return P("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (v >= 100000000) {
            i = v < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US ? v < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? v < C.NANOS_PER_SECOND ? 9 : 10 : v < 100000000000L ? 11 : 12 : v < 1000000000000000L ? v < 10000000000000L ? 13 : v < 100000000000000L ? 14 : 15 : v < 100000000000000000L ? v < 10000000000000000L ? 16 : 17 : v < 1000000000000000000L ? 18 : 19;
        } else if (v >= 10000) {
            i = v < 1000000 ? v < SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US ? 5 : 6 : v < 10000000 ? 7 : 8;
        } else if (v >= 100) {
            i = v < 1000 ? 3 : 4;
        } else if (v >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        zvh zvhVarA0 = A0(i);
        byte[] bArr = zvhVarA0.data;
        int i2 = zvhVarA0.limit + i;
        while (v != 0) {
            long j = 10;
            i2--;
            bArr[i2] = com.oplus.aiunit.vision.a.b()[(int) (v % j)];
            v /= j;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        zvhVarA0.limit += i;
        x0(getSize() + i);
        return this;
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: H0, reason: merged with bridge method [inline-methods] */
    public l22 z(long v) {
        if (v == 0) {
            return u(48);
        }
        long j = (v >>> 1) | v;
        long j2 = j | (j >>> 2);
        long j3 = j2 | (j2 >>> 4);
        long j4 = j3 | (j3 >>> 8);
        long j5 = j4 | (j4 >>> 16);
        long j6 = j5 | (j5 >>> 32);
        long j7 = j6 - ((j6 >>> 1) & 6148914691236517205L);
        long j8 = ((j7 >>> 2) & 3689348814741910323L) + (j7 & 3689348814741910323L);
        long j9 = ((j8 >>> 4) + j8) & 1085102592571150095L;
        long j10 = j9 + (j9 >>> 8);
        long j11 = j10 + (j10 >>> 16);
        int i = (int) ((((j11 & 63) + ((j11 >>> 32) & 63)) + 3) / 4);
        zvh zvhVarA0 = A0(i);
        byte[] bArr = zvhVarA0.data;
        int i2 = zvhVarA0.limit;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = com.oplus.aiunit.vision.a.b()[(int) (15 & v)];
            v >>>= 4;
        }
        zvhVarA0.limit += i;
        x0(getSize() + i);
        return this;
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: I0, reason: merged with bridge method [inline-methods] */
    public l22 e(int i) {
        zvh zvhVarA0 = A0(4);
        byte[] bArr = zvhVarA0.data;
        int i2 = zvhVarA0.limit;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        zvhVarA0.limit = i2 + 4;
        x0(getSize() + 4);
        return this;
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: J0, reason: merged with bridge method [inline-methods] */
    public l22 t(int i) {
        return e(e.h(i));
    }

    @NotNull
    public l22 K0(long v) {
        zvh zvhVarA0 = A0(8);
        byte[] bArr = zvhVarA0.data;
        int i = zvhVarA0.limit;
        bArr[i] = (byte) ((v >>> 56) & 255);
        bArr[i + 1] = (byte) ((v >>> 48) & 255);
        bArr[i + 2] = (byte) ((v >>> 40) & 255);
        bArr[i + 3] = (byte) ((v >>> 32) & 255);
        bArr[i + 4] = (byte) ((v >>> 24) & 255);
        bArr[i + 5] = (byte) ((v >>> 16) & 255);
        bArr[i + 6] = (byte) ((v >>> 8) & 255);
        bArr[i + 7] = (byte) (v & 255);
        zvhVarA0.limit = i + 8;
        x0(getSize() + 8);
        return this;
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public l22 f(long v) {
        return K0(e.i(v));
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: M0, reason: merged with bridge method [inline-methods] */
    public l22 b0(int s) {
        zvh zvhVarA0 = A0(2);
        byte[] bArr = zvhVarA0.data;
        int i = zvhVarA0.limit;
        bArr[i] = (byte) ((s >>> 8) & 255);
        bArr[i + 1] = (byte) (s & 255);
        zvhVarA0.limit = i + 2;
        x0(getSize() + 2);
        return this;
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public String N(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long j = limit != Long.MAX_VALUE ? limit + 1 : Long.MAX_VALUE;
        long jP0 = p0((byte) 10, 0L, j);
        if (jP0 != -1) {
            return com.oplus.aiunit.vision.a.d(this, jP0);
        }
        if (j < getSize() && o0(j - 1) == 13 && o0(j) == 10) {
            return com.oplus.aiunit.vision.a.d(this, j);
        }
        l22 l22Var = new l22();
        l0(l22Var, 0L, Math.min(32, getSize()));
        throw new EOFException("\\n not found: limit=" + Math.min(getSize(), limit) + " content=" + l22Var.A().hex() + Typography.ellipsis);
    }

    @NotNull
    public l22 N0(@NotNull String string, int beginIndex, int endIndex, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        if (Intrinsics.areEqual(charset, Charsets.UTF_8)) {
            return k(string, beginIndex, endIndex);
        }
        String strSubstring = string.substring(beginIndex, endIndex);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        byte[] bytes = strSubstring.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return write(bytes, 0, bytes.length);
    }

    @NotNull
    public l22 O0(@NotNull String string, @NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return N0(string, 0, string.length(), charset);
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public l22 P(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return k(string, 0, string.length());
    }

    @Override // com.oplus.aiunit.vision.y22
    public int Q(@NotNull opd options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iF = com.oplus.aiunit.vision.a.f(this, options, false, 2, null);
        if (iF == -1) {
            return -1;
        }
        skip(options.getByteStrings()[iF].size());
        return iF;
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public l22 k(@NotNull String string, int beginIndex, int endIndex) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(string, "string");
        if (beginIndex < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (endIndex < beginIndex) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (endIndex > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        while (beginIndex < endIndex) {
            char cCharAt2 = string.charAt(beginIndex);
            if (cCharAt2 < 128) {
                zvh zvhVarA0 = A0(1);
                byte[] bArr = zvhVarA0.data;
                int i = zvhVarA0.limit - beginIndex;
                int iMin = Math.min(endIndex, 8192 - i);
                int i2 = beginIndex + 1;
                bArr[beginIndex + i] = (byte) cCharAt2;
                while (true) {
                    beginIndex = i2;
                    if (beginIndex >= iMin || (cCharAt = string.charAt(beginIndex)) >= 128) {
                        break;
                    }
                    i2 = beginIndex + 1;
                    bArr[beginIndex + i] = (byte) cCharAt;
                }
                int i3 = zvhVarA0.limit;
                int i4 = (i + beginIndex) - i3;
                zvhVarA0.limit = i3 + i4;
                x0(getSize() + i4);
            } else {
                if (cCharAt2 < 2048) {
                    zvh zvhVarA02 = A0(2);
                    byte[] bArr2 = zvhVarA02.data;
                    int i5 = zvhVarA02.limit;
                    bArr2[i5] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i5 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    zvhVarA02.limit = i5 + 2;
                    x0(getSize() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    zvh zvhVarA03 = A0(3);
                    byte[] bArr3 = zvhVarA03.data;
                    int i6 = zvhVarA03.limit;
                    bArr3[i6] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i6 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i6 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    zvhVarA03.limit = i6 + 3;
                    x0(getSize() + 3);
                } else {
                    int i7 = beginIndex + 1;
                    char cCharAt3 = i7 < endIndex ? string.charAt(i7) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        u(63);
                        beginIndex = i7;
                    } else {
                        int i8 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        zvh zvhVarA04 = A0(4);
                        byte[] bArr4 = zvhVarA04.data;
                        int i9 = zvhVarA04.limit;
                        bArr4[i9] = (byte) ((i8 >> 18) | 240);
                        bArr4[i9 + 1] = (byte) (((i8 >> 12) & 63) | 128);
                        bArr4[i9 + 2] = (byte) (((i8 >> 6) & 63) | 128);
                        bArr4[i9 + 3] = (byte) ((i8 & 63) | 128);
                        zvhVarA04.limit = i9 + 4;
                        x0(getSize() + 4);
                        beginIndex += 2;
                    }
                }
                beginIndex++;
            }
        }
        return this;
    }

    @Override // com.oplus.aiunit.vision.x22
    public long R(@NotNull ztj source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        long j = 0;
        while (true) {
            long j2 = source.read(this, 8192L);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    @NotNull
    public l22 R0(int codePoint) {
        if (codePoint < 128) {
            u(codePoint);
            return this;
        }
        if (codePoint < 2048) {
            zvh zvhVarA0 = A0(2);
            byte[] bArr = zvhVarA0.data;
            int i = zvhVarA0.limit;
            bArr[i] = (byte) ((codePoint >> 6) | 192);
            bArr[i + 1] = (byte) ((codePoint & 63) | 128);
            zvhVarA0.limit = i + 2;
            x0(getSize() + 2);
            return this;
        }
        if (55296 <= codePoint && codePoint < 57344) {
            u(63);
            return this;
        }
        if (codePoint < 65536) {
            zvh zvhVarA02 = A0(3);
            byte[] bArr2 = zvhVarA02.data;
            int i2 = zvhVarA02.limit;
            bArr2[i2] = (byte) ((codePoint >> 12) | 224);
            bArr2[i2 + 1] = (byte) (((codePoint >> 6) & 63) | 128);
            bArr2[i2 + 2] = (byte) ((codePoint & 63) | 128);
            zvhVarA02.limit = i2 + 3;
            x0(getSize() + 3);
            return this;
        }
        if (codePoint > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + e.l(codePoint));
        }
        zvh zvhVarA03 = A0(4);
        byte[] bArr3 = zvhVarA03.data;
        int i3 = zvhVarA03.limit;
        bArr3[i3] = (byte) ((codePoint >> 18) | 240);
        bArr3[i3 + 1] = (byte) (((codePoint >> 12) & 63) | 128);
        bArr3[i3 + 2] = (byte) (((codePoint >> 6) & 63) | 128);
        bArr3[i3 + 3] = (byte) ((codePoint & 63) | 128);
        zvhVarA03.limit = i3 + 4;
        x0(getSize() + 4);
        return this;
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public String U() throws EOFException {
        return N(Long.MAX_VALUE);
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public byte[] V(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) byteCount];
        readFully(bArr);
        return bArr;
    }

    @Override // com.oplus.aiunit.vision.y22
    public long X(@NotNull ypi sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long size = getSize();
        if (size > 0) {
            sink.write(this, size);
        }
        return size;
    }

    @Override // com.oplus.aiunit.vision.y22
    public void a0(long byteCount) throws EOFException {
        if (this.size < byteCount) {
            throw new EOFException();
        }
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public l22 b() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.y22
    public boolean c0() {
        return this.size == 0;
    }

    @Override // com.oplus.aiunit.vision.ztj, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        r0 = new com.oplus.aiunit.vision.l22().G0(r8).F0(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (r2 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        r0.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: " + r0.D());
     */
    @Override // com.oplus.aiunit.vision.y22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long d0() throws EOFException {
        long j;
        long j2 = 0;
        if (getSize() == 0) {
            throw new EOFException();
        }
        int i = 0;
        boolean z = false;
        long j3 = 0;
        long j4 = -7;
        boolean z2 = false;
        loop0: while (true) {
            zvh zvhVar = this.head;
            Intrinsics.checkNotNull(zvhVar);
            byte[] bArr = zvhVar.data;
            int i2 = zvhVar.pos;
            int i3 = zvhVar.limit;
            while (i2 < i3) {
                byte b2 = bArr[i2];
                if (b2 >= 48 && b2 <= 57) {
                    int i4 = 48 - b2;
                    if (j3 < -922337203685477580L) {
                        break loop0;
                    }
                    j = j2;
                    if (j3 == -922337203685477580L && i4 < j4) {
                        break loop0;
                    }
                    j3 = (j3 * 10) + i4;
                } else {
                    j = j2;
                    if (b2 != 45 || i != 0) {
                        z2 = true;
                        break;
                    }
                    j4--;
                    z = true;
                }
                i2++;
                i++;
                j2 = j;
            }
            j = j2;
            if (i2 == i3) {
                this.head = zvhVar.b();
                vyh.b(zvhVar);
            } else {
                zvhVar.pos = i2;
            }
            if (z2 || this.head == null) {
                break;
            }
            j2 = j;
        }
        x0(getSize() - i);
        if (i >= (z ? 2 : 1)) {
            return z ? j3 : -j3;
        }
        if (getSize() == j) {
            throw new EOFException();
        }
        throw new NumberFormatException((z ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + e.k(o0(j)));
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof l22)) {
            return false;
        }
        l22 l22Var = (l22) other;
        if (getSize() != l22Var.getSize()) {
            return false;
        }
        if (getSize() == 0) {
            return true;
        }
        zvh zvhVar = this.head;
        Intrinsics.checkNotNull(zvhVar);
        zvh zvhVar2 = l22Var.head;
        Intrinsics.checkNotNull(zvhVar2);
        int i = zvhVar.pos;
        int i2 = zvhVar2.pos;
        long j = 0;
        while (j < getSize()) {
            long jMin = Math.min(zvhVar.limit - i, zvhVar2.limit - i2);
            long j2 = 0;
            while (j2 < jMin) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (zvhVar.data[i] != zvhVar2.data[i2]) {
                    return false;
                }
                j2++;
                i = i3;
                i2 = i4;
            }
            if (i == zvhVar.limit) {
                zvhVar = zvhVar.next;
                Intrinsics.checkNotNull(zvhVar);
                i = zvhVar.pos;
            }
            if (i2 == zvhVar2.limit) {
                zvhVar2 = zvhVar2.next;
                Intrinsics.checkNotNull(zvhVar2);
                i2 = zvhVar2.pos;
            }
            j += jMin;
        }
        return true;
    }

    public final long f0() {
        long size = getSize();
        if (size == 0) {
            return 0L;
        }
        zvh zvhVar = this.head;
        Intrinsics.checkNotNull(zvhVar);
        zvh zvhVar2 = zvhVar.prev;
        Intrinsics.checkNotNull(zvhVar2);
        return (zvhVar2.limit >= 8192 || !zvhVar2.owner) ? size : size - (r2 - zvhVar2.pos);
    }

    @Override // com.oplus.aiunit.vision.x22, com.oplus.aiunit.vision.ypi, java.io.Flushable
    public void flush() {
    }

    @Override // com.oplus.aiunit.vision.y22
    public long g(@NotNull ByteString bytes) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return q0(bytes, 0L);
    }

    @NotNull
    public final l22 g0() {
        l22 l22Var = new l22();
        if (getSize() == 0) {
            return l22Var;
        }
        zvh zvhVar = this.head;
        Intrinsics.checkNotNull(zvhVar);
        zvh zvhVarD = zvhVar.d();
        l22Var.head = zvhVarD;
        zvhVarD.prev = zvhVarD;
        zvhVarD.next = zvhVarD;
        for (zvh zvhVar2 = zvhVar.next; zvhVar2 != zvhVar; zvhVar2 = zvhVar2.next) {
            zvh zvhVar3 = zvhVarD.prev;
            Intrinsics.checkNotNull(zvhVar3);
            Intrinsics.checkNotNull(zvhVar2);
            zvhVar3.c(zvhVar2.d());
        }
        l22Var.x0(getSize());
        return l22Var;
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public l22 getBuffer() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.y22
    public int h0() throws EOFException {
        return e.h(readInt());
    }

    public int hashCode() {
        zvh zvhVar = this.head;
        if (zvhVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = zvhVar.limit;
            for (int i3 = zvhVar.pos; i3 < i2; i3++) {
                i = (i * 31) + zvhVar.data[i3];
            }
            zvhVar = zvhVar.next;
            Intrinsics.checkNotNull(zvhVar);
        } while (zvhVar != this.head);
        return i;
    }

    @Override // com.oplus.aiunit.vision.y22
    public long i(@NotNull ByteString targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return r0(targetBytes, 0L);
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    public OutputStream i0() {
        return new c();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.y22
    public boolean j(long offset, @NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return s0(offset, bytes, 0, bytes.size());
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public InputStream j0() {
        return new b();
    }

    @Override // com.oplus.aiunit.vision.y22
    public void l(@NotNull l22 sink, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (getSize() >= byteCount) {
            sink.write(this, byteCount);
        } else {
            sink.write(this, getSize());
            throw new EOFException();
        }
    }

    @NotNull
    public final l22 l0(@NotNull l22 out, long offset, long byteCount) {
        Intrinsics.checkNotNullParameter(out, "out");
        long j = offset;
        e.b(getSize(), j, byteCount);
        if (byteCount != 0) {
            out.x0(out.getSize() + byteCount);
            zvh zvhVar = this.head;
            while (true) {
                Intrinsics.checkNotNull(zvhVar);
                int i = zvhVar.limit;
                int i2 = zvhVar.pos;
                if (j < i - i2) {
                    break;
                }
                j -= i - i2;
                zvhVar = zvhVar.next;
            }
            zvh zvhVar2 = zvhVar;
            long j2 = byteCount;
            while (j2 > 0) {
                Intrinsics.checkNotNull(zvhVar2);
                zvh zvhVarD = zvhVar2.d();
                int i3 = zvhVarD.pos + ((int) j);
                zvhVarD.pos = i3;
                zvhVarD.limit = Math.min(i3 + ((int) j2), zvhVarD.limit);
                zvh zvhVar3 = out.head;
                if (zvhVar3 == null) {
                    zvhVarD.prev = zvhVarD;
                    zvhVarD.next = zvhVarD;
                    out.head = zvhVarD;
                } else {
                    Intrinsics.checkNotNull(zvhVar3);
                    zvh zvhVar4 = zvhVar3.prev;
                    Intrinsics.checkNotNull(zvhVar4);
                    zvhVar4.c(zvhVarD);
                }
                j2 -= zvhVarD.limit - zvhVarD.pos;
                zvhVar2 = zvhVar2.next;
                j = 0;
            }
        }
        return this;
    }

    @Override // com.oplus.aiunit.vision.y22
    public short m() throws EOFException {
        return e.j(readShort());
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public l22 J() {
        return this;
    }

    @Override // com.oplus.aiunit.vision.y22
    public long n() throws EOFException {
        return e.i(readLong());
    }

    @Override // com.oplus.aiunit.vision.x22
    @NotNull
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public l22 M() {
        return this;
    }

    @JvmName(name = "getByte")
    public final byte o0(long pos) {
        e.b(getSize(), pos, 1L);
        zvh zvhVar = this.head;
        if (zvhVar == null) {
            Intrinsics.checkNotNull(null);
            throw null;
        }
        if (getSize() - pos < pos) {
            long size = getSize();
            while (size > pos) {
                zvhVar = zvhVar.prev;
                Intrinsics.checkNotNull(zvhVar);
                size -= zvhVar.limit - zvhVar.pos;
            }
            Intrinsics.checkNotNull(zvhVar);
            return zvhVar.data[(int) ((zvhVar.pos + pos) - size)];
        }
        long j = 0;
        while (true) {
            long j2 = (zvhVar.limit - zvhVar.pos) + j;
            if (j2 > pos) {
                Intrinsics.checkNotNull(zvhVar);
                return zvhVar.data[(int) ((zvhVar.pos + pos) - j)];
            }
            zvhVar = zvhVar.next;
            Intrinsics.checkNotNull(zvhVar);
            j = j2;
        }
    }

    public long p0(byte b2, long fromIndex, long toIndex) {
        zvh zvhVar;
        int i;
        long size = 0;
        if (0 > fromIndex || fromIndex > toIndex) {
            throw new IllegalArgumentException(("size=" + getSize() + " fromIndex=" + fromIndex + " toIndex=" + toIndex).toString());
        }
        if (toIndex > getSize()) {
            toIndex = getSize();
        }
        if (fromIndex == toIndex || (zvhVar = this.head) == null) {
            return -1L;
        }
        if (getSize() - fromIndex < fromIndex) {
            size = getSize();
            while (size > fromIndex) {
                zvhVar = zvhVar.prev;
                Intrinsics.checkNotNull(zvhVar);
                size -= zvhVar.limit - zvhVar.pos;
            }
            while (size < toIndex) {
                byte[] bArr = zvhVar.data;
                int iMin = (int) Math.min(zvhVar.limit, (zvhVar.pos + toIndex) - size);
                i = (int) ((zvhVar.pos + fromIndex) - size);
                while (i < iMin) {
                    if (bArr[i] != b2) {
                        i++;
                    }
                }
                size += zvhVar.limit - zvhVar.pos;
                zvhVar = zvhVar.next;
                Intrinsics.checkNotNull(zvhVar);
                fromIndex = size;
            }
            return -1L;
        }
        while (true) {
            long j = (zvhVar.limit - zvhVar.pos) + size;
            if (j > fromIndex) {
                break;
            }
            zvhVar = zvhVar.next;
            Intrinsics.checkNotNull(zvhVar);
            size = j;
        }
        while (size < toIndex) {
            byte[] bArr2 = zvhVar.data;
            int iMin2 = (int) Math.min(zvhVar.limit, (zvhVar.pos + toIndex) - size);
            i = (int) ((zvhVar.pos + fromIndex) - size);
            while (i < iMin2) {
                if (bArr2[i] != b2) {
                    i++;
                }
            }
            size += zvhVar.limit - zvhVar.pos;
            zvhVar = zvhVar.next;
            Intrinsics.checkNotNull(zvhVar);
            fromIndex = size;
        }
        return -1L;
        return (i - zvhVar.pos) + size;
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public y22 peek() {
        return xed.d(new fbe(this));
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public String q(long byteCount) throws EOFException {
        return v0(byteCount, Charsets.UTF_8);
    }

    public long q0(@NotNull ByteString bytes, long fromIndex) throws IOException {
        int i;
        long j = fromIndex;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (bytes.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long size = 0;
        if (j < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j).toString());
        }
        zvh zvhVar = this.head;
        if (zvhVar == null) {
            return -1L;
        }
        if (getSize() - j < j) {
            size = getSize();
            while (size > j) {
                zvhVar = zvhVar.prev;
                Intrinsics.checkNotNull(zvhVar);
                size -= zvhVar.limit - zvhVar.pos;
            }
            byte[] bArrInternalArray$okio = bytes.internalArray$okio();
            byte b2 = bArrInternalArray$okio[0];
            int size2 = bytes.size();
            long size3 = (getSize() - size2) + 1;
            while (size < size3) {
                byte[] bArr = zvhVar.data;
                int iMin = (int) Math.min(zvhVar.limit, (zvhVar.pos + size3) - size);
                i = (int) ((zvhVar.pos + j) - size);
                while (i < iMin) {
                    if (bArr[i] != b2 || !com.oplus.aiunit.vision.a.c(zvhVar, i + 1, bArrInternalArray$okio, 1, size2)) {
                        i++;
                    }
                }
                size += zvhVar.limit - zvhVar.pos;
                zvhVar = zvhVar.next;
                Intrinsics.checkNotNull(zvhVar);
                j = size;
            }
            return -1L;
        }
        while (true) {
            long j2 = (zvhVar.limit - zvhVar.pos) + size;
            if (j2 > j) {
                break;
            }
            zvhVar = zvhVar.next;
            Intrinsics.checkNotNull(zvhVar);
            size = j2;
        }
        byte[] bArrInternalArray$okio2 = bytes.internalArray$okio();
        byte b3 = bArrInternalArray$okio2[0];
        int size4 = bytes.size();
        long size5 = (getSize() - size4) + 1;
        while (size < size5) {
            byte[] bArr2 = zvhVar.data;
            long j3 = size5;
            int iMin2 = (int) Math.min(zvhVar.limit, (zvhVar.pos + size5) - size);
            i = (int) ((zvhVar.pos + j) - size);
            while (i < iMin2) {
                if (bArr2[i] == b3 && com.oplus.aiunit.vision.a.c(zvhVar, i + 1, bArrInternalArray$okio2, 1, size4)) {
                }
                i++;
            }
            size += zvhVar.limit - zvhVar.pos;
            zvhVar = zvhVar.next;
            Intrinsics.checkNotNull(zvhVar);
            size5 = j3;
            j = size;
        }
        return -1L;
        return (i - zvhVar.pos) + size;
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public ByteString r(long byteCount) throws EOFException {
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (getSize() < byteCount) {
            throw new EOFException();
        }
        if (byteCount < 4096) {
            return new ByteString(V(byteCount));
        }
        ByteString byteStringZ0 = z0((int) byteCount);
        skip(byteCount);
        return byteStringZ0;
    }

    public long r0(@NotNull ByteString targetBytes, long fromIndex) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long size = 0;
        if (fromIndex < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + fromIndex).toString());
        }
        zvh zvhVar = this.head;
        if (zvhVar == null) {
            return -1L;
        }
        if (getSize() - fromIndex < fromIndex) {
            size = getSize();
            while (size > fromIndex) {
                zvhVar = zvhVar.prev;
                Intrinsics.checkNotNull(zvhVar);
                size -= zvhVar.limit - zvhVar.pos;
            }
            if (targetBytes.size() == 2) {
                byte b2 = targetBytes.getByte(0);
                byte b3 = targetBytes.getByte(1);
                while (size < getSize()) {
                    byte[] bArr = zvhVar.data;
                    i = (int) ((zvhVar.pos + fromIndex) - size);
                    int i3 = zvhVar.limit;
                    while (i < i3) {
                        byte b4 = bArr[i];
                        if (b4 == b2 || b4 == b3) {
                            i2 = zvhVar.pos;
                        } else {
                            i++;
                        }
                    }
                    size += zvhVar.limit - zvhVar.pos;
                    zvhVar = zvhVar.next;
                    Intrinsics.checkNotNull(zvhVar);
                    fromIndex = size;
                }
            } else {
                byte[] bArrInternalArray$okio = targetBytes.internalArray$okio();
                while (size < getSize()) {
                    byte[] bArr2 = zvhVar.data;
                    i = (int) ((zvhVar.pos + fromIndex) - size);
                    int i4 = zvhVar.limit;
                    while (i < i4) {
                        byte b5 = bArr2[i];
                        for (byte b6 : bArrInternalArray$okio) {
                            if (b5 == b6) {
                                i2 = zvhVar.pos;
                            }
                        }
                        i++;
                    }
                    size += zvhVar.limit - zvhVar.pos;
                    zvhVar = zvhVar.next;
                    Intrinsics.checkNotNull(zvhVar);
                    fromIndex = size;
                }
            }
            return -1L;
        }
        while (true) {
            long j = (zvhVar.limit - zvhVar.pos) + size;
            if (j > fromIndex) {
                break;
            }
            zvhVar = zvhVar.next;
            Intrinsics.checkNotNull(zvhVar);
            size = j;
        }
        if (targetBytes.size() == 2) {
            byte b7 = targetBytes.getByte(0);
            byte b8 = targetBytes.getByte(1);
            while (size < getSize()) {
                byte[] bArr3 = zvhVar.data;
                i = (int) ((zvhVar.pos + fromIndex) - size);
                int i5 = zvhVar.limit;
                while (i < i5) {
                    byte b9 = bArr3[i];
                    if (b9 == b7 || b9 == b8) {
                        i2 = zvhVar.pos;
                    } else {
                        i++;
                    }
                }
                size += zvhVar.limit - zvhVar.pos;
                zvhVar = zvhVar.next;
                Intrinsics.checkNotNull(zvhVar);
                fromIndex = size;
            }
        } else {
            byte[] bArrInternalArray$okio2 = targetBytes.internalArray$okio();
            while (size < getSize()) {
                byte[] bArr4 = zvhVar.data;
                i = (int) ((zvhVar.pos + fromIndex) - size);
                int i6 = zvhVar.limit;
                while (i < i6) {
                    byte b10 = bArr4[i];
                    for (byte b11 : bArrInternalArray$okio2) {
                        if (b10 == b11) {
                            i2 = zvhVar.pos;
                        }
                    }
                    i++;
                }
                size += zvhVar.limit - zvhVar.pos;
                zvhVar = zvhVar.next;
                Intrinsics.checkNotNull(zvhVar);
                fromIndex = size;
            }
        }
        return -1L;
        return (i - i2) + size;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@NotNull ByteBuffer sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        zvh zvhVar = this.head;
        if (zvhVar == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), zvhVar.limit - zvhVar.pos);
        sink.put(zvhVar.data, zvhVar.pos, iMin);
        int i = zvhVar.pos + iMin;
        zvhVar.pos = i;
        this.size -= iMin;
        if (i == zvhVar.limit) {
            this.head = zvhVar.b();
            vyh.b(zvhVar);
        }
        return iMin;
    }

    @Override // com.oplus.aiunit.vision.y22
    public byte readByte() throws EOFException {
        if (getSize() == 0) {
            throw new EOFException();
        }
        zvh zvhVar = this.head;
        Intrinsics.checkNotNull(zvhVar);
        int i = zvhVar.pos;
        int i2 = zvhVar.limit;
        int i3 = i + 1;
        byte b2 = zvhVar.data[i];
        x0(getSize() - 1);
        if (i3 != i2) {
            zvhVar.pos = i3;
            return b2;
        }
        this.head = zvhVar.b();
        vyh.b(zvhVar);
        return b2;
    }

    @Override // com.oplus.aiunit.vision.y22
    public void readFully(@NotNull byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i = 0;
        while (i < sink.length) {
            int i2 = read(sink, i, sink.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    @Override // com.oplus.aiunit.vision.y22
    public int readInt() throws EOFException {
        if (getSize() < 4) {
            throw new EOFException();
        }
        zvh zvhVar = this.head;
        Intrinsics.checkNotNull(zvhVar);
        int i = zvhVar.pos;
        int i2 = zvhVar.limit;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = zvhVar.data;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        x0(getSize() - 4);
        if (i5 != i2) {
            zvhVar.pos = i5;
            return i6;
        }
        this.head = zvhVar.b();
        vyh.b(zvhVar);
        return i6;
    }

    @Override // com.oplus.aiunit.vision.y22
    public long readLong() throws EOFException {
        if (getSize() < 8) {
            throw new EOFException();
        }
        zvh zvhVar = this.head;
        Intrinsics.checkNotNull(zvhVar);
        int i = zvhVar.pos;
        int i2 = zvhVar.limit;
        if (i2 - i < 8) {
            return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        }
        byte[] bArr = zvhVar.data;
        int i3 = i + 7;
        long j = ((bArr[i] & 255) << 56) | ((bArr[i + 1] & 255) << 48) | ((bArr[i + 2] & 255) << 40) | ((bArr[i + 3] & 255) << 32) | ((bArr[i + 4] & 255) << 24) | ((bArr[i + 5] & 255) << 16) | ((bArr[i + 6] & 255) << 8);
        int i4 = i + 8;
        long j2 = j | (bArr[i3] & 255);
        x0(getSize() - 8);
        if (i4 != i2) {
            zvhVar.pos = i4;
            return j2;
        }
        this.head = zvhVar.b();
        vyh.b(zvhVar);
        return j2;
    }

    @Override // com.oplus.aiunit.vision.y22
    public short readShort() throws EOFException {
        if (getSize() < 2) {
            throw new EOFException();
        }
        zvh zvhVar = this.head;
        Intrinsics.checkNotNull(zvhVar);
        int i = zvhVar.pos;
        int i2 = zvhVar.limit;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = zvhVar.data;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        x0(getSize() - 2);
        if (i5 == i2) {
            this.head = zvhVar.b();
            vyh.b(zvhVar);
        } else {
            zvhVar.pos = i5;
        }
        return (short) i6;
    }

    @Override // com.oplus.aiunit.vision.y22
    public boolean request(long byteCount) {
        return this.size >= byteCount;
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public byte[] s() {
        return V(getSize());
    }

    public boolean s0(long offset, @NotNull ByteString bytes, int bytesOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (offset < 0 || bytesOffset < 0 || byteCount < 0 || getSize() - offset < byteCount || bytes.size() - bytesOffset < byteCount) {
            return false;
        }
        for (int i = 0; i < byteCount; i++) {
            if (o0(i + offset) != bytes.getByte(bytesOffset + i)) {
                return false;
            }
        }
        return true;
    }

    @JvmName(name = "size")
    /* renamed from: size, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @Override // com.oplus.aiunit.vision.y22
    public void skip(long byteCount) throws EOFException {
        while (byteCount > 0) {
            zvh zvhVar = this.head;
            if (zvhVar == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(byteCount, zvhVar.limit - zvhVar.pos);
            long j = iMin;
            x0(getSize() - j);
            byteCount -= j;
            int i = zvhVar.pos + iMin;
            zvhVar.pos = i;
            if (i == zvhVar.limit) {
                this.head = zvhVar.b();
                vyh.b(zvhVar);
            }
        }
    }

    @JvmOverloads
    @NotNull
    public final a t0(@NotNull a unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return com.oplus.aiunit.vision.a.a(this, unsafeCursor);
    }

    @Override // com.oplus.aiunit.vision.ztj
    @NotNull
    public yhn timeout() {
        return yhn.NONE;
    }

    @NotNull
    public String toString() {
        return y0().toString();
    }

    public final void v() throws EOFException {
        skip(getSize());
    }

    @NotNull
    public String v0(long byteCount, @NotNull Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (byteCount < 0 || byteCount > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (this.size < byteCount) {
            throw new EOFException();
        }
        if (byteCount == 0) {
            return "";
        }
        zvh zvhVar = this.head;
        Intrinsics.checkNotNull(zvhVar);
        int i = zvhVar.pos;
        if (i + byteCount > zvhVar.limit) {
            return new String(V(byteCount), charset);
        }
        int i2 = (int) byteCount;
        String str = new String(zvhVar.data, i, i2, charset);
        int i3 = zvhVar.pos + i2;
        zvhVar.pos = i3;
        this.size -= byteCount;
        if (i3 == zvhVar.limit) {
            this.head = zvhVar.b();
            vyh.b(zvhVar);
        }
        return str;
    }

    public int w0() throws EOFException {
        int i;
        int i2;
        int i3;
        if (getSize() == 0) {
            throw new EOFException();
        }
        byte bO0 = o0(0L);
        if ((bO0 & ByteCompanionObject.MIN_VALUE) == 0) {
            i = bO0 & 127;
            i3 = 0;
            i2 = 1;
        } else if ((bO0 & 224) == 192) {
            i = bO0 & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bO0 & 240) == 224) {
            i = bO0 & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bO0 & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i = bO0 & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (getSize() < j) {
            throw new EOFException("size < " + i2 + ": " + getSize() + " (to read code point prefixed 0x" + e.k(bO0) + ')');
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bO02 = o0(j2);
            if ((bO02 & 192) != 128) {
                skip(j2);
                return 65533;
            }
            i = (i << 6) | (bO02 & 63);
        }
        skip(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((55296 > i || i >= 57344) && i >= i3) {
            return i;
        }
        return 65533;
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public String x(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return v0(this.size, charset);
    }

    public final void x0(long j) {
        this.size = j;
    }

    @NotNull
    public final ByteString y0() {
        if (getSize() <= 2147483647L) {
            return z0((int) getSize());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + getSize()).toString());
    }

    @NotNull
    public final ByteString z0(int byteCount) {
        if (byteCount == 0) {
            return ByteString.EMPTY;
        }
        e.b(getSize(), 0L, byteCount);
        zvh zvhVar = this.head;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < byteCount) {
            Intrinsics.checkNotNull(zvhVar);
            int i4 = zvhVar.limit;
            int i5 = zvhVar.pos;
            if (i4 == i5) {
                throw new AssertionError("s.limit == s.pos");
            }
            i2 += i4 - i5;
            i3++;
            zvhVar = zvhVar.next;
        }
        byte[][] bArr = new byte[i3][];
        int[] iArr = new int[i3 * 2];
        zvh zvhVar2 = this.head;
        int i6 = 0;
        while (i < byteCount) {
            Intrinsics.checkNotNull(zvhVar2);
            bArr[i6] = zvhVar2.data;
            i += zvhVar2.limit - zvhVar2.pos;
            iArr[i6] = Math.min(i, byteCount);
            iArr[i6 + i3] = zvhVar2.pos;
            zvhVar2.shared = true;
            i6++;
            zvhVar2 = zvhVar2.next;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/oplus/aiunit/vision/l22$b", "Ljava/io/InputStream;", "", StravaActivity.READ_SCOPE, "()I", "", "sink", TypedValues.CycleType.S_WAVE_OFFSET, "byteCount", "([BII)I", "available", "", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer$inputStream$1\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,641:1\n74#2:642\n86#2:643\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer$inputStream$1\n*L\n126#1:642\n136#1:643\n*E\n"})
    public static final class b extends InputStream implements AutoCloseable {
        public b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(l22.this.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            if (l22.this.getSize() > 0) {
                return l22.this.readByte() & 255;
            }
            return -1;
        }

        @NotNull
        public String toString() {
            return l22.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(@NotNull byte[] sink, int offset, int byteCount) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return l22.this.read(sink, offset, byteCount);
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(@NotNull ByteBuffer source) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        int i = iRemaining;
        while (i > 0) {
            zvh zvhVarA0 = A0(1);
            int iMin = Math.min(i, 8192 - zvhVarA0.limit);
            source.get(zvhVarA0.data, zvhVarA0.limit, iMin);
            i -= iMin;
            zvhVarA0.limit += iMin;
        }
        this.size += iRemaining;
        return iRemaining;
    }

    public int read(@NotNull byte[] sink, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        e.b(sink.length, offset, byteCount);
        zvh zvhVar = this.head;
        if (zvhVar == null) {
            return -1;
        }
        int iMin = Math.min(byteCount, zvhVar.limit - zvhVar.pos);
        byte[] bArr = zvhVar.data;
        int i = zvhVar.pos;
        ArraysKt.copyInto(bArr, sink, offset, i, i + iMin);
        zvhVar.pos += iMin;
        x0(getSize() - iMin);
        if (zvhVar.pos == zvhVar.limit) {
            this.head = zvhVar.b();
            vyh.b(zvhVar);
        }
        return iMin;
    }

    @Override // com.oplus.aiunit.vision.ypi
    public void write(@NotNull l22 source, long byteCount) {
        zvh zvhVar;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != this) {
            e.b(source.getSize(), 0L, byteCount);
            while (byteCount > 0) {
                zvh zvhVar2 = source.head;
                Intrinsics.checkNotNull(zvhVar2);
                int i = zvhVar2.limit;
                Intrinsics.checkNotNull(source.head);
                if (byteCount < i - r1.pos) {
                    zvh zvhVar3 = this.head;
                    if (zvhVar3 != null) {
                        Intrinsics.checkNotNull(zvhVar3);
                        zvhVar = zvhVar3.prev;
                    } else {
                        zvhVar = null;
                    }
                    if (zvhVar != null && zvhVar.owner) {
                        if ((zvhVar.limit + byteCount) - (zvhVar.shared ? 0 : zvhVar.pos) <= 8192) {
                            zvh zvhVar4 = source.head;
                            Intrinsics.checkNotNull(zvhVar4);
                            zvhVar4.g(zvhVar, (int) byteCount);
                            source.x0(source.getSize() - byteCount);
                            x0(getSize() + byteCount);
                            return;
                        }
                    }
                    zvh zvhVar5 = source.head;
                    Intrinsics.checkNotNull(zvhVar5);
                    source.head = zvhVar5.e((int) byteCount);
                }
                zvh zvhVar6 = source.head;
                Intrinsics.checkNotNull(zvhVar6);
                long j = zvhVar6.limit - zvhVar6.pos;
                source.head = zvhVar6.b();
                zvh zvhVar7 = this.head;
                if (zvhVar7 == null) {
                    this.head = zvhVar6;
                    zvhVar6.prev = zvhVar6;
                    zvhVar6.next = zvhVar6;
                } else {
                    Intrinsics.checkNotNull(zvhVar7);
                    zvh zvhVar8 = zvhVar7.prev;
                    Intrinsics.checkNotNull(zvhVar8);
                    zvhVar8.c(zvhVar6).a();
                }
                source.x0(source.getSize() - j);
                x0(getSize() + j);
                byteCount -= j;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // com.oplus.aiunit.vision.ztj
    public long read(@NotNull l22 sink, long byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (getSize() == 0) {
            return -1L;
        }
        if (byteCount > getSize()) {
            byteCount = getSize();
        }
        sink.write(this, byteCount);
        return byteCount;
    }
}
