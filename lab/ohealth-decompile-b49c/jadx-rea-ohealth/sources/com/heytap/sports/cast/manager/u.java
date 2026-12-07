package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.SportCastSurfacePreference;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0003R(\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/sports/cast/manager/u;", "", "<init>", "()V", "", "sessionId", "Lcom/heytap/sports/cast/manager/SportCastDisplayMode;", "mode", "", "e", "(JLcom/heytap/sports/cast/manager/SportCastDisplayMode;)V", "Lcom/heytap/sports/cast/manager/SportCastPreferredSurface;", "d", "(J)Lcom/heytap/sports/cast/manager/SportCastPreferredSurface;", "b", "(J)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/oplus/aiunit/vision/h3k;", "value", "Lcom/oplus/aiunit/vision/h3k;", "c", "()Lcom/oplus/aiunit/vision/h3k;", "current", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastSurfacePreferenceStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastSurfacePreferenceStore.kt\ncom/heytap/sports/cast/manager/SportCastSurfacePreferenceStore\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
/* loaded from: classes7.dex */
public final class u {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public SportCastSurfacePreference current;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/cast/manager/u$a;", "", "<init>", "()V", "Lcom/heytap/sports/cast/manager/SportCastDisplayMode;", "mode", "Lcom/heytap/sports/cast/manager/SportCastPreferredSurface;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/manager/SportCastDisplayMode;)Lcom/heytap/sports/cast/manager/SportCastPreferredSurface;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.manager.u$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SportCastPreferredSurface a(@NotNull SportCastDisplayMode mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            return mode == SportCastDisplayMode.FLOAT_WINDOW ? SportCastPreferredSurface.FLOAT_WINDOW : SportCastPreferredSurface.DEFAULT;
        }

        public Companion() {
        }
    }

    public final void a() {
        this.current = null;
    }

    public final void b(long sessionId) {
        SportCastSurfacePreference sportCastSurfacePreference = this.current;
        if (sportCastSurfacePreference == null || sportCastSurfacePreference.getSessionId() != sessionId) {
            return;
        }
        this.current = new SportCastSurfacePreference(sessionId, SportCastPreferredSurface.DEFAULT);
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final SportCastSurfacePreference getCurrent() {
        return this.current;
    }

    @Nullable
    public final SportCastPreferredSurface d(long sessionId) {
        SportCastSurfacePreference sportCastSurfacePreference = this.current;
        if (sportCastSurfacePreference == null) {
            return null;
        }
        SportCastPreferredSurface preferred = sportCastSurfacePreference.getPreferred();
        if (sportCastSurfacePreference.getSessionId() == sessionId) {
            return preferred;
        }
        return null;
    }

    public final void e(long sessionId, @NotNull SportCastDisplayMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (CastSessionToken.INSTANCE.b(sessionId)) {
            this.current = new SportCastSurfacePreference(sessionId, INSTANCE.a(mode));
        }
    }
}
