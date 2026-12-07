package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.routing.CastEndpoint;
import com.heytap.sports.cast.watch.routing.RejectReason;
import com.oplus.aiunit.vision.a13;
import com.oplus.aiunit.vision.z03;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001 B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010!R\u0016\u0010+\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010'¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/c13;", "", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "selfEndpoint", "", "isSecondaryPhone", "Lcom/oplus/aiunit/vision/t3p;", "watchState", "Lcom/oplus/aiunit/vision/y03;", "clock", "Lcom/oplus/aiunit/vision/b13;", "sink", "", "launchDebounceMs", "<init>", "(Lcom/heytap/sports/cast/watch/routing/CastEndpoint;ZLcom/oplus/aiunit/vision/t3p;Lcom/oplus/aiunit/vision/y03;Lcom/oplus/aiunit/vision/b13;J)V", "Lcom/oplus/aiunit/vision/a13;", "intent", "Lcom/oplus/aiunit/vision/z03;", "b", "(Lcom/oplus/aiunit/vision/a13;)Lcom/oplus/aiunit/vision/z03;", "Lcom/oplus/aiunit/vision/xmg;", "snapshot", "", "e", "(Lcom/oplus/aiunit/vision/xmg;)V", "Lcom/oplus/aiunit/vision/a13$a;", "c", "(Lcom/oplus/aiunit/vision/a13$a;)Lcom/oplus/aiunit/vision/z03;", "Lcom/oplus/aiunit/vision/a13$e;", "d", "(Lcom/oplus/aiunit/vision/a13$e;)Lcom/oplus/aiunit/vision/z03;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "Z", "Lcom/oplus/aiunit/vision/t3p;", "Lcom/oplus/aiunit/vision/y03;", "Lcom/oplus/aiunit/vision/b13;", "f", "J", "g", "activeTarget", CmcdData.STREAMING_FORMAT_HLS, "lastLaunchAtMs", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class c13 {
    public static final int j = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CastEndpoint selfEndpoint;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isSecondaryPhone;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final t3p watchState;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final y03 clock;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final b13 sink;

    /* renamed from: f, reason: from kotlin metadata */
    public final long launchDebounceMs;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public CastEndpoint activeTarget;

    /* renamed from: h, reason: from kotlin metadata */
    public long lastLaunchAtMs;

    public c13(@NotNull CastEndpoint selfEndpoint, boolean z, @NotNull t3p watchState, @NotNull y03 clock, @NotNull b13 sink, long j2) {
        Intrinsics.checkNotNullParameter(selfEndpoint, "selfEndpoint");
        Intrinsics.checkNotNullParameter(watchState, "watchState");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.selfEndpoint = selfEndpoint;
        this.isSecondaryPhone = z;
        this.watchState = watchState;
        this.clock = clock;
        this.sink = sink;
        this.launchDebounceMs = j2;
        this.activeTarget = CastEndpoint.NONE;
        this.lastLaunchAtMs = Long.MIN_VALUE;
    }

    public final z03 a(a13 intent) {
        if (this.activeTarget == CastEndpoint.NONE && !this.watchState.b().getIsRecording()) {
            return z03.b.a;
        }
        this.sink.a(intent);
        return new z03.Send(intent);
    }

    @NotNull
    public final z03 b(@NotNull a13 intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent instanceof a13.Launch) {
            return c((a13.Launch) intent);
        }
        if (intent instanceof a13.SwitchTarget) {
            return d((a13.SwitchTarget) intent);
        }
        if (Intrinsics.areEqual(intent, a13.b.a) || Intrinsics.areEqual(intent, a13.c.a) || Intrinsics.areEqual(intent, a13.d.a)) {
            return a(intent);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final z03 c(a13.Launch intent) {
        if (this.isSecondaryPhone) {
            return new z03.Rejected(RejectReason.SECONDARY_PHONE_FORBIDDEN);
        }
        long jA = this.clock.a();
        long j2 = this.lastLaunchAtMs;
        if (j2 != Long.MIN_VALUE && jA - j2 < this.launchDebounceMs) {
            return z03.a.a;
        }
        RecordingStateSnapshot recordingStateSnapshotB = this.watchState.b();
        if (recordingStateSnapshotB.getIsRecording() && recordingStateSnapshotB.getSessionOwner() != this.selfEndpoint) {
            return new z03.Rejected(RejectReason.BUSY_OTHER_ENDPOINT);
        }
        this.lastLaunchAtMs = jA;
        this.activeTarget = intent.getTarget();
        this.sink.a(intent);
        return new z03.Send(intent);
    }

    public final z03 d(a13.SwitchTarget intent) {
        this.sink.a(intent);
        return new z03.Send(intent);
    }

    public final void e(@NotNull RecordingStateSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        this.activeTarget = snapshot.getSessionOwner();
    }

    public /* synthetic */ c13(CastEndpoint castEndpoint, boolean z, t3p t3pVar, y03 y03Var, b13 b13Var, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(castEndpoint, z, t3pVar, y03Var, b13Var, (i & 32) != 0 ? 2000L : j2);
    }
}
