package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\r\u0010\nJ!\u0010\u0010\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/oplus/aiunit/vision/f2k;", "Lcom/oplus/aiunit/vision/e2k;", "Lcom/oplus/aiunit/vision/e3k;", "surfaceCoordinator", "<init>", "(Lcom/oplus/aiunit/vision/e3k;)V", "Lcom/oplus/aiunit/vision/o3p;", "data", "", "c", "(Lcom/oplus/aiunit/vision/o3p;)V", "d", "()V", "f", "", "recordId", "g", "(Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;)V", "e", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/e3k;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class f2k implements e2k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final e3k surfaceCoordinator;

    public f2k(@NotNull e3k surfaceCoordinator) {
        Intrinsics.checkNotNullParameter(surfaceCoordinator, "surfaceCoordinator");
        this.surfaceCoordinator = surfaceCoordinator;
    }

    @Override // com.oplus.aiunit.vision.e2k
    public void a() {
        this.surfaceCoordinator.g();
    }

    @Override // com.oplus.aiunit.vision.e2k
    public void b() {
        this.surfaceCoordinator.e(false);
    }

    @Override // com.oplus.aiunit.vision.e2k
    public void c(@Nullable WatchSportDisplayData data) {
        w1k.a.e(data);
    }

    @Override // com.oplus.aiunit.vision.e2k
    public void d() {
        this.surfaceCoordinator.s();
    }

    @Override // com.oplus.aiunit.vision.e2k
    public void e(@Nullable WatchSportDisplayData data, @NotNull String recordId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        this.surfaceCoordinator.q(data, recordId);
    }

    @Override // com.oplus.aiunit.vision.e2k
    public void f(@Nullable WatchSportDisplayData data) {
        this.surfaceCoordinator.M(data);
    }

    @Override // com.oplus.aiunit.vision.e2k
    public void g(@Nullable WatchSportDisplayData data, @NotNull String recordId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        this.surfaceCoordinator.O(data, recordId);
    }
}
