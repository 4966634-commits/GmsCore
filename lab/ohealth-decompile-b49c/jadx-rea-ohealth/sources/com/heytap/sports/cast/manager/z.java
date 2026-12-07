package com.heytap.sports.cast.manager;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a?\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "activeSessionId", "b", "(Ljava/lang/Long;)Ljava/lang/Long;", "Lcom/heytap/sports/cast/manager/b;", zzfjs.zzad, "Lkotlin/Function1;", "", "persistActive", "bindSurfaceSession", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/manager/b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportNotifyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportNotifyManager.kt\ncom/heytap/sports/cast/manager/SportNotifyManagerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3986:1\n1#2:3987\n*E\n"})
/* loaded from: classes7.dex */
public final class z {
    public static final void a(@NotNull CastSessionToken token, @NotNull Function1<? super Long, Unit> persistActive, @NotNull Function1<? super Long, Unit> bindSurfaceSession) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(persistActive, "persistActive");
        Intrinsics.checkNotNullParameter(bindSurfaceSession, "bindSurfaceSession");
        persistActive.invoke(Long.valueOf(token.getSessionId()));
        bindSurfaceSession.invoke(Long.valueOf(token.getSessionId()));
    }

    @Nullable
    public static final Long b(@Nullable Long l) {
        if (l == null || !CastSessionToken.INSTANCE.b(l.longValue())) {
            return null;
        }
        return l;
    }
}
