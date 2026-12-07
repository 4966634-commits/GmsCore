package com.heytap.sports.cast.notification;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.TrackMetadataStat;
import com.heytap.health.sport.ISportRecordQueryService;
import com.heytap.sports.cast.data.SportPrimaryMetric;
import com.heytap.sports.sportcast.R$string;
import com.oplus.aiunit.vision.SportRecordEndSummary;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.e13;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i8k;
import com.oplus.aiunit.vision.tyk;
import com.oplus.aiunit.vision.u1;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001:\u0002%\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010 J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/heytap/sports/cast/notification/a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/o3p;", "data", "Lcom/heytap/sports/cast/notification/a$b;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3p;)Lcom/heytap/sports/cast/notification/a$b;", "Lcom/heytap/sports/cast/notification/a$a;", "g", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3p;)Lcom/heytap/sports/cast/notification/a$a;", "Lcom/heytap/databaseengine/model/TrackMetadataStat;", "record", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;Lcom/heytap/databaseengine/model/TrackMetadataStat;)Lcom/heytap/sports/cast/notification/a$a;", "frozen", "f", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3p;Lcom/heytap/databaseengine/model/TrackMetadataStat;)Lcom/heytap/sports/cast/notification/a$a;", "", "omitDuration", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/o3p;Z)Ljava/lang/String;", "d", "()Ljava/lang/String;", "", "sportMode", "deviceSportName", "c", "(Landroid/content/Context;ILjava/lang/String;)Ljava/lang/String;", "resId", "fallback", "e", "Lcom/heytap/health/sport/ISportRecordQueryService;", "b", "()Lcom/heytap/health/sport/ISportRecordQueryService;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEndStateNotificationContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EndStateNotificationContent.kt\ncom/heytap/sports/cast/notification/EndStateNotificationContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,181:1\n1#2:182\n*E\n"})
/* loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/heytap/sports/cast/notification/a$a;", "", "", "chipText", "sportName", "primaryText", "secondaryText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "d", "c", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.notification.a$a, reason: collision with other inner class name and from toString */
    public static final /* data */ class ViewRecordContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String chipText;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sportName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primaryText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String secondaryText;

        public ViewRecordContent(@NotNull String chipText, @NotNull String sportName, @NotNull String primaryText, @NotNull String secondaryText) {
            Intrinsics.checkNotNullParameter(chipText, "chipText");
            Intrinsics.checkNotNullParameter(sportName, "sportName");
            Intrinsics.checkNotNullParameter(primaryText, "primaryText");
            Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
            this.chipText = chipText;
            this.sportName = sportName;
            this.primaryText = primaryText;
            this.secondaryText = secondaryText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getChipText() {
            return this.chipText;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPrimaryText() {
            return this.primaryText;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSecondaryText() {
            return this.secondaryText;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getSportName() {
            return this.sportName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewRecordContent)) {
                return false;
            }
            ViewRecordContent viewRecordContent = (ViewRecordContent) other;
            return Intrinsics.areEqual(this.chipText, viewRecordContent.chipText) && Intrinsics.areEqual(this.sportName, viewRecordContent.sportName) && Intrinsics.areEqual(this.primaryText, viewRecordContent.primaryText) && Intrinsics.areEqual(this.secondaryText, viewRecordContent.secondaryText);
        }

        public int hashCode() {
            return (((((this.chipText.hashCode() * 31) + this.sportName.hashCode()) * 31) + this.primaryText.hashCode()) * 31) + this.secondaryText.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewRecordContent(chipText=" + this.chipText + ", sportName=" + this.sportName + ", primaryText=" + this.primaryText + ", secondaryText=" + this.secondaryText + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/heytap/sports/cast/notification/a$b;", "", "", "chipText", "titleText", "subtitleText", "sportName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "d", "getSportName", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.notification.a$b, reason: from toString */
    public static final /* data */ class WaitingContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String chipText;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String titleText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subtitleText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sportName;

        public WaitingContent(@NotNull String chipText, @NotNull String titleText, @NotNull String subtitleText, @NotNull String sportName) {
            Intrinsics.checkNotNullParameter(chipText, "chipText");
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            Intrinsics.checkNotNullParameter(subtitleText, "subtitleText");
            Intrinsics.checkNotNullParameter(sportName, "sportName");
            this.chipText = chipText;
            this.titleText = titleText;
            this.subtitleText = subtitleText;
            this.sportName = sportName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getChipText() {
            return this.chipText;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSubtitleText() {
            return this.subtitleText;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTitleText() {
            return this.titleText;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WaitingContent)) {
                return false;
            }
            WaitingContent waitingContent = (WaitingContent) other;
            return Intrinsics.areEqual(this.chipText, waitingContent.chipText) && Intrinsics.areEqual(this.titleText, waitingContent.titleText) && Intrinsics.areEqual(this.subtitleText, waitingContent.subtitleText) && Intrinsics.areEqual(this.sportName, waitingContent.sportName);
        }

        public int hashCode() {
            return (((((this.chipText.hashCode() * 31) + this.titleText.hashCode()) * 31) + this.subtitleText.hashCode()) * 31) + this.sportName.hashCode();
        }

        @NotNull
        public String toString() {
            return "WaitingContent(chipText=" + this.chipText + ", titleText=" + this.titleText + ", subtitleText=" + this.subtitleText + ", sportName=" + this.sportName + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportPrimaryMetric.values().length];
            try {
                iArr[SportPrimaryMetric.DISTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportPrimaryMetric.HEART_RATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportPrimaryMetric.DURATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final String a(WatchSportDisplayData data, boolean omitDuration) {
        Pair<String, String> pairC;
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        if (!omitDuration) {
            listCreateListBuilder.add(data.getDuration());
        }
        if (data.getShowPace() && !StringsKt.isBlank(data.getPace()) && !Intrinsics.areEqual(data.getPace(), "--") && !Intrinsics.areEqual(data.getPace(), "--'--\"")) {
            listCreateListBuilder.add(data.getPace());
        } else if (data.getShowSpeed() && !StringsKt.isBlank(data.getSpeed()) && !Intrinsics.areEqual(data.getSpeed(), "---") && !Intrinsics.areEqual(data.getSpeed(), "--")) {
            listCreateListBuilder.add(data.getSpeed());
        }
        String calories = data.getCalories();
        if (!StringsKt.isBlank(calories) && !Intrinsics.areEqual(calories, "---")) {
            try {
                pairC = tyk.a.c(calories);
            } catch (Throwable unused) {
                pairC = TuplesKt.to(calories, "千卡");
            }
            listCreateListBuilder.add(pairC.component1() + " " + pairC.component2());
        }
        return CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), " · ", null, null, 0, null, null, 62, null);
    }

    public final ISportRecordQueryService b() {
        try {
            Object objNavigation = u1.c().a("/sports/SportRecordQueryService").navigation();
            if (objNavigation instanceof ISportRecordQueryService) {
                return (ISportRecordQueryService) objNavigation;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final String c(Context context, int sportMode, String deviceSportName) {
        try {
            return i8k.a.a(context, sportMode, deviceSportName);
        } catch (Exception unused) {
            return "Sport";
        }
    }

    public final String d() {
        try {
            return e13.a.b();
        } catch (Throwable unused) {
            return "公里";
        }
    }

    public final String e(Context context, int resId, String fallback) {
        try {
            String string = context.getString(resId);
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception unused) {
            return fallback;
        }
    }

    @NotNull
    public final ViewRecordContent f(@NotNull Context context, @Nullable WatchSportDisplayData frozen, @Nullable TrackMetadataStat record) {
        ViewRecordContent viewRecordContentH;
        Intrinsics.checkNotNullParameter(context, "context");
        if (record == null || (viewRecordContentH = h(context, record)) == null) {
            return g(context, frozen == null ? new WatchSportDisplayData(null, null, 0, null, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0, null, false, null, 0, false, false, false, false, false, false, false, false, false, null, false, false, false, 0, 0, 0, 0, null, 0, 0, 0, null, -1, 32767, null) : frozen);
        }
        return viewRecordContentH;
    }

    @NotNull
    public final ViewRecordContent g(@NotNull Context context, @NotNull WatchSportDisplayData data) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        String strC = c(context, data.getSportMode(), data.getDeviceSportName());
        SportPrimaryMetric sportPrimaryMetricR = tyk.a.r(data.getSportMode(), data.getIsFatBurnMode());
        boolean z = sportPrimaryMetricR == SportPrimaryMetric.DURATION;
        int i = c.$EnumSwitchMapping$0[sportPrimaryMetricR.ordinal()];
        if (i == 1) {
            string = StringsKt.trim((CharSequence) (data.getDistance() + " " + d())).toString();
        } else if (i == 2) {
            string = data.getHeartRate();
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            string = data.getDuration();
        }
        return new ViewRecordContent(e(context, R$string.sport_cast_watch_notification_view_record, "查看记录"), strC, string, a(data, z));
    }

    @Nullable
    public final ViewRecordContent h(@NotNull Context context, @NotNull TrackMetadataStat record) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(record, "record");
        ISportRecordQueryService iSportRecordQueryServiceB = b();
        if (iSportRecordQueryServiceB == null) {
            return null;
        }
        try {
            SportRecordEndSummary sportRecordEndSummaryK1 = iSportRecordQueryServiceB.K1(context, record);
            return new ViewRecordContent(e(context, R$string.sport_cast_watch_notification_view_record, "查看记录"), sportRecordEndSummaryK1.getSportName(), sportRecordEndSummaryK1.getPrimaryText(), sportRecordEndSummaryK1.getSecondaryText());
        } catch (Exception e) {
            f2b.v("SportCastEndState", "viewRecordFromStat format failed: " + e.getMessage());
            return null;
        }
    }

    @NotNull
    public final WaitingContent i(@NotNull Context context, @NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        String strC = c(context, data.getSportMode(), data.getDeviceSportName());
        String strE = e(context, R$string.sport_cast_livealert_syncing_record, "同步记录中");
        return new WaitingContent(strE, strE, StringsKt.trim((CharSequence) (strC + " " + data.getDuration())).toString(), strC);
    }
}
