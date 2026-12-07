package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0003J\u0019\u0010\u0016\u001a\u00020\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u0004\u0018\u00010\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u0003J\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u0003R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\"R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020!0$8\u0006¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010)R\u0016\u0010+\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010)¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/w1k;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/o3p;", "newData", "", "markActive", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/o3p;Z)V", "connected", CmcdData.STREAMING_FORMAT_HLS, "(Z)V", "", "g", "()I", zzfjs.zzad, "d", "(I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "finalData", "e", "(Lcom/oplus/aiunit/vision/o3p;)V", "", "Lcom/oplus/aiunit/vision/h13;", "points", "requestCameraFit", "k", "(Ljava/util/List;Z)Ljava/lang/Integer;", "c", "b", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/oplus/aiunit/vision/x1k;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_state", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "f", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "I", "startCountdownSeed", "trackCameraFitSeed", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastRealtimeStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastRealtimeStateHolder.kt\ncom/heytap/sports/cast/manager/SportCastRealtimeStateHolder\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,126:1\n230#2,5:127\n230#2,5:132\n230#2,5:137\n230#2,5:142\n230#2,5:147\n230#2,5:152\n230#2,5:157\n230#2,5:162\n230#2,5:167\n230#2,5:172\n*S KotlinDebug\n*F\n+ 1 SportCastRealtimeStateHolder.kt\ncom/heytap/sports/cast/manager/SportCastRealtimeStateHolder\n*L\n37#1:127,5\n48#1:132,5\n56#1:137,5\n61#1:142,5\n71#1:147,5\n76#1:152,5\n96#1:157,5\n108#1:162,5\n113#1:167,5\n123#1:172,5\n*E\n"})
/* loaded from: classes7.dex */
public final class w1k {

    @NotNull
    public static final w1k a = new w1k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final MutableStateFlow<SportCastRealtimeUiState> _state;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final StateFlow<SportCastRealtimeUiState> state;

    /* renamed from: d, reason: from kotlin metadata */
    public static int startCountdownSeed;

    /* renamed from: e, reason: from kotlin metadata */
    public static int trackCameraFitSeed;
    public static final int f;

    static {
        MutableStateFlow<SportCastRealtimeUiState> MutableStateFlow = StateFlowKt.MutableStateFlow(new SportCastRealtimeUiState(null, false, null, 0, 0, false, 63, null));
        _state = MutableStateFlow;
        state = FlowKt.asStateFlow(MutableStateFlow);
        f = 8;
    }

    public static /* synthetic */ void j(w1k w1kVar, WatchSportDisplayData watchSportDisplayData, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        w1kVar.i(watchSportDisplayData, z);
    }

    public final void a() {
        SportCastRealtimeUiState value;
        MutableStateFlow<SportCastRealtimeUiState> mutableStateFlow = _state;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, SportCastRealtimeUiState.b(value, null, false, null, 0, 0, false, 55, null)));
    }

    public final void b() {
        MutableStateFlow<SportCastRealtimeUiState> mutableStateFlow = _state;
        do {
        } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), new SportCastRealtimeUiState(null, false, null, 0, 0, false, 63, null)));
    }

    public final void c() {
        SportCastRealtimeUiState value;
        MutableStateFlow<SportCastRealtimeUiState> mutableStateFlow = _state;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, SportCastRealtimeUiState.b(value, null, false, CollectionsKt.emptyList(), 0, 0, false, 43, null)));
    }

    public final void d(int token) {
        SportCastRealtimeUiState value;
        SportCastRealtimeUiState sportCastRealtimeUiStateB;
        MutableStateFlow<SportCastRealtimeUiState> mutableStateFlow = _state;
        do {
            value = mutableStateFlow.getValue();
            sportCastRealtimeUiStateB = value;
            if (token > 0 && sportCastRealtimeUiStateB.getStartCountdownToken() == token) {
                sportCastRealtimeUiStateB = SportCastRealtimeUiState.b(sportCastRealtimeUiStateB, null, false, null, 0, 0, false, 55, null);
            }
        } while (!mutableStateFlow.compareAndSet(value, sportCastRealtimeUiStateB));
    }

    public final void e(@Nullable WatchSportDisplayData finalData) {
        SportCastRealtimeUiState value;
        SportCastRealtimeUiState sportCastRealtimeUiState;
        MutableStateFlow<SportCastRealtimeUiState> mutableStateFlow = _state;
        do {
            value = mutableStateFlow.getValue();
            sportCastRealtimeUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, SportCastRealtimeUiState.b(sportCastRealtimeUiState, finalData == null ? sportCastRealtimeUiState.getData() : finalData, false, null, 0, 0, true, 20, null)));
    }

    @NotNull
    public final StateFlow<SportCastRealtimeUiState> f() {
        return state;
    }

    public final int g() {
        SportCastRealtimeUiState value;
        int i = startCountdownSeed + 1;
        startCountdownSeed = i;
        MutableStateFlow<SportCastRealtimeUiState> mutableStateFlow = _state;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, SportCastRealtimeUiState.b(value, null, false, null, i, 0, false, 55, null)));
        return i;
    }

    public final void h(boolean connected) {
        SportCastRealtimeUiState value;
        SportCastRealtimeUiState sportCastRealtimeUiState;
        MutableStateFlow<SportCastRealtimeUiState> mutableStateFlow = _state;
        do {
            value = mutableStateFlow.getValue();
            sportCastRealtimeUiState = value;
        } while (!mutableStateFlow.compareAndSet(value, SportCastRealtimeUiState.b(sportCastRealtimeUiState, WatchSportDisplayData.b(sportCastRealtimeUiState.getData(), null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, connected, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -1, 32759, null), false, null, 0, 0, false, 62, null)));
    }

    public final void i(@NotNull WatchSportDisplayData newData, boolean markActive) {
        WatchSportDisplayData watchSportDisplayData;
        Intrinsics.checkNotNullParameter(newData, "newData");
        MutableStateFlow<SportCastRealtimeUiState> mutableStateFlow = _state;
        while (true) {
            SportCastRealtimeUiState value = mutableStateFlow.getValue();
            SportCastRealtimeUiState sportCastRealtimeUiStateB = value;
            if (sportCastRealtimeUiStateB.getFrozenForEndWaiting()) {
                watchSportDisplayData = newData;
            } else {
                watchSportDisplayData = newData;
                sportCastRealtimeUiStateB = SportCastRealtimeUiState.b(sportCastRealtimeUiStateB, watchSportDisplayData, markActive ? true : sportCastRealtimeUiStateB.getActive(), null, 0, 0, false, 60, null);
            }
            if (mutableStateFlow.compareAndSet(value, sportCastRealtimeUiStateB)) {
                return;
            } else {
                newData = watchSportDisplayData;
            }
        }
    }

    @Nullable
    public final Integer k(@NotNull List<CastTrackPoint> points, boolean requestCameraFit) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(points, "points");
        if (requestCameraFit) {
            int i = trackCameraFitSeed + 1;
            trackCameraFitSeed = i;
            numValueOf = Integer.valueOf(i);
        } else {
            numValueOf = null;
        }
        MutableStateFlow<SportCastRealtimeUiState> mutableStateFlow = _state;
        while (true) {
            SportCastRealtimeUiState value = mutableStateFlow.getValue();
            SportCastRealtimeUiState sportCastRealtimeUiState = value;
            List<CastTrackPoint> list = points;
            if (mutableStateFlow.compareAndSet(value, SportCastRealtimeUiState.b(sportCastRealtimeUiState, null, false, list, 0, numValueOf != null ? numValueOf.intValue() : sportCastRealtimeUiState.getTrackCameraFitToken(), false, 43, null))) {
                return numValueOf;
            }
            points = list;
        }
    }
}
