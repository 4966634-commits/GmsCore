package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0005J)\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0005R\u0016\u0010\u0014\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0019\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/ckb;", "", "", "initialCapacity", "<init>", "(I)V", "value", "", "d", "", "data", TypedValues.CycleType.S_WAVE_OFFSET, Name.LENGTH, "e", "([BII)V", "c", "()[B", "additional", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "[B", "buffer", "b", "I", DBDataCollection.COUNT, "()I", "size", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class ckb {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public byte[] buffer;

    /* renamed from: b, reason: from kotlin metadata */
    public int count;

    public ckb(int i) {
        this.buffer = new byte[i];
    }

    public static /* synthetic */ void f(ckb ckbVar, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        ckbVar.e(bArr, i, i2);
    }

    public final void a(int additional) {
        int i = this.count + additional;
        byte[] bArr = this.buffer;
        if (i <= bArr.length) {
            return;
        }
        byte[] bArrCopyOf = Arrays.copyOf(this.buffer, Math.max(bArr.length * 2, i));
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
        this.buffer = bArrCopyOf;
    }

    /* renamed from: b, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final byte[] c() {
        byte[] bArrCopyOf = Arrays.copyOf(this.buffer, this.count);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, newSize)");
        return bArrCopyOf;
    }

    public final void d(int value) {
        a(1);
        byte[] bArr = this.buffer;
        int i = this.count;
        this.count = i + 1;
        bArr[i] = (byte) value;
    }

    public final void e(@NotNull byte[] data, int offset, int length) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (offset >= 0 && length >= 0 && offset + length <= data.length) {
            if (length == 0) {
                return;
            }
            a(length);
            ArraysKt.copyInto(data, this.buffer, this.count, offset, offset + length);
            this.count += length;
            return;
        }
        throw new IllegalArgumentException(("Invalid range: offset=" + offset + ", length=" + length + ", data.size=" + data.length).toString());
    }

    public /* synthetic */ ckb(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 256 : i);
    }
}
