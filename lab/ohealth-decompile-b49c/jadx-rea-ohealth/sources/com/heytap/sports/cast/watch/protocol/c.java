package com.heytap.sports.cast.watch.protocol;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.SessionBindingAttempt;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u001e2\u00020\u0001:\u0001\"B3\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u0014J+\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0010J1\u0010 \u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010$R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010$R$\u0010)\u001a\u00020\t2\u0006\u0010%\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b'\u0010(R$\u0010-\u001a\u0012\u0012\u0004\u0012\u00020\t0*j\b\u0012\u0004\u0012\u00020\t`+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010,R\u0016\u0010/\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010&¨\u00060"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/c;", "", "Lkotlin/Function1;", "", "", "logWarning", "logInfo", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "sessionId", "source", "Lcom/oplus/aiunit/vision/r4i;", "attempt", "", "c", "(JLjava/lang/String;Lcom/oplus/aiunit/vision/r4i;)Z", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(JLcom/oplus/aiunit/vision/r4i;)Z", CmcdData.STREAMING_FORMAT_HLS, "(J)Z", "j", "(Ljava/lang/String;)V", "b", "()Lcom/oplus/aiunit/vision/r4i;", "k", "(Lcom/oplus/aiunit/vision/r4i;)V", "n", "(Lcom/oplus/aiunit/vision/r4i;)Z", CmcdData.OBJECT_TYPE_MANIFEST, "f", "allowRetiredSession", "d", "(JLjava/lang/String;Lcom/oplus/aiunit/vision/r4i;Z)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "Lkotlin/jvm/functions/Function1;", "value", "J", CmcdData.STREAM_TYPE_LIVE, "()J", "activeSessionId", "Ljava/util/LinkedHashSet;", "Lkotlin/collections/LinkedHashSet;", "Ljava/util/LinkedHashSet;", "retiredSessionIds", "e", "bindingAttemptToken", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class c {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> logWarning;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<String, Unit> logInfo;

    /* renamed from: c, reason: from kotlin metadata */
    public volatile long activeSessionId;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashSet<Long> retiredSessionIds;

    /* renamed from: e, reason: from kotlin metadata */
    public long bindingAttemptToken;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/heytap/sports/cast/watch/protocol/c$a;", "", "<init>", "()V", "", "sessionId", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)Z", "Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorHeader;", "header", "b", "(Lcom/heytap/sportwatch/proto/ScreenMirrorSportProto$ScreenMirrorHeader;)J", "NO_SESSION_ID", "J", "UINT32_MAX", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.protocol.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a(long sessionId) {
            return 1 <= sessionId && sessionId < 4294967296L;
        }

        public final long b(@NotNull ScreenMirrorSportProto.ScreenMirrorHeader header) {
            Intrinsics.checkNotNullParameter(header, "header");
            return header.getSessionId() & 4294967295L;
        }

        public Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull Function1<? super String, Unit> logWarning, @NotNull Function1<? super String, Unit> logInfo) {
        Intrinsics.checkNotNullParameter(logWarning, "logWarning");
        Intrinsics.checkNotNullParameter(logInfo, "logInfo");
        this.logWarning = logWarning;
        this.logInfo = logInfo;
        this.retiredSessionIds = new LinkedHashSet<>();
    }

    public static /* synthetic */ boolean e(c cVar, long j, String str, SessionBindingAttempt sessionBindingAttempt, int i, Object obj) {
        if ((i & 4) != 0) {
            sessionBindingAttempt = null;
        }
        return cVar.c(j, str, sessionBindingAttempt);
    }

    public static /* synthetic */ boolean g(c cVar, long j, String str, SessionBindingAttempt sessionBindingAttempt, int i, Object obj) {
        if ((i & 4) != 0) {
            sessionBindingAttempt = null;
        }
        return cVar.f(j, str, sessionBindingAttempt);
    }

    public final void a() {
        long j = this.bindingAttemptToken;
        this.bindingAttemptToken = j != Long.MAX_VALUE ? 1 + j : 1L;
    }

    @NotNull
    public final synchronized SessionBindingAttempt b() {
        a();
        return new SessionBindingAttempt(this.bindingAttemptToken, this.activeSessionId);
    }

    public final synchronized boolean c(long sessionId, @NotNull String source, @Nullable SessionBindingAttempt attempt) throws Throwable {
        try {
            try {
                Intrinsics.checkNotNullParameter(source, "source");
                return d(sessionId, source, attempt, false);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public final boolean d(long sessionId, String source, SessionBindingAttempt attempt, boolean allowRetiredSession) {
        if (attempt != null && attempt.getToken() != this.bindingAttemptToken) {
            this.logWarning.invoke("[" + source + "] reject stale binding attempt=" + attempt.getToken() + ", activeAttempt=" + this.bindingAttemptToken);
            return false;
        }
        Companion companion = INSTANCE;
        if (!companion.a(sessionId)) {
            this.logWarning.invoke("[" + source + "] reject invalid sessionId=" + sessionId);
            return false;
        }
        if (sessionId == this.activeSessionId) {
            return true;
        }
        if (attempt != null && this.activeSessionId != attempt.getActiveSessionIdAtStart()) {
            this.logWarning.invoke("[" + source + "] reject response after authoritative session changed: attempt=" + attempt.getToken() + ", responseSession=" + sessionId + ", startSession=" + attempt.getActiveSessionIdAtStart() + ", activeSession=" + this.activeSessionId);
            return false;
        }
        if (!this.retiredSessionIds.contains(Long.valueOf(sessionId)) || allowRetiredSession) {
            if (companion.a(this.activeSessionId)) {
                this.retiredSessionIds.add(Long.valueOf(this.activeSessionId));
            }
            this.activeSessionId = sessionId;
            this.logInfo.invoke("[" + source + "] bind sessionId=" + sessionId);
            return true;
        }
        this.logWarning.invoke("[" + source + "] reject retired sessionId=" + sessionId + ", active=" + this.activeSessionId);
        return false;
    }

    public final boolean f(long sessionId, String source, SessionBindingAttempt attempt) {
        return d(sessionId, source, attempt, true);
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0014: MONITOR_EXIT (r1 I:??[OBJECT, ARRAY]) A[Catch: all -> 0x000e, TRY_ENTER, TRY_LEAVE], block:B:12:0x0014 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final synchronized boolean h(long sessionId) {
        Object obj;
        try {
        } catch (Throwable th) {
            throw th;
        }
        return g(this, sessionId, "watch-command-6", null, 4, null);
    }

    public final synchronized boolean i(long sessionId, @NotNull SessionBindingAttempt attempt) {
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        return f(sessionId, "command-2-response", attempt);
    }

    public final synchronized void j(@NotNull String source) {
        try {
            Intrinsics.checkNotNullParameter(source, "source");
            if (INSTANCE.a(this.activeSessionId)) {
                this.retiredSessionIds.add(Long.valueOf(this.activeSessionId));
                this.logInfo.invoke("[" + source + "] retire and clear active sessionId=" + this.activeSessionId);
            }
            this.activeSessionId = 0L;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void k(@NotNull SessionBindingAttempt attempt) {
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        if (this.bindingAttemptToken == attempt.getToken()) {
            a();
        }
    }

    /* renamed from: l, reason: from getter */
    public final long getActiveSessionId() {
        return this.activeSessionId;
    }

    public final boolean m(long sessionId) {
        return INSTANCE.a(sessionId) && sessionId == this.activeSessionId;
    }

    public final synchronized boolean n(@NotNull SessionBindingAttempt attempt) {
        Intrinsics.checkNotNullParameter(attempt, "attempt");
        return this.bindingAttemptToken == attempt.getToken();
    }
}
