package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.core.widget.charts.RecordCombinedLineChart;
import com.heytap.sports.cast.data.HeartRateZoneHelper;
import com.heytap.sports.cast.data.HrZoneLabelKind;
import com.heytap.sports.cast.notification.NotificationHrZonePolicy;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0015\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J³\u0001\u0010!\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00192\b\b\u0002\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u001f\u001a\u00020\u0017H\u0007¢\u0006\u0004\b!\u0010\"JY\u0010)\u001a\u00020(2\u0006\u0010$\u001a\u00020#2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00102\b\b\u0002\u0010'\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b)\u0010*J9\u0010+\u001a\u00020(2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00102\b\b\u0002\u0010'\u001a\u00020\u0017H\u0000¢\u0006\u0004\b+\u0010,JA\u00100\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010/\u001a\u00020\bH\u0007¢\u0006\u0004\b0\u00101JQ\u00104\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u0017H\u0007¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020 ¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\bH\u0000¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0017H\u0000¢\u0006\u0004\b9\u0010:J\u0019\u0010;\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u0017H\u0000¢\u0006\u0004\b;\u0010:JC\u0010<\u001a\u00020(2\u0006\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u00102\b\b\u0002\u0010'\u001a\u00020\u0017H\u0000¢\u0006\u0004\b<\u0010=J\u0017\u0010>\u001a\u00020(2\u0006\u0010-\u001a\u00020\bH\u0000¢\u0006\u0004\b>\u0010?J9\u0010@\u001a\u00020(2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u00102\b\b\u0002\u0010'\u001a\u00020\u0017H\u0000¢\u0006\u0004\b@\u0010,J\u001f\u0010A\u001a\u00020(2\u0006\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\bH\u0000¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u00020(2\u0006\u0010\t\u001a\u00020\b2\u0006\u00102\u001a\u00020\bH\u0000¢\u0006\u0004\bC\u0010BJ'\u0010D\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\bD\u0010EJW\u0010G\u001a\u00020F2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0017H\u0003¢\u0006\u0004\bG\u0010HJ/\u0010I\u001a\u00020F2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\bI\u0010JJ7\u0010K\u001a\u00020F2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\bK\u0010LJ7\u0010N\u001a\u00020 2\u0006\u0010M\u001a\u00020F2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0004\bN\u0010OJ'\u0010P\u001a\u00020 2\u0006\u0010M\u001a\u00020F2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0003¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\b2\u0006\u0010R\u001a\u00020\u0010H\u0002¢\u0006\u0004\bS\u0010TJ\u001f\u0010W\u001a\u00020(2\u0006\u0010U\u001a\u00020\b2\u0006\u0010V\u001a\u00020\bH\u0002¢\u0006\u0004\bW\u0010BJ/\u0010Y\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010X\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bY\u0010ZJ\u001f\u0010[\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b[\u0010\\J\u0017\u0010]\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b]\u0010^J/\u0010a\u001a\u00020\u00102\u0006\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010_\u001a\u00020\u00102\u0006\u0010`\u001a\u00020\u0010H\u0002¢\u0006\u0004\ba\u0010bJ\u001f\u0010e\u001a\u00020\u00102\u0006\u0010c\u001a\u00020\u00102\u0006\u0010d\u001a\u00020\u0010H\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010h\u001a\u00020g2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bh\u0010iJ/\u0010j\u001a\u00020 2\u0006\u0010M\u001a\u00020F2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bj\u0010kJ'\u0010n\u001a\u00020(2\u0006\u0010U\u001a\u00020\b2\u0006\u0010l\u001a\u00020\b2\u0006\u0010m\u001a\u00020\u0017H\u0002¢\u0006\u0004\bn\u0010EJC\u0010t\u001a\u00020(2\u0006\u0010o\u001a\u00020\b2\u0006\u0010p\u001a\u00020\u00102\n\b\u0002\u0010q\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010l\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010rH\u0002¢\u0006\u0004\bt\u0010uJ\u0017\u0010v\u001a\u00020\b2\u0006\u0010c\u001a\u00020\u0010H\u0002¢\u0006\u0004\bv\u0010TR\u0018\u0010y\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010xR\u0014\u0010{\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010zR\u0014\u0010|\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010zR\u0014\u0010}\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010z¨\u0006~"}, d2 = {"Lcom/oplus/aiunit/vision/jek;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/app/Notification;", "notification", "", "sportName", "zoneName", "capsuleZoneName", "durationText", RecordCombinedLineChart.KEY_HEART_RATE, "Lcom/oplus/aiunit/vision/o3p;", "data", "", "progress", "Landroid/graphics/drawable/Icon;", "sportIcon", "pauseResumeText", "switchText", "pausedText", "", "isWatchConnected", "Landroid/app/PendingIntent;", "fluidCloudPausePendingIntent", "lockscreenPausePendingIntent", "fluidCloudSwitchPendingIntent", "lockscreenSwitchPendingIntent", "requestTransientPanelExpand", "showTrackBall", "", "c", "(Landroid/content/Context;Landroid/app/Notification;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/o3p;ILandroid/graphics/drawable/Icon;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLandroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroid/app/PendingIntent;ZZ)V", "Lcom/oplus/aiunit/vision/kek;", "mode", "isPaused", "sportMode", "isFatBurnMode", "Lorg/json/JSONObject;", "x", "(Lcom/oplus/aiunit/vision/kek;Ljava/lang/String;Ljava/lang/String;ZIZLjava/lang/String;Ljava/lang/String;Z)Lorg/json/JSONObject;", "z", "(Ljava/lang/String;Ljava/lang/String;ZIZ)Lorg/json/JSONObject;", "syncText", "subtitleText", "capsuleText", "d", "(Landroid/content/Context;Landroid/app/Notification;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Icon;Ljava/lang/String;)V", "primaryText", "secondaryText", "e", "(Landroid/content/Context;Landroid/app/Notification;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Icon;Ljava/lang/String;Z)V", CmcdData.OBJECT_TYPE_MANIFEST, "o", "()Ljava/lang/String;", "v", "(Z)Ljava/lang/String;", ExifInterface.LONGITUDE_EAST, "w", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IZ)Lorg/json/JSONObject;", TtmlNode.TAG_P, "(Ljava/lang/String;)Lorg/json/JSONObject;", "y", "q", "(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "D", "r", "(Ljava/lang/String;Ljava/lang/String;Z)Lorg/json/JSONObject;", "Landroid/widget/RemoteViews;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/o3p;ILandroid/graphics/drawable/Icon;Z)Landroid/widget/RemoteViews;", "j", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Icon;)Landroid/widget/RemoteViews;", "k", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/graphics/drawable/Icon;)Landroid/widget/RemoteViews;", "rv", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/widget/RemoteViews;Lcom/oplus/aiunit/vision/o3p;ILcom/oplus/aiunit/vision/kek;Z)V", "g", "(Landroid/widget/RemoteViews;Landroid/content/Context;Lcom/oplus/aiunit/vision/o3p;)V", "remindType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Ljava/lang/String;", "text", DBHealthReviewPlan.DESC, CmcdData.STREAM_TYPE_LIVE, "defaultTitle", UserInfo.SEX_FEMALE, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;Lcom/oplus/aiunit/vision/kek;)Ljava/lang/String;", "G", "(Lcom/oplus/aiunit/vision/o3p;Lcom/oplus/aiunit/vision/kek;)I", "u", "(Lcom/oplus/aiunit/vision/o3p;)I", "index", "activeIndex", "C", "(Lcom/oplus/aiunit/vision/kek;Lcom/oplus/aiunit/vision/o3p;II)I", "color", "alpha", "b", "(II)I", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/oplus/aiunit/vision/kek;)[I", "f", "(Landroid/widget/RemoteViews;Landroid/content/Context;Lcom/oplus/aiunit/vision/o3p;Lcom/oplus/aiunit/vision/kek;)V", "intent", "enabled", "B", "iconRes", "shape", "size", "Lcom/oplus/aiunit/vision/f38;", "lottie", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/f38;)Lorg/json/JSONObject;", "n", "Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap;", "lastFatMaxBitmap", "[I", "KEEP_FAT_BURN_ZONE_COLORS", "FIVE_ZONE_SEG_IDS", "KEEP_FAT_BURN_SEG_IDS", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportLiveAlertCustomCardBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportLiveAlertCustomCardBuilder.kt\ncom/heytap/sports/cast/notification/SportLiveAlertCustomCardBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,817:1\n1#2:818\n*E\n"})
/* loaded from: classes7.dex */
public final class jek {

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static Bitmap lastFatMaxBitmap;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final int[] FIVE_ZONE_SEG_IDS;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final int[] KEEP_FAT_BURN_SEG_IDS;
    public static final int f;

    @NotNull
    public static final jek a = new jek();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final int[] KEEP_FAT_BURN_ZONE_COLORS = {-14710019, -14162584, -342473};

    static {
        int i = com.heytap.sports.sportcast.R$id.fc_seg_0;
        int i2 = com.heytap.sports.sportcast.R$id.fc_seg_1;
        int i3 = com.heytap.sports.sportcast.R$id.fc_seg_2;
        FIVE_ZONE_SEG_IDS = new int[]{i, i2, i3, com.heytap.sports.sportcast.R$id.fc_seg_3, com.heytap.sports.sportcast.R$id.fc_seg_4};
        KEEP_FAT_BURN_SEG_IDS = new int[]{i, i2, i3};
        f = 8;
    }

    public static /* synthetic */ JSONObject t(jek jekVar, String str, int i, String str2, String str3, FluidCloudSportIconLottieSpec fluidCloudSportIconLottieSpec, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            fluidCloudSportIconLottieSpec = null;
        }
        return jekVar.s(str, i, str2, str3, fluidCloudSportIconLottieSpec);
    }

    public final int[] A(kek mode) {
        return mode == gka.b ? KEEP_FAT_BURN_SEG_IDS : FIVE_ZONE_SEG_IDS;
    }

    public final JSONObject B(String text, String intent, boolean enabled) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("style", "BUTTON").put("size", "LARGE").put("state", enabled ? "ON" : "DISABLE").put("text", text).put("textColor", n(-1)).put("intent", intent).put("type", "TEXT_LABEL");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final int C(kek mode, WatchSportDisplayData data, int index, int activeIndex) {
        if (mode != gka.b) {
            return HeartRateZoneHelper.a.i(data, index);
        }
        int[] iArr = KEEP_FAT_BURN_ZONE_COLORS;
        int i = (index < 0 || index >= iArr.length) ? -1 : iArr[index];
        return index == activeIndex ? i : b(i, 77);
    }

    @NotNull
    public final JSONObject D(@NotNull String sportName, @NotNull String primaryText) throws JSONException {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_sym_action").put("firstIcon", new JSONObject().put("Icon", t(this, "icon/fc_custom_sport_icon", 0, "SMALL", null, null, 24, null))).put("firstTitle", new JSONObject().put("text", sportName).put(DBHealthReviewPlan.DESC, sportName)).put("firstContent", new JSONObject().put("text", primaryText).put(DBHealthReviewPlan.DESC, primaryText));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    @NotNull
    public final String E(boolean requestTransientPanelExpand) {
        return a(requestTransientPanelExpand ? 12 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String F(Context context, WatchSportDisplayData data, String defaultTitle, kek mode) {
        boolean z;
        gka gkaVar = gka.b;
        if (mode != gkaVar) {
            z = NotificationHrZonePolicy.a.f(data, false);
        }
        if (wh9.a.l(data, z) == HrZoneLabelKind.NORMAL) {
            if (mode == gkaVar) {
                String string = context.getString(u(data));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            if (data.getIsFatBurnMode()) {
                String string2 = context.getString(lek.a.a(data));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
        }
        return defaultTitle;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int G(WatchSportDisplayData data, kek mode) {
        boolean z;
        gka gkaVar = gka.b;
        if (mode != gkaVar) {
            z = NotificationHrZonePolicy.a.f(data, false);
        }
        if (wh9.a.l(data, z) != HrZoneLabelKind.NORMAL) {
            return -1;
        }
        if (mode == gkaVar) {
            int iF = HeartRateZoneHelper.a.f(data);
            int[] iArr = KEEP_FAT_BURN_ZONE_COLORS;
            if (iF < 0 || iF >= iArr.length) {
                return -1;
            }
            return iArr[iF];
        }
        if (data.getIsFatBurnMode()) {
            return -20197;
        }
        HeartRateZoneHelper heartRateZoneHelper = HeartRateZoneHelper.a;
        int iF2 = heartRateZoneHelper.f(data);
        if (iF2 < 0 || iF2 >= heartRateZoneHelper.j(data)) {
            return -1;
        }
        return heartRateZoneHelper.i(data, iF2);
    }

    public final String a(int remindType) {
        String string = new JSONObject().put("remindType", remindType).put("isMilestone", false).put("showHostMap", new JSONArray().put(4).put(8).put(16)).put("lockScreenShowHostMap", new JSONArray().put(16)).put("panelActionConfigMap", new JSONObject().put("100", 1).put("101", 1)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final int b(int color, int alpha) {
        return ((alpha & 255) << 24) | (color & ViewCompat.MEASURED_SIZE_MASK);
    }

    @SuppressLint({"NewApi"})
    public final void c(@NotNull Context context, @NotNull Notification notification, @NotNull String sportName, @NotNull String zoneName, @NotNull String capsuleZoneName, @NotNull String durationText, @NotNull String heartRate, @NotNull WatchSportDisplayData data, int progress, @NotNull Icon sportIcon, @NotNull String pauseResumeText, @NotNull String switchText, @NotNull String pausedText, boolean isWatchConnected, @NotNull PendingIntent fluidCloudPausePendingIntent, @NotNull PendingIntent lockscreenPausePendingIntent, @NotNull PendingIntent fluidCloudSwitchPendingIntent, @NotNull PendingIntent lockscreenSwitchPendingIntent, boolean requestTransientPanelExpand, boolean showTrackBall) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(zoneName, "zoneName");
        Intrinsics.checkNotNullParameter(capsuleZoneName, "capsuleZoneName");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        Intrinsics.checkNotNullParameter(heartRate, "heartRate");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sportIcon, "sportIcon");
        Intrinsics.checkNotNullParameter(pauseResumeText, "pauseResumeText");
        Intrinsics.checkNotNullParameter(switchText, "switchText");
        Intrinsics.checkNotNullParameter(pausedText, "pausedText");
        Intrinsics.checkNotNullParameter(fluidCloudPausePendingIntent, "fluidCloudPausePendingIntent");
        Intrinsics.checkNotNullParameter(lockscreenPausePendingIntent, "lockscreenPausePendingIntent");
        Intrinsics.checkNotNullParameter(fluidCloudSwitchPendingIntent, "fluidCloudSwitchPendingIntent");
        Intrinsics.checkNotNullParameter(lockscreenSwitchPendingIntent, "lockscreenSwitchPendingIntent");
        Bundle bundle = notification.extras;
        bundle.putParcelable("fc_custom_card_rv", i(context, sportName, zoneName, durationText, heartRate, data, progress, sportIcon, showTrackBall));
        bundle.putParcelable("fc_custom_sport_icon", sportIcon);
        bundle.putParcelable("fc_custom_heart_icon", Icon.createWithResource(context, com.heytap.sports.sportcast.R$drawable.sport_cast_ic_heart));
        bundle.putParcelable("fc_custom_action_icon_pause", Icon.createWithResource(context, com.heytap.sports.sportcast.R$drawable.sport_cast_ic_capsules_pause));
        bundle.putParcelable("fc_custom_action_icon_resume", Icon.createWithResource(context, com.heytap.sports.sportcast.R$drawable.sport_cast_ic_capsules_play));
        bundle.putParcelable("fc_custom_pi_fluid_cloud_pause", fluidCloudPausePendingIntent);
        bundle.putParcelable("fc_custom_pi_lockscreen_pause", lockscreenPausePendingIntent);
        bundle.putParcelable("fc_custom_pi_fluid_cloud_switch", fluidCloudSwitchPendingIntent);
        bundle.putParcelable("fc_custom_pi_switch", lockscreenSwitchPendingIntent);
        bundle.putString("oplus.livealert.card", x(kek.INSTANCE.a(data), sportName, durationText, data.getIsPaused(), data.getSportMode(), data.getIsFatBurnMode(), pauseResumeText, switchText, isWatchConnected).toString());
        bundle.putString("oplus.livealert.capsule", w(heartRate, capsuleZoneName, data.getIsPaused(), pausedText, data.getSportMode(), data.getIsFatBurnMode()).toString());
        bundle.putString("oplusLiveAlertAppConfig", v(requestTransientPanelExpand));
    }

    @SuppressLint({"NewApi"})
    public final void d(@NotNull Context context, @NotNull Notification notification, @NotNull String syncText, @NotNull String subtitleText, @NotNull Icon sportIcon, @NotNull String capsuleText) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(syncText, "syncText");
        Intrinsics.checkNotNullParameter(subtitleText, "subtitleText");
        Intrinsics.checkNotNullParameter(sportIcon, "sportIcon");
        Intrinsics.checkNotNullParameter(capsuleText, "capsuleText");
        Bundle bundle = notification.extras;
        bundle.putParcelable("fc_end_waiting_card_rv", j(context, syncText, subtitleText, sportIcon));
        bundle.putParcelable("fc_custom_sport_icon", sportIcon);
        bundle.putString("oplus.livealert.card", new JSONObject().put("structure", 1).put("primaryData", new JSONObject().put("type", "t_custom").put("rvId", "layout/fc_end_waiting_card_rv")).put("criticalData", q(syncText, subtitleText)).toString());
        bundle.putString("oplus.livealert.capsule", p(capsuleText).toString());
        bundle.putString("oplusLiveAlertAppConfig", o());
    }

    @SuppressLint({"NewApi"})
    public final void e(@NotNull Context context, @NotNull Notification notification, @NotNull String sportName, @NotNull String primaryText, @NotNull String secondaryText, @NotNull Icon sportIcon, @NotNull String capsuleText, boolean requestTransientPanelExpand) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(primaryText, "primaryText");
        Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
        Intrinsics.checkNotNullParameter(sportIcon, "sportIcon");
        Intrinsics.checkNotNullParameter(capsuleText, "capsuleText");
        Bundle bundle = notification.extras;
        bundle.putParcelable("fc_view_record_card_rv", k(context, sportName, primaryText, secondaryText, sportIcon));
        bundle.putParcelable("fc_custom_sport_icon", sportIcon);
        bundle.putString("oplus.livealert.card", new JSONObject().put("structure", 1).put("primaryData", new JSONObject().put("type", "t_custom").put("rvId", "layout/fc_view_record_card_rv")).put("criticalData", D(sportName, primaryText)).toString());
        bundle.putString("oplus.livealert.capsule", p(capsuleText).toString());
        bundle.putString("oplusLiveAlertAppConfig", E(requestTransientPanelExpand));
    }

    public final void f(RemoteViews rv, Context context, WatchSportDisplayData data, kek mode) {
        if (mode != b0p.b) {
            return;
        }
        boolean zC = zzo.a.c(data);
        int i = com.heytap.sports.sportcast.R$id.fc_fatmax_label;
        rv.setViewVisibility(i, zC ? 0 : 8);
        if (zC) {
            rv.setTextViewText(i, context.getString(com.heytap.sports.sportcast.R$string.sport_cast_fatburn_livealert_fatmax));
        }
    }

    @SuppressLint({"NewApi"})
    public final void g(RemoteViews rv, Context context, WatchSportDisplayData data) {
        if (zzo.a.d(data)) {
            rv.setViewVisibility(com.heytap.sports.sportcast.R$id.fc_fatburn_track, 0);
            Bitmap bitmap = lastFatMaxBitmap;
            Bitmap bitmapA = kg7.a.a(context, data, bitmap);
            if (bitmap != null && bitmap != bitmapA && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            lastFatMaxBitmap = bitmapA;
            rv.setImageViewBitmap(com.heytap.sports.sportcast.R$id.fc_fatburn_bitmap, bitmapA);
        }
    }

    public final void h(RemoteViews rv, WatchSportDisplayData data, int progress, kek mode, boolean showTrackBall) {
        rv.setViewVisibility(com.heytap.sports.sportcast.R$id.fc_standard_track, 0);
        int[] iArrA = A(mode);
        int iCoerceAtMost = mode == gka.b ? 3 : RangesKt.coerceAtMost(HeartRateZoneHelper.a.j(data), iArrA.length);
        int iF = HeartRateZoneHelper.a.f(data);
        int length = iArrA.length;
        for (int i = 0; i < length; i++) {
            if (i < iCoerceAtMost) {
                rv.setViewVisibility(iArrA[i], 0);
                if (Build.VERSION.SDK_INT >= 31) {
                    rv.setColorStateList(iArrA[i], "setBackgroundTintList", ColorStateList.valueOf(C(mode, data, i, iF)));
                }
            } else {
                rv.setViewVisibility(iArrA[i], 8);
            }
        }
        if (!showTrackBall || iCoerceAtMost <= 0) {
            rv.setViewVisibility(com.heytap.sports.sportcast.R$id.fc_track_ball, 8);
            return;
        }
        int i2 = com.heytap.sports.sportcast.R$id.fc_track_ball;
        rv.setViewVisibility(i2, 0);
        float fCoerceIn = RangesKt.coerceIn((RangesKt.coerceIn(progress / (iCoerceAtMost * 100), 0.0f, 1.0f) * 296.0f) - 3.0f, 0.0f, 290.0f);
        if (Build.VERSION.SDK_INT >= 31) {
            rv.setViewLayoutMargin(i2, 4, fCoerceIn, 1);
        }
    }

    @SuppressLint({"NewApi"})
    public final RemoteViews i(Context context, String sportName, String zoneName, String durationText, String heartRate, WatchSportDisplayData data, int progress, Icon sportIcon, boolean showTrackBall) {
        kek kekVarA = kek.INSTANCE.a(data);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), kekVarA.a());
        if (!mek.a.a(kekVarA)) {
            remoteViews.setImageViewIcon(com.heytap.sports.sportcast.R$id.fc_sport_icon, sportIcon);
            remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.fc_sport_name, sportName);
            remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.fc_duration, durationText);
        }
        int i = com.heytap.sports.sportcast.R$id.fc_zone_name;
        remoteViews.setTextViewText(i, F(context, data, zoneName, kekVarA));
        remoteViews.setTextColor(i, G(data, kekVarA));
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.fc_heart_rate, heartRate);
        f(remoteViews, context, data, kekVarA);
        if (kekVarA.b()) {
            g(remoteViews, context, data);
            return remoteViews;
        }
        h(remoteViews, data, progress, kekVarA, showTrackBall);
        return remoteViews;
    }

    @SuppressLint({"NewApi"})
    public final RemoteViews j(Context context, String syncText, String subtitleText, Icon sportIcon) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), com.heytap.sports.sportcast.R$layout.sport_cast_fc_end_waiting_card);
        remoteViews.setImageViewIcon(com.heytap.sports.sportcast.R$id.fc_end_sport_icon, sportIcon);
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.fc_end_sync_text, syncText);
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.fc_end_subtitle, subtitleText);
        return remoteViews;
    }

    @SuppressLint({"NewApi"})
    public final RemoteViews k(Context context, String sportName, String primaryText, String secondaryText, Icon sportIcon) {
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), com.heytap.sports.sportcast.R$layout.sport_cast_fc_view_record_card);
        remoteViews.setImageViewIcon(com.heytap.sports.sportcast.R$id.fc_view_sport_icon, sportIcon);
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.fc_view_sport_name, sportName);
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.fc_view_primary, primaryText);
        remoteViews.setTextViewText(com.heytap.sports.sportcast.R$id.fc_view_secondary, secondaryText);
        return remoteViews;
    }

    public final JSONObject l(String text, String desc) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("text", text).put(DBHealthReviewPlan.DESC, desc).put("position", 4).put("textAttr", new JSONObject().put("animEffect", -1));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final void m() {
        Bitmap bitmap = lastFatMaxBitmap;
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        lastFatMaxBitmap = null;
    }

    public final String n(int color) {
        String str = String.format("colorInt/%08X", Arrays.copyOf(new Object[]{Integer.valueOf(color)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @NotNull
    public final String o() {
        return a(0);
    }

    @NotNull
    public final JSONObject p(@NotNull String syncText) throws JSONException {
        Intrinsics.checkNotNullParameter(syncText, "syncText");
        JSONObject jSONObjectPut = new JSONObject().put("capsuleData", new JSONObject().put("type", "t_sym").put("firstIcon", new JSONObject().put("Icon", t(this, "icon/fc_custom_sport_icon", 0, "SMALL", null, null, 24, null))).put("lastTitle", l(syncText, syncText)));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    @NotNull
    public final JSONObject q(@NotNull String syncText, @NotNull String subtitleText) throws JSONException {
        Intrinsics.checkNotNullParameter(syncText, "syncText");
        Intrinsics.checkNotNullParameter(subtitleText, "subtitleText");
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_sym_action").put("firstIcon", new JSONObject().put("Icon", t(this, "icon/fc_custom_sport_icon", 0, "SMALL", null, null, 24, null))).put("firstTitle", new JSONObject().put("text", syncText).put(DBHealthReviewPlan.DESC, syncText)).put("firstContent", new JSONObject().put("text", subtitleText).put(DBHealthReviewPlan.DESC, subtitleText));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    @NotNull
    public final JSONObject r(@NotNull String pauseResumeText, @NotNull String switchText, boolean isWatchConnected) throws JSONException {
        Intrinsics.checkNotNullParameter(pauseResumeText, "pauseResumeText");
        Intrinsics.checkNotNullParameter(switchText, "switchText");
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_actions").put("arr", "eqd").put("btns", new JSONArray().put(B(pauseResumeText, "pi/fc_custom_pi_fluid_cloud_pause", isWatchConnected)).put(B(switchText, "pi/fc_custom_pi_switch", true)));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    public final JSONObject s(String iconRes, int shape, String size, String intent, FluidCloudSportIconLottieSpec lottie) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("icon", iconRes).put("shape", shape);
        if (size != null) {
            jSONObjectPut.put("size", size);
        }
        if (intent != null) {
            jSONObjectPut.put("intent", intent);
        }
        if (lottie != null) {
            jSONObjectPut.put("anim", new JSONObject().put("animSrc", lottie.getAnimSrc()).put("repeat", lottie.getRepeat()));
        }
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "apply(...)");
        return jSONObjectPut;
    }

    public final int u(WatchSportDisplayData data) {
        int iM = HeartRateZoneHelper.a.m(data);
        return iM != 1 ? iM != 2 ? com.heytap.sports.sportcast.R$string.sport_cast_keep_fatburn_livealert_reduce_intensity : com.heytap.sports.sportcast.R$string.sport_cast_keep_fatburn_livealert_keep : com.heytap.sports.sportcast.R$string.sport_cast_keep_fatburn_livealert_increase_intensity;
    }

    @NotNull
    public final String v(boolean requestTransientPanelExpand) {
        return a(requestTransientPanelExpand ? 12 : 0);
    }

    @NotNull
    public final JSONObject w(@NotNull String heartRate, @NotNull String zoneName, boolean isPaused, @NotNull String pausedText, int sportMode, boolean isFatBurnMode) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(heartRate, "heartRate");
        Intrinsics.checkNotNullParameter(zoneName, "zoneName");
        Intrinsics.checkNotNullParameter(pausedText, "pausedText");
        if (!isPaused) {
            pausedText = heartRate;
        }
        if (isPaused || StringsKt.isBlank(zoneName)) {
            str = pausedText;
        } else {
            str = heartRate + " " + zoneName;
        }
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_sym").put("firstIcon", new JSONObject().put("Icon", t(this, "icon/fc_custom_sport_icon", 0, "SMALL", null, a1k.a.a(sportMode, isPaused, isFatBurnMode), 8, null))).put("lastTitle", l(pausedText, str));
        if (!isPaused) {
            jSONObjectPut.put("lastIcon", new JSONObject().put("Icon", t(this, "icon/fc_custom_heart_icon", 0, "SMALL", null, null, 24, null)));
        }
        JSONObject jSONObjectPut2 = new JSONObject().put("capsuleData", jSONObjectPut);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    @NotNull
    public final JSONObject x(@NotNull kek mode, @NotNull String sportName, @NotNull String durationText, boolean isPaused, int sportMode, boolean isFatBurnMode, @NotNull String pauseResumeText, @NotNull String switchText, boolean isWatchConnected) throws JSONException {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        Intrinsics.checkNotNullParameter(pauseResumeText, "pauseResumeText");
        Intrinsics.checkNotNullParameter(switchText, "switchText");
        JSONObject jSONObjectPut = new JSONObject().put("structure", 1).put("primaryData", new JSONObject().put("type", "t_custom").put("rvId", "layout/fc_custom_card_rv")).put("criticalData", y(sportName, durationText, isPaused, sportMode, isFatBurnMode)).put("extensionData", r(pauseResumeText, switchText, isWatchConnected));
        if (mek.a.a(mode)) {
            jSONObjectPut.put("headerData", z(sportName, durationText, isPaused, sportMode, isFatBurnMode));
        }
        Intrinsics.checkNotNull(jSONObjectPut);
        return jSONObjectPut;
    }

    @NotNull
    public final JSONObject y(@NotNull String sportName, @NotNull String durationText, boolean isPaused, int sportMode, boolean isFatBurnMode) throws JSONException {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        String str = isPaused ? "fc_custom_action_icon_resume" : "fc_custom_action_icon_pause";
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_sym_action").put("firstIcon", new JSONObject().put("Icon", t(this, "icon/fc_custom_sport_icon", 0, "SMALL", null, a1k.a.a(sportMode, isPaused, isFatBurnMode), 8, null))).put("firstTitle", new JSONObject().put("text", sportName).put(DBHealthReviewPlan.DESC, sportName)).put("firstContent", new JSONObject().put("text", durationText).put(DBHealthReviewPlan.DESC, durationText)).put("lastIcons", new JSONArray().put(new JSONObject().put("Icon", t(this, "icon/" + str, 0, "SMALL", "pi/fc_custom_pi_lockscreen_pause", null, 16, null))));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    @NotNull
    public final JSONObject z(@NotNull String sportName, @NotNull String durationText, boolean isPaused, int sportMode, boolean isFatBurnMode) throws JSONException {
        Intrinsics.checkNotNullParameter(sportName, "sportName");
        Intrinsics.checkNotNullParameter(durationText, "durationText");
        JSONObject jSONObjectPut = new JSONObject().put("type", "t_sym").put("firstIcon", new JSONObject().put("Icon", t(this, "icon/fc_custom_sport_icon", 0, "SMALL", null, a1k.a.a(sportMode, isPaused, isFatBurnMode), 8, null))).put("firstTitle", new JSONObject().put("text", sportName).put(DBHealthReviewPlan.DESC, sportName).put("textSize", 16.0d)).put("lastTitle", new JSONObject().put("text", durationText).put(DBHealthReviewPlan.DESC, durationText).put("textSize", 16.0d));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
