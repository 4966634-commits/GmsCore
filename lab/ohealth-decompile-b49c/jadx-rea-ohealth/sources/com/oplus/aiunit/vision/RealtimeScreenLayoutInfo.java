package com.oplus.aiunit.vision;

import androidx.compose.ui.unit.Dp;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.realtimeui.RealtimeLayoutProfile;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\b\u0082\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\"\u0010+R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010,\u001a\u0004\b&\u0010-R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b#\u0010.\u001a\u0004\b)\u0010/R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b0\u0010,\u001a\u0004\b1\u0010-¨\u00062"}, d2 = {"Lcom/oplus/aiunit/vision/wof;", "", "", "hasMap", "Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "layoutProfile", "isLandscapeTablet", "usesTabletChrome", "Lcom/oplus/aiunit/vision/drf;", "phoneMapSpec", "Landroidx/compose/ui/unit/Dp;", "phoneMapHeight", "tabletMapWidth", "Lcom/oplus/aiunit/vision/brf;", "tabletSpec", "", "viewportHeightDp", "<init>", "(ZLcom/heytap/sports/realtimeui/RealtimeLayoutProfile;ZZLcom/oplus/aiunit/vision/drf;Landroidx/compose/ui/unit/Dp;FLcom/oplus/aiunit/vision/brf;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "()Z", "b", "Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "()Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "c", CmcdData.STREAMING_FORMAT_HLS, "d", "g", "e", "Lcom/oplus/aiunit/vision/drf;", "()Lcom/oplus/aiunit/vision/drf;", "f", "Landroidx/compose/ui/unit/Dp;", "()Landroidx/compose/ui/unit/Dp;", UserInfo.SEX_FEMALE, "()F", "Lcom/oplus/aiunit/vision/brf;", "()Lcom/oplus/aiunit/vision/brf;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "getViewportHeightDp", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.wof, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeScreenLayoutInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean hasMap;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimeLayoutProfile layoutProfile;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isLandscapeTablet;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean usesTabletChrome;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final RealtimeTrackPhoneLayoutSpec phoneMapSpec;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @Nullable
    public final Dp phoneMapHeight;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final float tabletMapWidth;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimeTabletLayoutSpec tabletSpec;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final float viewportHeightDp;

    public /* synthetic */ RealtimeScreenLayoutInfo(boolean z, RealtimeLayoutProfile realtimeLayoutProfile, boolean z2, boolean z3, RealtimeTrackPhoneLayoutSpec realtimeTrackPhoneLayoutSpec, Dp dp, float f, RealtimeTabletLayoutSpec realtimeTabletLayoutSpec, float f2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, realtimeLayoutProfile, z2, z3, realtimeTrackPhoneLayoutSpec, dp, f, realtimeTabletLayoutSpec, f2);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getHasMap() {
        return this.hasMap;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final RealtimeLayoutProfile getLayoutProfile() {
        return this.layoutProfile;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final Dp getPhoneMapHeight() {
        return this.phoneMapHeight;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final RealtimeTrackPhoneLayoutSpec getPhoneMapSpec() {
        return this.phoneMapSpec;
    }

    /* renamed from: e, reason: from getter */
    public final float getTabletMapWidth() {
        return this.tabletMapWidth;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeScreenLayoutInfo)) {
            return false;
        }
        RealtimeScreenLayoutInfo realtimeScreenLayoutInfo = (RealtimeScreenLayoutInfo) other;
        return this.hasMap == realtimeScreenLayoutInfo.hasMap && this.layoutProfile == realtimeScreenLayoutInfo.layoutProfile && this.isLandscapeTablet == realtimeScreenLayoutInfo.isLandscapeTablet && this.usesTabletChrome == realtimeScreenLayoutInfo.usesTabletChrome && Intrinsics.areEqual(this.phoneMapSpec, realtimeScreenLayoutInfo.phoneMapSpec) && Intrinsics.areEqual(this.phoneMapHeight, realtimeScreenLayoutInfo.phoneMapHeight) && Dp.m4375equalsimpl0(this.tabletMapWidth, realtimeScreenLayoutInfo.tabletMapWidth) && Intrinsics.areEqual(this.tabletSpec, realtimeScreenLayoutInfo.tabletSpec) && Float.compare(this.viewportHeightDp, realtimeScreenLayoutInfo.viewportHeightDp) == 0;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final RealtimeTabletLayoutSpec getTabletSpec() {
        return this.tabletSpec;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getUsesTabletChrome() {
        return this.usesTabletChrome;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsLandscapeTablet() {
        return this.isLandscapeTablet;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.hasMap) * 31) + this.layoutProfile.hashCode()) * 31) + Boolean.hashCode(this.isLandscapeTablet)) * 31) + Boolean.hashCode(this.usesTabletChrome)) * 31;
        RealtimeTrackPhoneLayoutSpec realtimeTrackPhoneLayoutSpec = this.phoneMapSpec;
        int iHashCode2 = (iHashCode + (realtimeTrackPhoneLayoutSpec == null ? 0 : realtimeTrackPhoneLayoutSpec.hashCode())) * 31;
        Dp dp = this.phoneMapHeight;
        return ((((((iHashCode2 + (dp != null ? Dp.m4376hashCodeimpl(dp.m4384unboximpl()) : 0)) * 31) + Dp.m4376hashCodeimpl(this.tabletMapWidth)) * 31) + this.tabletSpec.hashCode()) * 31) + Float.hashCode(this.viewportHeightDp);
    }

    @NotNull
    public String toString() {
        return "RealtimeScreenLayoutInfo(hasMap=" + this.hasMap + ", layoutProfile=" + this.layoutProfile + ", isLandscapeTablet=" + this.isLandscapeTablet + ", usesTabletChrome=" + this.usesTabletChrome + ", phoneMapSpec=" + this.phoneMapSpec + ", phoneMapHeight=" + this.phoneMapHeight + ", tabletMapWidth=" + Dp.m4381toStringimpl(this.tabletMapWidth) + ", tabletSpec=" + this.tabletSpec + ", viewportHeightDp=" + this.viewportHeightDp + ")";
    }

    public RealtimeScreenLayoutInfo(boolean z, RealtimeLayoutProfile layoutProfile, boolean z2, boolean z3, RealtimeTrackPhoneLayoutSpec realtimeTrackPhoneLayoutSpec, Dp dp, float f, RealtimeTabletLayoutSpec tabletSpec, float f2) {
        Intrinsics.checkNotNullParameter(layoutProfile, "layoutProfile");
        Intrinsics.checkNotNullParameter(tabletSpec, "tabletSpec");
        this.hasMap = z;
        this.layoutProfile = layoutProfile;
        this.isLandscapeTablet = z2;
        this.usesTabletChrome = z3;
        this.phoneMapSpec = realtimeTrackPhoneLayoutSpec;
        this.phoneMapHeight = dp;
        this.tabletMapWidth = f;
        this.tabletSpec = tabletSpec;
        this.viewportHeightDp = f2;
    }
}
