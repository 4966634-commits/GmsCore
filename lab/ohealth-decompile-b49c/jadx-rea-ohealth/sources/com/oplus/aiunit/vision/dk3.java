package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.stream.StreamDisposable;
import com.google.android.libraries.wear.companion.init.CompanionSdk;
import com.google.android.libraries.wear.companion.init.configuration.SdkConfiguration;
import com.google.android.libraries.wear.companion.init.requirements.SdkPackageRequirement;
import com.google.android.libraries.wear.companion.init.requirements.SdkRequirements;
import com.google.android.libraries.wear.companion.notification.handler.NotificationHandler;
import com.google.android.libraries.wear.companion.proxy.service.WearProxyService;
import com.heytap.health.base.task.ThreadUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 32\u00020\u0001:\u0001\u001dB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010#R\"\u0010,\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010\u0012R\"\u0010/\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010)\u001a\u0004\b-\u0010\u000f\"\u0004\b.\u0010\u0012R\u0018\u00102\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00101¨\u00064"}, d2 = {"Lcom/oplus/aiunit/vision/dk3;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/google/android/libraries/wear/companion/notification/handler/NotificationHandler;", "notificationHandler", "", "j", "(Lcom/google/android/libraries/wear/companion/notification/handler/NotificationHandler;)V", "g", "()V", "", "o", "()Z", "setupActive", TtmlNode.TAG_P, "(Z)V", "", "", "components", "e", "(Ljava/util/List;)V", CmcdData.STREAM_TYPE_LIVE, "Lcom/google/android/libraries/wear/companion/init/requirements/SdkPackageRequirement;", "requirement", "n", "(Lcom/google/android/libraries/wear/companion/init/requirements/SdkPackageRequirement;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Ljava/lang/String;", "TAG", "c", "Ljava/util/List;", "companionCompants", "d", "simRelatedComponents", "enableableCompanionComponents", "f", "Z", "k", "setApplicable", "isApplicable", CmcdData.STREAMING_FORMAT_HLS, "setGmsIsSupportWearable", "gmsIsSupportWearable", "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "Lcom/google/android/libraries/wear/common/stream/StreamDisposable;", "pairedWatchDisposable", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "lib_wearos_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompanionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompanionManager.kt\ncom/heytap/health/wearos/CompanionManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,246:1\n1#2:247\n*E\n"})
/* loaded from: classes2.dex */
public final class dk3 {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static dk3 j;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<String> companionCompants;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<String> simRelatedComponents;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<String> enableableCompanionComponents;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isApplicable;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean gmsIsSupportWearable;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public StreamDisposable pairedWatchDisposable;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/dk3$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/dk3;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Lcom/oplus/aiunit/vision/dk3;", "", "EXTRA_SETUP_ACTIVE", "Ljava/lang/String;", "", "COMPONENT_CLEANUP_DELAY_MS", "J", "instance", "Lcom/oplus/aiunit/vision/dk3;", "lib_wearos_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.dk3$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final dk3 a(@Nullable Context context) {
            dk3 dk3Var = dk3.j;
            if (dk3Var != null) {
                return dk3Var;
            }
            Intrinsics.checkNotNull(context);
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            dk3 dk3Var2 = new dk3(applicationContext, null);
            dk3.j = dk3Var2;
            return dk3Var2;
        }

        public Companion() {
        }
    }

    public /* synthetic */ dk3(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final void f(dk3 dk3Var, List list) {
        o74.a.a(dk3Var.context, list);
        f2b.o(dk3Var.TAG, "disable companion components, size=" + list.size());
    }

    @JvmStatic
    @NotNull
    public static final dk3 i(@Nullable Context context) {
        return INSTANCE.a(context);
    }

    public static final Unit m(dk3 dk3Var, Result result) {
        List list;
        try {
            Object zza = result.getZza();
            if (zza instanceof com.google.android.libraries.wear.common.result.zza) {
                zza = null;
            }
            list = (List) zza;
        } catch (Exception e) {
            f2b.g(dk3Var.TAG, "pairedWatches callback error: " + e.getMessage());
        }
        if (list == null) {
            f2b.o(dk3Var.TAG, "pairedWatches result unknown, skip component switch");
            return Unit.INSTANCE;
        }
        if (list.isEmpty()) {
            dk3Var.e(dk3Var.companionCompants);
        } else {
            o74.a.c(dk3Var.context, dk3Var.enableableCompanionComponents);
            dk3Var.p(true);
            f2b.o(dk3Var.TAG, "enable companion components, pairedCount=" + list.size());
        }
        return Unit.INSTANCE;
    }

    public final void e(final List<String> components) {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.ck3
            @Override // java.lang.Runnable
            public final void run() {
                dk3.f(this.i, components);
            }
        }, 10000L);
    }

    public final void g() {
        o74.a.c(this.context, this.enableableCompanionComponents);
    }

    /* renamed from: h, reason: from getter */
    public final boolean getGmsIsSupportWearable() {
        return this.gmsIsSupportWearable;
    }

    public final void j(@NotNull NotificationHandler notificationHandler) {
        Intrinsics.checkNotNullParameter(notificationHandler, "notificationHandler");
        if (c0f.b(this.context) || c0f.h(this.context)) {
            String strA = c0f.a();
            f2b.o(this.TAG, "SetupManager init " + strA);
            this.isApplicable = SdkRequirements.getGmsPackageRequirement().isApplicable(this.context);
            Long packageVersion = SdkRequirements.getGmsPackageRequirement().getPackageVersion(this.context);
            boolean z = false;
            if (packageVersion != null && packageVersion.longValue() >= SdkRequirements.getGmsPackageRequirement().getZzb()) {
                z = true;
            }
            this.gmsIsSupportWearable = z;
            f2b.o(this.TAG, StringsKt.trimIndent(" Companion SDK Requirements:\n          GMS: " + n(SdkRequirements.getGmsPackageRequirement()) + "\n          China: " + n(SdkRequirements.getChinaPackageRequirement()) + "\n          isApplicable: " + this.isApplicable + "\n          gmsIsSupportWearable: " + this.gmsIsSupportWearable + "\n          "));
            CompanionSdk companionSdk = CompanionSdk.INSTANCE;
            if (companionSdk.isInitialized()) {
                f2b.o(this.TAG, "CompanionSdk already initialized");
                return;
            }
            CompanionSdk.getRequirements();
            if (!SdkRequirements.allRequirementsPass(this.context)) {
                f2b.g(this.TAG, "initCompanionSdk not support");
                return;
            }
            Context applicationContext = this.context.getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application == null) {
                return;
            }
            SdkConfiguration sdkConfigurationA = xj3.a.a(application, notificationHandler);
            try {
                companionSdk.initialize(sdkConfigurationA);
                if (c0f.b(this.context)) {
                    e(this.simRelatedComponents);
                    l();
                }
            } catch (Exception e) {
                if (c0f.b(this.context)) {
                    e(this.companionCompants);
                }
                f2b.g(this.TAG, "CompanionSdk initialize Exception " + e.getMessage());
            }
            f2b.o(this.TAG, "init: initialize succeed for " + strA + " : " + sdkConfigurationA);
        }
    }

    /* renamed from: k, reason: from getter */
    public final boolean getIsApplicable() {
        return this.isApplicable;
    }

    public final void l() {
        if (this.pairedWatchDisposable != null) {
            return;
        }
        CompanionSdk companionSdk = CompanionSdk.INSTANCE;
        if (!companionSdk.isInitialized()) {
            f2b.v(this.TAG, "registerPairedWatchListener skipped, sdk not initialized");
            return;
        }
        try {
            this.pairedWatchDisposable = companionSdk.getApiProvider().getWatchApi().getPairedWatches().subscribe(new Function1() { // from class: com.oplus.aiunit.vision.bk3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return dk3.m(this.i, (Result) obj);
                }
            });
            f2b.o(this.TAG, "pairedWatches listener registered");
        } catch (Exception e) {
            f2b.g(this.TAG, "registerPairedWatchListener failed: " + e.getMessage());
        }
    }

    public final String n(SdkPackageRequirement requirement) {
        if (!requirement.isApplicable(this.context)) {
            return "not applicable";
        }
        return StringsKt.trimIndent("requirement " + (requirement.isMet(this.context) ? "met" : "not met") + "\n                  Required:  " + requirement.getZzb() + "\n                  Installed: " + requirement.getPackageVersion(this.context) + "\n               ");
    }

    public final boolean o() {
        if (!CompanionSdk.INSTANCE.isInitialized()) {
            f2b.v(this.TAG, "startProxyForSetup skipped, sdk not initialized");
            return false;
        }
        g();
        p(true);
        return true;
    }

    public final void p(boolean setupActive) {
        try {
            Intent intentPutExtra = new Intent(this.context, (Class<?>) WearProxyService.class).putExtra("SETUP_ACTIVE", setupActive);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            ComponentName componentNameStartService = this.context.startService(intentPutExtra);
            f2b.o(this.TAG, "startProxyService setupActive=" + setupActive + " result=" + componentNameStartService);
        } catch (Exception e) {
            f2b.g(this.TAG, "startProxyService setupActive=" + setupActive + " failed: " + e.getMessage());
        }
    }

    public dk3(Context context) {
        this.context = context;
        this.TAG = "CompanionManager";
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"com.google.android.libraries.wear.companion.esim.service.EsimProfileHandlingService", "com.google.android.libraries.wear.companion.init.boot.WearBootReceiver", "com.google.android.libraries.wear.companion.calling.service.BridgingInCallService", "com.google.android.libraries.wear.companion.calendar.receiver.CalendarSyncBroadcastReceiver", "com.google.android.libraries.wear.companion.communication.wearable.wls.AppProcessWearableListenerService", "com.google.android.libraries.wear.companion.incomingcall.service.IncomingCallService", "com.google.android.libraries.wear.companion.incomingcall.listener.PhoneStateReceiver", "com.google.android.libraries.wear.companion.emergency.listener.CarrierChangedReceiver", "com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm.EsimFirebaseMessagingService", "com.google.android.libraries.wear.companion.timesync.impl.TimeSyncBroadcastReceiver", "com.google.android.libraries.wear.companion.notification.service.CompanionNotificationListenerService", "com.google.android.libraries.wear.companion.locale.impl.LocaleChangedReceiver", "com.google.android.libraries.wear.companion.companiondevicemanager.service.WearCompanionDeviceService", "com.google.android.libraries.wear.companion.proxy.service.WearProxyService", "com.google.android.libraries.wear.companion.remoteintent.service.OpenRemoteIntentService", "com.google.android.libraries.wear.companion.dumplogger.writer.DumpLogReceiver", "com.google.android.libraries.wear.companion.setup.status.impl.PersistentSetupStatusReceiver", "com.google.android.libraries.wear.companion.watch.impl.PairedWatchesBroadcastReceiver"});
        this.companionCompants = listListOf;
        List<String> listListOf2 = CollectionsKt.listOf((Object[]) new String[]{"com.google.android.libraries.wear.companion.esim.service.EsimProfileHandlingService", "com.google.android.libraries.wear.companion.esim.provisioning.odsa.fcm.EsimFirebaseMessagingService", "com.google.android.libraries.wear.companion.emergency.listener.CarrierChangedReceiver"});
        this.simRelatedComponents = listListOf2;
        this.enableableCompanionComponents = CollectionsKt.minus((Iterable) listListOf, (Iterable) listListOf2);
        z64.a.b(context);
    }
}
