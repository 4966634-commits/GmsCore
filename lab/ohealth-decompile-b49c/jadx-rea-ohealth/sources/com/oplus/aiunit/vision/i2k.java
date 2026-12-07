package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sports.cast.manager.CastSessionToken;
import com.heytap.sports.cast.manager.SportCastRegistrationDecision;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/i2k;", "", "<init>", "()V", "Lcom/heytap/sports/cast/manager/b;", zzfjs.zzad, "Lcom/heytap/sports/cast/manager/SportCastRegistrationDecision;", "d", "(Lcom/heytap/sports/cast/manager/b;)Lcom/heytap/sports/cast/manager/SportCastRegistrationDecision;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/manager/b;)Z", "b", "", "c", "(Lcom/heytap/sports/cast/manager/b;)V", "e", "Lcom/heytap/sports/cast/manager/b;", "registeredToken", "locallyStoppedToken", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class i2k {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public CastSessionToken registeredToken;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public CastSessionToken locallyStoppedToken;

    public final boolean a(@NotNull CastSessionToken token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return Intrinsics.areEqual(this.locallyStoppedToken, token);
    }

    public final boolean b(@NotNull CastSessionToken token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return Intrinsics.areEqual(this.registeredToken, token);
    }

    public final void c(@Nullable CastSessionToken token) {
        if (token == null) {
            return;
        }
        this.locallyStoppedToken = token;
        if (Intrinsics.areEqual(this.registeredToken, token)) {
            this.registeredToken = null;
        }
    }

    @NotNull
    public final SportCastRegistrationDecision d(@NotNull CastSessionToken token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (Intrinsics.areEqual(this.locallyStoppedToken, token)) {
            return SportCastRegistrationDecision.SKIP_LOCALLY_STOPPED;
        }
        if (Intrinsics.areEqual(this.registeredToken, token)) {
            return SportCastRegistrationDecision.SKIP_ALREADY_REGISTERED;
        }
        this.locallyStoppedToken = null;
        this.registeredToken = token;
        return SportCastRegistrationDecision.REGISTER;
    }

    public final boolean e(@NotNull CastSessionToken token) {
        Intrinsics.checkNotNullParameter(token, "token");
        if (!Intrinsics.areEqual(this.locallyStoppedToken, token)) {
            return false;
        }
        this.locallyStoppedToken = null;
        return true;
    }
}
