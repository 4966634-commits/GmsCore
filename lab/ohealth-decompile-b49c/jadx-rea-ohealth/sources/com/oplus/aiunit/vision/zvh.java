package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.band.cities.CityBean;
import com.platform.account.webview.constant.Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\u0018B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0003J\u001d\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0016\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0016\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001f¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/zvh;", "", "<init>", "()V", "", "data", "", CityBean.POS, "limit", "", "shared", "owner", "([BIIZZ)V", "d", "()Lcom/oplus/aiunit/vision/zvh;", "f", "b", "segment", "c", "(Lcom/oplus/aiunit/vision/zvh;)Lcom/oplus/aiunit/vision/zvh;", "byteCount", "e", "(I)Lcom/oplus/aiunit/vision/zvh;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sink", "g", "(Lcom/oplus/aiunit/vision/zvh;I)V", "[B", "I", "Z", "Lcom/oplus/aiunit/vision/zvh;", Constants.JS_VIP_NEXT_BTN_PRESS, "prev", CmcdData.STREAMING_FORMAT_HLS, "okio"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Segment.kt\nokio/Segment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
/* loaded from: classes12.dex */
public final class zvh {

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final byte[] data;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    public int pos;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    public int limit;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    public boolean shared;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public boolean owner;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    @Nullable
    public zvh next;

    /* renamed from: g, reason: from kotlin metadata */
    @JvmField
    @Nullable
    public zvh prev;

    public zvh() {
        this.data = new byte[8192];
        this.owner = true;
        this.shared = false;
    }

    public final void a() {
        int i;
        zvh zvhVar = this.prev;
        if (zvhVar == this) {
            throw new IllegalStateException("cannot compact");
        }
        Intrinsics.checkNotNull(zvhVar);
        if (zvhVar.owner) {
            int i2 = this.limit - this.pos;
            zvh zvhVar2 = this.prev;
            Intrinsics.checkNotNull(zvhVar2);
            int i3 = 8192 - zvhVar2.limit;
            zvh zvhVar3 = this.prev;
            Intrinsics.checkNotNull(zvhVar3);
            if (zvhVar3.shared) {
                i = 0;
            } else {
                zvh zvhVar4 = this.prev;
                Intrinsics.checkNotNull(zvhVar4);
                i = zvhVar4.pos;
            }
            if (i2 > i3 + i) {
                return;
            }
            zvh zvhVar5 = this.prev;
            Intrinsics.checkNotNull(zvhVar5);
            g(zvhVar5, i2);
            b();
            vyh.b(this);
        }
    }

    @Nullable
    public final zvh b() {
        zvh zvhVar = this.next;
        if (zvhVar == this) {
            zvhVar = null;
        }
        zvh zvhVar2 = this.prev;
        Intrinsics.checkNotNull(zvhVar2);
        zvhVar2.next = this.next;
        zvh zvhVar3 = this.next;
        Intrinsics.checkNotNull(zvhVar3);
        zvhVar3.prev = this.prev;
        this.next = null;
        this.prev = null;
        return zvhVar;
    }

    @NotNull
    public final zvh c(@NotNull zvh segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.prev = this;
        segment.next = this.next;
        zvh zvhVar = this.next;
        Intrinsics.checkNotNull(zvhVar);
        zvhVar.prev = segment;
        this.next = segment;
        return segment;
    }

    @NotNull
    public final zvh d() {
        this.shared = true;
        return new zvh(this.data, this.pos, this.limit, true, false);
    }

    @NotNull
    public final zvh e(int byteCount) {
        zvh zvhVarC;
        if (byteCount <= 0 || byteCount > this.limit - this.pos) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (byteCount >= 1024) {
            zvhVarC = d();
        } else {
            zvhVarC = vyh.c();
            byte[] bArr = this.data;
            byte[] bArr2 = zvhVarC.data;
            int i = this.pos;
            ArraysKt.copyInto$default(bArr, bArr2, 0, i, i + byteCount, 2, (Object) null);
        }
        zvhVarC.limit = zvhVarC.pos + byteCount;
        this.pos += byteCount;
        zvh zvhVar = this.prev;
        Intrinsics.checkNotNull(zvhVar);
        zvhVar.c(zvhVarC);
        return zvhVarC;
    }

    @NotNull
    public final zvh f() {
        byte[] bArr = this.data;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        return new zvh(bArrCopyOf, this.pos, this.limit, false, true);
    }

    public final void g(@NotNull zvh sink, int byteCount) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.owner) {
            throw new IllegalStateException("only owner can write");
        }
        int i = sink.limit;
        if (i + byteCount > 8192) {
            if (sink.shared) {
                throw new IllegalArgumentException();
            }
            int i2 = sink.pos;
            if ((i + byteCount) - i2 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.data;
            ArraysKt.copyInto$default(bArr, bArr, 0, i2, i, 2, (Object) null);
            sink.limit -= sink.pos;
            sink.pos = 0;
        }
        byte[] bArr2 = this.data;
        byte[] bArr3 = sink.data;
        int i3 = sink.limit;
        int i4 = this.pos;
        ArraysKt.copyInto(bArr2, bArr3, i3, i4, i4 + byteCount);
        sink.limit += byteCount;
        this.pos += byteCount;
    }

    public zvh(@NotNull byte[] data, int i, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.pos = i;
        this.limit = i2;
        this.shared = z;
        this.owner = z2;
    }
}
