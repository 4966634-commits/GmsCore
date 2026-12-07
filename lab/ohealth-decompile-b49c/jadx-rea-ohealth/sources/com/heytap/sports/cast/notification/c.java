package com.heytap.sports.cast.notification;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sports.cast.manager.SportCastControlReceiver;
import com.heytap.sports.cast.notification.SportLaunchConsentNotificationStyle;
import com.heytap.sports.sportcast.R$id;
import com.heytap.sports.sportcast.R$layout;
import com.heytap.sports.sportcast.R$string;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.SportIconBackgroundSpec;
import com.oplus.aiunit.vision.WatchSportDisplayData;
import com.oplus.aiunit.vision.a3k;
import com.oplus.aiunit.vision.e5k;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gek;
import com.oplus.aiunit.vision.i8k;
import com.oplus.aiunit.vision.k48;
import com.oplus.aiunit.vision.l5d;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.o0k;
import com.oplus.aiunit.vision.uxk;
import com.oplus.aiunit.vision.vdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\b\u0006*\u0001H\b\u0001\u0018\u0000 L2\u00020\u0001:\u000231B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u0014J\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\u0010J\u000f\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020!2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u0010J\u000f\u0010/\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u0010\u0010J\u000f\u00100\u001a\u00020\bH\u0002¢\u0006\u0004\b0\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00105\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00108\u001a\n 6*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00102R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u00104R\u0016\u0010D\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u00104R\u0016\u0010G\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006M"}, d2 = {"Lcom/heytap/sports/cast/notification/c;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/oplus/aiunit/vision/o3p;", "data", "", "u", "(Lcom/oplus/aiunit/vision/o3p;)V", "", DownloadService.KEY_FOREGROUND, "r", "(Z)V", "n", "()V", "", "reason", "w", "(Ljava/lang/String;)V", "x", "Lcom/heytap/sports/cast/notification/c$b;", DataCollection.CONTENT, "g", "(Lcom/heytap/sports/cast/notification/c$b;)V", "Landroid/view/View;", "root", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/view/View;Lcom/heytap/sports/cast/notification/c$b;)V", Constants.EXTRA_INTENT_ACTION, "o", CmcdData.STREAMING_FORMAT_SS, "", "v", "()I", CmcdData.STREAM_TYPE_LIVE, "(Lcom/oplus/aiunit/vision/o3p;)Lcom/heytap/sports/cast/notification/c$b;", "sportMode", "Lcom/oplus/aiunit/vision/pdk;", "bgSpec", "Landroid/graphics/Bitmap;", CmcdData.OBJECT_TYPE_MANIFEST, "(ILcom/oplus/aiunit/vision/pdk;)Landroid/graphics/Bitmap;", "q", "()Z", TtmlNode.TAG_P, "t", "y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Z", "isColorOS16", "kotlin.jvm.PlatformType", "c", "appContext", "Landroid/view/WindowManager;", "d", "Landroid/view/WindowManager;", "windowManager", "e", "Lcom/heytap/sports/cast/notification/c$b;", "pending", "f", "Landroid/view/View;", "overlayView", "lifecycleRegistered", "mainAppInForeground", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "transportStartedActivityCount", "com/heytap/sports/cast/notification/c$c", "j", "Lcom/heytap/sports/cast/notification/c$c;", "lifecycleCallbacks", "k", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class c {
    public static final int l = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isColorOS16;

    /* renamed from: c, reason: from kotlin metadata */
    public final Context appContext;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final WindowManager windowManager;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public PendingContent pending;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public View overlayView;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean lifecycleRegistered;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean mainAppInForeground;

    /* renamed from: i, reason: from kotlin metadata */
    public int transportStartedActivityCount;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C0480c lifecycleCallbacks;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/sports/cast/notification/c$b;", "", "", DBHealthReviewPlan.TITLE, "subtitle", "", "sportMode", "Lcom/oplus/aiunit/vision/pdk;", "iconBgSpec", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/oplus/aiunit/vision/pdk;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "d", "b", "c", "I", "Lcom/oplus/aiunit/vision/pdk;", "()Lcom/oplus/aiunit/vision/pdk;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.notification.c$b, reason: from toString */
    public static final /* data */ class PendingContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subtitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int sportMode;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SportIconBackgroundSpec iconBgSpec;

        public PendingContent(@NotNull String title, @NotNull String subtitle, int i, @NotNull SportIconBackgroundSpec iconBgSpec) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(iconBgSpec, "iconBgSpec");
            this.title = title;
            this.subtitle = subtitle;
            this.sportMode = i;
            this.iconBgSpec = iconBgSpec;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SportIconBackgroundSpec getIconBgSpec() {
            return this.iconBgSpec;
        }

        /* renamed from: b, reason: from getter */
        public final int getSportMode() {
            return this.sportMode;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingContent)) {
                return false;
            }
            PendingContent pendingContent = (PendingContent) other;
            return Intrinsics.areEqual(this.title, pendingContent.title) && Intrinsics.areEqual(this.subtitle, pendingContent.subtitle) && this.sportMode == pendingContent.sportMode && Intrinsics.areEqual(this.iconBgSpec, pendingContent.iconBgSpec);
        }

        public int hashCode() {
            return (((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + Integer.hashCode(this.sportMode)) * 31) + this.iconBgSpec.hashCode();
        }

        @NotNull
        public String toString() {
            return "PendingContent(title=" + this.title + ", subtitle=" + this.subtitle + ", sportMode=" + this.sportMode + ", iconBgSpec=" + this.iconBgSpec + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0006J\u001f\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"com/heytap/sports/cast/notification/c$c", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroid/app/Activity;", "activity", "", "onActivityStarted", "(Landroid/app/Activity;)V", "onActivityStopped", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityResumed", "onActivityPaused", "outState", "onActivitySaveInstanceState", "onActivityDestroyed", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.cast.notification.c$c, reason: collision with other inner class name */
    public static final class C0480c implements Application.ActivityLifecycleCallbacks {
        public C0480c() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            c.this.transportStartedActivityCount++;
            c.this.w("activity_started:" + activity.getClass().getSimpleName());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            c.this.transportStartedActivityCount = RangesKt.coerceAtLeast(r0.transportStartedActivityCount - 1, 0);
            if (vdk.a.d(activity.isChangingConfigurations())) {
                c.this.w("activity_stopped:" + activity.getClass().getSimpleName());
                return;
            }
            f2b.o("SportLaunchConsentDesktopPanel", "syncOverlay: skip attach on config-change stop, activity=" + activity.getClass().getSimpleName() + ", count=" + c.this.transportStartedActivityCount);
        }
    }

    public c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.isColorOS16 = l5d.f();
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        Object systemService = applicationContext.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.windowManager = (WindowManager) systemService;
        this.mainAppInForeground = com.heytap.sports.cast.watch.lifecycle.a.INSTANCE.c(false);
        this.lifecycleCallbacks = new C0480c();
    }

    public static final void i(View view) {
    }

    public static final void j(c cVar, View view) {
        cVar.o("com.heytap.sports.ACTION_CAST_CONSENT_CLOSE");
    }

    public static final void k(c cVar, View view) {
        cVar.o("com.heytap.sports.ACTION_CAST_CONSENT_VIEW");
    }

    public final void g(PendingContent content) {
        s();
        View viewInflate = LayoutInflater.from(this.appContext).inflate(R$layout.sport_cast_launch_consent_desktop_panel, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        h(viewInflate, content);
        float f = this.appContext.getResources().getDisplayMetrics().density;
        int iV = v();
        gek gekVar = gek.a;
        Intrinsics.checkNotNullExpressionValue(this.appContext.getResources().getConfiguration(), "getConfiguration(...)");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(RangesKt.coerceAtLeast((int) TypedValue.applyDimension(1, gekVar.a(r4), this.appContext.getResources().getDisplayMetrics()), 0), -2, 2038, 296, -3);
        layoutParams.gravity = 49;
        layoutParams.y = iV + ((int) (8 * f));
        layoutParams.windowAnimations = 0;
        try {
            this.windowManager.addView(viewInflate, layoutParams);
            this.overlayView = viewInflate;
        } catch (Exception e) {
            f2b.h("SportLaunchConsentDesktopPanel", "attachOverlay failed: " + e.getMessage(), e);
            this.overlayView = null;
        }
    }

    public final void h(View root, PendingContent content) {
        ((TextView) root.findViewById(R$id.sport_cast_consent_desktop_app_title)).setText(ml0.d(this.appContext.getPackageName()));
        ((TextView) root.findViewById(R$id.sport_cast_consent_desktop_title)).setText(content.getTitle());
        ((TextView) root.findViewById(R$id.sport_cast_consent_desktop_subtitle)).setText(content.getSubtitle());
        ((ImageView) root.findViewById(R$id.sport_cast_consent_desktop_sport_icon)).setImageBitmap(m(content.getSportMode(), content.getIconBgSpec()));
        root.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.sdk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.sports.cast.notification.c.i(view);
            }
        });
        root.findViewById(R$id.sport_cast_consent_desktop_close).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tdk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.sports.cast.notification.c.j(this.i, view);
            }
        });
        root.findViewById(R$id.sport_cast_consent_desktop_view).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.udk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.sports.cast.notification.c.k(this.i, view);
            }
        });
    }

    public final PendingContent l(WatchSportDisplayData data) {
        i8k i8kVar = i8k.a;
        Context appContext = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        String strA = i8kVar.a(appContext, data.getSportMode(), data.getDeviceSportName());
        String strB = o0k.a.b();
        String string = this.appContext.getString(SportLaunchConsentNotificationStyle.INSTANCE.c(true, e5k.a.b()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = this.appContext.getString(R$string.sport_cast_watch_launch_consent_message, strB, strA);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new PendingContent(string, string2, data.getSportMode(), uxk.a.a(data));
    }

    public final Bitmap m(int sportMode, SportIconBackgroundSpec bgSpec) {
        int iE = i8k.a.e(sportMode);
        a3k a3kVar = a3k.a;
        Context appContext = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        return a3k.b(a3kVar, appContext, iE, bgSpec, 42.0f, 0, 0.0f, 0, 112, null);
    }

    public final void n() {
        this.pending = null;
        s();
        y();
    }

    public final void o(String action) {
        f2b.o("SportLaunchConsentDesktopPanel", "dispatchConsentAction: " + action);
        s();
        this.pending = null;
        y();
        this.appContext.sendBroadcast(new Intent(this.appContext, (Class<?>) SportCastControlReceiver.class).setAction(action));
    }

    public final void p() {
        if (this.lifecycleRegistered) {
            return;
        }
        Context context = this.appContext;
        Application application = context instanceof Application ? (Application) context : null;
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(this.lifecycleCallbacks);
        this.lifecycleRegistered = true;
        t();
        f2b.o("SportLaunchConsentDesktopPanel", "lifecycle registered");
    }

    public final boolean q() {
        return this.mainAppInForeground || this.transportStartedActivityCount > 0;
    }

    public final void r(boolean foreground) {
        this.mainAppInForeground = foreground;
        w(foreground ? "main_app_foreground" : "main_app_background");
    }

    public final void s() {
        View view = this.overlayView;
        if (view == null) {
            return;
        }
        this.overlayView = null;
        try {
            this.windowManager.removeView(view);
        } catch (IllegalArgumentException e) {
            f2b.v("SportLaunchConsentDesktopPanel", "removeOverlay: not attached to this WM: " + e.getMessage());
        } catch (Exception e2) {
            f2b.h("SportLaunchConsentDesktopPanel", "removeOverlay failed: " + e2.getMessage(), e2);
        }
    }

    public final void t() {
        int iA = vdk.a.a(this.transportStartedActivityCount, k48.k().l());
        if (iA != this.transportStartedActivityCount) {
            this.transportStartedActivityCount = iA;
        }
    }

    public final void u(@NotNull WatchSportDisplayData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        SportLaunchConsentNotificationStyle.Companion companion = SportLaunchConsentNotificationStyle.INSTANCE;
        int i = Build.VERSION.SDK_INT;
        e5k e5kVar = e5k.a;
        SportLaunchConsentNotificationStyle.Decision decisionB = companion.b(i, e5kVar.a(), this.isColorOS16, e5kVar.c());
        vdk vdkVar = vdk.a;
        if (!vdkVar.c(decisionB.getStyle(), decisionB.getAttachCustomCard())) {
            f2b.o("SportLaunchConsentDesktopPanel", "showIfNeeded: skip style=" + decisionB.getStyle() + ", attachCustomCard=" + decisionB.getAttachCustomCard());
            return;
        }
        p();
        this.pending = l(data);
        if (vdkVar.b(q())) {
            w("already_background");
            return;
        }
        f2b.o("SportLaunchConsentDesktopPanel", "showIfNeeded: defer until background, pending=true, mainFg=" + this.mainAppInForeground + ", transportStarted=" + this.transportStartedActivityCount);
    }

    public final int v() {
        int identifier = this.appContext.getResources().getIdentifier("status_bar_height", ResourcesUtil.ResourceType.DIMEN, "android");
        if (identifier > 0) {
            return this.appContext.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final void w(String reason) {
        if (this.pending == null && this.overlayView == null) {
            return;
        }
        if (!q()) {
            x(reason);
            return;
        }
        if (this.overlayView == null) {
            f2b.c("SportLaunchConsentDesktopPanel", "syncOverlay: still foreground, keep pending, reason=" + reason);
            return;
        }
        s();
        f2b.o("SportLaunchConsentDesktopPanel", "syncOverlay: detached for foreground, reason=" + reason);
    }

    public final void x(String reason) {
        PendingContent pendingContent = this.pending;
        if (pendingContent == null) {
            return;
        }
        if (this.overlayView != null) {
            f2b.c("SportLaunchConsentDesktopPanel", "tryAttachPending: already attached, reason=" + reason);
            return;
        }
        if (!Settings.canDrawOverlays(this.appContext)) {
            f2b.v("SportLaunchConsentDesktopPanel", "tryAttachPending: no overlay permission, keep pending, reason=" + reason);
            return;
        }
        if (q()) {
            f2b.o("SportLaunchConsentDesktopPanel", "tryAttachPending: still foreground, keep pending, reason=" + reason);
            return;
        }
        g(pendingContent);
        f2b.o("SportLaunchConsentDesktopPanel", "tryAttachPending: overlay attached, reason=" + reason);
    }

    public final void y() {
        if (this.pending == null && this.overlayView == null && this.lifecycleRegistered) {
            Context context = this.appContext;
            Application application = context instanceof Application ? (Application) context : null;
            if (application == null) {
                return;
            }
            application.unregisterActivityLifecycleCallbacks(this.lifecycleCallbacks);
            this.lifecycleRegistered = false;
            this.transportStartedActivityCount = 0;
            f2b.o("SportLaunchConsentDesktopPanel", "lifecycle unregistered");
        }
    }
}
