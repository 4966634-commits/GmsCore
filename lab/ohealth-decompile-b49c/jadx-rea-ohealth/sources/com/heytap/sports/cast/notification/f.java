package com.heytap.sports.cast.notification;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Build;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import com.heytap.sports.cast.notification.NotificationHrZonePolicy;
import com.heytap.sports.sportcast.R$drawable;
import com.heytap.sports.sportcast.R$string;
import com.oplus.aiunit.vision.SportIconBackgroundSpec;
import com.oplus.aiunit.vision.SportNotificationPersistenceFlags;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.a3k;
import com.oplus.aiunit.vision.e5k;
import com.oplus.aiunit.vision.efr;
import com.oplus.aiunit.vision.i8k;
import com.oplus.aiunit.vision.ixk;
import com.oplus.aiunit.vision.jek;
import com.oplus.aiunit.vision.jxk;
import com.oplus.aiunit.vision.l5d;
import com.oplus.aiunit.vision.rfk;
import com.oplus.aiunit.vision.uxk;
import com.oplus.aiunit.vision.wh9;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 Z2\u00020\u0001:\u0003/LNB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJg\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b'\u0010(JO\u0010)\u001a\u0004\u0018\u00010&2\u0006\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\r\u001a\u00020\u000bH\u0007¢\u0006\u0004\b)\u0010*J+\u0010/\u001a\u00020.2\u0006\u0010+\u001a\u00020&2\b\b\u0002\u0010,\u001a\u00020\u000b2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b/\u00100J\u0091\u0001\u00109\u001a\u00020.2\u0006\u0010+\u001a\u00020&2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020\u000b2\b\b\u0002\u00103\u001a\u00020\u000b2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00062\u0006\u0010$\u001a\u00020\u000b2\b\b\u0002\u00108\u001a\u00020\u000b¢\u0006\u0004\b9\u0010:J\u001f\u0010@\u001a\u00020?2\u0006\u0010<\u001a\u00020;2\b\b\u0002\u0010>\u001a\u00020=¢\u0006\u0004\b@\u0010AJ?\u0010B\u001a\u00020.2\u0006\u0010+\u001a\u00020&2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010$\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000bH\u0002¢\u0006\u0004\bB\u0010CJ/\u0010D\u001a\u00020.2\u0006\u0010+\u001a\u00020&2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\bD\u0010EJG\u0010F\u001a\u00020.2\u0006\u0010+\u001a\u00020&2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u000bH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020?H\u0002¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020?H\u0002¢\u0006\u0004\bJ\u0010IJ\u001f\u0010K\u001a\u00020?2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\bK\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u0019\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001b\u0010R\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010P\u001a\u0004\bQ\u0010IR\u001b\u0010U\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010P\u001a\u0004\bT\u0010IR0\u0010Y\u001a\u001e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020?0Vj\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020?`W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010X¨\u0006["}, d2 = {"Lcom/heytap/sports/cast/notification/f;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "sportName", "hrZoneInfo", "Lcom/oplus/aiunit/vision/o3p;", "data", "", "alwaysHideTracker", "canPostPromoted", "Lcom/heytap/sports/cast/notification/f$c;", "r", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/o3p;ZZ)Lcom/heytap/sports/cast/notification/f$c;", "titleText", "subtitleText", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;Ljava/lang/String;Z)Lcom/heytap/sports/cast/notification/f$c;", "primaryText", "secondaryText", "t", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/heytap/sports/cast/notification/f$c;", "isColorOS16", "supportCustomCard", "u", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)Lcom/heytap/sports/cast/notification/f$c;", DBHealthReviewPlan.TITLE, "subText", "contentText", "Lcom/heytap/sports/cast/notification/f$a;", "intents", "", "createdAtMillis", "isCourseProjectionActive", "showActions", "Landroid/app/Notification;", "k", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/o3p;Lcom/heytap/sports/cast/notification/f$a;JZZZZ)Landroid/app/Notification;", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/o3p;Lcom/heytap/sports/cast/notification/f$a;JZ)Landroid/app/Notification;", "notification", "promoted", "chipText", "", "c", "(Landroid/app/Notification;ZLjava/lang/String;)V", "attachFluidCloudCard", "attachEndWaitingCard", "attachViewRecordCard", "endWaitingSubtitle", "viewRecordPrimary", "viewRecordSecondary", "viewRecordChip", "requestTransientPanelExpand", "e", "(Landroid/app/Notification;Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;Lcom/heytap/sports/cast/notification/f$a;ZZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "", "iconRes", "Lcom/oplus/aiunit/vision/pdk;", "bgSpec", "Landroid/graphics/drawable/Icon;", "o", "(ILcom/oplus/aiunit/vision/pdk;)Landroid/graphics/drawable/Icon;", "g", "(Landroid/app/Notification;Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;Lcom/heytap/sports/cast/notification/f$a;ZZ)V", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/app/Notification;Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/app/Notification;Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", CmcdData.OBJECT_TYPE_MANIFEST, "()Landroid/graphics/drawable/Icon;", "n", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Z", "Lkotlin/Lazy;", TtmlNode.TAG_P, "trackerIcon", "d", "q", "transparentTrackerIcon", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "smallIconCache", "f", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportWatchLiveNotificationBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportWatchLiveNotificationBuilder.kt\ncom/heytap/sports/cast/notification/SportWatchLiveNotificationBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,574:1\n1#2:575\n774#3:576\n865#3,2:577\n774#3:579\n865#3,2:580\n95#4:582\n95#4:583\n*S KotlinDebug\n*F\n+ 1 SportWatchLiveNotificationBuilder.kt\ncom/heytap/sports/cast/notification/SportWatchLiveNotificationBuilder\n*L\n175#1:576\n175#1:577,2\n182#1:579\n182#1:580,2\n533#1:582\n541#1:583\n*E\n"})
/* loaded from: classes7.dex */
public final class f {
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isColorOS16;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackerIcon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy transparentTrackerIcon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Integer, Icon> smallIconCache;

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b\u001d\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u0019¨\u0006!"}, d2 = {"Lcom/heytap/sports/cast/notification/f$a;", "", "Landroid/app/PendingIntent;", DataCollection.CONTENT, "delete", "pauseResume", "fluidCloudPauseResume", "switchFloat", "fluidCloudSwitchFloat", "lockscreenCardSwitchFloat", "noOp", "<init>", "(Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/app/PendingIntent;", "()Landroid/app/PendingIntent;", "b", "c", "g", "d", "e", CmcdData.STREAMING_FORMAT_HLS, "f", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.notification.f$a, reason: from toString */
    public static final /* data */ class ActionIntents {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PendingIntent content;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PendingIntent delete;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PendingIntent pauseResume;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PendingIntent fluidCloudPauseResume;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final PendingIntent switchFloat;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final PendingIntent fluidCloudSwitchFloat;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final PendingIntent lockscreenCardSwitchFloat;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final PendingIntent noOp;

        public ActionIntents(@NotNull PendingIntent content, @NotNull PendingIntent delete, @NotNull PendingIntent pauseResume, @NotNull PendingIntent fluidCloudPauseResume, @NotNull PendingIntent switchFloat, @NotNull PendingIntent fluidCloudSwitchFloat, @NotNull PendingIntent lockscreenCardSwitchFloat, @NotNull PendingIntent noOp) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(delete, "delete");
            Intrinsics.checkNotNullParameter(pauseResume, "pauseResume");
            Intrinsics.checkNotNullParameter(fluidCloudPauseResume, "fluidCloudPauseResume");
            Intrinsics.checkNotNullParameter(switchFloat, "switchFloat");
            Intrinsics.checkNotNullParameter(fluidCloudSwitchFloat, "fluidCloudSwitchFloat");
            Intrinsics.checkNotNullParameter(lockscreenCardSwitchFloat, "lockscreenCardSwitchFloat");
            Intrinsics.checkNotNullParameter(noOp, "noOp");
            this.content = content;
            this.delete = delete;
            this.pauseResume = pauseResume;
            this.fluidCloudPauseResume = fluidCloudPauseResume;
            this.switchFloat = switchFloat;
            this.fluidCloudSwitchFloat = fluidCloudSwitchFloat;
            this.lockscreenCardSwitchFloat = lockscreenCardSwitchFloat;
            this.noOp = noOp;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PendingIntent getContent() {
            return this.content;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PendingIntent getDelete() {
            return this.delete;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final PendingIntent getFluidCloudPauseResume() {
            return this.fluidCloudPauseResume;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final PendingIntent getFluidCloudSwitchFloat() {
            return this.fluidCloudSwitchFloat;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final PendingIntent getLockscreenCardSwitchFloat() {
            return this.lockscreenCardSwitchFloat;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionIntents)) {
                return false;
            }
            ActionIntents actionIntents = (ActionIntents) other;
            return Intrinsics.areEqual(this.content, actionIntents.content) && Intrinsics.areEqual(this.delete, actionIntents.delete) && Intrinsics.areEqual(this.pauseResume, actionIntents.pauseResume) && Intrinsics.areEqual(this.fluidCloudPauseResume, actionIntents.fluidCloudPauseResume) && Intrinsics.areEqual(this.switchFloat, actionIntents.switchFloat) && Intrinsics.areEqual(this.fluidCloudSwitchFloat, actionIntents.fluidCloudSwitchFloat) && Intrinsics.areEqual(this.lockscreenCardSwitchFloat, actionIntents.lockscreenCardSwitchFloat) && Intrinsics.areEqual(this.noOp, actionIntents.noOp);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final PendingIntent getNoOp() {
            return this.noOp;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final PendingIntent getPauseResume() {
            return this.pauseResume;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final PendingIntent getSwitchFloat() {
            return this.switchFloat;
        }

        public int hashCode() {
            return (((((((((((((this.content.hashCode() * 31) + this.delete.hashCode()) * 31) + this.pauseResume.hashCode()) * 31) + this.fluidCloudPauseResume.hashCode()) * 31) + this.switchFloat.hashCode()) * 31) + this.fluidCloudSwitchFloat.hashCode()) * 31) + this.lockscreenCardSwitchFloat.hashCode()) * 31) + this.noOp.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActionIntents(content=" + this.content + ", delete=" + this.delete + ", pauseResume=" + this.pauseResume + ", fluidCloudPauseResume=" + this.fluidCloudPauseResume + ", switchFloat=" + this.switchFloat + ", fluidCloudSwitchFloat=" + this.fluidCloudSwitchFloat + ", lockscreenCardSwitchFloat=" + this.lockscreenCardSwitchFloat + ", noOp=" + this.noOp + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/sports/cast/notification/f$c;", "", "", "contentTitle", "contentText", "subText", "", "showHeaderTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "d", "Z", "()Z", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.notification.f$c, reason: from toString */
    public static final /* data */ class ContentLayout {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentTitle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @Nullable
        public final String contentText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final String subText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean showHeaderTime;

        public ContentLayout(@NotNull String contentTitle, @Nullable String str, @Nullable String str2, boolean z) {
            Intrinsics.checkNotNullParameter(contentTitle, "contentTitle");
            this.contentTitle = contentTitle;
            this.contentText = str;
            this.subText = str2;
            this.showHeaderTime = z;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final String getContentText() {
            return this.contentText;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getContentTitle() {
            return this.contentTitle;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getShowHeaderTime() {
            return this.showHeaderTime;
        }

        @Nullable
        /* renamed from: d, reason: from getter */
        public final String getSubText() {
            return this.subText;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContentLayout)) {
                return false;
            }
            ContentLayout contentLayout = (ContentLayout) other;
            return Intrinsics.areEqual(this.contentTitle, contentLayout.contentTitle) && Intrinsics.areEqual(this.contentText, contentLayout.contentText) && Intrinsics.areEqual(this.subText, contentLayout.subText) && this.showHeaderTime == contentLayout.showHeaderTime;
        }

        public int hashCode() {
            int iHashCode = this.contentTitle.hashCode() * 31;
            String str = this.contentText;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.subText;
            return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.showHeaderTime);
        }

        @NotNull
        public String toString() {
            return "ContentLayout(contentTitle=" + this.contentTitle + ", contentText=" + this.contentText + ", subText=" + this.subText + ", showHeaderTime=" + this.showHeaderTime + ")";
        }
    }

    public f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.isColorOS16 = l5d.f();
        this.trackerIcon = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.pxk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.sports.cast.notification.f.v(this.i);
            }
        });
        this.transparentTrackerIcon = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.qxk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.sports.cast.notification.f.w(this.i);
            }
        });
        this.smallIconCache = new HashMap<>(4);
    }

    public static /* synthetic */ void d(f fVar, Notification notification, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        fVar.c(notification, z, str);
    }

    public static final Icon v(f fVar) {
        return fVar.m();
    }

    public static final Icon w(f fVar) {
        return fVar.n();
    }

    public final void c(@NotNull Notification notification, boolean promoted, @Nullable String chipText) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        notification.extras.putBoolean("android.requestPromotedOngoing", promoted);
        if (chipText != null) {
            notification.extras.putString("android.shortCriticalText", chipText);
        }
    }

    public final void e(@NotNull Notification notification, @NotNull WatchSportDisplayData data, @NotNull String sportName, @NotNull ActionIntents intents, boolean canPostPromoted, boolean attachFluidCloudCard, boolean attachEndWaitingCard, boolean attachViewRecordCard, @Nullable String endWaitingSubtitle, @Nullable String viewRecordPrimary, @Nullable String viewRecordSecondary, @Nullable String viewRecordChip, boolean isCourseProjectionActive, boolean requestTransientPanelExpand) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(intents, "intents");
        boolean zC = e5k.a.c();
        if (canPostPromoted && zC) {
            if (attachFluidCloudCard) {
                g(notification, data, sportName, intents, isCourseProjectionActive, requestTransientPanelExpand);
                return;
            }
            if (attachEndWaitingCard) {
                if (endWaitingSubtitle == null) {
                    endWaitingSubtitle = "";
                }
                h(notification, data, sportName, endWaitingSubtitle);
            } else if (attachViewRecordCard) {
                if (viewRecordPrimary == null) {
                    viewRecordPrimary = "";
                }
                i(notification, data, sportName, viewRecordPrimary, viewRecordSecondary == null ? "" : viewRecordSecondary, viewRecordChip == null ? "" : viewRecordChip, requestTransientPanelExpand);
            }
        }
    }

    public final void g(Notification notification, WatchSportDisplayData data, String sportName, ActionIntents intents, boolean isCourseProjectionActive, boolean requestTransientPanelExpand) {
        int iE = i8k.a.e(data.getSportMode());
        String string = this.context.getString(data.getIsPaused() ? R$string.sport_cast_watch_notification_action_resume : R$string.sport_cast_watch_notification_action_pause);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R$string.sport_cast_watch_notification_action_change_float);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = this.context.getString(R$string.sport_cast_watch_notification_paused);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        PendingIntent fluidCloudPauseResume = data.getIsWatchConnected() ? intents.getFluidCloudPauseResume() : intents.getNoOp();
        Icon iconO = o(iE, uxk.a.a(data));
        wh9 wh9Var = wh9.a;
        String strM = wh9Var.m(this.context, data, isCourseProjectionActive);
        jek jekVar = jek.a;
        Context context = this.context;
        String strJ = wh9Var.j(context, data, isCourseProjectionActive, strM);
        String duration = data.getDuration();
        String heartRate = data.getHeartRate();
        NotificationHrZonePolicy notificationHrZonePolicy = NotificationHrZonePolicy.a;
        jekVar.c(context, notification, sportName, strM, strJ, duration, heartRate, data, notificationHrZonePolicy.c(data), iconO, string, string2, string3, data.getIsWatchConnected(), fluidCloudPauseResume, intents.getPauseResume(), intents.getFluidCloudSwitchFloat(), intents.getLockscreenCardSwitchFloat(), requestTransientPanelExpand, notificationHrZonePolicy.k(data, isCourseProjectionActive));
    }

    public final void h(Notification notification, WatchSportDisplayData data, String sportName, String subtitleText) {
        int iE = i8k.a.e(data.getSportMode());
        String string = this.context.getString(R$string.sport_cast_livealert_syncing_record);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (StringsKt.isBlank(subtitleText)) {
            subtitleText = StringsKt.trim((CharSequence) (sportName + " " + data.getDuration())).toString();
        }
        jek.a.d(this.context, notification, string, subtitleText, o(iE, uxk.a.a(data)), string);
    }

    public final void i(Notification notification, WatchSportDisplayData data, String sportName, String primaryText, String secondaryText, String chipText, boolean requestTransientPanelExpand) {
        String str;
        int iE = i8k.a.e(data.getSportMode());
        jek jekVar = jek.a;
        Context context = this.context;
        Icon iconO = o(iE, uxk.a.a(data));
        if (StringsKt.isBlank(chipText)) {
            String string = this.context.getString(R$string.sport_cast_watch_notification_view_record);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            str = string;
        } else {
            str = chipText;
        }
        jekVar.e(context, notification, sportName, primaryText, secondaryText, iconO, str, requestTransientPanelExpand);
    }

    @SuppressLint({"NewApi"})
    @Nullable
    public final Notification j(@NotNull String title, @Nullable String subText, @Nullable String contentText, @NotNull WatchSportDisplayData data, @NotNull ActionIntents intents, long createdAtMillis, boolean canPostPromoted) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(intents, "intents");
        if (Build.VERSION.SDK_INT < 36) {
            return null;
        }
        Icon iconO = o(i8k.a.e(data.getSportMode()), uxk.a.a(data));
        SportNotificationPersistenceFlags sportNotificationPersistenceFlagsB = rfk.a.b();
        Notification.Builder showWhen = new Notification.Builder(this.context, "com.heytap.watch.sport.live").setOngoing(sportNotificationPersistenceFlagsB.getOngoing()).setAutoCancel(sportNotificationPersistenceFlagsB.getAutoCancel()).setOnlyAlertOnce(true).setContentTitle(title).setContentIntent(intents.getContent()).setDeleteIntent(intents.getDelete()).setWhen(createdAtMillis).setShowWhen(false);
        Intrinsics.checkNotNullExpressionValue(showWhen, "setShowWhen(...)");
        if (contentText != null) {
            showWhen.setContentText(contentText);
        }
        if (subText != null) {
            showWhen.setSubText(subText);
        }
        boolean z = this.isColorOS16;
        if (z && canPostPromoted) {
            showWhen.setLargeIcon(iconO);
            showWhen.setSmallIcon(R$drawable.sport_cast_ic_health);
        } else if (z) {
            showWhen.setSmallIcon(R$drawable.sport_cast_ic_health);
        } else {
            showWhen.setSmallIcon(iconO);
        }
        return showWhen.build();
    }

    @SuppressLint({"NewApi"})
    @Nullable
    public final Notification k(@NotNull String title, @Nullable String subText, @Nullable String contentText, @NotNull WatchSportDisplayData data, @NotNull ActionIntents intents, long createdAtMillis, boolean isCourseProjectionActive, boolean showActions, boolean alwaysHideTracker, boolean canPostPromoted) {
        String string;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(intents, "intents");
        if (Build.VERSION.SDK_INT < 36) {
            return null;
        }
        Integer intOrNull = StringsKt.toIntOrNull(data.getHeartRate());
        int iIntValue = intOrNull != null ? intOrNull.intValue() : 0;
        NotificationHrZonePolicy notificationHrZonePolicy = NotificationHrZonePolicy.a;
        int iE = notificationHrZonePolicy.e(data, isCourseProjectionActive);
        NotificationHrZonePolicy.Mode modeH = notificationHrZonePolicy.h(data, isCourseProjectionActive);
        int iN = notificationHrZonePolicy.n(modeH);
        Notification.Style progressTrackerIcon = ixk.a().setStyledByProgress(false).setProgress(iE).setProgressTrackerIcon(!alwaysHideTracker && HeartRateZoneHelper.a.n(iIntValue, data, isCourseProjectionActive) ? p() : q());
        Intrinsics.checkNotNullExpressionValue(progressTrackerIcon, "setProgressTrackerIcon(...)");
        for (int i = 0; i < iN; i++) {
            jxk.a();
            NotificationHrZonePolicy notificationHrZonePolicy2 = NotificationHrZonePolicy.a;
            progressTrackerIcon.addProgressSegment(efr.a(notificationHrZonePolicy2.j(modeH, i)).setColor(notificationHrZonePolicy2.i(data, isCourseProjectionActive, i)));
        }
        Icon iconO = o(i8k.a.e(data.getSportMode()), uxk.a.a(data));
        SportNotificationPersistenceFlags sportNotificationPersistenceFlagsD = rfk.a.d();
        Notification.Builder style = new Notification.Builder(this.context, "com.heytap.watch.sport.live").setOngoing(sportNotificationPersistenceFlagsD.getOngoing()).setAutoCancel(sportNotificationPersistenceFlagsD.getAutoCancel()).setOnlyAlertOnce(true).setContentTitle(title).setContentIntent(intents.getContent()).setDeleteIntent(intents.getDelete()).setWhen(createdAtMillis).setShowWhen(false).setStyle(progressTrackerIcon);
        Intrinsics.checkNotNullExpressionValue(style, "setStyle(...)");
        if (contentText != null) {
            style.setContentText(contentText);
        }
        if (subText != null) {
            style.setSubText(subText);
        }
        boolean z = this.isColorOS16;
        if (z && canPostPromoted) {
            style.setLargeIcon(iconO);
            style.setSmallIcon(R$drawable.sport_cast_ic_health);
        } else if (z) {
            style.setSmallIcon(R$drawable.sport_cast_ic_health);
        } else {
            style.setSmallIcon(iconO);
        }
        if (showActions && data.getIsWatchConnected()) {
            if (data.getIsPaused()) {
                string = this.context.getString(R$string.sport_cast_watch_notification_action_resume);
                Intrinsics.checkNotNull(string);
            } else {
                string = this.context.getString(R$string.sport_cast_watch_notification_action_pause);
                Intrinsics.checkNotNull(string);
            }
            style.addAction(new Notification.Action.Builder((Icon) null, string, data.getIsWatchConnected() ? intents.getPauseResume() : intents.getNoOp()).setAuthenticationRequired(true).build());
        }
        if (showActions) {
            style.addAction(new Notification.Action.Builder((Icon) null, this.context.getString(R$string.sport_cast_watch_notification_action_change_float), intents.getSwitchFloat()).setAuthenticationRequired(true).build());
        }
        return style.build();
    }

    public final Icon l(int iconRes, SportIconBackgroundSpec bgSpec) {
        Icon iconCreateWithBitmap = Icon.createWithBitmap(a3k.b(a3k.a, this.context, iconRes, bgSpec, 42.0f, 0, 0.0f, -14162584, 48, null));
        Intrinsics.checkNotNullExpressionValue(iconCreateWithBitmap, "createWithBitmap(...)");
        return iconCreateWithBitmap;
    }

    public final Icon m() {
        Drawable drawableMutate;
        Context context = this.context;
        int i = R$drawable.sport_cast_ic_notification_tracker;
        Icon iconCreateWithResource = Icon.createWithResource(context, i);
        Intrinsics.checkNotNullExpressionValue(iconCreateWithResource, "createWithResource(...)");
        Drawable drawable = AppCompatResources.getDrawable(this.context, i);
        if (drawable == null || (drawableMutate = drawable.mutate()) == null) {
            return iconCreateWithResource;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(MathKt.roundToInt(this.context.getResources().getDisplayMetrics().density * 3.0f), 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(drawableMutate.getIntrinsicWidth(), 1);
        int iCoerceAtLeast3 = RangesKt.coerceAtLeast(drawableMutate.getIntrinsicHeight(), 1) + iCoerceAtLeast;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iCoerceAtLeast2, iCoerceAtLeast3, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawableMutate.setBounds(0, iCoerceAtLeast, iCoerceAtLeast2, iCoerceAtLeast3);
        drawableMutate.draw(canvas);
        Icon iconCreateWithBitmap = Icon.createWithBitmap(bitmapCreateBitmap);
        Intrinsics.checkNotNullExpressionValue(iconCreateWithBitmap, "createWithBitmap(...)");
        return iconCreateWithBitmap;
    }

    public final Icon n() {
        Icon iconCreateWithBitmap = Icon.createWithBitmap(Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8));
        Intrinsics.checkNotNullExpressionValue(iconCreateWithBitmap, "createWithBitmap(...)");
        return iconCreateWithBitmap;
    }

    @NotNull
    public final Icon o(int iconRes, @NotNull SportIconBackgroundSpec bgSpec) {
        Intrinsics.checkNotNullParameter(bgSpec, "bgSpec");
        int i = iconRes * 31;
        Integer solidColor = bgSpec.getSolidColor();
        int iIntValue = i + (solidColor != null ? solidColor.intValue() : 0);
        Integer gradientTopColor = bgSpec.getGradientTopColor();
        int iIntValue2 = iIntValue + ((gradientTopColor != null ? gradientTopColor.intValue() : 0) * 17);
        Integer gradientBottomColor = bgSpec.getGradientBottomColor();
        int iIntValue3 = iIntValue2 + ((gradientBottomColor != null ? gradientBottomColor.intValue() : 0) * 37);
        Icon icon = this.smallIconCache.get(Integer.valueOf(iIntValue3));
        if (icon != null) {
            return icon;
        }
        Icon iconL = l(iconRes, bgSpec);
        this.smallIconCache.put(Integer.valueOf(iIntValue3), iconL);
        return iconL;
    }

    public final Icon p() {
        return (Icon) this.trackerIcon.getValue();
    }

    public final Icon q() {
        return (Icon) this.transparentTrackerIcon.getValue();
    }

    @NotNull
    public final ContentLayout r(@NotNull String sportName, @NotNull String hrZoneInfo, @NotNull WatchSportDisplayData data, boolean alwaysHideTracker, boolean canPostPromoted) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(hrZoneInfo, "hrZoneInfo");
        Intrinsics.checkNotNullParameter(data, "data");
        if (canPostPromoted && this.isColorOS16) {
            return new ContentLayout(sportName, alwaysHideTracker ? null : data.getDuration(), hrZoneInfo, false);
        }
        return canPostPromoted ? new ContentLayout(sportName, hrZoneInfo, null, true) : new ContentLayout(sportName, hrZoneInfo, null, false);
    }

    @NotNull
    public final ContentLayout s(@NotNull String titleText, @NotNull String subtitleText, boolean canPostPromoted) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(subtitleText, "subtitleText");
        return (canPostPromoted && this.isColorOS16) ? new ContentLayout(titleText, null, subtitleText, false) : canPostPromoted ? new ContentLayout(titleText, subtitleText, null, true) : new ContentLayout(titleText, subtitleText, null, false);
    }

    @NotNull
    public final ContentLayout t(@NotNull String sportName, @NotNull String primaryText, @NotNull String secondaryText, boolean canPostPromoted) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
        return u(sportName, primaryText, secondaryText, canPostPromoted, this.isColorOS16, e5k.a.c());
    }

    @NotNull
    public final ContentLayout u(@NotNull String sportName, @NotNull String primaryText, @NotNull String secondaryText, boolean canPostPromoted, boolean isColorOS16, boolean supportCustomCard) {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
        if (canPostPromoted && isColorOS16 && !supportCustomCard) {
            return new ContentLayout(primaryText, !StringsKt.isBlank(secondaryText) ? secondaryText : null, sportName, false);
        }
        if (canPostPromoted && isColorOS16) {
            return new ContentLayout(sportName, primaryText, !StringsKt.isBlank(secondaryText) ? secondaryText : null, false);
        }
        if (canPostPromoted) {
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{primaryText, secondaryText});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listListOf) {
                if (!StringsKt.isBlank((String) obj)) {
                    arrayList.add(obj);
                }
            }
            return new ContentLayout(sportName, CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null), null, true);
        }
        List listListOf2 = CollectionsKt.listOf((Object[]) new String[]{primaryText, secondaryText});
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listListOf2) {
            if (!StringsKt.isBlank((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        return new ContentLayout(sportName, CollectionsKt.joinToString$default(arrayList2, "\n", null, null, 0, null, null, 62, null), null, false);
    }
}
