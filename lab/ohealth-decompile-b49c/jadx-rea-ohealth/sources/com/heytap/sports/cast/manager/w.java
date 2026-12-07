package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.q;
import com.heytap.sports.cast.watch.protocol.WatchCastState;
import com.heytap.sports.cast.watch.protocol.WatchSportLifecycleState;
import com.oplus.aiunit.vision.SportCastSessionStartResult;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\fJ\u001d\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/cast/manager/w;", "", "<init>", "()V", "Lcom/heytap/sports/cast/watch/protocol/WatchCastState;", "castState", "", "d", "(Lcom/heytap/sports/cast/watch/protocol/WatchCastState;)Z", "Lcom/heytap/sports/cast/watch/protocol/WatchSportLifecycleState;", "lifecycleState", "f", "(Lcom/heytap/sports/cast/watch/protocol/WatchSportLifecycleState;)Z", "c", "exerciseActive", "e", "(Lcom/heytap/sports/cast/watch/protocol/WatchSportLifecycleState;Z)Z", "g", "(Lcom/heytap/sports/cast/watch/protocol/WatchSportLifecycleState;Lcom/heytap/sports/cast/watch/protocol/WatchCastState;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "uiSuppressedByUser", "Lcom/oplus/aiunit/vision/z2k;", "sessionResult", "b", "(ZLcom/oplus/aiunit/vision/z2k;)Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportNotifyManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportNotifyManager.kt\ncom/heytap/sports/cast/manager/SportCastWatchStatusPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3986:1\n1761#2,3:3987\n1761#2,3:3990\n*S KotlinDebug\n*F\n+ 1 SportNotifyManager.kt\ncom/heytap/sports/cast/manager/SportCastWatchStatusPolicy\n*L\n149#1:3987,3\n158#1:3990,3\n*E\n"})
/* loaded from: classes7.dex */
public final class w {

    @NotNull
    public static final w a = new w();

    public final boolean a(@NotNull WatchSportLifecycleState lifecycleState) {
        Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
        return lifecycleState == WatchSportLifecycleState.PRE_START || lifecycleState == WatchSportLifecycleState.PREPARE || lifecycleState == WatchSportLifecycleState.ACTIVE || lifecycleState == WatchSportLifecycleState.PAUSED;
    }

    public final boolean b(boolean uiSuppressedByUser, @NotNull SportCastSessionStartResult sessionResult) {
        Intrinsics.checkNotNullParameter(sessionResult, "sessionResult");
        List<q> listA = sessionResult.a();
        if (!(listA instanceof Collection) || !listA.isEmpty()) {
            for (q qVar : listA) {
                if (Intrinsics.areEqual(qVar, q.h.a) || Intrinsics.areEqual(qVar, q.i.a) || Intrinsics.areEqual(qVar, q.j.a)) {
                    return false;
                }
            }
        }
        if (!uiSuppressedByUser) {
            return true;
        }
        List<q> listA2 = sessionResult.a();
        if (!(listA2 instanceof Collection) || !listA2.isEmpty()) {
            for (q qVar2 : listA2) {
                if ((qVar2 instanceof q.NewGeneration) || (qVar2 instanceof q.ResumeLocalDisplay)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean c(@NotNull WatchSportLifecycleState lifecycleState) {
        Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
        return lifecycleState != WatchSportLifecycleState.UNKNOWN;
    }

    public final boolean d(@NotNull WatchCastState castState) {
        Intrinsics.checkNotNullParameter(castState, "castState");
        return castState == WatchCastState.OFF;
    }

    public final boolean e(@NotNull WatchSportLifecycleState lifecycleState, boolean exerciseActive) {
        Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
        return exerciseActive && lifecycleState == WatchSportLifecycleState.UNKNOWN;
    }

    public final boolean f(@NotNull WatchSportLifecycleState lifecycleState) {
        Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
        return lifecycleState == WatchSportLifecycleState.PRE_STOP;
    }

    public final boolean g(@NotNull WatchSportLifecycleState lifecycleState, @NotNull WatchCastState castState) {
        Intrinsics.checkNotNullParameter(lifecycleState, "lifecycleState");
        Intrinsics.checkNotNullParameter(castState, "castState");
        return (lifecycleState == WatchSportLifecycleState.ACTIVE || lifecycleState == WatchSportLifecycleState.PAUSED) && castState == WatchCastState.ON;
    }
}
