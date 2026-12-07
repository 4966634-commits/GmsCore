package com.heytap.sports.cast.watch.course;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.health.sport.services.CourseProjectionSurfaceMode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\fJ\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\nR \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore;", "", "<init>", "()V", "", zzfjs.zzad, "Lcom/heytap/health/sport/services/CourseProjectionSurfaceMode;", "surfaceMode", "", "b", "(Ljava/lang/String;Lcom/heytap/health/sport/services/CourseProjectionSurfaceMode;)Z", "e", "(Ljava/lang/String;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$State;", "f", "(Ljava/lang/String;)Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$State;", "g", "(Ljava/lang/String;)Lcom/heytap/health/sport/services/CourseProjectionSurfaceMode;", CmcdData.STREAMING_FORMAT_HLS, "mode", "d", "", "Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$a;", "Ljava/util/Map;", "sessions", "State", "StopAction", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCourseProjectionSessionStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CourseProjectionSessionStore.kt\ncom/heytap/sports/cast/watch/course/CourseProjectionSessionStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n295#2,2:74\n*S KotlinDebug\n*F\n+ 1 CourseProjectionSessionStore.kt\ncom/heytap/sports/cast/watch/course/CourseProjectionSessionStore\n*L\n70#1:74,2\n*E\n"})
/* loaded from: classes7.dex */
public final class CourseProjectionSessionStore {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Session> sessions = new LinkedHashMap();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$State;", "", "<init>", "(Ljava/lang/String;I)V", "PENDING", "ACTIVE", "CANCELLED", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State PENDING = new State("PENDING", 0);
        public static final State ACTIVE = new State("ACTIVE", 1);
        public static final State CANCELLED = new State("CANCELLED", 2);

        private static final /* synthetic */ State[] $values() {
            return new State[]{PENDING, ACTIVE, CANCELLED};
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
        }

        private State(String str, int i) {
        }

        @NotNull
        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$StopAction;", "", "<init>", "(Ljava/lang/String;I)V", "CANCEL_PENDING_REVERSE", "STOP_ACTIVE_PROJECTION", "NONE", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class StopAction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ StopAction[] $VALUES;
        public static final StopAction CANCEL_PENDING_REVERSE = new StopAction("CANCEL_PENDING_REVERSE", 0);
        public static final StopAction STOP_ACTIVE_PROJECTION = new StopAction("STOP_ACTIVE_PROJECTION", 1);
        public static final StopAction NONE = new StopAction("NONE", 2);

        private static final /* synthetic */ StopAction[] $values() {
            return new StopAction[]{CANCEL_PENDING_REVERSE, STOP_ACTIVE_PROJECTION, NONE};
        }

        static {
            StopAction[] stopActionArr$values = $values();
            $VALUES = stopActionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stopActionArr$values);
        }

        private StopAction(String str, int i) {
        }

        @NotNull
        public static EnumEntries<StopAction> getEntries() {
            return $ENTRIES;
        }

        public static StopAction valueOf(String str) {
            return (StopAction) Enum.valueOf(StopAction.class, str);
        }

        public static StopAction[] values() {
            return (StopAction[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$a;", "", "Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$State;", "state", "Lcom/heytap/health/sport/services/CourseProjectionSurfaceMode;", "surfaceMode", "<init>", "(Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$State;Lcom/heytap/health/sport/services/CourseProjectionSurfaceMode;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$State;", "()Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$State;", "c", "(Lcom/heytap/sports/cast/watch/course/CourseProjectionSessionStore$State;)V", "b", "Lcom/heytap/health/sport/services/CourseProjectionSurfaceMode;", "()Lcom/heytap/health/sport/services/CourseProjectionSurfaceMode;", "d", "(Lcom/heytap/health/sport/services/CourseProjectionSurfaceMode;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.course.CourseProjectionSessionStore$a, reason: from toString */
    public static final /* data */ class Session {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public State state;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public CourseProjectionSurfaceMode surfaceMode;

        public Session(@NotNull State state, @NotNull CourseProjectionSurfaceMode surfaceMode) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(surfaceMode, "surfaceMode");
            this.state = state;
            this.surfaceMode = surfaceMode;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final State getState() {
            return this.state;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CourseProjectionSurfaceMode getSurfaceMode() {
            return this.surfaceMode;
        }

        public final void c(@NotNull State state) {
            Intrinsics.checkNotNullParameter(state, "<set-?>");
            this.state = state;
        }

        public final void d(@NotNull CourseProjectionSurfaceMode courseProjectionSurfaceMode) {
            Intrinsics.checkNotNullParameter(courseProjectionSurfaceMode, "<set-?>");
            this.surfaceMode = courseProjectionSurfaceMode;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Session)) {
                return false;
            }
            Session session = (Session) other;
            return this.state == session.state && this.surfaceMode == session.surfaceMode;
        }

        public int hashCode() {
            return (this.state.hashCode() * 31) + this.surfaceMode.hashCode();
        }

        @NotNull
        public String toString() {
            return "Session(state=" + this.state + ", surfaceMode=" + this.surfaceMode + ")";
        }
    }

    public static /* synthetic */ boolean c(CourseProjectionSessionStore courseProjectionSessionStore, String str, CourseProjectionSurfaceMode courseProjectionSurfaceMode, int i, Object obj) {
        if ((i & 2) != 0) {
            courseProjectionSurfaceMode = CourseProjectionSurfaceMode.FLOAT;
        }
        return courseProjectionSessionStore.b(str, courseProjectionSurfaceMode);
    }

    public final synchronized boolean a(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Session session = this.sessions.get(token);
        if (session == null) {
            return false;
        }
        session.c(State.CANCELLED);
        return true;
    }

    public final synchronized boolean b(@NotNull String token, @NotNull CourseProjectionSurfaceMode surfaceMode) {
        try {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(surfaceMode, "surfaceMode");
            Session session = this.sessions.get(token);
            if ((session != null ? session.getState() : null) == State.CANCELLED) {
                return false;
            }
            this.sessions.put(token, new Session(State.PENDING, surfaceMode));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean d(@NotNull String token, @NotNull CourseProjectionSurfaceMode mode) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Session session = this.sessions.get(token);
        if (session == null) {
            return false;
        }
        session.d(mode);
        return true;
    }

    public final synchronized boolean e(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Session session = this.sessions.get(token);
        if (session == null) {
            return false;
        }
        if (session.getState() != State.PENDING) {
            return false;
        }
        session.c(State.ACTIVE);
        return true;
    }

    @Nullable
    public final synchronized State f(@NotNull String token) {
        Session session;
        Intrinsics.checkNotNullParameter(token, "token");
        session = this.sessions.get(token);
        return session != null ? session.getState() : null;
    }

    @Nullable
    public final synchronized CourseProjectionSurfaceMode g(@NotNull String token) {
        Session session;
        Intrinsics.checkNotNullParameter(token, "token");
        session = this.sessions.get(token);
        return session != null ? session.getSurfaceMode() : null;
    }

    public final synchronized boolean h(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Session session = this.sessions.get(token);
        if (session == null) {
            return false;
        }
        if (session.getState() != State.ACTIVE) {
            return false;
        }
        session.d(CourseProjectionSurfaceMode.FLOAT);
        return true;
    }
}
