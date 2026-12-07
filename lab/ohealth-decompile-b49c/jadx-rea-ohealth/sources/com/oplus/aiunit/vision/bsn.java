package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\tJ\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0015\u0010\u0003J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0003¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/bsn;", "", "<init>", "()V", "", CmcdData.STREAMING_FORMAT_HLS, "", "day", "g", "(I)V", "d", "c", "f", "Ljava/time/LocalDate;", "date", "e", "(Ljava/time/LocalDate;)V", "", TtmlNode.TEXT_EMPHASIS_MARK_OPEN, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class bsn {
    public final void a() {
        pqc.a().a("moduleid", 5).b();
    }

    public final void b() {
        pqc.a().a("moduleid", 6).b();
    }

    public final void c(int day) {
        pqc.a().a("moduleid", 2).a("position1", 1).b();
    }

    public final void d() {
        pqc.a().a("moduleid", 2).a("position1", 2).b();
    }

    public final void e(@NotNull LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        pqc.a().a("moduleid", 3).a("position1", 1).b();
    }

    public final void f() {
        pqc.a().a("moduleid", 3).a("position1", 2).b();
    }

    public final void g(int day) {
        pqc.a().a("moduleid", 1).a("position1", 1).b();
    }

    public final void h() {
        pqc.a().a("moduleid", 1).a("position1", 2).b();
    }

    public final void i(boolean open) {
        pqc.a().a("moduleid", 4).a("position1", 1).a("switch", Integer.valueOf(!open ? 1 : 0)).b();
    }
}
