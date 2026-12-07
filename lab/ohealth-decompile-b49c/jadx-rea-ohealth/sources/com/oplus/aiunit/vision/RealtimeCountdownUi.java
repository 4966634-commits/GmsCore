package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u0013\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/oplus/aiunit/vision/lof;", "", "", zzfjs.zzad, "", "value", "", "animate", "consumeOnCompletion", "<init>", "(JLjava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "c", "()J", "b", "Ljava/lang/String;", "d", "Z", "()Z", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealtimeContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimeContracts.kt\ncom/heytap/sports/realtimeui/RealtimeCountdownUi\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n1#2:211\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.lof, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeCountdownUi {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long token;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String value;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean animate;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean consumeOnCompletion;

    public RealtimeCountdownUi(long j, @NotNull String value, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.token = j;
        this.value = value;
        this.animate = z;
        this.consumeOnCompletion = z2;
        if (j < 0) {
            throw new IllegalArgumentException("token must not be negative");
        }
        if (StringsKt.isBlank(value)) {
            throw new IllegalArgumentException("value must not be blank");
        }
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAnimate() {
        return this.animate;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getConsumeOnCompletion() {
        return this.consumeOnCompletion;
    }

    /* renamed from: c, reason: from getter */
    public final long getToken() {
        return this.token;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeCountdownUi)) {
            return false;
        }
        RealtimeCountdownUi realtimeCountdownUi = (RealtimeCountdownUi) other;
        return this.token == realtimeCountdownUi.token && Intrinsics.areEqual(this.value, realtimeCountdownUi.value) && this.animate == realtimeCountdownUi.animate && this.consumeOnCompletion == realtimeCountdownUi.consumeOnCompletion;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.token) * 31) + this.value.hashCode()) * 31) + Boolean.hashCode(this.animate)) * 31) + Boolean.hashCode(this.consumeOnCompletion);
    }

    @NotNull
    public String toString() {
        return "RealtimeCountdownUi(token=" + this.token + ", value=" + this.value + ", animate=" + this.animate + ", consumeOnCompletion=" + this.consumeOnCompletion + ")";
    }

    public /* synthetic */ RealtimeCountdownUi(long j, String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i & 4) != 0 ? true : z, (i & 8) != 0 ? true : z2);
    }
}
