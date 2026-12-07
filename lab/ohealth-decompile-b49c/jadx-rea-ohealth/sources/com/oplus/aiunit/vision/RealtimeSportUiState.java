package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.sports.realtimeui.RealtimeLayout;
import com.heytap.sports.realtimeui.RealtimeLayoutProfile;
import com.heytap.sports.realtimeui.RealtimeTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b&\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b8\u0010:\u001a\u0004\b0\u0010;R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b*\u0010<\u001a\u0004\b3\u0010=R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b.\u0010>\u001a\u0004\b(\u0010?R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b@\u0010\u001dR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b2\u00101\u001a\u0004\b,\u0010\u001dR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bA\u0010CR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b@\u0010D\u001a\u0004\b$\u0010E¨\u0006F"}, d2 = {"Lcom/oplus/aiunit/vision/arf;", "", "Lcom/heytap/sports/realtimeui/RealtimeLayout;", TtmlNode.TAG_LAYOUT, "Lcom/oplus/aiunit/vision/uof;", "primaryMetric", "", "secondaryMetrics", "", "sportTitle", "", "sportIconResourceId", "Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "layoutProfile", "Lcom/oplus/aiunit/vision/nof;", "goal", "Lcom/oplus/aiunit/vision/oof;", "gps", "Lcom/oplus/aiunit/vision/lof;", "countdown", "warningText", "disconnectionText", "Lcom/heytap/sports/realtimeui/RealtimeTheme;", "theme", "Lcom/oplus/aiunit/vision/fof;", "controlState", "<init>", "(Lcom/heytap/sports/realtimeui/RealtimeLayout;Lcom/oplus/aiunit/vision/uof;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;Lcom/oplus/aiunit/vision/nof;Lcom/oplus/aiunit/vision/oof;Lcom/oplus/aiunit/vision/lof;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/sports/realtimeui/RealtimeTheme;Lcom/oplus/aiunit/vision/fof;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/sports/realtimeui/RealtimeLayout;", "f", "()Lcom/heytap/sports/realtimeui/RealtimeLayout;", "b", "Lcom/oplus/aiunit/vision/uof;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/uof;", "c", "Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/List;", "d", "Ljava/lang/String;", "k", "e", "Ljava/lang/Integer;", "j", "()Ljava/lang/Integer;", "Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "g", "()Lcom/heytap/sports/realtimeui/RealtimeLayoutProfile;", "Lcom/oplus/aiunit/vision/nof;", "()Lcom/oplus/aiunit/vision/nof;", "Lcom/oplus/aiunit/vision/oof;", "()Lcom/oplus/aiunit/vision/oof;", "Lcom/oplus/aiunit/vision/lof;", "()Lcom/oplus/aiunit/vision/lof;", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/sports/realtimeui/RealtimeTheme;", "()Lcom/heytap/sports/realtimeui/RealtimeTheme;", "Lcom/oplus/aiunit/vision/fof;", "()Lcom/oplus/aiunit/vision/fof;", "sport_realtime_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRealtimeContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimeContracts.kt\ncom/heytap/sports/realtimeui/RealtimeSportUiState\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,210:1\n1563#2:211\n1634#2,3:212\n1#3:215\n*S KotlinDebug\n*F\n+ 1 RealtimeContracts.kt\ncom/heytap/sports/realtimeui/RealtimeSportUiState\n*L\n196#1:211\n196#1:212,3\n*E\n"})
/* renamed from: com.oplus.aiunit.vision.arf, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class RealtimeSportUiState {
    public static final int n = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimeLayout layout;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimeMetricUi primaryMetric;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RealtimeMetricUi> secondaryMetrics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sportTitle;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @Nullable
    public final Integer sportIconResourceId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimeLayoutProfile layoutProfile;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @Nullable
    public final RealtimeGoalUi goal;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @Nullable
    public final RealtimeGpsUi gps;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @Nullable
    public final RealtimeCountdownUi countdown;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    public final String warningText;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @Nullable
    public final String disconnectionText;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimeTheme theme;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final RealtimeControlState controlState;

    public RealtimeSportUiState(@NotNull RealtimeLayout layout, @NotNull RealtimeMetricUi primaryMetric, @NotNull List<RealtimeMetricUi> secondaryMetrics, @NotNull String sportTitle, @Nullable Integer num, @NotNull RealtimeLayoutProfile layoutProfile, @Nullable RealtimeGoalUi realtimeGoalUi, @Nullable RealtimeGpsUi realtimeGpsUi, @Nullable RealtimeCountdownUi realtimeCountdownUi, @Nullable String str, @Nullable String str2, @NotNull RealtimeTheme theme, @NotNull RealtimeControlState controlState) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(primaryMetric, "primaryMetric");
        Intrinsics.checkNotNullParameter(secondaryMetrics, "secondaryMetrics");
        Intrinsics.checkNotNullParameter(sportTitle, "sportTitle");
        Intrinsics.checkNotNullParameter(layoutProfile, "layoutProfile");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(controlState, "controlState");
        this.layout = layout;
        this.primaryMetric = primaryMetric;
        this.secondaryMetrics = secondaryMetrics;
        this.sportTitle = sportTitle;
        this.sportIconResourceId = num;
        this.layoutProfile = layoutProfile;
        this.goal = realtimeGoalUi;
        this.gps = realtimeGpsUi;
        this.countdown = realtimeCountdownUi;
        this.warningText = str;
        this.disconnectionText = str2;
        this.theme = theme;
        this.controlState = controlState;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add(primaryMetric.getKey());
        List<RealtimeMetricUi> list = secondaryMetrics;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((RealtimeMetricUi) it.next()).getKey());
        }
        listCreateListBuilder.addAll(arrayList);
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        if (CollectionsKt.distinct(listBuild).size() != listBuild.size()) {
            throw new IllegalArgumentException("primary and secondary metric keys must be unique");
        }
        if (StringsKt.isBlank(this.sportTitle)) {
            throw new IllegalArgumentException("sportTitle must not be blank");
        }
        String str3 = this.warningText;
        if (str3 != null && StringsKt.isBlank(str3)) {
            throw new IllegalArgumentException("warningText must be null or non-blank");
        }
        String str4 = this.disconnectionText;
        if (str4 != null && StringsKt.isBlank(str4)) {
            throw new IllegalArgumentException("disconnectionText must be null or non-blank");
        }
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final RealtimeControlState getControlState() {
        return this.controlState;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final RealtimeCountdownUi getCountdown() {
        return this.countdown;
    }

    @Nullable
    /* renamed from: c, reason: from getter */
    public final String getDisconnectionText() {
        return this.disconnectionText;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final RealtimeGoalUi getGoal() {
        return this.goal;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final RealtimeGpsUi getGps() {
        return this.gps;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RealtimeSportUiState)) {
            return false;
        }
        RealtimeSportUiState realtimeSportUiState = (RealtimeSportUiState) other;
        return this.layout == realtimeSportUiState.layout && Intrinsics.areEqual(this.primaryMetric, realtimeSportUiState.primaryMetric) && Intrinsics.areEqual(this.secondaryMetrics, realtimeSportUiState.secondaryMetrics) && Intrinsics.areEqual(this.sportTitle, realtimeSportUiState.sportTitle) && Intrinsics.areEqual(this.sportIconResourceId, realtimeSportUiState.sportIconResourceId) && this.layoutProfile == realtimeSportUiState.layoutProfile && Intrinsics.areEqual(this.goal, realtimeSportUiState.goal) && Intrinsics.areEqual(this.gps, realtimeSportUiState.gps) && Intrinsics.areEqual(this.countdown, realtimeSportUiState.countdown) && Intrinsics.areEqual(this.warningText, realtimeSportUiState.warningText) && Intrinsics.areEqual(this.disconnectionText, realtimeSportUiState.disconnectionText) && this.theme == realtimeSportUiState.theme && Intrinsics.areEqual(this.controlState, realtimeSportUiState.controlState);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final RealtimeLayout getLayout() {
        return this.layout;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final RealtimeLayoutProfile getLayoutProfile() {
        return this.layoutProfile;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final RealtimeMetricUi getPrimaryMetric() {
        return this.primaryMetric;
    }

    public int hashCode() {
        int iHashCode = ((((((this.layout.hashCode() * 31) + this.primaryMetric.hashCode()) * 31) + this.secondaryMetrics.hashCode()) * 31) + this.sportTitle.hashCode()) * 31;
        Integer num = this.sportIconResourceId;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.layoutProfile.hashCode()) * 31;
        RealtimeGoalUi realtimeGoalUi = this.goal;
        int iHashCode3 = (iHashCode2 + (realtimeGoalUi == null ? 0 : realtimeGoalUi.hashCode())) * 31;
        RealtimeGpsUi realtimeGpsUi = this.gps;
        int iHashCode4 = (iHashCode3 + (realtimeGpsUi == null ? 0 : realtimeGpsUi.hashCode())) * 31;
        RealtimeCountdownUi realtimeCountdownUi = this.countdown;
        int iHashCode5 = (iHashCode4 + (realtimeCountdownUi == null ? 0 : realtimeCountdownUi.hashCode())) * 31;
        String str = this.warningText;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.disconnectionText;
        return ((((iHashCode6 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.theme.hashCode()) * 31) + this.controlState.hashCode();
    }

    @NotNull
    public final List<RealtimeMetricUi> i() {
        return this.secondaryMetrics;
    }

    @Nullable
    /* renamed from: j, reason: from getter */
    public final Integer getSportIconResourceId() {
        return this.sportIconResourceId;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getSportTitle() {
        return this.sportTitle;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final RealtimeTheme getTheme() {
        return this.theme;
    }

    @Nullable
    /* renamed from: m, reason: from getter */
    public final String getWarningText() {
        return this.warningText;
    }

    @NotNull
    public String toString() {
        return "RealtimeSportUiState(layout=" + this.layout + ", primaryMetric=" + this.primaryMetric + ", secondaryMetrics=" + this.secondaryMetrics + ", sportTitle=" + this.sportTitle + ", sportIconResourceId=" + this.sportIconResourceId + ", layoutProfile=" + this.layoutProfile + ", goal=" + this.goal + ", gps=" + this.gps + ", countdown=" + this.countdown + ", warningText=" + this.warningText + ", disconnectionText=" + this.disconnectionText + ", theme=" + this.theme + ", controlState=" + this.controlState + ")";
    }

    public /* synthetic */ RealtimeSportUiState(RealtimeLayout realtimeLayout, RealtimeMetricUi realtimeMetricUi, List list, String str, Integer num, RealtimeLayoutProfile realtimeLayoutProfile, RealtimeGoalUi realtimeGoalUi, RealtimeGpsUi realtimeGpsUi, RealtimeCountdownUi realtimeCountdownUi, String str2, String str3, RealtimeTheme realtimeTheme, RealtimeControlState realtimeControlState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(realtimeLayout, realtimeMetricUi, list, (i & 8) != 0 ? "--" : str, (i & 16) != 0 ? null : num, (i & 32) != 0 ? RealtimeLayoutProfile.PHONE : realtimeLayoutProfile, (i & 64) != 0 ? null : realtimeGoalUi, (i & 128) != 0 ? null : realtimeGpsUi, (i & 256) != 0 ? null : realtimeCountdownUi, (i & 512) != 0 ? null : str2, (i & 1024) != 0 ? null : str3, (i & 2048) != 0 ? RealtimeTheme.SYSTEM : realtimeTheme, realtimeControlState);
    }
}
