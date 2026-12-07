package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sports.cast.manager.CastSessionToken;
import com.heytap.sports.cast.manager.SportCastRecordImportDecision;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010#\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0013\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0003J+\u0010\u0015\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\fR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/d2k;", "", "<init>", "()V", "Lcom/heytap/sports/cast/manager/b;", "declaredToken", "currentToken", "g", "(Lcom/heytap/sports/cast/manager/b;Lcom/heytap/sports/cast/manager/b;)Lcom/heytap/sports/cast/manager/b;", zzfjs.zzad, "", "c", "(Lcom/heytap/sports/cast/manager/b;)V", "transferToken", "", "invalidEndSuppressed", "Lcom/heytap/sports/cast/manager/SportCastRecordImportDecision;", "e", "(Lcom/heytap/sports/cast/manager/b;Lcom/heytap/sports/cast/manager/b;Z)Lcom/heytap/sports/cast/manager/SportCastRecordImportDecision;", "f", "d", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/cast/manager/b;", "boundToken", "acceptedToken", "", "Ljava/util/Set;", "completedTokens", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class d2k {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public CastSessionToken boundToken;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public CastSessionToken acceptedToken;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Set<CastSessionToken> completedTokens = new LinkedHashSet();

    public final void a(CastSessionToken token) {
        this.boundToken = token;
        this.acceptedToken = null;
        this.completedTokens.clear();
    }

    public final SportCastRecordImportDecision b(CastSessionToken currentToken, CastSessionToken transferToken, boolean invalidEndSuppressed) {
        if (transferToken != null) {
            this.completedTokens.add(transferToken);
        }
        if (invalidEndSuppressed) {
            return SportCastRecordImportDecision.REJECT_INVALID_END;
        }
        CastSessionToken castSessionToken = this.boundToken;
        if (castSessionToken == null) {
            return SportCastRecordImportDecision.REJECT_NO_BOUND_TOKEN;
        }
        if (!Intrinsics.areEqual(currentToken, castSessionToken)) {
            return SportCastRecordImportDecision.REJECT_STALE_TOKEN;
        }
        if (!Intrinsics.areEqual(transferToken, castSessionToken)) {
            return SportCastRecordImportDecision.REJECT_UNMATCHED_TRANSFER;
        }
        if (Intrinsics.areEqual(this.acceptedToken, castSessionToken)) {
            return SportCastRecordImportDecision.REJECT_ALREADY_ACCEPTED;
        }
        this.acceptedToken = castSessionToken;
        return SportCastRecordImportDecision.ACCEPT;
    }

    public final void c(@Nullable CastSessionToken token) {
        if (token == null) {
            return;
        }
        CastSessionToken castSessionToken = this.boundToken;
        if (castSessionToken == null) {
            a(token);
        } else {
            if (Intrinsics.areEqual(castSessionToken, token) || !this.completedTokens.contains(castSessionToken)) {
                return;
            }
            a(token);
        }
    }

    public final void d() {
    }

    @NotNull
    public final SportCastRecordImportDecision e(@Nullable CastSessionToken currentToken, @Nullable CastSessionToken transferToken, boolean invalidEndSuppressed) {
        return b(currentToken, transferToken, invalidEndSuppressed);
    }

    @NotNull
    public final SportCastRecordImportDecision f(@Nullable CastSessionToken currentToken, @Nullable CastSessionToken transferToken, boolean invalidEndSuppressed) {
        if (invalidEndSuppressed) {
            return SportCastRecordImportDecision.REJECT_INVALID_END;
        }
        if (currentToken != null && Intrinsics.areEqual(transferToken, currentToken)) {
            c(currentToken);
        }
        return b(currentToken, transferToken, false);
    }

    @Nullable
    public final CastSessionToken g(@Nullable CastSessionToken declaredToken, @Nullable CastSessionToken currentToken) {
        return declaredToken;
    }
}
