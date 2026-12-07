package com.oplus.aiunit.vision;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\nJ\r\u0010\u0017\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001c\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/alb;", "", "Lcom/oplus/aiunit/vision/ckb;", "output", "<init>", "(Lcom/oplus/aiunit/vision/ckb;)V", "", "value", "", "c", "(I)V", CmcdData.STREAMING_FORMAT_HLS, "f", "", "data", "d", "([B)V", TypedValues.CycleType.S_WAVE_OFFSET, Name.LENGTH, "e", "([BII)V", DBDataCollection.COUNT, "g", "b", "()[B", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/ckb;", "()I", "size", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMcuWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 McuWriter.kt\ncom/heytap/facekit/packageBin/io/McuWriter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
/* loaded from: classes8.dex */
public final class alb {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ckb output;

    public alb(@NotNull ckb output) {
        Intrinsics.checkNotNullParameter(output, "output");
        this.output = output;
    }

    public final int a() {
        return this.output.getCount();
    }

    @NotNull
    public final byte[] b() {
        return this.output.c();
    }

    public final void c(int value) {
        this.output.d(value & 255);
    }

    public final void d(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ckb.f(this.output, data, 0, 0, 6, null);
    }

    public final void e(@NotNull byte[] data, int offset, int length) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.output.e(data, offset, length);
    }

    public final void f(int value) {
        this.output.d(value & 255);
        this.output.d((value >> 8) & 255);
        this.output.d((value >> 16) & 255);
        this.output.d((value >>> 24) & 255);
    }

    public final void g(int count) {
        for (int i = 0; i < count; i++) {
            this.output.d(0);
        }
    }

    public final void h(int value) {
        this.output.d(value & 255);
        this.output.d((value >> 8) & 255);
    }

    public /* synthetic */ alb(ckb ckbVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ckb(0, 1, null) : ckbVar);
    }
}
