package com.heytap.sports.cast.manager;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.watch.protocol.SportSessionSource;
import com.oplus.aiunit.vision.SportCastPersistedSportIdentity;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001d2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\nJ\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u0019J\u0019\u0010\u001d\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0017H\u0000¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\"\u0010\u001fR\u001c\u0010&\u001a\n $*\u0004\u0018\u00010#0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010%¨\u0006'"}, d2 = {"Lcom/heytap/sports/cast/manager/r;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "sessionId", "", CmcdData.STREAMING_FORMAT_HLS, "(J)V", "", "sportType", "Lcom/heytap/sports/cast/watch/protocol/SportSessionSource;", "source", "j", "(JILcom/heytap/sports/cast/watch/protocol/SportSessionSource;)V", "Lcom/oplus/aiunit/vision/t1k;", "k", "(J)Lcom/oplus/aiunit/vision/t1k;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "c", "()V", "", "d", "(J)Z", "f", "(Ljava/lang/Long;)V", "g", "b", CmcdData.STREAM_TYPE_LIVE, "()J", "e", "()Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "preferences", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastSessionStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastSessionStore.kt\ncom/heytap/sports/cast/manager/SportCastSessionStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
/* loaded from: classes7.dex */
public final class r {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public final SharedPreferences preferences;

    public r(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.preferences = context.getSharedPreferences("sport_cast_session_identity", 0);
    }

    public final long a() {
        return this.preferences.getLong("allowed_session_id", 0L);
    }

    public final void b(@Nullable Long sessionId) {
        if (this.preferences.getBoolean("terminal", false)) {
            return;
        }
        if (sessionId == null || l() == sessionId.longValue()) {
            this.preferences.edit().clear().apply();
        }
    }

    public final void c() {
        this.preferences.edit().remove("allowed_session_id").apply();
    }

    public final boolean d(long sessionId) {
        return CastSessionToken.INSTANCE.b(sessionId) && a() == sessionId;
    }

    public final boolean e() {
        return this.preferences.getBoolean("terminal", false);
    }

    public final void f(@Nullable Long sessionId) {
        if (sessionId != null) {
            if (!CastSessionToken.INSTANCE.b(sessionId.longValue())) {
                sessionId = null;
            }
            if (sessionId != null) {
                long jLongValue = sessionId.longValue();
                long jL = l();
                if (jL == 0 || jL == jLongValue) {
                    SharedPreferences.Editor editorPutBoolean = this.preferences.edit().putLong("session_id", jLongValue).putBoolean("terminal", true);
                    if (a() == jLongValue) {
                        editorPutBoolean.remove("allowed_session_id");
                    }
                    editorPutBoolean.commit();
                }
            }
        }
    }

    public final boolean g(long sessionId) {
        return CastSessionToken.INSTANCE.b(sessionId) && l() == sessionId && !this.preferences.getBoolean("terminal", false);
    }

    public final void h(long sessionId) {
        if (CastSessionToken.INSTANCE.b(sessionId)) {
            SharedPreferences.Editor editorPutBoolean = this.preferences.edit().putLong("session_id", sessionId).putBoolean("terminal", false);
            if (this.preferences.getLong("session_id", 0L) != sessionId) {
                editorPutBoolean.remove("sport_type").remove("session_source");
            }
            editorPutBoolean.apply();
        }
    }

    public final void i(long sessionId) {
        if (CastSessionToken.INSTANCE.b(sessionId)) {
            this.preferences.edit().putLong("allowed_session_id", sessionId).apply();
        }
    }

    public final void j(long sessionId, int sportType, @NotNull SportSessionSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (!g(sessionId) || sportType <= 0 || source == SportSessionSource.UNKNOWN) {
            return;
        }
        this.preferences.edit().putInt("sport_type", sportType).putString("session_source", source.name()).apply();
    }

    @Nullable
    public final SportCastPersistedSportIdentity k(long sessionId) {
        int i;
        Object objM4889constructorimpl;
        if (!g(sessionId) || (i = this.preferences.getInt("sport_type", 0)) <= 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            String string = this.preferences.getString("session_source", null);
            if (string == null) {
                string = "";
            }
            objM4889constructorimpl = Result.m4889constructorimpl(SportSessionSource.valueOf(string));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        SportSessionSource sportSessionSource = SportSessionSource.UNKNOWN;
        if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
            objM4889constructorimpl = sportSessionSource;
        }
        return new SportCastPersistedSportIdentity(i, (SportSessionSource) objM4889constructorimpl);
    }

    public final long l() {
        return this.preferences.getLong("session_id", 0L);
    }
}
