package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0011\u0010\u0017\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/vhe;", "", "Lcom/oplus/aiunit/vision/zhe;", "stateStore", "<init>", "(Lcom/oplus/aiunit/vision/zhe;)V", "", "d", "()J", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "c", "()V", "Lcom/oplus/aiunit/vision/zhe;", "Lcom/oplus/aiunit/vision/yhe;", "b", "Lcom/oplus/aiunit/vision/yhe;", "restoredState", "J", "sessionId", "", "Z", "active", "activeSessionId", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPhoneSportCastManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhoneSportCastManager.kt\ncom/heytap/sports/cast/phone/PhoneSportSessionIdAllocator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,608:1\n1#2:609\n*E\n"})
/* loaded from: classes7.dex */
public final class vhe {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final zhe stateStore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final PhoneSportSessionIdState restoredState;

    /* renamed from: c, reason: from kotlin metadata */
    public long sessionId;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean active;

    /* JADX WARN: Multi-variable type inference failed */
    public vhe() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final long a() {
        long jB = b();
        this.active = false;
        c();
        return jB;
    }

    public final long b() {
        Long lValueOf = Long.valueOf(this.sessionId);
        if (!this.active) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return 0L;
    }

    public final void c() {
        this.stateStore.a(new PhoneSportSessionIdState(this.sessionId, this.active));
    }

    public final long d() {
        if (!this.active) {
            long j = this.sessionId;
            this.sessionId = j != 4294967295L ? 1 + j : 1L;
            this.active = true;
            c();
        }
        return this.sessionId;
    }

    public vhe(@NotNull zhe stateStore) {
        Intrinsics.checkNotNullParameter(stateStore, "stateStore");
        this.stateStore = stateStore;
        PhoneSportSessionIdState phoneSportSessionIdStateB = cge.b(stateStore.getState());
        this.restoredState = phoneSportSessionIdStateB;
        this.sessionId = phoneSportSessionIdStateB.getSessionId();
        this.active = phoneSportSessionIdStateB.getActive();
    }

    public /* synthetic */ vhe(zhe zheVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new s5a() : zheVar);
    }
}
