package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/cast/manager/b;", "", "", "sessionId", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "()J", "b", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.sports.cast.manager.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class CastSessionToken {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long sessionId;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/sports/cast/manager/b$a;", "", "<init>", "()V", "", "sessionId", "", "b", "(J)Z", "Lcom/heytap/sports/cast/manager/b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(J)Lcom/heytap/sports/cast/manager/b;", "UINT32_MAX", "J", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCastSessionToken.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CastSessionToken.kt\ncom/heytap/sports/cast/manager/CastSessionToken$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n1#2:84\n*E\n"})
    /* renamed from: com.heytap.sports.cast.manager.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final CastSessionToken a(long sessionId) {
            Long lValueOf = Long.valueOf(sessionId);
            if (!b(lValueOf.longValue())) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                return new CastSessionToken(lValueOf.longValue());
            }
            return null;
        }

        public final boolean b(long sessionId) {
            return 1 <= sessionId && sessionId < 4294967296L;
        }

        public Companion() {
        }
    }

    public CastSessionToken(long j) {
        this.sessionId = j;
        if (INSTANCE.b(j)) {
            return;
        }
        throw new IllegalArgumentException(("sessionId must be an unsigned uint32 value in 1..4294967295: " + j).toString());
    }

    /* renamed from: a, reason: from getter */
    public final long getSessionId() {
        return this.sessionId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CastSessionToken) && this.sessionId == ((CastSessionToken) other).sessionId;
    }

    public int hashCode() {
        return Long.hashCode(this.sessionId);
    }

    @NotNull
    public String toString() {
        return "CastSessionToken(sessionId=" + this.sessionId + ")";
    }
}
