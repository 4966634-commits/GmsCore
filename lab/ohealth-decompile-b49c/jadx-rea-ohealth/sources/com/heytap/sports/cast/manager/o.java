package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/heytap/sports/cast/manager/o;", "", "<init>", "()V", "", "frameSessionId", "Lcom/heytap/sports/cast/manager/b;", "activeToken", "", "terminalGeneration", "b", "(JLcom/heytap/sports/cast/manager/b;Z)Z", "", "status", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/heytap/sports/cast/manager/b;Z)Z", "uiSuppressedByUser", "c", "(ZI)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class o {

    @NotNull
    public static final o a = new o();

    public final boolean a(int status, @Nullable CastSessionToken activeToken, boolean terminalGeneration) {
        if (status == 0 || status == 1 || status == 2) {
            return (activeToken == null || terminalGeneration) ? false : true;
        }
        return true;
    }

    public final boolean b(long frameSessionId, @Nullable CastSessionToken activeToken, boolean terminalGeneration) {
        return CastSessionToken.INSTANCE.b(frameSessionId) && activeToken != null && activeToken.getSessionId() == frameSessionId && !terminalGeneration;
    }

    public final boolean c(boolean uiSuppressedByUser, int status) {
        return uiSuppressedByUser && status == 2;
    }
}
