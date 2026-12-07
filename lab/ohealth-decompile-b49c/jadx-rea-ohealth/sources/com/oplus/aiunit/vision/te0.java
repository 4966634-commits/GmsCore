package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0002\u0007\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u001f\u0010\u0014\u001a\u00020\u00068\u0002@\u0002X\u0082\u000eø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u001f\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000eø\u0001\u0002ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/te0;", "", "<init>", "()V", "", "blob", "Lkotlin/UInt;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([B)I", "size", "", "c", "(I)V", "b", "()[B", "", "Lcom/oplus/aiunit/vision/te0$a;", "Ljava/util/List;", "blobs", "I", "picDataSize", "totalBlobBytes", "d", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimationBlobPool.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationBlobPool.kt\ncom/heytap/facekit/converter/context/pool/AnimationBlobPool\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,80:1\n1855#2,2:81\n*S KotlinDebug\n*F\n+ 1 AnimationBlobPool.kt\ncom/heytap/facekit/converter/context/pool/AnimationBlobPool\n*L\n68#1:81,2\n*E\n"})
/* loaded from: classes8.dex */
public final class te0 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<BlobRecord> blobs = new ArrayList();

    /* renamed from: b, reason: from kotlin metadata */
    public int picDataSize;

    /* renamed from: c, reason: from kotlin metadata */
    public int totalBlobBytes;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001a\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R \u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\r\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/te0$a;", "", "", "bytes", "Lkotlin/UInt;", TypedValues.CycleType.S_WAVE_OFFSET, "<init>", "([BILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "[B", "()[B", "b", "I", "getOffset-pVg5ArA", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.te0$a, reason: from toString */
    public static final /* data */ class BlobRecord {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final byte[] bytes;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int offset;

        public /* synthetic */ BlobRecord(byte[] bArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(bArr, i);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final byte[] getBytes() {
            return this.bytes;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BlobRecord)) {
                return false;
            }
            BlobRecord blobRecord = (BlobRecord) other;
            return Intrinsics.areEqual(this.bytes, blobRecord.bytes) && this.offset == blobRecord.offset;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.bytes) * 31) + UInt.m4996hashCodeimpl(this.offset);
        }

        @NotNull
        public String toString() {
            return "BlobRecord(bytes=" + Arrays.toString(this.bytes) + ", offset=" + UInt.m5030toStringimpl(this.offset) + ")";
        }

        public BlobRecord(byte[] bArr, int i) {
            this.bytes = bArr;
            this.offset = i;
        }
    }

    public final int a(@NotNull byte[] blob) {
        Intrinsics.checkNotNullParameter(blob, "blob");
        if (blob.length == 0) {
            return -1;
        }
        int iM4984constructorimpl = UInt.m4984constructorimpl(this.picDataSize + this.totalBlobBytes);
        this.blobs.add(new BlobRecord(blob, iM4984constructorimpl, null));
        this.totalBlobBytes = UInt.m4984constructorimpl(this.totalBlobBytes + UInt.m4984constructorimpl(blob.length));
        return iM4984constructorimpl;
    }

    @NotNull
    public final byte[] b() {
        alb albVar = new alb(null, 1, null);
        Iterator<T> it = this.blobs.iterator();
        while (it.hasNext()) {
            albVar.d(((BlobRecord) it.next()).getBytes());
        }
        return albVar.b();
    }

    public final void c(int size) {
        if (!this.blobs.isEmpty()) {
            throw new IllegalStateException("AnimationBlobPool.setPicDataSize 必须在任何 append() 之前调用");
        }
        this.picDataSize = size;
    }
}
