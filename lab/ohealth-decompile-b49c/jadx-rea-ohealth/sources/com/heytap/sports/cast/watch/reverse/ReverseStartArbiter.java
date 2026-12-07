package com.heytap.sports.cast.watch.reverse;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sports.cast.watch.routing.CastEndpoint;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0003\f\u0018\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter;", "", "<init>", "()V", "", zzfjs.zzad, "Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$b;", "key", "Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$Decision;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$b;)Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$Decision;", "", "b", "(Ljava/lang/String;)Z", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "endpoint", "", "c", "(Lcom/heytap/sports/cast/watch/routing/CastEndpoint;Ljava/lang/String;)Ljava/util/Set;", "d", "(Lcom/heytap/sports/cast/watch/routing/CastEndpoint;)Ljava/util/Set;", "Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$a;", "Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$a;", "flight", "Decision", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReverseStartArbiter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReverseStartArbiter.kt\ncom/heytap/sports/cast/watch/reverse/ReverseStartArbiter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,37:1\n1#2:38\n*E\n"})
/* loaded from: classes7.dex */
public final class ReverseStartArbiter {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Flight flight;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$Decision;", "", "<init>", "(Ljava/lang/String;I)V", "STARTED", "COALESCED", "BUSY", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Decision {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Decision[] $VALUES;
        public static final Decision STARTED = new Decision("STARTED", 0);
        public static final Decision COALESCED = new Decision("COALESCED", 1);
        public static final Decision BUSY = new Decision("BUSY", 2);

        private static final /* synthetic */ Decision[] $values() {
            return new Decision[]{STARTED, COALESCED, BUSY};
        }

        static {
            Decision[] decisionArr$values = $values();
            $VALUES = decisionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(decisionArr$values);
        }

        private Decision(String str, int i) {
        }

        @NotNull
        public static EnumEntries<Decision> getEntries() {
            return $ENTRIES;
        }

        public static Decision valueOf(String str) {
            return (Decision) Enum.valueOf(Decision.class, str);
        }

        public static Decision[] values() {
            return (Decision[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$a;", "", "", zzfjs.zzad, "Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$b;", "key", "", "subscribers", "<init>", "(Ljava/lang/String;Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$b;Ljava/util/Set;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$b;", "()Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$b;", "Ljava/util/Set;", "()Ljava/util/Set;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.reverse.ReverseStartArbiter$a, reason: from toString */
    public static final /* data */ class Flight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Key key;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Set<String> subscribers;

        public Flight(@NotNull String token, @NotNull Key key, @NotNull Set<String> subscribers) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(subscribers, "subscribers");
            this.token = token;
            this.key = key;
            this.subscribers = subscribers;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Key getKey() {
            return this.key;
        }

        @NotNull
        public final Set<String> b() {
            return this.subscribers;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Flight)) {
                return false;
            }
            Flight flight = (Flight) other;
            return Intrinsics.areEqual(this.token, flight.token) && Intrinsics.areEqual(this.key, flight.key) && Intrinsics.areEqual(this.subscribers, flight.subscribers);
        }

        public int hashCode() {
            return (((this.token.hashCode() * 31) + this.key.hashCode()) * 31) + this.subscribers.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flight(token=" + this.token + ", key=" + this.key + ", subscribers=" + this.subscribers + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\r¨\u0006\""}, d2 = {"Lcom/heytap/sports/cast/watch/reverse/ReverseStartArbiter$b;", "", "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "endpoint", "", "sportType", "goalType", "goalValue", "", "courseId", "<init>", "(Lcom/heytap/sports/cast/watch/routing/CastEndpoint;IIILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "getEndpoint", "()Lcom/heytap/sports/cast/watch/routing/CastEndpoint;", "b", "I", "getSportType", "c", "getGoalType", "d", "getGoalValue", "e", "Ljava/lang/String;", "getCourseId", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.watch.reverse.ReverseStartArbiter$b, reason: from toString */
    public static final /* data */ class Key {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CastEndpoint endpoint;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int sportType;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int goalType;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int goalValue;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @Nullable
        public final String courseId;

        public Key(@NotNull CastEndpoint endpoint, int i, int i2, int i3, @Nullable String str) {
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            this.endpoint = endpoint;
            this.sportType = i;
            this.goalType = i2;
            this.goalValue = i3;
            this.courseId = str;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Key)) {
                return false;
            }
            Key key = (Key) other;
            return this.endpoint == key.endpoint && this.sportType == key.sportType && this.goalType == key.goalType && this.goalValue == key.goalValue && Intrinsics.areEqual(this.courseId, key.courseId);
        }

        public int hashCode() {
            int iHashCode = ((((((this.endpoint.hashCode() * 31) + Integer.hashCode(this.sportType)) * 31) + Integer.hashCode(this.goalType)) * 31) + Integer.hashCode(this.goalValue)) * 31;
            String str = this.courseId;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "Key(endpoint=" + this.endpoint + ", sportType=" + this.sportType + ", goalType=" + this.goalType + ", goalValue=" + this.goalValue + ", courseId=" + this.courseId + ")";
        }
    }

    @NotNull
    public final synchronized Decision a(@NotNull String token, @NotNull Key key) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(key, "key");
        Flight flight = this.flight;
        if (flight == null) {
            this.flight = new Flight(token, key, SetsKt.linkedSetOf(token));
            return Decision.STARTED;
        }
        if (!Intrinsics.areEqual(flight.getKey(), key)) {
            return Decision.BUSY;
        }
        flight.b().add(token);
        return Decision.COALESCED;
    }

    public final synchronized boolean b(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Flight flight = this.flight;
        if (flight != null) {
            if (!flight.b().contains(token)) {
                flight = null;
            }
            if (flight != null) {
                flight.b().remove(token);
                if (flight.b().isEmpty()) {
                    this.flight = null;
                }
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final synchronized Set<String> c(@NotNull CastEndpoint endpoint, @NotNull String token) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(token, "token");
        Flight flight = this.flight;
        if (flight == null) {
            return SetsKt.emptySet();
        }
        if (!Intrinsics.areEqual(flight.getToken(), token)) {
            return SetsKt.emptySet();
        }
        this.flight = null;
        return CollectionsKt.toSet(flight.b());
    }

    @NotNull
    public final synchronized Set<String> d(@NotNull CastEndpoint endpoint) {
        Set<String> setEmptySet;
        Set<String> setB;
        try {
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            Flight flight = this.flight;
            if (flight == null || (setB = flight.b()) == null || (setEmptySet = CollectionsKt.toSet(setB)) == null) {
                setEmptySet = SetsKt.emptySet();
            }
        } catch (Throwable th) {
            throw th;
        }
        return setEmptySet;
    }
}
