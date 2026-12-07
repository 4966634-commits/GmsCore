package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.dataShare.StravaActivity;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0012R\u0014\u0010\u0002\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/oplus/aiunit/vision/bl8;", "Lcom/oplus/aiunit/vision/ztj;", "source", "<init>", "(Lcom/oplus/aiunit/vision/ztj;)V", "Lcom/oplus/aiunit/vision/l22;", "sink", "", "byteCount", StravaActivity.READ_SCOPE, "(Lcom/oplus/aiunit/vision/l22;J)J", "Lcom/oplus/aiunit/vision/yhn;", "timeout", "()Lcom/oplus/aiunit/vision/yhn;", "", "close", "()V", "v", "B", "buffer", TypedValues.CycleType.S_WAVE_OFFSET, "C", "(Lcom/oplus/aiunit/vision/l22;JJ)V", "", "name", "", "expected", "actual", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;II)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "section", "Lcom/oplus/aiunit/vision/bmf;", "j", "Lcom/oplus/aiunit/vision/bmf;", "Ljava/util/zip/Inflater;", "k", "Ljava/util/zip/Inflater;", "inflater", "Lcom/oplus/aiunit/vision/j6a;", CmcdData.STREAM_TYPE_LIVE, "Lcom/oplus/aiunit/vision/j6a;", "inflaterSource", "Ljava/util/zip/CRC32;", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/zip/CRC32;", "crc", "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGzipSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 4 GzipSource.kt\nokio/-GzipSourceExtensions\n+ 5 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,220:1\n1#2:221\n62#3:222\n62#3:224\n62#3:226\n62#3:227\n62#3:228\n62#3:230\n62#3:232\n202#4:223\n202#4:225\n202#4:229\n202#4:231\n89#5:233\n*S KotlinDebug\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n*L\n105#1:222\n107#1:224\n119#1:226\n120#1:227\n122#1:228\n133#1:230\n144#1:232\n106#1:223\n117#1:225\n130#1:229\n141#1:231\n187#1:233\n*E\n"})
/* loaded from: classes12.dex */
public final class bl8 implements ztj {

    /* renamed from: i, reason: from kotlin metadata */
    public byte section;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final buffer source;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Inflater inflater;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final j6a inflaterSource;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final CRC32 crc;

    public bl8(@NotNull ztj source) {
        Intrinsics.checkNotNullParameter(source, "source");
        buffer bmfVar = new buffer(source);
        this.source = bmfVar;
        Inflater inflater = new Inflater(true);
        this.inflater = inflater;
        this.inflaterSource = new j6a((y22) bmfVar, inflater);
        this.crc = new CRC32();
    }

    public final void B() throws IOException {
        h("CRC", this.source.h0(), (int) this.crc.getValue());
        h("ISIZE", this.source.h0(), (int) this.inflater.getBytesWritten());
    }

    public final void C(l22 buffer, long offset, long byteCount) {
        zvh zvhVar = buffer.head;
        Intrinsics.checkNotNull(zvhVar);
        while (true) {
            int i = zvhVar.limit;
            int i2 = zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String;
            if (offset < i - i2) {
                break;
            }
            offset -= i - i2;
            zvhVar = zvhVar.com.platform.account.webview.constant.Constants.JS_VIP_NEXT_BTN_PRESS java.lang.String;
            Intrinsics.checkNotNull(zvhVar);
        }
        while (byteCount > 0) {
            int iMin = (int) Math.min(zvhVar.limit - r6, byteCount);
            this.crc.update(zvhVar.data, (int) (zvhVar.com.heytap.health.band.cities.CityBean.POS java.lang.String + offset), iMin);
            byteCount -= iMin;
            zvhVar = zvhVar.com.platform.account.webview.constant.Constants.JS_VIP_NEXT_BTN_PRESS java.lang.String;
            Intrinsics.checkNotNull(zvhVar);
            offset = 0;
        }
    }

    @Override // com.oplus.aiunit.vision.ztj, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.inflaterSource.close();
    }

    public final void h(String name, int expected, int actual) throws IOException {
        if (actual == expected) {
            return;
        }
        String str = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{name, Integer.valueOf(actual), Integer.valueOf(expected)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
        throw new IOException(str);
    }

    @Override // com.oplus.aiunit.vision.ztj
    public long read(@NotNull l22 sink, long byteCount) throws DataFormatException, IOException {
        bl8 bl8Var;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (byteCount == 0) {
            return 0L;
        }
        if (this.section == 0) {
            v();
            this.section = (byte) 1;
        }
        if (this.section == 1) {
            long size = sink.getSize();
            long j = this.inflaterSource.read(sink, byteCount);
            if (j != -1) {
                C(sink, size, j);
                return j;
            }
            bl8Var = this;
            bl8Var.section = (byte) 2;
        } else {
            bl8Var = this;
        }
        if (bl8Var.section == 2) {
            bl8Var.B();
            bl8Var.section = (byte) 3;
            if (!bl8Var.source.c0()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // com.oplus.aiunit.vision.ztj
    @NotNull
    /* renamed from: timeout */
    public yhn getI() {
        return this.source.getI();
    }

    public final void v() throws IOException {
        this.source.a0(10L);
        byte bO0 = this.source.bufferField.o0(3L);
        boolean z = ((bO0 >> 1) & 1) == 1;
        if (z) {
            C(this.source.bufferField, 0L, 10L);
        }
        h("ID1ID2", 8075, this.source.readShort());
        this.source.skip(8L);
        if (((bO0 >> 2) & 1) == 1) {
            this.source.a0(2L);
            if (z) {
                C(this.source.bufferField, 0L, 2L);
            }
            long jM = this.source.bufferField.m() & UShort.MAX_VALUE;
            this.source.a0(jM);
            if (z) {
                C(this.source.bufferField, 0L, jM);
            }
            this.source.skip(jM);
        }
        if (((bO0 >> 3) & 1) == 1) {
            long jH = this.source.h((byte) 0);
            if (jH == -1) {
                throw new EOFException();
            }
            if (z) {
                C(this.source.bufferField, 0L, jH + 1);
            }
            this.source.skip(jH + 1);
        }
        if (((bO0 >> 4) & 1) == 1) {
            long jH2 = this.source.h((byte) 0);
            if (jH2 == -1) {
                throw new EOFException();
            }
            if (z) {
                C(this.source.bufferField, 0L, jH2 + 1);
            }
            this.source.skip(jH2 + 1);
        }
        if (z) {
            h("FHCRC", this.source.m(), (short) this.crc.getValue());
            this.crc.reset();
        }
    }
}
