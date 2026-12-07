package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0006\u0010\u0007J,\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/txn;", "PB", "", "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "state", "data", "<init>", "(Lcom/heytap/health/base/view/exceptionview/DevicePageType;Ljava/lang/Object;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/base/view/exceptionview/DevicePageType;Ljava/lang/Object;)Lcom/oplus/aiunit/vision/txn;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "d", "()Lcom/heytap/health/base/view/exceptionview/DevicePageType;", "b", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.txn, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class UIState<PB> {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final DevicePageType state;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @Nullable
    public final PB data;

    public UIState(@NotNull DevicePageType state, @Nullable PB pb) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.state = state;
        this.data = pb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UIState b(UIState uIState, DevicePageType devicePageType, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            devicePageType = uIState.state;
        }
        if ((i & 2) != 0) {
            obj = uIState.data;
        }
        return uIState.a(devicePageType, obj);
    }

    @NotNull
    public final UIState<PB> a(@NotNull DevicePageType state, @Nullable PB data) {
        Intrinsics.checkNotNullParameter(state, "state");
        return new UIState<>(state, data);
    }

    @Nullable
    public final PB c() {
        return this.data;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final DevicePageType getState() {
        return this.state;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UIState)) {
            return false;
        }
        UIState uIState = (UIState) other;
        return this.state == uIState.state && Intrinsics.areEqual(this.data, uIState.data);
    }

    public int hashCode() {
        int iHashCode = this.state.hashCode() * 31;
        PB pb = this.data;
        return iHashCode + (pb == null ? 0 : pb.hashCode());
    }

    @NotNull
    public String toString() {
        return "UIState(state=" + this.state + ", data=" + this.data + ")";
    }

    public /* synthetic */ UIState(DevicePageType devicePageType, Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(devicePageType, (i & 2) != 0 ? null : obj);
    }
}
