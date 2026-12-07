package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.Typography;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\n\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020#H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010\f\u001a\u00020 2\u0006\u0010\t\u001a\u00020*H\u0016¢\u0006\u0004\b\f\u0010+J\u001f\u0010,\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\t\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u0002012\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u0002012\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u000201H\u0016¢\u0006\u0004\b:\u00103J\u0017\u0010<\u001a\u0002012\u0006\u0010;\u001a\u00020\nH\u0016¢\u0006\u0004\b<\u00105J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020=H\u0016¢\u0006\u0004\b@\u0010?J\u000f\u0010A\u001a\u00020 H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020 H\u0016¢\u0006\u0004\bC\u0010BJ\u000f\u0010D\u001a\u00020\nH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\nH\u0016¢\u0006\u0004\bF\u0010EJ\u000f\u0010G\u001a\u00020\nH\u0016¢\u0006\u0004\bG\u0010EJ\u000f\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bH\u0010EJ\u0017\u0010I\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bI\u0010\u0013J\u0017\u0010J\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0016H\u0016¢\u0006\u0004\bJ\u0010KJ'\u0010N\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00162\u0006\u0010L\u001a\u00020\n2\u0006\u0010M\u001a\u00020\nH\u0016¢\u0006\u0004\bN\u0010OJ\u0017\u0010Q\u001a\u00020\n2\u0006\u0010P\u001a\u00020\u0019H\u0016¢\u0006\u0004\bQ\u0010RJ\u001f\u0010S\u001a\u00020\n2\u0006\u0010P\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\n2\u0006\u0010U\u001a\u00020\u0019H\u0016¢\u0006\u0004\bV\u0010RJ\u001f\u0010W\u001a\u00020\n2\u0006\u0010U\u001a\u00020\u00192\u0006\u0010L\u001a\u00020\nH\u0016¢\u0006\u0004\bW\u0010TJ\u001f\u0010Y\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\n2\u0006\u0010P\u001a\u00020\u0019H\u0016¢\u0006\u0004\bY\u0010ZJ/\u0010\\\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\n2\u0006\u0010P\u001a\u00020\u00192\u0006\u0010[\u001a\u00020 2\u0006\u0010\u000b\u001a\u00020 H\u0016¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\u0001H\u0016¢\u0006\u0004\b^\u0010_J\u000f\u0010a\u001a\u00020`H\u0016¢\u0006\u0004\ba\u0010bJ\u000f\u0010c\u001a\u00020\u000eH\u0016¢\u0006\u0004\bc\u0010\u0010J\u000f\u0010d\u001a\u00020\u0011H\u0016¢\u0006\u0004\bd\u0010eJ\u000f\u0010g\u001a\u00020fH\u0016¢\u0006\u0004\bg\u0010hJ\u000f\u0010i\u001a\u000201H\u0016¢\u0006\u0004\bi\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bV\u0010jR\u0014\u0010l\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bY\u0010kR\u0016\u0010o\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001b\u0010r\u001a\u00020\u00068Ö\u0002X\u0096\u0004¢\u0006\f\u0012\u0004\bq\u0010e\u001a\u0004\bp\u0010\b¨\u0006s"}, d2 = {"Lcom/oplus/aiunit/vision/bmf;", "Lcom/oplus/aiunit/vision/y22;", "Lcom/oplus/aiunit/vision/ztj;", "source", "<init>", "(Lcom/oplus/aiunit/vision/ztj;)V", "Lcom/oplus/aiunit/vision/l22;", "b", "()Lcom/oplus/aiunit/vision/l22;", "sink", "", "byteCount", StravaActivity.READ_SCOPE, "(Lcom/oplus/aiunit/vision/l22;J)J", "", "c0", "()Z", "", "a0", "(J)V", "request", "(J)Z", "", "readByte", "()B", "Lokio/ByteString;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Lokio/ByteString;", "r", "(J)Lokio/ByteString;", "Lcom/oplus/aiunit/vision/opd;", "options", "", "Q", "(Lcom/oplus/aiunit/vision/opd;)I", "", CmcdData.STREAMING_FORMAT_SS, "()[B", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(J)[B", "readFully", "([B)V", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;)I", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/l22;J)V", "Lcom/oplus/aiunit/vision/ypi;", "X", "(Lcom/oplus/aiunit/vision/ypi;)J", "", "D", "()Ljava/lang/String;", "q", "(J)Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", "x", "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "U", "limit", "N", "", "readShort", "()S", CmcdData.OBJECT_TYPE_MANIFEST, "readInt", "()I", "h0", "readLong", "()J", "n", "d0", "G", "skip", CmcdData.STREAMING_FORMAT_HLS, "(B)J", "fromIndex", "toIndex", "v", "(BJJ)J", "bytes", "g", "(Lokio/ByteString;)J", "B", "(Lokio/ByteString;J)J", "targetBytes", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "C", TypedValues.CycleType.S_WAVE_OFFSET, "j", "(JLokio/ByteString;)Z", "bytesOffset", "S", "(JLokio/ByteString;II)Z", "peek", "()Lcom/oplus/aiunit/vision/y22;", "Ljava/io/InputStream;", "j0", "()Ljava/io/InputStream;", "isOpen", "close", "()V", "Lcom/oplus/aiunit/vision/yhn;", "timeout", "()Lcom/oplus/aiunit/vision/yhn;", "toString", "Lcom/oplus/aiunit/vision/ztj;", "Lcom/oplus/aiunit/vision/l22;", "bufferField", "k", "Z", "closed", "getBuffer", "getBuffer$annotations", "buffer", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealBufferedSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 2 RealBufferedSource.kt\nokio/internal/-RealBufferedSource\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,185:1\n62#1:191\n62#1:201\n62#1:208\n62#1:214\n62#1:216\n62#1:220\n62#1:225\n62#1:240\n62#1:244\n62#1:251\n62#1:264\n62#1:272\n62#1:273\n62#1:274\n62#1:280\n62#1:288\n62#1:301\n62#1:305\n62#1:306\n62#1:307\n62#1:308\n62#1:313\n62#1:325\n62#1:341\n62#1:351\n62#1:354\n62#1:357\n62#1:360\n62#1:363\n62#1:366\n62#1:372\n62#1:389\n62#1:409\n62#1:424\n62#1:441\n62#1:454\n62#1:475\n62#1:482\n38#2:186\n39#2,3:188\n42#2,6:192\n51#2:198\n52#2:200\n56#2,2:202\n60#2:204\n61#2,2:206\n63#2,3:209\n69#2,2:212\n74#2:215\n75#2:217\n79#2,2:218\n84#2:221\n86#2,2:223\n88#2,13:226\n107#2:239\n108#2:241\n112#2,2:242\n117#2,6:245\n123#2,9:252\n134#2,3:261\n137#2,5:265\n142#2:271\n146#2,5:275\n151#2,5:281\n158#2,2:286\n160#2,11:289\n174#2:300\n175#2:302\n179#2,2:303\n184#2,4:309\n188#2,6:314\n198#2:320\n199#2,3:322\n202#2,8:326\n210#2,3:335\n217#2,3:338\n220#2,7:342\n230#2,2:349\n235#2,2:352\n240#2,2:355\n245#2,2:358\n250#2,2:361\n255#2,2:364\n260#2,5:367\n265#2,11:373\n279#2,5:384\n284#2,14:390\n301#2,2:404\n303#2,2:407\n305#2,7:410\n314#2,2:417\n316#2,4:420\n320#2,11:425\n334#2,2:436\n337#2,2:439\n339#2,7:442\n350#2,2:449\n353#2,2:452\n355#2,7:455\n371#2:462\n373#2,11:464\n385#2:476\n389#2:477\n393#2,4:478\n397#2:483\n399#2:484\n401#2:485\n1#3:187\n1#3:199\n1#3:205\n1#3:222\n1#3:321\n1#3:406\n1#3:419\n1#3:438\n1#3:451\n1#3:463\n89#4:270\n89#4:334\n*S KotlinDebug\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource\n*L\n66#1:191\n67#1:201\n69#1:208\n70#1:214\n71#1:216\n72#1:220\n73#1:225\n74#1:240\n75#1:244\n77#1:251\n79#1:264\n82#1:272\n83#1:273\n87#1:274\n90#1:280\n91#1:288\n92#1:301\n93#1:305\n96#1:306\n97#1:307\n102#1:308\n105#1:313\n107#1:325\n108#1:341\n109#1:351\n110#1:354\n111#1:357\n112#1:360\n113#1:363\n114#1:366\n115#1:372\n116#1:389\n117#1:409\n121#1:424\n124#1:441\n127#1:454\n141#1:475\n181#1:482\n66#1:186\n66#1:188,3\n66#1:192,6\n67#1:198\n67#1:200\n68#1:202,2\n69#1:204\n69#1:206,2\n69#1:209,3\n70#1:212,2\n71#1:215\n71#1:217\n72#1:218,2\n73#1:221\n73#1:223,2\n73#1:226,13\n74#1:239\n74#1:241\n75#1:242,2\n77#1:245,6\n77#1:252,9\n79#1:261,3\n79#1:265,5\n79#1:271\n90#1:275,5\n90#1:281,5\n91#1:286,2\n91#1:289,11\n92#1:300\n92#1:302\n93#1:303,2\n105#1:309,4\n105#1:314,6\n107#1:320\n107#1:322,3\n107#1:326,8\n107#1:335,3\n108#1:338,3\n108#1:342,7\n109#1:349,2\n110#1:352,2\n111#1:355,2\n112#1:358,2\n113#1:361,2\n114#1:364,2\n115#1:367,5\n115#1:373,11\n116#1:384,5\n116#1:390,14\n117#1:404,2\n117#1:407,2\n117#1:410,7\n121#1:417,2\n121#1:420,4\n121#1:425,11\n124#1:436,2\n124#1:439,2\n124#1:442,7\n127#1:449,2\n127#1:452,2\n127#1:455,7\n141#1:462\n141#1:464,11\n141#1:476\n143#1:477\n181#1:478,4\n181#1:483\n182#1:484\n183#1:485\n66#1:187\n67#1:199\n69#1:205\n73#1:222\n107#1:321\n117#1:406\n121#1:419\n124#1:438\n127#1:451\n141#1:463\n79#1:270\n107#1:334\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.bmf, reason: from toString */
/* loaded from: classes12.dex */
public final class buffer implements y22 {

    /* renamed from: i, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final ztj source;

    /* renamed from: j, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final l22 bufferField;

    /* renamed from: k, reason: from kotlin metadata */
    @JvmField
    public boolean closed;

    public buffer(@NotNull ztj source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.source = source;
        this.bufferField = new l22();
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public ByteString A() throws IOException {
        this.bufferField.R(this.source);
        return this.bufferField.A();
    }

    public long B(@NotNull ByteString bytes, long fromIndex) throws IOException {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jQ0 = this.bufferField.q0(bytes, fromIndex);
            if (jQ0 != -1) {
                return jQ0;
            }
            long size = this.bufferField.getSize();
            if (this.source.read(this.bufferField, 8192L) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, (size - bytes.size()) + 1);
        }
    }

    public long C(@NotNull ByteString targetBytes, long fromIndex) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jR0 = this.bufferField.r0(targetBytes, fromIndex);
            if (jR0 != -1) {
                return jR0;
            }
            long size = this.bufferField.getSize();
            if (this.source.read(this.bufferField, 8192L) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, size);
        }
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public String D() throws IOException {
        this.bufferField.R(this.source);
        return this.bufferField.D();
    }

    @Override // com.oplus.aiunit.vision.y22
    public long G() {
        byte bO0;
        a0(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!request(i2)) {
                break;
            }
            bO0 = this.bufferField.o0(i);
            if ((bO0 < 48 || bO0 > 57) && ((bO0 < 97 || bO0 > 102) && (bO0 < 65 || bO0 > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected leading [0-9a-fA-F] character but was 0x");
            String string = Integer.toString(bO0, CharsKt.checkRadix(CharsKt.checkRadix(16)));
            Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return this.bufferField.G();
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public String N(long limit) throws EOFException {
        if (limit < 0) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long j = limit == Long.MAX_VALUE ? Long.MAX_VALUE : limit + 1;
        long jV = v((byte) 10, 0L, j);
        if (jV != -1) {
            return com.oplus.aiunit.vision.a.d(this.bufferField, jV);
        }
        if (j < Long.MAX_VALUE && request(j) && this.bufferField.o0(j - 1) == 13 && request(j + 1) && this.bufferField.o0(j) == 10) {
            return com.oplus.aiunit.vision.a.d(this.bufferField, j);
        }
        l22 l22Var = new l22();
        l22 l22Var2 = this.bufferField;
        l22Var2.l0(l22Var, 0L, Math.min(32, l22Var2.getSize()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.bufferField.getSize(), limit) + " content=" + l22Var.A().hex() + Typography.ellipsis);
    }

    @Override // com.oplus.aiunit.vision.y22
    public int Q(@NotNull opd options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        do {
            int iE = com.oplus.aiunit.vision.a.e(this.bufferField, options, true);
            if (iE != -2) {
                if (iE == -1) {
                    return -1;
                }
                this.bufferField.skip(options.getByteStrings()[iE].size());
                return iE;
            }
        } while (this.source.read(this.bufferField, 8192L) != -1);
        return -1;
    }

    public boolean S(long offset, @NotNull ByteString bytes, int bytesOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (offset < 0 || bytesOffset < 0 || byteCount < 0 || bytes.size() - bytesOffset < byteCount) {
            return false;
        }
        for (int i = 0; i < byteCount; i++) {
            long j = i + offset;
            if (!request(1 + j) || this.bufferField.o0(j) != bytes.getByte(bytesOffset + i)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public String U() {
        return N(Long.MAX_VALUE);
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public byte[] V(long byteCount) {
        a0(byteCount);
        return this.bufferField.V(byteCount);
    }

    @Override // com.oplus.aiunit.vision.y22
    public long X(@NotNull ypi sink) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j = 0;
        while (this.source.read(this.bufferField, 8192L) != -1) {
            long jF0 = this.bufferField.f0();
            if (jF0 > 0) {
                j += jF0;
                sink.write(this.bufferField, jF0);
            }
        }
        if (this.bufferField.getSize() <= 0) {
            return j;
        }
        long size = j + this.bufferField.getSize();
        l22 l22Var = this.bufferField;
        sink.write(l22Var, l22Var.getSize());
        return size;
    }

    @Override // com.oplus.aiunit.vision.y22
    public void a0(long byteCount) {
        if (!request(byteCount)) {
            throw new EOFException();
        }
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    /* renamed from: b, reason: from getter */
    public l22 getBufferField() {
        return this.bufferField;
    }

    @Override // com.oplus.aiunit.vision.y22
    public boolean c0() {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        return this.bufferField.c0() && this.source.read(this.bufferField, 8192L) == -1;
    }

    @Override // com.oplus.aiunit.vision.ztj, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        this.bufferField.v();
    }

    @Override // com.oplus.aiunit.vision.y22
    public long d0() {
        byte bO0;
        a0(1L);
        long j = 0;
        while (true) {
            long j2 = j + 1;
            if (!request(j2)) {
                break;
            }
            bO0 = this.bufferField.o0(j);
            if ((bO0 < 48 || bO0 > 57) && !(j == 0 && bO0 == 45)) {
                break;
            }
            j = j2;
        }
        if (j == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected a digit or '-' but was 0x");
            String string = Integer.toString(bO0, CharsKt.checkRadix(CharsKt.checkRadix(16)));
            Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
            sb.append(string);
            throw new NumberFormatException(sb.toString());
        }
        return this.bufferField.d0();
    }

    @Override // com.oplus.aiunit.vision.y22
    public long g(@NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return B(bytes, 0L);
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public l22 getBuffer() {
        return this.bufferField;
    }

    public long h(byte b) {
        return v(b, 0L, Long.MAX_VALUE);
    }

    @Override // com.oplus.aiunit.vision.y22
    public int h0() {
        a0(4L);
        return this.bufferField.h0();
    }

    @Override // com.oplus.aiunit.vision.y22
    public long i(@NotNull ByteString targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return C(targetBytes, 0L);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.closed;
    }

    @Override // com.oplus.aiunit.vision.y22
    public boolean j(long offset, @NotNull ByteString bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return S(offset, bytes, 0, bytes.size());
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public InputStream j0() {
        return new a();
    }

    @Override // com.oplus.aiunit.vision.y22
    public void l(@NotNull l22 sink, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            a0(byteCount);
            this.bufferField.l(sink, byteCount);
        } catch (EOFException e) {
            sink.R(this.bufferField);
            throw e;
        }
    }

    @Override // com.oplus.aiunit.vision.y22
    public short m() {
        a0(2L);
        return this.bufferField.m();
    }

    @Override // com.oplus.aiunit.vision.y22
    public long n() {
        a0(8L);
        return this.bufferField.n();
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public y22 peek() {
        return xed.d(new fbe(this));
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public String q(long byteCount) {
        a0(byteCount);
        return this.bufferField.q(byteCount);
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public ByteString r(long byteCount) {
        a0(byteCount);
        return this.bufferField.r(byteCount);
    }

    @Override // com.oplus.aiunit.vision.ztj
    public long read(@NotNull l22 sink, long byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (this.bufferField.getSize() == 0 && this.source.read(this.bufferField, 8192L) == -1) {
            return -1L;
        }
        return this.bufferField.read(sink, Math.min(byteCount, this.bufferField.getSize()));
    }

    @Override // com.oplus.aiunit.vision.y22
    public byte readByte() {
        a0(1L);
        return this.bufferField.readByte();
    }

    @Override // com.oplus.aiunit.vision.y22
    public void readFully(@NotNull byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            a0(sink.length);
            this.bufferField.readFully(sink);
        } catch (EOFException e) {
            int i = 0;
            while (this.bufferField.getSize() > 0) {
                l22 l22Var = this.bufferField;
                int i2 = l22Var.read(sink, i, (int) l22Var.getSize());
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
            throw e;
        }
    }

    @Override // com.oplus.aiunit.vision.y22
    public int readInt() {
        a0(4L);
        return this.bufferField.readInt();
    }

    @Override // com.oplus.aiunit.vision.y22
    public long readLong() {
        a0(8L);
        return this.bufferField.readLong();
    }

    @Override // com.oplus.aiunit.vision.y22
    public short readShort() {
        a0(2L);
        return this.bufferField.readShort();
    }

    @Override // com.oplus.aiunit.vision.y22
    public boolean request(long byteCount) {
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (this.bufferField.getSize() < byteCount) {
            if (this.source.read(this.bufferField, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public byte[] s() throws IOException {
        this.bufferField.R(this.source);
        return this.bufferField.s();
    }

    @Override // com.oplus.aiunit.vision.y22
    public void skip(long byteCount) {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        while (byteCount > 0) {
            if (this.bufferField.getSize() == 0 && this.source.read(this.bufferField, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(byteCount, this.bufferField.getSize());
            this.bufferField.skip(jMin);
            byteCount -= jMin;
        }
    }

    @Override // com.oplus.aiunit.vision.ztj
    @NotNull
    /* renamed from: timeout */
    public yhn getI() {
        return this.source.getI();
    }

    @NotNull
    public String toString() {
        return "buffer(" + this.source + ')';
    }

    public long v(byte b, long fromIndex, long toIndex) {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        if (0 > fromIndex || fromIndex > toIndex) {
            throw new IllegalArgumentException(("fromIndex=" + fromIndex + " toIndex=" + toIndex).toString());
        }
        long jMax = fromIndex;
        while (jMax < toIndex) {
            byte b2 = b;
            long j = toIndex;
            long jP0 = this.bufferField.p0(b2, jMax, j);
            if (jP0 != -1) {
                return jP0;
            }
            long size = this.bufferField.getSize();
            if (size >= j || this.source.read(this.bufferField, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b = b2;
            toIndex = j;
        }
        return -1L;
    }

    @Override // com.oplus.aiunit.vision.y22
    @NotNull
    public String x(@NotNull Charset charset) throws IOException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        this.bufferField.R(this.source);
        return this.bufferField.x(charset);
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"com/oplus/aiunit/vision/bmf$a", "Ljava/io/InputStream;", "", StravaActivity.READ_SCOPE, "()I", "", "data", TypedValues.CycleType.S_WAVE_OFFSET, "byteCount", "([BII)I", "available", "", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRealBufferedSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource$inputStream$1\n+ 2 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,185:1\n62#2:186\n62#2:187\n62#2:188\n62#2:190\n62#2:191\n62#2:192\n62#2:193\n74#3:189\n86#3:194\n*S KotlinDebug\n*F\n+ 1 RealBufferedSource.kt\nokio/RealBufferedSource$inputStream$1\n*L\n149#1:186\n150#1:187\n153#1:188\n160#1:190\n161#1:191\n165#1:192\n170#1:193\n153#1:189\n170#1:194\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.bmf$a */
    public static final class a extends InputStream implements AutoCloseable {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            buffer bufferVar = buffer.this;
            if (bufferVar.closed) {
                throw new IOException("closed");
            }
            return (int) Math.min(bufferVar.bufferField.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            buffer.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            buffer bufferVar = buffer.this;
            if (bufferVar.closed) {
                throw new IOException("closed");
            }
            if (bufferVar.bufferField.getSize() == 0) {
                buffer bufferVar2 = buffer.this;
                if (bufferVar2.source.read(bufferVar2.bufferField, 8192L) == -1) {
                    return -1;
                }
            }
            return buffer.this.bufferField.readByte() & 255;
        }

        @NotNull
        public String toString() {
            return buffer.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(@NotNull byte[] data, int offset, int byteCount) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            if (!buffer.this.closed) {
                e.b(data.length, offset, byteCount);
                if (buffer.this.bufferField.getSize() == 0) {
                    buffer bufferVar = buffer.this;
                    if (bufferVar.source.read(bufferVar.bufferField, 8192L) == -1) {
                        return -1;
                    }
                }
                return buffer.this.bufferField.read(data, offset, byteCount);
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(@NotNull ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.bufferField.getSize() == 0 && this.source.read(this.bufferField, 8192L) == -1) {
            return -1;
        }
        return this.bufferField.read(sink);
    }
}
