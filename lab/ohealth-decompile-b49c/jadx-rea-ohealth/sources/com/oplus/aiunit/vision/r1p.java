package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.constant.Constants;
import com.heytap.sports.cast.realtime.WatchRealtimeActionStage;
import com.heytap.sports.realtimeui.RealtimeAction;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\b\u0001\u0018\u0000 \u00132\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u00118F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/r1p;", "", "<init>", "()V", "Lcom/heytap/sports/realtimeui/RealtimeAction;", Constants.EXTRA_INTENT_ACTION, "Lcom/oplus/aiunit/vision/o1p;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/realtimeui/RealtimeAction;)Lcom/oplus/aiunit/vision/o1p;", "", "isPaused", "f", "(Z)Z", "Lcom/oplus/aiunit/vision/p1p;", "resolution", "g", "(Lcom/oplus/aiunit/vision/p1p;)Z", "", zzfjs.zzad, "b", "(J)Z", "c", "()Z", "Lcom/oplus/aiunit/vision/o1p;", "pendingRequest", "d", "()Lcom/heytap/sports/realtimeui/RealtimeAction;", "pendingAction", "e", "()Ljava/lang/Long;", "pendingToken", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class r1p {
    public static final int c = 8;

    @NotNull
    public static final AtomicLong d = new AtomicLong(0);

    @NotNull
    public static final Set<RealtimeAction> e = SetsKt.setOf((Object[]) new RealtimeAction[]{RealtimeAction.PAUSE, RealtimeAction.RESUME, RealtimeAction.REQUEST_END});

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public WatchRealtimeActionRequest pendingRequest;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RealtimeAction.values().length];
            try {
                iArr[RealtimeAction.PAUSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RealtimeAction.RESUME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RealtimeAction.REQUEST_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Nullable
    public final WatchRealtimeActionRequest a(@NotNull RealtimeAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.pendingRequest != null || !e.contains(action)) {
            return null;
        }
        WatchRealtimeActionRequest watchRealtimeActionRequest = new WatchRealtimeActionRequest(d.incrementAndGet(), action);
        this.pendingRequest = watchRealtimeActionRequest;
        return watchRealtimeActionRequest;
    }

    public final boolean b(long token) {
        WatchRealtimeActionRequest watchRealtimeActionRequest = this.pendingRequest;
        if (watchRealtimeActionRequest == null || watchRealtimeActionRequest.getToken() != token) {
            return false;
        }
        this.pendingRequest = null;
        return true;
    }

    public final boolean c() {
        if (this.pendingRequest == null) {
            return false;
        }
        this.pendingRequest = null;
        return true;
    }

    @Nullable
    public final RealtimeAction d() {
        WatchRealtimeActionRequest watchRealtimeActionRequest = this.pendingRequest;
        if (watchRealtimeActionRequest != null) {
            return watchRealtimeActionRequest.getAction();
        }
        return null;
    }

    @Nullable
    public final Long e() {
        WatchRealtimeActionRequest watchRealtimeActionRequest = this.pendingRequest;
        if (watchRealtimeActionRequest != null) {
            return Long.valueOf(watchRealtimeActionRequest.getToken());
        }
        return null;
    }

    public final boolean f(boolean isPaused) {
        WatchRealtimeActionRequest watchRealtimeActionRequest = this.pendingRequest;
        RealtimeAction action = watchRealtimeActionRequest != null ? watchRealtimeActionRequest.getAction() : null;
        int i = action == null ? -1 : b.$EnumSwitchMapping$0[action.ordinal()];
        if (i != 1) {
            isPaused = i == 2 && !isPaused;
        }
        if (isPaused) {
            this.pendingRequest = null;
        }
        return isPaused;
    }

    public final boolean g(@NotNull WatchRealtimeActionResolution resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        WatchRealtimeActionRequest watchRealtimeActionRequest = this.pendingRequest;
        if (watchRealtimeActionRequest == null || watchRealtimeActionRequest.getToken() != resolution.getToken()) {
            return false;
        }
        int i = b.$EnumSwitchMapping$0[watchRealtimeActionRequest.getAction().ordinal()];
        if (i == 1 || i == 2) {
            if (!resolution.getSuccess()) {
                this.pendingRequest = null;
            }
        } else {
            if (i != 3) {
                return false;
            }
            if (resolution.getStage() != WatchRealtimeActionStage.PRE_END || !resolution.getSuccess()) {
                this.pendingRequest = null;
            }
        }
        return true;
    }
}
