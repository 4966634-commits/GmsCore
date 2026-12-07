package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.oplus.aiunit.vision.CastSessionResolution;
import com.oplus.aiunit.vision.SportSessionStartSnapshot;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0003R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u001c\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/sports/cast/manager/c;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/wok;", "snapshot", "Lcom/oplus/aiunit/vision/d13;", "f", "(Lcom/oplus/aiunit/vision/wok;)Lcom/oplus/aiunit/vision/d13;", "", "sessionId", "", "c", "(J)Z", "Lcom/heytap/sports/cast/manager/b;", "g", "(J)Lcom/heytap/sports/cast/manager/b;", "e", "()Lcom/heytap/sports/cast/manager/b;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/manager/c$a;", "Lcom/heytap/sports/cast/manager/c$a;", "active", "b", "activeToken", "d", "()Z", "isTerminal", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public ActiveGeneration active;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/cast/manager/c$a;", "", "Lcom/heytap/sports/cast/manager/b;", zzfjs.zzad, "", "terminal", "<init>", "(Lcom/heytap/sports/cast/manager/b;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/manager/b;", "b", "()Lcom/heytap/sports/cast/manager/b;", "Z", "()Z", "c", "(Z)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.c$a, reason: from toString */
    public static final /* data */ class ActiveGeneration {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CastSessionToken token;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public boolean terminal;

        public ActiveGeneration(@NotNull CastSessionToken token, boolean z) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.token = token;
            this.terminal = z;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getTerminal() {
            return this.terminal;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CastSessionToken getToken() {
            return this.token;
        }

        public final void c(boolean z) {
            this.terminal = z;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActiveGeneration)) {
                return false;
            }
            ActiveGeneration activeGeneration = (ActiveGeneration) other;
            return Intrinsics.areEqual(this.token, activeGeneration.token) && this.terminal == activeGeneration.terminal;
        }

        public int hashCode() {
            return (this.token.hashCode() * 31) + Boolean.hashCode(this.terminal);
        }

        @NotNull
        public String toString() {
            return "ActiveGeneration(token=" + this.token + ", terminal=" + this.terminal + ")";
        }
    }

    public final void a() {
        this.active = null;
    }

    @Nullable
    public final CastSessionToken b() {
        ActiveGeneration activeGeneration = this.active;
        if (activeGeneration != null) {
            return activeGeneration.getToken();
        }
        return null;
    }

    public final boolean c(long sessionId) {
        CastSessionToken castSessionTokenA = CastSessionToken.INSTANCE.a(sessionId);
        ActiveGeneration activeGeneration = this.active;
        return Intrinsics.areEqual(castSessionTokenA, activeGeneration != null ? activeGeneration.getToken() : null);
    }

    public final boolean d() {
        ActiveGeneration activeGeneration = this.active;
        return activeGeneration != null && activeGeneration.getTerminal();
    }

    @Nullable
    public final CastSessionToken e() {
        ActiveGeneration activeGeneration = this.active;
        if (activeGeneration == null) {
            return null;
        }
        activeGeneration.c(true);
        return activeGeneration.getToken();
    }

    @Nullable
    public final CastSessionResolution f(@NotNull SportSessionStartSnapshot snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        CastSessionToken castSessionTokenA = CastSessionToken.INSTANCE.a(snapshot.getSessionId());
        if (castSessionTokenA == null) {
            return null;
        }
        ActiveGeneration activeGeneration = this.active;
        if (activeGeneration != null && Intrinsics.areEqual(activeGeneration.getToken(), castSessionTokenA)) {
            return new CastSessionResolution(activeGeneration.getToken(), false, activeGeneration.getTerminal());
        }
        this.active = new ActiveGeneration(castSessionTokenA, false);
        return new CastSessionResolution(castSessionTokenA, true, false);
    }

    @Nullable
    public final CastSessionToken g(long sessionId) {
        CastSessionToken castSessionTokenA = CastSessionToken.INSTANCE.a(sessionId);
        if (castSessionTokenA == null) {
            return null;
        }
        this.active = new ActiveGeneration(castSessionTokenA, false);
        return castSessionTokenA;
    }
}
