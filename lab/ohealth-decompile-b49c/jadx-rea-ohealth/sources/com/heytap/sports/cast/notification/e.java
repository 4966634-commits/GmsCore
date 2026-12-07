package com.heytap.sports.cast.notification;

import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.drawable.IconCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.R$mipmap;
import com.heytap.sports.cast.notification.b;
import com.heytap.sports.cast.notification.f;
import com.heytap.sports.sportcast.R$string;
import com.oplus.aiunit.vision.SportNotificationPersistenceFlags;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.a0k;
import com.oplus.aiunit.vision.e5k;
import com.oplus.aiunit.vision.eyj;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gfk;
import com.oplus.aiunit.vision.i8k;
import com.oplus.aiunit.vision.jek;
import com.oplus.aiunit.vision.pfk;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.r2k;
import com.oplus.aiunit.vision.rfk;
import com.oplus.aiunit.vision.sfk;
import com.oplus.aiunit.vision.uxk;
import com.oplus.aiunit.vision.wh9;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001TB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JM\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012JC\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\u0010H\u0002¢\u0006\u0004\b$\u0010!J'\u0010'\u001a\u00020\u001b2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001bH\u0002¢\u0006\u0004\b)\u0010\u001dJ\u000f\u0010*\u001a\u00020\u001bH\u0002¢\u0006\u0004\b*\u0010\u001dJ\u0017\u0010,\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020\bH\u0002¢\u0006\u0004\b,\u0010-J+\u00101\u001a\u00020\u00102\u0006\u0010.\u001a\u00020\f2\b\b\u0002\u0010/\u001a\u00020\f2\b\b\u0002\u00100\u001a\u00020\fH\u0003¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\f¢\u0006\u0004\b3\u0010\u001fJ\u0015\u00105\u001a\u00020\u00102\u0006\u00104\u001a\u00020\f¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u00102\b\u00107\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b8\u00109J\u0015\u0010;\u001a\u00020\u00102\u0006\u0010:\u001a\u00020\f¢\u0006\u0004\b;\u00106J\u0015\u0010>\u001a\u00020\u00102\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bB\u0010AJ\u001f\u0010C\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020\b¢\u0006\u0004\bC\u0010DJ\u001f\u0010E\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010&\u001a\u00020\b¢\u0006\u0004\bE\u0010DJ\u0015\u0010F\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020\u0010¢\u0006\u0004\bH\u0010!J\u0015\u0010J\u001a\u00020\u00102\u0006\u0010I\u001a\u00020\f¢\u0006\u0004\bJ\u00106J\u000f\u0010K\u001a\u00020\u0010H\u0007¢\u0006\u0004\bK\u0010!J\u0015\u0010M\u001a\u00020\u00102\u0006\u0010L\u001a\u00020\f¢\u0006\u0004\bM\u00106J\u000f\u0010N\u001a\u00020\u0010H\u0000¢\u0006\u0004\bN\u0010!J\u000f\u0010O\u001a\u00020\u0010H\u0000¢\u0006\u0004\bO\u0010!J\u000f\u0010P\u001a\u00020\u0010H\u0000¢\u0006\u0004\bP\u0010!J\r\u0010Q\u001a\u00020\u0010¢\u0006\u0004\bQ\u0010!J\r\u0010R\u001a\u00020\f¢\u0006\u0004\bR\u0010\u001fJ\r\u0010S\u001a\u00020\f¢\u0006\u0004\bS\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010$R\u0018\u0010e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u0016\u0010i\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010$R\u0016\u0010k\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010 R\u001b\u0010o\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010\u001dR\u0016\u0010q\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010dR\u0016\u0010s\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010dR\u0016\u0010u\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010dR\u0016\u0010w\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010dR\u0016\u0010y\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010dR\u0016\u0010{\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010dR\u001b\u0010\u007f\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010m\u001a\u0004\b}\u0010~R\u001f\u0010\u0083\u0001\u001a\u00030\u0080\u00018BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\bM\u0010m\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0017\u0010\u0086\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bH\u0010\u0085\u0001R\u0017\u0010\u0089\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bN\u0010\u0088\u0001R/\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020\f0\u008a\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bO\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001d\u0010\u0093\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0091\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010mR\u0017\u0010\u0094\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010 R\u0018\u0010\u0098\u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0017\u0010\u0099\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010 R\u0018\u0010\u009c\u0001\u001a\u00030\u0092\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001¨\u0006\u009d\u0001"}, d2 = {"Lcom/heytap/sports/cast/notification/e;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/o3p;", "data", "", "sportName", "hrZoneInfo", "chipText", "", "showActions", "alwaysHideTracker", "attachFluidCloudCard", "", "U", "(Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZ)V", "contentTitle", "contentText", "subText", "Q", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/o3p;Z)V", "Lcom/heytap/sports/cast/notification/f$a;", "B", "()Lcom/heytap/sports/cast/notification/f$a;", "Landroid/app/PendingIntent;", "a0", "()Landroid/app/PendingIntent;", "L", "()Z", "Z", "()V", "Y", "K", "J", "entryMode", "recordId", "w", "(Ljava/lang/String;Ljava/lang/String;)Landroid/app/PendingIntent;", "y", "z", Constants.EXTRA_INTENT_ACTION, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)Landroid/app/PendingIntent;", "isPaused", "isWatchConnected", "addPauseResume", ExifInterface.LONGITUDE_WEST, "(ZZZ)V", "N", "suppressed", "f0", "(Z)V", com.google.android.gms.common.internal.a.KEY_PENDING_INTENT, "d0", "(Landroid/app/PendingIntent;)V", "active", "c0", "", "sessionId", "q", "(J)V", "l0", "(Lcom/oplus/aiunit/vision/o3p;)V", "h0", "j0", "(Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;)V", "D", "i0", "(Lcom/oplus/aiunit/vision/o3p;)Z", CmcdData.STREAMING_FORMAT_SS, DownloadService.KEY_FOREGROUND, "S", "b0", "switchModel", "r", "t", "u", "v", "k0", "g0", "M", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Landroidx/core/app/NotificationCompat$Builder;", "b", "Landroidx/core/app/NotificationCompat$Builder;", "builder", "Landroid/app/NotificationManager;", "c", "Landroid/app/NotificationManager;", "notificationManager", "d", "Lcom/oplus/aiunit/vision/o3p;", "lastData", "e", "createdAtMillis", "f", "Landroid/app/PendingIntent;", "courseReturnPendingIntent", "g", "contentPendingIntent", CmcdData.STREAMING_FORMAT_HLS, "activeSessionId", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "isCourseProjectionActive", "j", "Lkotlin/Lazy;", "I", "noOpPendingIntent", "k", "pauseResumePendingIntent", CmcdData.STREAM_TYPE_LIVE, "stopPendingIntent", CmcdData.OBJECT_TYPE_MANIFEST, "lockscreenCardSwitchFloatPendingIntent", "n", "fluidCloudSwitchFloatPendingIntent", "o", "switchFloatPendingIntent", TtmlNode.TAG_P, "deletePendingIntent", "Lcom/heytap/sports/cast/notification/d;", "H", "()Lcom/heytap/sports/cast/notification/d;", "launchConsentNotificationBuilder", "Lcom/heytap/sports/cast/notification/c;", UserInfo.SEX_FEMALE, "()Lcom/heytap/sports/cast/notification/c;", "desktopConsentPanelLauncher", "Lcom/heytap/sports/cast/notification/f;", "Lcom/heytap/sports/cast/notification/f;", "watchLiveNotificationBuilder", "Lcom/oplus/aiunit/vision/r2k;", "Lcom/oplus/aiunit/vision/r2k;", "runningFluidCloudPanelExpand", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "getOutOfAppTransientPanelExpandAllowed", "()Lkotlin/jvm/functions/Function0;", "e0", "(Lkotlin/jvm/functions/Function0;)V", "outOfAppTransientPanelExpandAllowed", "Lkotlin/Lazy;", "Lcom/heytap/sports/cast/notification/b;", "endStatePosterLazy", "hasReportedExposure", "Lcom/oplus/aiunit/vision/gfk;", "x", "Lcom/oplus/aiunit/vision/gfk;", "dismissSuppressor", "sportNotificationSuppressed", "G", "()Lcom/heytap/sports/cast/notification/b;", "endStatePoster", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public NotificationCompat.Builder builder;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public NotificationManager notificationManager;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public WatchSportDisplayData lastData;

    /* renamed from: e, reason: from kotlin metadata */
    public long createdAtMillis;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public PendingIntent courseReturnPendingIntent;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public PendingIntent contentPendingIntent;

    /* renamed from: h, reason: from kotlin metadata */
    public long activeSessionId;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean isCourseProjectionActive;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy noOpPendingIntent;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public PendingIntent pauseResumePendingIntent;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public PendingIntent stopPendingIntent;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public PendingIntent lockscreenCardSwitchFloatPendingIntent;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public PendingIntent fluidCloudSwitchFloatPendingIntent;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public PendingIntent switchFloatPendingIntent;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public PendingIntent deletePendingIntent;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy launchConsentNotificationBuilder;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy desktopConsentPanelLauncher;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final f watchLiveNotificationBuilder;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final r2k runningFluidCloudPanelExpand;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public Function0<Boolean> outOfAppTransientPanelExpandAllowed;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy<com.heytap.sports.cast.notification.b> endStatePosterLazy;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean hasReportedExposure;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final gfk dismissSuppressor;

    /* renamed from: y, reason: from kotlin metadata */
    public volatile boolean sportNotificationSuppressed;
    public static final int A = 8;

    @Metadata(d1 = {"\u0000Q\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017JA\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010 J\u000f\u0010#\u001a\u00020\u0015H\u0016¢\u0006\u0004\b#\u0010\u0017R\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0016\u0010+\u001a\u0004\u0018\u00010(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0014\u00101\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u0010\u0017¨\u00062"}, d2 = {"com/heytap/sports/cast/notification/e$b", "Lcom/heytap/sports/cast/notification/b$b;", "Lcom/oplus/aiunit/vision/o3p;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/o3p;", "data", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/o3p;)V", "Landroid/app/PendingIntent;", com.google.android.gms.common.internal.a.KEY_PENDING_INTENT, CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/app/PendingIntent;)V", "", "entryMode", "recordId", "f", "(Ljava/lang/String;Ljava/lang/String;)Landroid/app/PendingIntent;", "Lcom/heytap/sports/cast/notification/f$a;", TtmlNode.TAG_P, "()Lcom/heytap/sports/cast/notification/f$a;", "", CmcdData.STREAM_TYPE_LIVE, "()Z", "contentTitle", "contentText", "subText", "chipText", "showActions", "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/o3p;Z)V", "b", "()V", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "e", "Lcom/heytap/sports/cast/notification/f;", "d", "()Lcom/heytap/sports/cast/notification/f;", "watchLiveNotificationBuilder", "Landroid/app/NotificationManager;", "j", "()Landroid/app/NotificationManager;", "notificationManager", "", "g", "()J", "createdAtMillis", "n", "isCourseProjectionActive", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements b.InterfaceC0479b {
        public b() {
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public void a() {
            e.this.u();
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public void b() {
            e.this.Z();
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public f d() {
            return e.this.watchLiveNotificationBuilder;
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public boolean e() {
            return e.this.getSportNotificationSuppressed();
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public PendingIntent f(String entryMode, String recordId) {
            return e.this.w(entryMode, recordId);
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public long g() {
            return e.this.createdAtMillis;
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public WatchSportDisplayData h() {
            return e.this.lastData;
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public void i(WatchSportDisplayData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            e.this.lastData = data;
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public NotificationManager j() {
            return e.this.notificationManager;
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public void k() {
            e.this.t();
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public boolean l() {
            return e.this.M();
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public void m(PendingIntent pendingIntent) {
            Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
            e.this.contentPendingIntent = pendingIntent;
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public boolean n() {
            return e.this.isCourseProjectionActive;
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public void o(String contentTitle, String contentText, String subText, String chipText, WatchSportDisplayData data, boolean showActions) {
            Intrinsics.checkNotNullParameter(contentTitle, "contentTitle");
            Intrinsics.checkNotNullParameter(contentText, "contentText");
            Intrinsics.checkNotNullParameter(chipText, "chipText");
            Intrinsics.checkNotNullParameter(data, "data");
            e.this.Q(contentTitle, contentText, subText, chipText, data, showActions);
        }

        @Override // com.heytap.sports.cast.notification.b.InterfaceC0479b
        public f.ActionIntents p() {
            return e.this.B();
        }
    }

    public e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.createdAtMillis = System.currentTimeMillis();
        this.contentPendingIntent = x(this, null, null, 3, null);
        this.noOpPendingIntent = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hfk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.sports.cast.notification.e.P(this.i);
            }
        });
        this.pauseResumePendingIntent = z();
        this.stopPendingIntent = A("com.heytap.sports.ACTION_STOP");
        this.lockscreenCardSwitchFloatPendingIntent = pfk.e(context, this.activeSessionId);
        this.fluidCloudSwitchFloatPendingIntent = pfk.d(context, this.activeSessionId);
        this.switchFloatPendingIntent = A("com.heytap.sports.ACTION_SWITCH_TO_FLOAT");
        this.deletePendingIntent = A("com.heytap.sports.ACTION_NOTIFICATION_DISMISSED");
        this.launchConsentNotificationBuilder = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ifk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.sports.cast.notification.e.O(this.i);
            }
        });
        this.desktopConsentPanelLauncher = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.jfk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.sports.cast.notification.e.C(this.i);
            }
        });
        this.watchLiveNotificationBuilder = new f(context);
        this.runningFluidCloudPanelExpand = new r2k(null, 1, null);
        this.outOfAppTransientPanelExpandAllowed = new Function0() { // from class: com.oplus.aiunit.vision.kfk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(com.heytap.sports.cast.notification.e.T());
            }
        };
        this.endStatePosterLazy = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.lfk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.sports.cast.notification.e.E(this.i);
            }
        });
        this.dismissSuppressor = new gfk(null, 1, null);
        K();
        J();
    }

    public static final c C(e eVar) {
        return new c(eVar.context);
    }

    public static final com.heytap.sports.cast.notification.b E(e eVar) {
        return new com.heytap.sports.cast.notification.b(eVar.context, eVar.new b());
    }

    public static final d O(e eVar) {
        return new d(eVar.context);
    }

    public static final PendingIntent P(e eVar) {
        return eVar.y();
    }

    public static /* synthetic */ void R(e eVar, String str, String str2, String str3, String str4, WatchSportDisplayData watchSportDisplayData, boolean z, int i, Object obj) {
        if ((i & 32) != 0) {
            z = true;
        }
        eVar.Q(str, str2, str3, str4, watchSportDisplayData, z);
    }

    public static final boolean T() {
        return true;
    }

    public static /* synthetic */ void V(e eVar, WatchSportDisplayData watchSportDisplayData, String str, String str2, String str3, boolean z, boolean z2, boolean z3, int i, Object obj) {
        boolean z4;
        e eVar2;
        WatchSportDisplayData watchSportDisplayData2;
        String str4;
        String str5;
        String str6;
        if ((i & 16) != 0) {
            z = true;
        }
        boolean z5 = z;
        boolean z6 = (i & 32) != 0 ? false : z2;
        if ((i & 64) != 0) {
            z4 = false;
            watchSportDisplayData2 = watchSportDisplayData;
            str4 = str;
            str5 = str2;
            str6 = str3;
            eVar2 = eVar;
        } else {
            z4 = z3;
            eVar2 = eVar;
            watchSportDisplayData2 = watchSportDisplayData;
            str4 = str;
            str5 = str2;
            str6 = str3;
        }
        eVar2.U(watchSportDisplayData2, str4, str5, str6, z5, z6, z4);
    }

    public static /* synthetic */ void X(e eVar, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            z3 = true;
        }
        eVar.W(z, z2, z3);
    }

    public static /* synthetic */ PendingIntent x(e eVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        return eVar.w(str, str2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        if (r4.equals("com.heytap.sports.ACTION_NOTIFICATION_DISMISSED") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r4.equals("com.heytap.sports.ACTION_SWITCH_TO_FLOAT") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        if (r4.equals("com.heytap.sports.ACTION_STOP") != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        return com.oplus.aiunit.vision.pfk.j(r3.context, r4, r3.activeSessionId);
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
    
        if (r4.equals("com.heytap.sports.ACTION_PAUSE_RESUME") != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PendingIntent A(String action) {
        switch (action.hashCode()) {
            case -2108614506:
                break;
            case -1461325041:
                break;
            case 1085043145:
                break;
            case 1085424464:
                if (action.equals("ACTION_CONTENT")) {
                    return x(this, null, null, 3, null);
                }
                throw new IllegalArgumentException("Unknown action: " + action);
            case 1867232074:
                break;
            default:
                throw new IllegalArgumentException("Unknown action: " + action);
        }
    }

    public final f.ActionIntents B() {
        PendingIntent pendingIntent = pfk.k(L(), Settings.canDrawOverlays(this.context), this.courseReturnPendingIntent != null) ? this.fluidCloudSwitchFloatPendingIntent : this.lockscreenCardSwitchFloatPendingIntent;
        PendingIntent pendingIntent2 = this.contentPendingIntent;
        PendingIntent pendingIntent3 = this.deletePendingIntent;
        PendingIntent pendingIntent4 = this.pauseResumePendingIntent;
        return new f.ActionIntents(pendingIntent2, pendingIntent3, pendingIntent4, pendingIntent4, a0(), this.fluidCloudSwitchFloatPendingIntent, pendingIntent, I());
    }

    public final void D(@Nullable WatchSportDisplayData data, @NotNull String recordId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        this.sportNotificationSuppressed = false;
        if (sfk.a.d()) {
            Y();
        }
        G().e(data, recordId);
    }

    public final c F() {
        return (c) this.desktopConsentPanelLauncher.getValue();
    }

    public final com.heytap.sports.cast.notification.b G() {
        return this.endStatePosterLazy.getValue();
    }

    public final d H() {
        return (d) this.launchConsentNotificationBuilder.getValue();
    }

    public final PendingIntent I() {
        return (PendingIntent) this.noOpPendingIntent.getValue();
    }

    public final void J() {
        NotificationCompat.Builder showWhen = new NotificationCompat.Builder(this.context, "com.heytap.watch.sport.live").setSmallIcon(R$mipmap.lib_base_ic_launcher).setPriority(0).setOngoing(true).setOnlyAlertOnce(true).setSound(null).setVibrate(new long[]{0}).setContentTitle(this.context.getString(eyj.a.a())).setContentText("--").setContentIntent(this.contentPendingIntent).setDeleteIntent(this.deletePendingIntent).setWhen(this.createdAtMillis).setShowWhen(false);
        Intrinsics.checkNotNullExpressionValue(showWhen, "setShowWhen(...)");
        this.builder = showWhen;
        X(this, false, false, false, 6, null);
    }

    public final void K() {
        Object systemService = this.context.getSystemService("notification");
        NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
        this.notificationManager = notificationManager;
        if (notificationManager == null) {
            return;
        }
        SportCastNotificationChannelLocalizer.a.b(this.context);
        f2b.o("SportNotificationHelper", "initChannel: channel=com.heytap.watch.sport.live");
    }

    public final boolean L() {
        Object systemService = this.context.getSystemService("keyguard");
        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        if (keyguardManager != null) {
            return keyguardManager.isKeyguardLocked();
        }
        return true;
    }

    public final boolean M() {
        NotificationChannel notificationChannel;
        NotificationManager notificationManager = this.notificationManager;
        return (notificationManager == null || (notificationChannel = notificationManager.getNotificationChannel("com.heytap.watch.sport.live")) == null) ? NotificationManagerCompat.from(this.context).areNotificationsEnabled() : notificationChannel.getImportance() != 0 && NotificationManagerCompat.from(this.context).areNotificationsEnabled();
    }

    /* renamed from: N, reason: from getter */
    public final boolean getSportNotificationSuppressed() {
        return this.sportNotificationSuppressed;
    }

    @SuppressLint({"RestrictedApi"})
    public final void Q(String contentTitle, String contentText, String subText, String chipText, WatchSportDisplayData data, boolean showActions) {
        NotificationCompat.Builder builder = null;
        if (showActions) {
            W(data.getIsPaused(), data.getIsWatchConnected(), data.getIsWatchConnected());
        } else {
            NotificationCompat.Builder builder2 = this.builder;
            if (builder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("builder");
                builder2 = null;
            }
            builder2.mActions.clear();
        }
        NotificationCompat.Builder builder3 = this.builder;
        if (builder3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
            builder3 = null;
        }
        builder3.setContentIntent(this.contentPendingIntent);
        NotificationCompat.Builder builder4 = this.builder;
        if (builder4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
            builder4 = null;
        }
        builder4.setContentTitle(contentTitle);
        NotificationCompat.Builder builder5 = this.builder;
        if (builder5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
            builder5 = null;
        }
        builder5.setContentText(contentText);
        if (subText != null) {
            NotificationCompat.Builder builder6 = this.builder;
            if (builder6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("builder");
                builder6 = null;
            }
            builder6.setSubText(subText);
        }
        NotificationCompat.Builder builder7 = this.builder;
        if (builder7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
            builder7 = null;
        }
        builder7.setStyle(new NotificationCompat.BigTextStyle().bigText(contentText));
        rfk rfkVar = rfk.a;
        SportNotificationPersistenceFlags sportNotificationPersistenceFlagsA = rfkVar.a(showActions);
        SportNotificationPersistenceFlags sportNotificationPersistenceFlagsD = rfkVar.d();
        NotificationCompat.Builder builder8 = this.builder;
        if (builder8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
            builder8 = null;
        }
        builder8.setOngoing(sportNotificationPersistenceFlagsA.getOngoing()).setAutoCancel(sportNotificationPersistenceFlagsA.getAutoCancel());
        NotificationCompat.Builder builder9 = this.builder;
        if (builder9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
            builder9 = null;
        }
        Notification notificationBuild = builder9.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        NotificationCompat.Builder builder10 = this.builder;
        if (builder10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
        } else {
            builder = builder10;
        }
        builder.setOngoing(sportNotificationPersistenceFlagsD.getOngoing()).setAutoCancel(sportNotificationPersistenceFlagsD.getAutoCancel());
        this.watchLiveNotificationBuilder.c(notificationBuild, false, chipText);
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.notify(10087, notificationBuild);
        }
        Z();
    }

    public final void S(boolean foreground) {
        F().r(foreground);
    }

    @SuppressLint({"NewApi"})
    public final void U(WatchSportDisplayData data, String sportName, String hrZoneInfo, String chipText, boolean showActions, boolean alwaysHideTracker, boolean attachFluidCloudCard) {
        e5k e5kVar = e5k.a;
        boolean zA = e5kVar.a();
        f.ContentLayout contentLayoutR = this.watchLiveNotificationBuilder.r(sportName, hrZoneInfo, data, alwaysHideTracker, zA);
        f.ActionIntents actionIntentsB = B();
        Notification notificationK = this.watchLiveNotificationBuilder.k(contentLayoutR.getContentTitle(), contentLayoutR.getSubText(), contentLayoutR.getContentText(), data, actionIntentsB, this.createdAtMillis, this.isCourseProjectionActive, showActions, alwaysHideTracker, zA);
        if (notificationK == null) {
            return;
        }
        if (contentLayoutR.getShowHeaderTime()) {
            notificationK.when = System.currentTimeMillis();
            notificationK.extras.putBoolean(NotificationCompat.EXTRA_SHOW_WHEN, true);
        }
        this.watchLiveNotificationBuilder.c(notificationK, zA, chipText);
        boolean z = attachFluidCloudCard && zA && e5kVar.c();
        boolean zBooleanValue = this.outOfAppTransientPanelExpandAllowed.invoke().booleanValue();
        boolean zD = z ? this.runningFluidCloudPanelExpand.d(zBooleanValue) : false;
        if (zD) {
            f2b.c("SportNotificationHelper", "running fluid-cloud panel expand window active: remindType=12");
        } else if (z && !zBooleanValue) {
            f2b.c("SportNotificationHelper", "running fluid-cloud panel expand skipped: in-app UI visible");
        }
        this.watchLiveNotificationBuilder.e(notificationK, data, sportName, actionIntentsB, zA, attachFluidCloudCard, false, (3968 & 128) != 0 ? false : false, (3968 & 256) != 0 ? null : null, (3968 & 512) != 0 ? null : null, (3968 & 1024) != 0 ? null : null, (3968 & 2048) != 0 ? null : null, this.isCourseProjectionActive, (3968 & 8192) != 0 ? false : zD);
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.notify(10087, notificationK);
        }
        Z();
    }

    @SuppressLint({"RestrictedApi"})
    public final void W(boolean isPaused, boolean isWatchConnected, boolean addPauseResume) {
        String string;
        NotificationCompat.Builder builder = this.builder;
        NotificationCompat.Builder builder2 = null;
        if (builder == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
            builder = null;
        }
        builder.mActions.clear();
        if (addPauseResume) {
            if (isPaused) {
                string = this.context.getString(R$string.sport_cast_watch_notification_action_resume);
                Intrinsics.checkNotNull(string);
            } else {
                string = this.context.getString(R$string.sport_cast_watch_notification_action_pause);
                Intrinsics.checkNotNull(string);
            }
            NotificationCompat.Action actionBuild = new NotificationCompat.Action.Builder((IconCompat) null, string, isWatchConnected ? this.pauseResumePendingIntent : I()).setAuthenticationRequired(true).build();
            Intrinsics.checkNotNullExpressionValue(actionBuild, "build(...)");
            NotificationCompat.Builder builder3 = this.builder;
            if (builder3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("builder");
                builder3 = null;
            }
            builder3.addAction(actionBuild);
        }
        NotificationCompat.Action actionBuild2 = new NotificationCompat.Action.Builder((IconCompat) null, this.context.getString(R$string.sport_cast_watch_notification_action_change_float), a0()).setAuthenticationRequired(true).build();
        Intrinsics.checkNotNullExpressionValue(actionBuild2, "build(...)");
        NotificationCompat.Builder builder4 = this.builder;
        if (builder4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("builder");
        } else {
            builder2 = builder4;
        }
        builder2.addAction(actionBuild2);
    }

    public final void Y() {
        NotificationCompat.Builder builder = null;
        this.createdAtMillis = sfk.b(sfk.a, 0L, 1, null);
        NotificationCompat.Builder builder2 = this.builder;
        if (builder2 != null) {
            if (builder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("builder");
            } else {
                builder = builder2;
            }
            builder.setWhen(this.createdAtMillis);
        }
    }

    public final void Z() {
        if (this.hasReportedExposure) {
            return;
        }
        this.hasReportedExposure = true;
        f2b.o("SportNotificationHelper", "reportExposureOnce: notification first exposed in this exercise");
        pqc.d().a("pageid", "cast.SportNotificationHelper").a("moduleid", -1).b();
    }

    public final PendingIntent a0() {
        return pfk.l(Settings.canDrawOverlays(this.context), this.courseReturnPendingIntent != null) ? this.switchFloatPendingIntent : this.lockscreenCardSwitchFloatPendingIntent;
    }

    @SuppressLint({"RestrictedApi"})
    public final void b0() {
        if (this.sportNotificationSuppressed) {
            f2b.o("SportNotificationHelper", "restore skipped: sport notification suppressed for session");
            return;
        }
        Y();
        f2b.o("SportNotificationHelper", "restore");
        WatchSportDisplayData watchSportDisplayData = this.lastData;
        if (watchSportDisplayData == null) {
            return;
        }
        X(this, watchSportDisplayData.getIsPaused(), watchSportDisplayData.getIsWatchConnected(), false, 4, null);
        l0(watchSportDisplayData);
    }

    public final void c0(boolean active) {
        this.isCourseProjectionActive = active;
    }

    public final void d0(@Nullable PendingIntent pendingIntent) {
        this.courseReturnPendingIntent = pendingIntent;
        NotificationCompat.Builder builder = null;
        this.contentPendingIntent = x(this, null, null, 3, null);
        NotificationCompat.Builder builder2 = this.builder;
        if (builder2 != null) {
            if (builder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("builder");
            } else {
                builder = builder2;
            }
            builder.setContentIntent(this.contentPendingIntent);
        }
    }

    public final void e0(@NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.outOfAppTransientPanelExpandAllowed = function0;
    }

    public final void f0(boolean suppressed) {
        this.sportNotificationSuppressed = suppressed;
    }

    public final boolean g0() {
        return this.dismissSuppressor.e();
    }

    public final void h0(@Nullable WatchSportDisplayData data) {
        if (this.sportNotificationSuppressed) {
            f2b.o("SportNotificationHelper", "showEndWaitingNotification skipped: sport notification suppressed");
            return;
        }
        s();
        if (sfk.a.d()) {
            Y();
        }
        G().l(data);
    }

    public final boolean i0(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!M()) {
            f2b.o("SportNotificationHelper", "showLaunchConsentPrompt: notification permission denied, skip");
            return false;
        }
        Notification notificationE = H().e(data, this.watchLiveNotificationBuilder.o(i8k.a.e(data.getSportMode()), uxk.a.a(data)));
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.notify(10088, notificationE);
        }
        f2b.o("SportNotificationHelper", "showLaunchConsentPrompt: posted, notificationId=10088");
        F().u(data);
        pqc.d().a("pageid", "cast.Authorization").a("moduleid", -1).b();
        return true;
    }

    public final void j0(@Nullable WatchSportDisplayData data, @NotNull String recordId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        this.sportNotificationSuppressed = false;
        s();
        if (sfk.a.d()) {
            Y();
        }
        if (this.outOfAppTransientPanelExpandAllowed.invoke().booleanValue()) {
            G().m(data, recordId, true);
        } else {
            f2b.o("SportNotificationHelper", "showViewRecordNotification skipped: in-app UI visible");
            r(false);
        }
    }

    public final void k0() {
        this.sportNotificationSuppressed = true;
        if (this.endStatePosterLazy.isInitialized()) {
            G().c();
        }
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.cancel(10087);
        }
        NotificationManager notificationManager2 = this.notificationManager;
        if (notificationManager2 != null) {
            notificationManager2.cancel(10090);
        }
        this.hasReportedExposure = false;
        this.dismissSuppressor.d();
        f2b.o("SportNotificationHelper", "suppressAfterUserDismiss: notification cancelled and suppressed");
    }

    public final void l0(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.sportNotificationSuppressed) {
            return;
        }
        if (!M()) {
            f2b.o("SportNotificationHelper", "updateNotification: notification permission denied, skip");
            return;
        }
        this.contentPendingIntent = x(this, null, null, 3, null);
        this.lastData = data;
        try {
            String strD = wh9.a.d(this.context, data, this.isCourseProjectionActive);
            String strA = i8k.a.a(this.context, data.getSportMode(), data.getDeviceSportName());
            String string = this.context.getString(R$string.sport_cast_watch_notification_paused);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (!data.getIsPaused()) {
                string = a0k.a.a(this.context, data.getHeartRate());
            }
            String str = string;
            if (Build.VERSION.SDK_INT >= 36) {
                V(this, data, strA, strD, str, false, false, true, 48, null);
            } else {
                R(this, strA, strD, null, str, data, false, 32, null);
            }
        } catch (Exception e) {
            f2b.h("SportNotificationHelper", "updateNotification failed: " + e.getMessage(), e);
        }
    }

    public final void q(long sessionId) {
        this.activeSessionId = sessionId;
        if (sfk.a.c(sessionId)) {
            Y();
            this.runningFluidCloudPanelExpand.c();
        }
        this.pauseResumePendingIntent = z();
        this.stopPendingIntent = A("com.heytap.sports.ACTION_STOP");
        this.lockscreenCardSwitchFloatPendingIntent = pfk.e(this.context, sessionId);
        this.fluidCloudSwitchFloatPendingIntent = pfk.d(this.context, sessionId);
        this.switchFloatPendingIntent = A("com.heytap.sports.ACTION_SWITCH_TO_FLOAT");
        this.deletePendingIntent = A("com.heytap.sports.ACTION_NOTIFICATION_DISMISSED");
        NotificationCompat.Builder builder = this.builder;
        if (builder != null) {
            if (builder == null) {
                Intrinsics.throwUninitializedPropertyAccessException("builder");
                builder = null;
            }
            builder.setDeleteIntent(this.deletePendingIntent);
            WatchSportDisplayData watchSportDisplayData = this.lastData;
            X(this, watchSportDisplayData != null && watchSportDisplayData.getIsPaused(), false, false, 6, null);
        }
    }

    public final void r(boolean switchModel) {
        if (this.endStatePosterLazy.isInitialized()) {
            G().c();
        }
        if (switchModel) {
            this.dismissSuppressor.c();
        }
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.cancel(10087);
        }
        NotificationManager notificationManager2 = this.notificationManager;
        if (notificationManager2 != null) {
            notificationManager2.cancel(10090);
        }
        if (switchModel) {
            return;
        }
        this.hasReportedExposure = false;
        jek.a.m();
        this.dismissSuppressor.d();
    }

    public final void s() {
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.cancel(10088);
        }
        F().n();
    }

    public final void t() {
        this.dismissSuppressor.c();
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.cancel(10087);
        }
    }

    public final void u() {
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.cancel(10090);
        }
    }

    public final void v() {
        if (this.endStatePosterLazy.isInitialized()) {
            G().d();
        }
    }

    public final PendingIntent w(String entryMode, String recordId) {
        return pfk.g(this.context, this.courseReturnPendingIntent, entryMode, recordId);
    }

    public final PendingIntent y() {
        PendingIntent broadcast = PendingIntent.getBroadcast(this.context, 551506, new Intent("com.heytap.sports.ACTION_NO_OP").setPackage(this.context.getPackageName()), 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final PendingIntent z() {
        return pfk.j(this.context, "com.heytap.sports.ACTION_PAUSE_RESUME", this.activeSessionId);
    }
}
