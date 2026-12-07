package com.heytap.sports.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0081\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0014B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001cR\u0011\u0010 \u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\"\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b!\u0010\u001f¨\u0006#"}, d2 = {"Lcom/heytap/sports/cast/b;", "", "", "displayS", "displayT", "bloom", "Lcom/heytap/sports/cast/a;", "liveWeights", "<init>", "(FFFLcom/heytap/sports/cast/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, UserInfo.SEX_FEMALE, "b", "()F", "c", "d", "Lcom/heytap/sports/cast/a;", "e", "()Lcom/heytap/sports/cast/a;", "drawWeights", "g", "()Z", "isLive", "f", "isDisplayOptimal", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.heytap.sports.cast.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class FatMaxType1Frame {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float displayS;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float displayT;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float bloom;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @Nullable
    public final FatMaxTrackWeights liveWeights;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/cast/b$a;", "", "<init>", "()V", "", "optimal", "", CmcdData.STREAMING_FORMAT_SS, "t", "Lcom/heytap/sports/cast/b;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ZFF)Lcom/heytap/sports/cast/b;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FatMaxType1Frame a(boolean optimal, float s, float t) {
            return new FatMaxType1Frame(s, t, optimal ? 1.0f : 0.0f, null);
        }

        public Companion() {
        }
    }

    public FatMaxType1Frame(float f, float f2, float f3, @Nullable FatMaxTrackWeights fatMaxTrackWeights) {
        this.displayS = f;
        this.displayT = f2;
        this.bloom = f3;
        this.liveWeights = fatMaxTrackWeights;
    }

    /* renamed from: a, reason: from getter */
    public final float getBloom() {
        return this.bloom;
    }

    /* renamed from: b, reason: from getter */
    public final float getDisplayS() {
        return this.displayS;
    }

    /* renamed from: c, reason: from getter */
    public final float getDisplayT() {
        return this.displayT;
    }

    @NotNull
    public final FatMaxTrackWeights d() {
        FatMaxTrackWeights fatMaxTrackWeights = this.liveWeights;
        return fatMaxTrackWeights == null ? FatMaxTrackWeights.INSTANCE.a(this.displayT) : fatMaxTrackWeights;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final FatMaxTrackWeights getLiveWeights() {
        return this.liveWeights;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FatMaxType1Frame)) {
            return false;
        }
        FatMaxType1Frame fatMaxType1Frame = (FatMaxType1Frame) other;
        return Float.compare(this.displayS, fatMaxType1Frame.displayS) == 0 && Float.compare(this.displayT, fatMaxType1Frame.displayT) == 0 && Float.compare(this.bloom, fatMaxType1Frame.bloom) == 0 && Intrinsics.areEqual(this.liveWeights, fatMaxType1Frame.liveWeights);
    }

    public final boolean f() {
        return this.displayT < 0.5f;
    }

    public final boolean g() {
        return this.liveWeights != null;
    }

    public int hashCode() {
        int iHashCode = ((((Float.hashCode(this.displayS) * 31) + Float.hashCode(this.displayT)) * 31) + Float.hashCode(this.bloom)) * 31;
        FatMaxTrackWeights fatMaxTrackWeights = this.liveWeights;
        return iHashCode + (fatMaxTrackWeights == null ? 0 : fatMaxTrackWeights.hashCode());
    }

    @NotNull
    public String toString() {
        return "FatMaxType1Frame(displayS=" + this.displayS + ", displayT=" + this.displayT + ", bloom=" + this.bloom + ", liveWeights=" + this.liveWeights + ")";
    }
}
