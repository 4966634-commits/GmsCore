package com.heytap.sports.cast.notification;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.IconCompat;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.sports.cast.manager.SportCastControlReceiver;
import com.heytap.sports.cast.notification.SportLaunchConsentNotificationStyle;
import com.heytap.sports.sportcast.R$drawable;
import com.heytap.sports.sportcast.R$string;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.e5k;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.i8k;
import com.oplus.aiunit.vision.l5d;
import com.oplus.aiunit.vision.o0k;
import com.oplus.aiunit.vision.rdk;
import com.oplus.aiunit.vision.xim;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u0000 E2\u00020\u0001:\u0003/ =B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u0011H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J+\u0010/\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00112\n\b\u0002\u0010.\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b/\u00100JG\u00109\u001a\u00020\u001f2\u0006\u00101\u001a\u00020'2\u0006\u00102\u001a\u00020'2\u0006\u00103\u001a\u00020\u00112\u0006\u00104\u001a\u00020\u00112\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020%2\u0006\u00108\u001a\u00020%H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\n2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010?R\u001b\u0010D\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010A\u001a\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/heytap/sports/cast/notification/d;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/o3p;", "data", "Landroid/graphics/drawable/Icon;", "sportIcon", "Landroid/app/Notification;", "e", "(Lcom/oplus/aiunit/vision/o3p;Landroid/graphics/drawable/Icon;)Landroid/app/Notification;", "Lcom/heytap/sports/cast/notification/d$c;", DataCollection.CONTENT, "Lcom/heytap/sports/cast/notification/d$b;", DBWristTemperatureStat.ACTIONS, "", "attachCustomCard", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/sports/cast/notification/d$c;Landroid/graphics/drawable/Icon;Lcom/heytap/sports/cast/notification/d$b;Z)Landroid/app/Notification;", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/heytap/sports/cast/notification/d$c;Landroid/graphics/drawable/Icon;Lcom/heytap/sports/cast/notification/d$b;)Landroid/app/Notification;", "f", "g", "(Lcom/heytap/sports/cast/notification/d$c;Lcom/heytap/sports/cast/notification/d$b;)Landroid/app/Notification;", "showWhen", "Landroid/app/Notification$Builder;", "j", "(Z)Landroid/app/Notification$Builder;", "builder", "", "b", "(Landroid/app/Notification$Builder;Lcom/heytap/sports/cast/notification/d$b;)V", "useFluidCloudTitle", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/o3p;Z)Lcom/heytap/sports/cast/notification/d$c;", "", Constants.EXTRA_INTENT_ACTION, "", "requestCode", "Landroid/app/PendingIntent;", "k", "(Ljava/lang/String;I)Landroid/app/PendingIntent;", "notification", "requestPromoted", "chipText", "c", "(Landroid/app/Notification;ZLjava/lang/String;)V", "sdkInt", "romVersion", "canPostPromoted", "supportCustomCard", "Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle$b;", "decision", DBHealthReviewPlan.TITLE, "subtitle", "n", "(IIZZLcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle$b;Ljava/lang/String;Ljava/lang/String;)V", "o", "(Landroid/app/Notification;Lcom/heytap/sports/cast/notification/SportLaunchConsentNotificationStyle$b;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "Z", "isColorOS16", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_MANIFEST, "()Landroid/app/PendingIntent;", "deletePendingIntent", "d", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class d {
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isColorOS16;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy deletePendingIntent;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0015\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/heytap/sports/cast/notification/d$b;", "", "", "closeLabel", "viewLabel", "Landroid/app/PendingIntent;", "closePendingIntent", "viewPendingIntent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/app/PendingIntent;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "b", "c", "Landroid/app/PendingIntent;", "()Landroid/app/PendingIntent;", "d", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.notification.d$b, reason: from toString */
    public static final /* data */ class ConsentActions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String closeLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewLabel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PendingIntent closePendingIntent;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PendingIntent viewPendingIntent;

        public ConsentActions(@NotNull String closeLabel, @NotNull String viewLabel, @NotNull PendingIntent closePendingIntent, @NotNull PendingIntent viewPendingIntent) {
            Intrinsics.checkNotNullParameter(closeLabel, "closeLabel");
            Intrinsics.checkNotNullParameter(viewLabel, "viewLabel");
            Intrinsics.checkNotNullParameter(closePendingIntent, "closePendingIntent");
            Intrinsics.checkNotNullParameter(viewPendingIntent, "viewPendingIntent");
            this.closeLabel = closeLabel;
            this.viewLabel = viewLabel;
            this.closePendingIntent = closePendingIntent;
            this.viewPendingIntent = viewPendingIntent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCloseLabel() {
            return this.closeLabel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PendingIntent getClosePendingIntent() {
            return this.closePendingIntent;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getViewLabel() {
            return this.viewLabel;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final PendingIntent getViewPendingIntent() {
            return this.viewPendingIntent;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConsentActions)) {
                return false;
            }
            ConsentActions consentActions = (ConsentActions) other;
            return Intrinsics.areEqual(this.closeLabel, consentActions.closeLabel) && Intrinsics.areEqual(this.viewLabel, consentActions.viewLabel) && Intrinsics.areEqual(this.closePendingIntent, consentActions.closePendingIntent) && Intrinsics.areEqual(this.viewPendingIntent, consentActions.viewPendingIntent);
        }

        public int hashCode() {
            return (((((this.closeLabel.hashCode() * 31) + this.viewLabel.hashCode()) * 31) + this.closePendingIntent.hashCode()) * 31) + this.viewPendingIntent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConsentActions(closeLabel=" + this.closeLabel + ", viewLabel=" + this.viewLabel + ", closePendingIntent=" + this.closePendingIntent + ", viewPendingIntent=" + this.viewPendingIntent + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/heytap/sports/cast/notification/d$c;", "", "", DBHealthReviewPlan.TITLE, "subtitle", "closeLabel", "viewLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "c", "b", "d", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.notification.d$c, reason: from toString */
    public static final /* data */ class ConsentContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subtitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String closeLabel;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String viewLabel;

        public ConsentContent(@NotNull String title, @NotNull String subtitle, @NotNull String closeLabel, @NotNull String viewLabel) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(closeLabel, "closeLabel");
            Intrinsics.checkNotNullParameter(viewLabel, "viewLabel");
            this.title = title;
            this.subtitle = subtitle;
            this.closeLabel = closeLabel;
            this.viewLabel = viewLabel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCloseLabel() {
            return this.closeLabel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getViewLabel() {
            return this.viewLabel;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConsentContent)) {
                return false;
            }
            ConsentContent consentContent = (ConsentContent) other;
            return Intrinsics.areEqual(this.title, consentContent.title) && Intrinsics.areEqual(this.subtitle, consentContent.subtitle) && Intrinsics.areEqual(this.closeLabel, consentContent.closeLabel) && Intrinsics.areEqual(this.viewLabel, consentContent.viewLabel);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.closeLabel.hashCode()) * 31) + this.viewLabel.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConsentContent(title=" + this.title + ", subtitle=" + this.subtitle + ", closeLabel=" + this.closeLabel + ", viewLabel=" + this.viewLabel + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.notification.d$d, reason: collision with other inner class name */
    public static final /* synthetic */ class C0481d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportLaunchConsentNotificationStyle.values().length];
            try {
                iArr[SportLaunchConsentNotificationStyle.OPPO_LIVE_UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportLaunchConsentNotificationStyle.GOOGLE_LIVE_UPDATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportLaunchConsentNotificationStyle.API36_STANDARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportLaunchConsentNotificationStyle.COMPAT_STANDARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.isColorOS16 = l5d.f();
        this.deletePendingIntent = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wdk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.heytap.sports.cast.notification.d.l(this.i);
            }
        });
    }

    public static /* synthetic */ void d(d dVar, Notification notification, boolean z, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        dVar.c(notification, z, str);
    }

    public static final PendingIntent l(d dVar) {
        return dVar.k("com.heytap.sports.ACTION_CAST_CONSENT_DISMISSED", 551511);
    }

    @SuppressLint({"NewApi"})
    public final void b(Notification.Builder builder, ConsentActions actions) {
        builder.addAction(new Notification.Action.Builder((Icon) null, actions.getCloseLabel(), actions.getClosePendingIntent()).build());
        builder.addAction(new Notification.Action.Builder((Icon) null, actions.getViewLabel(), actions.getViewPendingIntent()).build());
    }

    public final void c(Notification notification, boolean requestPromoted, String chipText) {
        Bundle bundle = notification.extras;
        bundle.putBoolean("android.requestPromotedOngoing", requestPromoted);
        if (chipText != null) {
            bundle.putString("android.shortCriticalText", chipText);
        } else {
            bundle.remove("android.shortCriticalText");
        }
    }

    @NotNull
    public final Notification e(@NotNull WatchSportDisplayData data, @NotNull Icon sportIcon) {
        Notification notificationI;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sportIcon, "sportIcon");
        int i = Build.VERSION.SDK_INT;
        e5k e5kVar = e5k.a;
        boolean zA = e5kVar.a();
        boolean zC = e5kVar.c();
        SportLaunchConsentNotificationStyle.Companion companion = SportLaunchConsentNotificationStyle.INSTANCE;
        SportLaunchConsentNotificationStyle.Decision decisionB = companion.b(i, zA, this.isColorOS16, zC);
        ConsentContent consentContentP = p(data, companion.d(i, zA, this.isColorOS16));
        ConsentActions consentActions = new ConsentActions(consentContentP.getCloseLabel(), consentContentP.getViewLabel(), k("com.heytap.sports.ACTION_CAST_CONSENT_CLOSE", 551510), k("com.heytap.sports.ACTION_CAST_CONSENT_VIEW", 551508));
        n(i, xim.o(), zA, zC, decisionB, consentContentP.getTitle(), consentContentP.getSubtitle());
        int i2 = C0481d.$EnumSwitchMapping$0[decisionB.getStyle().ordinal()];
        if (i2 == 1) {
            notificationI = i(consentContentP, sportIcon, consentActions, decisionB.getAttachCustomCard());
        } else if (i2 == 2) {
            notificationI = h(consentContentP, sportIcon, consentActions);
        } else if (i2 == 3) {
            notificationI = f(consentContentP, sportIcon, consentActions);
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            notificationI = g(consentContentP, consentActions);
        }
        o(notificationI, decisionB);
        return notificationI;
    }

    @SuppressLint({"NewApi"})
    public final Notification f(ConsentContent content, Icon sportIcon, ConsentActions actions) {
        Notification.Builder contentText = j(false).setContentTitle(content.getTitle()).setContentText(content.getSubtitle());
        Intrinsics.checkNotNullExpressionValue(contentText, "setContentText(...)");
        if (this.isColorOS16) {
            contentText.setSmallIcon(R$drawable.sport_cast_ic_health);
        } else {
            contentText.setSmallIcon(sportIcon);
        }
        b(contentText, actions);
        f2b.o("SportLaunchConsentNotify", "buildApi36Standard: promoted=false, noLargeSportIcon");
        Notification notificationBuild = contentText.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public final Notification g(ConsentContent content, ConsentActions actions) {
        f2b.o("SportLaunchConsentNotify", "buildCompatStandard: path=notification_compat");
        Notification notificationBuild = new NotificationCompat.Builder(this.context, "com.heytap.watch.sport.live").setSmallIcon(R$drawable.sport_cast_ic_health).setPriority(0).setContentTitle(content.getTitle()).setContentText(content.getSubtitle()).setOngoing(true).setAutoCancel(false).setOnlyAlertOnce(true).setDeleteIntent(m()).setWhen(System.currentTimeMillis()).setShowWhen(true).addAction(new NotificationCompat.Action.Builder((IconCompat) null, actions.getCloseLabel(), actions.getClosePendingIntent()).build()).addAction(new NotificationCompat.Action.Builder((IconCompat) null, actions.getViewLabel(), actions.getViewPendingIntent()).build()).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    @SuppressLint({"NewApi"})
    public final Notification h(ConsentContent content, Icon sportIcon, ConsentActions actions) {
        Notification.Builder contentText = j(true).setSmallIcon(sportIcon).setContentTitle(content.getTitle()).setContentText(content.getSubtitle());
        Intrinsics.checkNotNullExpressionValue(contentText, "setContentText(...)");
        b(contentText, actions);
        String string = this.context.getString(R$string.sport_cast_watch_launch_consent_chip);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Notification notificationBuild = contentText.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        c(notificationBuild, true, string);
        f2b.o("SportLaunchConsentNotify", "buildGoogleLiveUpdate: promoted=true, chipText=" + string);
        return notificationBuild;
    }

    @SuppressLint({"NewApi"})
    public final Notification i(ConsentContent content, Icon sportIcon, ConsentActions actions, boolean attachCustomCard) throws JSONException {
        String str;
        Notification.Builder contentText = j(!attachCustomCard).setSmallIcon(R$drawable.sport_cast_ic_health).setLargeIcon(sportIcon).setContentTitle(content.getTitle()).setContentText(content.getSubtitle());
        Intrinsics.checkNotNullExpressionValue(contentText, "setContentText(...)");
        if (!attachCustomCard) {
            b(contentText, actions);
        }
        String string = this.context.getString(R$string.sport_cast_watch_launch_consent_chip);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Notification notificationBuild = contentText.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        if (attachCustomCard) {
            d(this, notificationBuild, true, null, 4, null);
            str = string;
            rdk.a.b(this.context, notificationBuild, content.getTitle(), content.getSubtitle(), sportIcon, actions.getCloseLabel(), actions.getViewLabel(), actions.getClosePendingIntent(), actions.getViewPendingIntent());
        } else {
            str = string;
            c(notificationBuild, true, str);
        }
        f2b.o("SportLaunchConsentNotify", "buildOppoLiveUpdate: attachCustomCard=" + attachCustomCard + ", promoted=true, statusBarCapsuleSuppressed=" + attachCustomCard + ", chipText=" + (attachCustomCard ? "n/a" : str));
        return notificationBuild;
    }

    @SuppressLint({"NewApi"})
    public final Notification.Builder j(boolean showWhen) {
        Notification.Builder showWhen2 = new Notification.Builder(this.context, "com.heytap.watch.sport.live").setOngoing(true).setAutoCancel(false).setOnlyAlertOnce(true).setDeleteIntent(m()).setWhen(System.currentTimeMillis()).setShowWhen(showWhen);
        Intrinsics.checkNotNullExpressionValue(showWhen2, "setShowWhen(...)");
        return showWhen2;
    }

    public final PendingIntent k(String action, int requestCode) {
        PendingIntent broadcast = PendingIntent.getBroadcast(this.context, requestCode, new Intent(this.context, (Class<?>) SportCastControlReceiver.class).setAction(action), 201326592);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final PendingIntent m() {
        return (PendingIntent) this.deletePendingIntent.getValue();
    }

    public final void n(int sdkInt, int romVersion, boolean canPostPromoted, boolean supportCustomCard, SportLaunchConsentNotificationStyle.Decision decision, String title, String subtitle) {
        f2b.o("SportLaunchConsentNotify", "build consent: sdk=" + sdkInt + ", rom=" + romVersion + ", colorOS16=" + this.isColorOS16 + ", canPostPromoted=" + canPostPromoted + ", supportCustomCard=" + supportCustomCard + ", style=" + decision.getStyle() + ", requestPromoted=" + decision.getRequestPromoted() + ", attachCustomCard=" + decision.getAttachCustomCard() + ", title=" + title + ", subtitle=" + subtitle);
    }

    public final void o(Notification notification, SportLaunchConsentNotificationStyle.Decision decision) {
        Bundle bundle = notification.extras;
        boolean zContainsKey = bundle.containsKey("oplus.livealert.card");
        boolean zContainsKey2 = bundle.containsKey("oplus.livealert.capsule");
        boolean z = bundle.getBoolean("android.requestPromotedOngoing", false);
        f2b.c("SportLaunchConsentNotify", "built consent: style=" + decision.getStyle() + ", requestPromoted=" + decision.getRequestPromoted() + ", attachCustomCard=" + decision.getAttachCustomCard() + ", hasOplusCard=" + zContainsKey + ", hasOplusCapsule=" + zContainsKey2 + ", requestPromotedOngoing=" + z + ", contentTitle=" + ((Object) bundle.getCharSequence(NotificationCompat.EXTRA_TITLE)) + ", contentText=" + ((Object) bundle.getCharSequence(NotificationCompat.EXTRA_TEXT)));
        if (zContainsKey) {
            f2b.c("SportLaunchConsentNotify", "built consent oplus.livealert.card=" + bundle.getString("oplus.livealert.card"));
        }
    }

    public final ConsentContent p(WatchSportDisplayData data, boolean useFluidCloudTitle) {
        String strA = i8k.a.a(this.context, data.getSportMode(), data.getDeviceSportName());
        String strB = o0k.a.b();
        String string = this.context.getString(SportLaunchConsentNotificationStyle.INSTANCE.c(useFluidCloudTitle, e5k.a.b()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.context.getString(R$string.sport_cast_watch_launch_consent_message, strB, strA);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = this.context.getString(R$string.sport_cast_watch_launch_consent_close);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = this.context.getString(R$string.sport_cast_watch_launch_consent_view);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return new ConsentContent(string, string2, string3, string4);
    }
}
