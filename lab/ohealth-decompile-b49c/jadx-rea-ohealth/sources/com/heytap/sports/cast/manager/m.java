package com.heytap.sports.cast.manager;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.cast.manager.k;
import com.oplus.aiunit.vision.SportCastEndLifecycleState;
import com.oplus.aiunit.vision.SportCastEndStateResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\fJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/heytap/sports/cast/manager/m;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/q0k;", "current", "", "skipWaitingNotification", "Lcom/oplus/aiunit/vision/r0k;", "c", "(Lcom/oplus/aiunit/vision/q0k;Z)Lcom/oplus/aiunit/vision/r0k;", "g", "(Lcom/oplus/aiunit/vision/q0k;)Lcom/oplus/aiunit/vision/r0k;", "scheduleDowngrade", "e", "f", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class m {
    @NotNull
    public final SportCastEndStateResult a(@NotNull SportCastEndLifecycleState current) {
        Intrinsics.checkNotNullParameter(current, "current");
        SportCastEndState endState = current.getEndState();
        SportCastEndState sportCastEndState = SportCastEndState.NONE;
        return endState == sportCastEndState ? new SportCastEndStateResult(current, null, 2, null) : new SportCastEndStateResult(current.a(sportCastEndState), CollectionsKt.listOf(k.b.a));
    }

    public final SportCastEndStateResult b(SportCastEndLifecycleState current) {
        return new SportCastEndStateResult(current.a(SportCastEndState.NONE), CollectionsKt.listOf((Object[]) new k[]{k.b.a, k.a.a}));
    }

    @NotNull
    public final SportCastEndStateResult c(@NotNull SportCastEndLifecycleState current, boolean skipWaitingNotification) {
        Intrinsics.checkNotNullParameter(current, "current");
        SportCastEndState endState = current.getEndState();
        SportCastEndState sportCastEndState = SportCastEndState.WAITING_RECORD;
        if (endState == sportCastEndState) {
            return new SportCastEndStateResult(current, null, 2, null);
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(k.b.a);
        listCreateListBuilder.add(k.e.a);
        listCreateListBuilder.add(k.d.a);
        if (!skipWaitingNotification) {
            listCreateListBuilder.add(k.h.a);
            listCreateListBuilder.add(k.g.a);
        }
        return new SportCastEndStateResult(current.a(sportCastEndState), CollectionsKt.build(listCreateListBuilder));
    }

    @NotNull
    public final SportCastEndStateResult d(@NotNull SportCastEndLifecycleState current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return b(current);
    }

    @NotNull
    public final SportCastEndStateResult e(@NotNull SportCastEndLifecycleState current, boolean scheduleDowngrade) {
        Intrinsics.checkNotNullParameter(current, "current");
        SportCastEndState endState = current.getEndState();
        SportCastEndState sportCastEndState = SportCastEndState.RECORD_READY;
        if (endState != sportCastEndState) {
            SportCastEndState endState2 = current.getEndState();
            SportCastEndState sportCastEndState2 = SportCastEndState.RECORD_READY_NORMAL;
            if (endState2 != sportCastEndState2) {
                if (current.getEndState() != SportCastEndState.WAITING_RECORD) {
                    return new SportCastEndStateResult(current, null, 2, null);
                }
                if (!scheduleDowngrade) {
                    sportCastEndState = sportCastEndState2;
                }
                List listCreateListBuilder = CollectionsKt.createListBuilder();
                listCreateListBuilder.add(k.b.a);
                listCreateListBuilder.add(k.d.a);
                listCreateListBuilder.add(k.i.a);
                if (scheduleDowngrade) {
                    listCreateListBuilder.add(k.f.a);
                }
                return new SportCastEndStateResult(current.a(sportCastEndState), CollectionsKt.build(listCreateListBuilder));
            }
        }
        return new SportCastEndStateResult(current, null, 2, null);
    }

    @NotNull
    public final SportCastEndStateResult f(@NotNull SportCastEndLifecycleState current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return current.getEndState() != SportCastEndState.RECORD_READY ? new SportCastEndStateResult(current, null, 2, null) : new SportCastEndStateResult(current.a(SportCastEndState.RECORD_READY_NORMAL), CollectionsKt.listOf(k.c.a));
    }

    @NotNull
    public final SportCastEndStateResult g(@NotNull SportCastEndLifecycleState current) {
        Intrinsics.checkNotNullParameter(current, "current");
        return current.getEndState() != SportCastEndState.WAITING_RECORD ? new SportCastEndStateResult(current, null, 2, null) : b(current);
    }
}
