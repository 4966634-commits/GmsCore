package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.a;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\f\u0010\u000bJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0011\u0010\u000bJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0012\u0010\u000bJ+\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\tJ#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u000bJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b \u0010\u000bJ\u000f\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010#\u001a\u00020\u0014H\u0002¢\u0006\u0004\b$\u0010%J\u001d\u0010)\u001a\u00020(2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00070&H\u0002¢\u0006\u0004\b)\u0010*R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010+R\u0016\u0010-\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010,R\u0016\u0010.\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010,R\u0016\u0010/\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0016\u00100\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u0016\u00101\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u0016\u00102\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010,R\u0016\u00103\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010,R\u0018\u00105\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00104¨\u00066"}, d2 = {"Lcom/heytap/sports/cast/manager/h;", "", "<init>", "()V", "", "sessionId", "", "Lcom/heytap/sports/cast/manager/a;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)Ljava/util/List;", "b", "()Ljava/util/List;", "o", "Lcom/heytap/sports/cast/manager/SportCastScreenPowerState;", "state", "f", "(Lcom/heytap/sports/cast/manager/SportCastScreenPowerState;)Ljava/util/List;", "e", CmcdData.STREAMING_FORMAT_HLS, "eventSessionId", "", "complete", "ackSent", "d", "(JZZ)Ljava/util/List;", "g", "Lcom/heytap/sports/cast/manager/AodTransportCommand;", "command", "sent", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/sports/cast/manager/AodTransportCommand;Z)Ljava/util/List;", CmcdData.OBJECT_TYPE_MANIFEST, "n", "c", "()Z", "reassert", "j", "(Z)Ljava/util/List;", "", "effects", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/util/List;)V", "Ljava/lang/Long;", "Z", "aodActive", "screenOffPending", "pauseDeadlineReached", "debounceScheduled", "fallbackScheduled", "paused", "waitingForResumeSync", "Lcom/heytap/sports/cast/manager/AodTransportCommand;", "pendingCommand", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class h {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Long sessionId;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean aodActive;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean screenOffPending;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean pauseDeadlineReached;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean debounceScheduled;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean fallbackScheduled;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean paused;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean waitingForResumeSync;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public AodTransportCommand pendingCommand;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SportCastScreenPowerState.values().length];
            try {
                iArr[SportCastScreenPowerState.AOD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportCastScreenPowerState.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportCastScreenPowerState.ON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportCastScreenPowerState.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[AodTransportCommand.values().length];
            try {
                iArr2[AodTransportCommand.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AodTransportCommand.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static /* synthetic */ List k(h hVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return hVar.j(z);
    }

    @NotNull
    public final List<com.heytap.sports.cast.manager.a> a(long sessionId) {
        Long l = this.sessionId;
        if (l != null && l.longValue() == sessionId) {
            return CollectionsKt.emptyList();
        }
        List<com.heytap.sports.cast.manager.a> mutableList = CollectionsKt.toMutableList((Collection) b());
        this.sessionId = Long.valueOf(sessionId);
        if (this.screenOffPending) {
            CollectionsKt.addAll(mutableList, m());
        }
        return mutableList;
    }

    @NotNull
    public final List<com.heytap.sports.cast.manager.a> b() {
        this.sessionId = null;
        this.pauseDeadlineReached = false;
        this.debounceScheduled = false;
        this.fallbackScheduled = false;
        this.paused = false;
        this.waitingForResumeSync = false;
        this.pendingCommand = null;
        return CollectionsKt.listOf((Object[]) new com.heytap.sports.cast.manager.a[]{a.C0475a.a, a.b.a});
    }

    public final boolean c() {
        return this.screenOffPending && !this.aodActive && this.pauseDeadlineReached;
    }

    @NotNull
    public final List<com.heytap.sports.cast.manager.a> d(long eventSessionId, boolean complete, boolean ackSent) {
        Long l = this.sessionId;
        if (l == null || eventSessionId != l.longValue() || !this.waitingForResumeSync || !complete || !ackSent) {
            return CollectionsKt.emptyList();
        }
        this.waitingForResumeSync = false;
        this.fallbackScheduled = false;
        List<com.heytap.sports.cast.manager.a> listMutableListOf = CollectionsKt.mutableListOf(a.b.a);
        if (c() && !this.paused) {
            CollectionsKt.addAll(listMutableListOf, k(this, false, 1, null));
        }
        return listMutableListOf;
    }

    @NotNull
    public final List<com.heytap.sports.cast.manager.a> e() {
        this.debounceScheduled = false;
        if (!this.screenOffPending || this.aodActive || this.sessionId == null || this.paused) {
            return CollectionsKt.emptyList();
        }
        this.pauseDeadlineReached = true;
        return this.waitingForResumeSync ? n() : k(this, false, 1, null);
    }

    @NotNull
    public final List<com.heytap.sports.cast.manager.a> f(@NotNull SportCastScreenPowerState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = a.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            if (this.aodActive) {
                return CollectionsKt.emptyList();
            }
            this.aodActive = true;
            this.screenOffPending = false;
            this.pauseDeadlineReached = false;
            this.debounceScheduled = false;
            this.fallbackScheduled = false;
            List<com.heytap.sports.cast.manager.a> listMutableListOf = CollectionsKt.mutableListOf(a.C0475a.a, a.b.a);
            if (this.sessionId != null && this.paused) {
                l(listMutableListOf);
            }
            return listMutableListOf;
        }
        if (i == 2) {
            if (this.aodActive || this.screenOffPending) {
                return CollectionsKt.emptyList();
            }
            this.screenOffPending = true;
            this.pauseDeadlineReached = false;
            return m();
        }
        if (i != 3) {
            if (i == 4) {
                return CollectionsKt.emptyList();
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!this.aodActive && !this.screenOffPending && !this.paused) {
            return CollectionsKt.emptyList();
        }
        this.aodActive = false;
        this.screenOffPending = false;
        this.pauseDeadlineReached = false;
        this.debounceScheduled = false;
        this.fallbackScheduled = false;
        List<com.heytap.sports.cast.manager.a> listMutableListOf2 = CollectionsKt.mutableListOf(a.C0475a.a, a.b.a);
        if (this.sessionId != null && this.paused) {
            l(listMutableListOf2);
        }
        return listMutableListOf2;
    }

    @NotNull
    public final List<com.heytap.sports.cast.manager.a> g(long eventSessionId) {
        Long l = this.sessionId;
        return (l != null && eventSessionId == l.longValue()) ? this.paused ? j(true) : (!c() || this.waitingForResumeSync) ? CollectionsKt.emptyList() : k(this, false, 1, null) : CollectionsKt.emptyList();
    }

    @NotNull
    public final List<com.heytap.sports.cast.manager.a> h() {
        this.fallbackScheduled = false;
        return (!c() || this.sessionId == null || this.paused) ? CollectionsKt.emptyList() : k(this, false, 1, null);
    }

    @NotNull
    public final List<com.heytap.sports.cast.manager.a> i(@NotNull AodTransportCommand command, boolean sent) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (this.pendingCommand != command) {
            return CollectionsKt.emptyList();
        }
        this.pendingCommand = null;
        if (!sent) {
            return CollectionsKt.emptyList();
        }
        int i = a.$EnumSwitchMapping$1[command.ordinal()];
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this.paused = false;
            this.waitingForResumeSync = true;
            return CollectionsKt.emptyList();
        }
        this.paused = true;
        this.waitingForResumeSync = false;
        this.fallbackScheduled = false;
        List<com.heytap.sports.cast.manager.a> listMutableListOf = CollectionsKt.mutableListOf(a.b.a);
        if (!c()) {
            l(listMutableListOf);
        }
        return listMutableListOf;
    }

    public final List<com.heytap.sports.cast.manager.a> j(boolean reassert) {
        if (this.sessionId == null || this.pendingCommand != null || (this.paused && !reassert)) {
            return CollectionsKt.emptyList();
        }
        AodTransportCommand aodTransportCommand = AodTransportCommand.PAUSE;
        this.pendingCommand = aodTransportCommand;
        return CollectionsKt.listOf(new a.Send(aodTransportCommand));
    }

    public final void l(List<com.heytap.sports.cast.manager.a> effects) {
        if (this.pendingCommand != null) {
            return;
        }
        AodTransportCommand aodTransportCommand = AodTransportCommand.RESUME;
        this.pendingCommand = aodTransportCommand;
        effects.add(new a.Send(aodTransportCommand));
    }

    public final List<com.heytap.sports.cast.manager.a> m() {
        if (this.sessionId == null || this.paused || this.debounceScheduled) {
            return CollectionsKt.emptyList();
        }
        this.debounceScheduled = true;
        return CollectionsKt.listOf(a.c.a);
    }

    public final List<com.heytap.sports.cast.manager.a> n() {
        if (this.fallbackScheduled) {
            return CollectionsKt.emptyList();
        }
        this.fallbackScheduled = true;
        return CollectionsKt.listOf(a.d.a);
    }

    @NotNull
    public final List<com.heytap.sports.cast.manager.a> o() {
        this.aodActive = false;
        this.screenOffPending = false;
        this.pauseDeadlineReached = false;
        this.debounceScheduled = false;
        this.fallbackScheduled = false;
        this.waitingForResumeSync = false;
        this.pendingCommand = null;
        return CollectionsKt.listOf((Object[]) new com.heytap.sports.cast.manager.a[]{a.C0475a.a, a.b.a});
    }
}
