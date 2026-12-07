package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.content.Context;
import android.provider.Settings;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.sports.cast.floatwindow.SportFloatWindowHelper;
import com.heytap.sports.cast.manager.SportCastDisplayMode;
import com.heytap.sports.cast.manager.SportCastPreferredSurface;
import com.oplus.aiunit.vision.f3k;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 L2\u00020\u0001:\u0001\u0012B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u000f\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0004¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010%\u001a\u00020\u001c¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0011¢\u0006\u0004\b(\u0010\u0015J\r\u0010)\u001a\u00020\u0011¢\u0006\u0004\b)\u0010\u0015J\r\u0010*\u001a\u00020\u0011¢\u0006\u0004\b*\u0010\u0015J\r\u0010+\u001a\u00020\u0011¢\u0006\u0004\b+\u0010\u0015J\r\u0010,\u001a\u00020\u0011¢\u0006\u0004\b,\u0010\u0015J\u0015\u0010.\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u0004¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0011¢\u0006\u0004\b0\u0010\u0015J\u0015\u00102\u001a\u00020\u00112\u0006\u00101\u001a\u00020\u0004¢\u0006\u0004\b2\u0010/J\u0017\u00103\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0011¢\u0006\u0004\b5\u0010\u0015J\u0015\u00107\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u0004¢\u0006\u0004\b7\u0010/J\u0017\u00108\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b8\u0010\u0019J\u001f\u0010:\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u00109\u001a\u00020\u001c¢\u0006\u0004\b:\u0010'J\u001f\u0010;\u001a\u00020\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u00109\u001a\u00020\u001c¢\u0006\u0004\b;\u0010'J\u0017\u0010=\u001a\u00020\u00112\b\b\u0002\u0010<\u001a\u00020\u0004¢\u0006\u0004\b=\u0010/J\r\u0010>\u001a\u00020\u0011¢\u0006\u0004\b>\u0010\u0015J\r\u0010?\u001a\u00020\u0004¢\u0006\u0004\b?\u0010$J\r\u0010@\u001a\u00020\u0011¢\u0006\u0004\b@\u0010\u0015J\r\u0010A\u001a\u00020\u0011¢\u0006\u0004\bA\u0010\u0015J\r\u0010B\u001a\u00020\u0004¢\u0006\u0004\bB\u0010$J\u0017\u0010E\u001a\u00020\u00112\b\u0010D\u001a\u0004\u0018\u00010C¢\u0006\u0004\bE\u0010FJ\u0015\u0010I\u001a\u00020\u00112\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\u0011¢\u0006\u0004\bK\u0010\u0015J\r\u0010L\u001a\u00020\u0011¢\u0006\u0004\bL\u0010\u0015J%\u0010N\u001a\u00020\u00112\u0006\u0010H\u001a\u00020G2\u0006\u0010-\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u0004¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u0011¢\u0006\u0004\bP\u0010\u0015J\r\u0010Q\u001a\u00020\u0011¢\u0006\u0004\bQ\u0010\u0015J\r\u0010R\u001a\u00020\u0011¢\u0006\u0004\bR\u0010\u0015J\u0015\u0010S\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u0004¢\u0006\u0004\bS\u0010/J-\u0010Y\u001a\u00020\u00112\u0006\u0010U\u001a\u00020T2\u0006\u0010V\u001a\u00020T2\u0006\u0010W\u001a\u00020T2\u0006\u0010X\u001a\u00020T¢\u0006\u0004\bY\u0010ZJ\r\u0010[\u001a\u00020\u0011¢\u0006\u0004\b[\u0010\u0015J\r\u0010\\\u001a\u00020\u0011¢\u0006\u0004\b\\\u0010\u0015J\r\u0010]\u001a\u00020\u0011¢\u0006\u0004\b]\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010^R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bI\u0010a\u001a\u0004\bb\u0010cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010eR\u0016\u0010g\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010fR\u0016\u0010h\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010`R\u0018\u0010j\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010iR\u0014\u0010m\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010lR\u0016\u0010n\u001a\u00020G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010YR\u0016\u0010o\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010`R\u0016\u0010p\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010`¨\u0006q"}, d2 = {"Lcom/oplus/aiunit/vision/e3k;", "", "Landroid/content/Context;", "context", "", "useFluidCloud", "Lcom/heytap/sports/cast/notification/e;", "notificationHelper", "Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", "floatWindowHelper", "Lcom/oplus/aiunit/vision/g3k;", "reducer", "<init>", "(Landroid/content/Context;ZLcom/heytap/sports/cast/notification/e;Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Lcom/oplus/aiunit/vision/g3k;)V", "Lcom/oplus/aiunit/vision/i3k;", "transition", "dispatchLatestData", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/i3k;Z)V", "G", "()V", "Lcom/oplus/aiunit/vision/o3p;", "data", "S", "(Lcom/oplus/aiunit/vision/o3p;)V", "n", "D", "", "x", "()Ljava/lang/String;", "Lcom/heytap/sports/cast/manager/SportCastDisplayMode;", TypedValues.AttributesType.S_TARGET, "v", "(Lcom/heytap/sports/cast/manager/SportCastDisplayMode;)Z", "u", "()Z", "reason", "o", "(Lcom/oplus/aiunit/vision/o3p;Ljava/lang/String;)V", "Q", "R", CmcdData.STREAMING_FORMAT_SS, "r", "z", "deferFloatWindow", ExifInterface.LONGITUDE_EAST, "(Z)V", "f", "landingPageVisible", "C", "N", "(Lcom/oplus/aiunit/vision/o3p;)Z", "d", DownloadService.KEY_FOREGROUND, "y", "M", "recordId", UserInfo.SEX_OTHER, "q", "switchModel", "e", "g", "K", "P", "j", "w", "Landroid/app/PendingIntent;", com.google.android.gms.common.internal.a.KEY_PENDING_INTENT, "I", "(Landroid/app/PendingIntent;)V", "", "sessionId", "c", "(J)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, CmcdData.OBJECT_TYPE_MANIFEST, "activateSurface", UserInfo.SEX_FEMALE, "(JZZ)V", "L", "k", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "H", "", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "J", "(IIII)V", CmcdData.STREAMING_FORMAT_HLS, "B", CmcdData.STREAM_TYPE_LIVE, "Landroid/content/Context;", "b", "Z", "Lcom/heytap/sports/cast/notification/e;", "t", "()Lcom/heytap/sports/cast/notification/e;", "Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", "Lcom/oplus/aiunit/vision/g3k;", "Lcom/heytap/sports/cast/manager/SportCastDisplayMode;", "mode", "fluidCloudCardSent", "Lcom/oplus/aiunit/vision/o3p;", "lastDisplayData", "Lcom/heytap/sports/cast/manager/u;", "Lcom/heytap/sports/cast/manager/u;", "preferenceStore", "boundSessionId", "floatWindowDeferred", "lockParkedFromFloat", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastSurfaceCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastSurfaceCoordinator.kt\ncom/heytap/sports/cast/manager/SportCastSurfaceCoordinator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,691:1\n1869#2:692\n1870#2:694\n1#3:693\n*S KotlinDebug\n*F\n+ 1 SportCastSurfaceCoordinator.kt\ncom/heytap/sports/cast/manager/SportCastSurfaceCoordinator\n*L\n645#1:692\n645#1:694\n*E\n"})
/* loaded from: classes7.dex */
public final class e3k {
    public static final int n = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean useFluidCloud;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.sports.cast.notification.e notificationHelper;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final SportFloatWindowHelper floatWindowHelper;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final g3k reducer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public SportCastDisplayMode mode;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean fluidCloudCardSent;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public WatchSportDisplayData lastDisplayData;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final com.heytap.sports.cast.manager.u preferenceStore;

    /* renamed from: j, reason: from kotlin metadata */
    public long boundSessionId;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean floatWindowDeferred;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean lockParkedFromFloat;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportCastDisplayMode.values().length];
            try {
                iArr[SportCastDisplayMode.NOTIFICATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportCastDisplayMode.FLOAT_WINDOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportCastDisplayMode.FLUID_CLOUD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public e3k(@NotNull Context context, boolean z, @NotNull com.heytap.sports.cast.notification.e notificationHelper, @NotNull SportFloatWindowHelper floatWindowHelper, @NotNull g3k reducer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationHelper, "notificationHelper");
        Intrinsics.checkNotNullParameter(floatWindowHelper, "floatWindowHelper");
        Intrinsics.checkNotNullParameter(reducer, "reducer");
        this.context = context;
        this.useFluidCloud = z;
        this.notificationHelper = notificationHelper;
        this.floatWindowHelper = floatWindowHelper;
        this.reducer = reducer;
        this.mode = reducer.a(z);
        this.preferenceStore = new com.heytap.sports.cast.manager.u();
    }

    public static /* synthetic */ void b(e3k e3kVar, SportCastSurfaceTransition sportCastSurfaceTransition, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        e3kVar.a(sportCastSurfaceTransition, z);
    }

    public static /* synthetic */ void p(e3k e3kVar, WatchSportDisplayData watchSportDisplayData, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "unknown";
        }
        e3kVar.o(watchSportDisplayData, str);
    }

    public final void A() {
        this.preferenceStore.e(this.boundSessionId, this.mode);
    }

    public final void B() {
        this.lastDisplayData = null;
        this.fluidCloudCardSent = false;
        this.floatWindowDeferred = false;
        this.lockParkedFromFloat = false;
        this.preferenceStore.a();
        a(this.reducer.f(this.useFluidCloud), false);
        this.notificationHelper.s();
    }

    public final void C(boolean landingPageVisible) {
        if (this.mode != SportCastDisplayMode.FLOAT_WINDOW) {
            return;
        }
        if (!l1k.a.j(true, landingPageVisible)) {
            this.floatWindowDeferred = true;
            f2b.c("SportCastSurfaceCoordinator", "restoreCurrentSurfaceForLaunchConsent: defer float, landing page visible");
        } else {
            this.floatWindowDeferred = false;
            this.floatWindowHelper.h2();
            f2b.c("SportCastSurfaceCoordinator", "restoreCurrentSurfaceForLaunchConsent: show float window");
        }
    }

    public final void D() {
        f2b.o("SportCastSurfaceCoordinator", "restoreFluidCloudCard: overseas no-op");
    }

    public final void E(boolean deferFloatWindow) {
        if (this.lockParkedFromFloat) {
            if (!Settings.canDrawOverlays(this.context)) {
                this.preferenceStore.b(this.boundSessionId);
                this.lockParkedFromFloat = false;
                f2b.v("SportCastSurfaceCoordinator", "restoreParkedFloat: overlay revoked, stay on " + this.mode);
                return;
            }
            this.floatWindowDeferred = deferFloatWindow;
            b(this, this.reducer.h(this.mode, true, deferFloatWindow), false, 2, null);
            this.lockParkedFromFloat = false;
            f2b.c("SportCastSurfaceCoordinator", "restoreParkedFloat: mode=" + this.mode + ", deferFloat=" + this.floatWindowDeferred);
        }
    }

    public final void F(long sessionId, boolean deferFloatWindow, boolean activateSurface) {
        SportCastPreferredSurface sportCastPreferredSurfaceD = this.preferenceStore.d(sessionId);
        if (sportCastPreferredSurfaceD == null) {
            sportCastPreferredSurfaceD = SportCastPreferredSurface.DEFAULT;
        }
        SportCastPreferredSurface sportCastPreferredSurface = sportCastPreferredSurfaceD;
        boolean zCanDrawOverlays = Settings.canDrawOverlays(this.context);
        if (sportCastPreferredSurface == SportCastPreferredSurface.FLOAT_WINDOW && !zCanDrawOverlays) {
            this.preferenceStore.b(sessionId);
        }
        boolean z = this.reducer.g(sportCastPreferredSurface, this.useFluidCloud, zCanDrawOverlays) == SportCastDisplayMode.FLOAT_WINDOW && deferFloatWindow;
        this.floatWindowDeferred = z;
        b(this, this.reducer.i(this.mode, sportCastPreferredSurface, this.useFluidCloud, zCanDrawOverlays, z, activateSurface), false, 2, null);
        f2b.o("SportCastSurfaceCoordinator", "restorePreferredSurface: sessionId=" + sessionId + ", preferred=" + sportCastPreferredSurface + ", mode=" + this.mode + ", deferFloat=" + this.floatWindowDeferred + ", activate=" + activateSurface + ", canDrawOverlays=" + zCanDrawOverlays);
    }

    public final void G() {
        f2b.o("SportCastSurfaceCoordinator", "sendFluidCloudCard: overseas no-op (seedling SportCast API absent)");
    }

    public final void H(boolean foreground) {
        this.floatWindowHelper.w1(foreground);
    }

    public final void I(@Nullable PendingIntent pendingIntent) {
        this.notificationHelper.d0(pendingIntent);
        this.floatWindowHelper.A1(pendingIntent);
        boolean z = pendingIntent != null;
        this.floatWindowHelper.y1(z);
        this.notificationHelper.c0(z);
    }

    public final void J(int left, int top, int right, int bottom) {
        this.floatWindowHelper.B1(left, top, right, bottom);
    }

    public final boolean K() {
        return this.notificationHelper.g0();
    }

    public final void L() {
        if (this.floatWindowDeferred && this.mode == SportCastDisplayMode.FLOAT_WINDOW) {
            if (Settings.canDrawOverlays(this.context)) {
                this.floatWindowDeferred = false;
                b(this, this.reducer.k(this.mode), false, 2, null);
                f2b.c("SportCastSurfaceCoordinator", "showDeferredFloatWindowIfNeeded: float window shown after landing page stop");
            } else {
                this.preferenceStore.b(this.boundSessionId);
                this.floatWindowDeferred = false;
                b(this, g3k.j(this.reducer, this.mode, SportCastPreferredSurface.DEFAULT, this.useFluidCloud, false, false, false, 32, null), false, 2, null);
                f2b.v("SportCastSurfaceCoordinator", "showDeferredFloatWindowIfNeeded: overlay revoked, fallback default");
            }
        }
    }

    public final void M(@Nullable WatchSportDisplayData data) {
        this.notificationHelper.h0(data);
    }

    public final boolean N(@Nullable WatchSportDisplayData data) {
        if (data == null) {
            return false;
        }
        return this.notificationHelper.i0(data);
    }

    public final void O(@Nullable WatchSportDisplayData data, @NotNull String recordId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        this.notificationHelper.j0(data, recordId);
    }

    public final void P() {
        this.notificationHelper.k0();
        if (this.mode == SportCastDisplayMode.FLUID_CLOUD) {
            n();
            this.fluidCloudCardSent = false;
        }
        f2b.o("SportCastSurfaceCoordinator", "suppressSportNotificationAfterUserDismiss: mode=" + this.mode);
    }

    public final void Q() {
        String str;
        boolean zCanDrawOverlays = Settings.canDrawOverlays(this.context);
        SportCastDisplayMode sportCastDisplayMode = this.mode;
        if (!zCanDrawOverlays) {
            f2b.v("SportCastSurfaceCoordinator", "switchToFloatWindow: no overlay permission, ignored");
            str = "abort";
        } else if (sportCastDisplayMode == SportCastDisplayMode.FLOAT_WINDOW) {
            if (!this.floatWindowHelper.getIsShowing()) {
                this.floatWindowDeferred = true;
            }
            A();
            this.lockParkedFromFloat = false;
            f2b.o("SportCastSurfaceCoordinator", "switchToFloatWindow: already FLOAT_WINDOW, deferred=" + this.floatWindowDeferred + ", showing=" + this.floatWindowHelper.getIsShowing());
            str = "defer_reshow";
        } else {
            b(this, this.reducer.l(sportCastDisplayMode), false, 2, null);
            A();
            this.floatWindowDeferred = false;
            this.lockParkedFromFloat = false;
            f2b.o("SportCastSurfaceCoordinator", "switched to FLOAT_WINDOW");
            str = "ok";
        }
        x8k.a.c("surface_switchToFloat", "outcome=" + str + " fromMode=" + sportCastDisplayMode + " mode=" + this.mode + " canDrawOverlays=" + zCanDrawOverlays + " deferred=" + this.floatWindowDeferred);
    }

    public final void R() {
        SportCastDisplayMode sportCastDisplayMode = this.mode;
        qz7.a.h("surface_switchToNotification", "fromMode=" + sportCastDisplayMode);
        b(this, this.reducer.m(this.mode, this.useFluidCloud), false, 2, null);
        A();
        this.floatWindowDeferred = false;
        this.lockParkedFromFloat = false;
        SportCastDisplayMode sportCastDisplayMode2 = this.mode;
        if (sportCastDisplayMode != sportCastDisplayMode2) {
            f2b.o("SportCastSurfaceCoordinator", "switched back to " + sportCastDisplayMode2);
        }
    }

    public final void S(WatchSportDisplayData data) {
    }

    public final void a(SportCastSurfaceTransition transition, boolean dispatchLatestData) {
        WatchSportDisplayData watchSportDisplayData;
        if (transition.a().isEmpty() && transition.getMode() == this.mode) {
            return;
        }
        SportCastDisplayMode sportCastDisplayMode = this.mode;
        this.mode = transition.getMode();
        for (f3k f3kVar : transition.a()) {
            if (Intrinsics.areEqual(f3kVar, f3k.b.a)) {
                this.notificationHelper.r(true);
            } else if (Intrinsics.areEqual(f3kVar, f3k.a.a)) {
                this.notificationHelper.r(false);
            } else if (Intrinsics.areEqual(f3kVar, f3k.g.a)) {
                this.notificationHelper.b0();
            } else if (Intrinsics.areEqual(f3kVar, f3k.h.a)) {
                this.floatWindowHelper.h2();
            } else if (Intrinsics.areEqual(f3kVar, f3k.c.a)) {
                this.floatWindowHelper.Q();
            } else if (Intrinsics.areEqual(f3kVar, f3k.f.a)) {
                D();
                this.fluidCloudCardSent = true;
            } else if (Intrinsics.areEqual(f3kVar, f3k.d.a)) {
                n();
                this.fluidCloudCardSent = false;
            } else {
                if (!Intrinsics.areEqual(f3kVar, f3k.e.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (dispatchLatestData && (watchSportDisplayData = this.lastDisplayData) != null) {
                    p(this, watchSportDisplayData, null, 2, null);
                }
            }
        }
        f2b.c("SportCastSurfaceCoordinator", "surface transition: " + sportCastDisplayMode + " -> " + this.mode + ", effects=" + transition.a());
    }

    public final void c(long sessionId) {
        this.boundSessionId = sessionId;
        this.notificationHelper.q(sessionId);
    }

    public final void d() {
        this.notificationHelper.s();
    }

    public final void e(boolean switchModel) {
        this.notificationHelper.r(switchModel);
        if (switchModel) {
            return;
        }
        n();
        this.fluidCloudCardSent = false;
    }

    public final void f() {
        int i = b.$EnumSwitchMapping$0[this.mode.ordinal()];
        if (i == 1) {
            this.notificationHelper.r(true);
            return;
        }
        if (i == 2) {
            this.floatWindowHelper.Q();
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            n();
            this.fluidCloudCardSent = false;
        }
    }

    public final void g() {
        this.notificationHelper.u();
        this.notificationHelper.v();
        n();
        this.fluidCloudCardSent = false;
    }

    public final void h() {
        this.floatWindowHelper.J();
    }

    public final void i() {
        this.preferenceStore.a();
        this.floatWindowDeferred = false;
        this.lockParkedFromFloat = false;
        if (this.mode != this.reducer.a(this.useFluidCloud)) {
            a(this.reducer.f(this.useFluidCloud), false);
        }
        f2b.c("SportCastSurfaceCoordinator", "clearPreferenceForNewGeneration: mode=" + this.mode);
    }

    public final void j() {
        this.notificationHelper.f0(false);
    }

    public final void k() {
        SportCastDisplayMode sportCastDisplayMode = this.mode;
        if (sportCastDisplayMode != SportCastDisplayMode.FLOAT_WINDOW) {
            return;
        }
        this.floatWindowDeferred = true;
        a(this.reducer.b(sportCastDisplayMode), false);
        f2b.o("SportCastSurfaceCoordinator", "deferFloatForLandingPage: float dismissed, deferred=true");
    }

    public final void l() {
        B();
        this.floatWindowHelper.N();
    }

    public final void m() {
        A();
        this.lastDisplayData = null;
        this.fluidCloudCardSent = false;
        this.floatWindowDeferred = false;
        this.lockParkedFromFloat = false;
        a(this.reducer.c(this.mode), false);
        f2b.o("SportCastSurfaceCoordinator", "dismissAllKeepPreference: mode=" + this.mode + ", preferred=" + this.preferenceStore.getCurrent());
    }

    public final void n() {
        f2b.o("SportCastSurfaceCoordinator", "dismissFluidCloudCard: overseas no-op");
    }

    public final void o(@NotNull WatchSportDisplayData data, @NotNull String reason) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.lastDisplayData = data;
        f2b.c("SportCastSurfaceCoordinator", "dispatch: reason=" + reason + ", mode=" + this.mode + ", isPaused=" + data.getIsPaused() + ", sportMode=" + data.getSportMode() + ", duration=" + data.getDuration() + ", hrZonesVersion=" + data.getHrZonesVersion() + ", fatMax=" + data.getFatMax() + ", isWatchConnected=" + data.getIsWatchConnected());
        int i = b.$EnumSwitchMapping$0[this.mode.ordinal()];
        if (i == 1) {
            this.notificationHelper.l0(data);
        } else if (i == 2) {
            this.floatWindowHelper.q2(data, reason);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (!this.fluidCloudCardSent) {
                G();
                this.fluidCloudCardSent = true;
            }
            S(data);
        }
        w1k.j(w1k.a, data, false, 2, null);
    }

    public final void q(@Nullable WatchSportDisplayData data, @NotNull String recordId) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        this.notificationHelper.D(data, recordId);
    }

    public final void r() {
        this.preferenceStore.a();
        this.floatWindowDeferred = false;
        this.lockParkedFromFloat = false;
        a(this.reducer.d(this.mode), false);
        f2b.o("SportCastSurfaceCoordinator", "forceNotificationForColdRestore: mode=" + this.mode);
    }

    public final void s() {
        this.preferenceStore.a();
        this.floatWindowDeferred = false;
        this.lockParkedFromFloat = false;
        b(this, this.reducer.d(this.mode), false, 2, null);
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final com.heytap.sports.cast.notification.e getNotificationHelper() {
        return this.notificationHelper;
    }

    /* renamed from: u, reason: from getter */
    public final boolean getLockParkedFromFloat() {
        return this.lockParkedFromFloat;
    }

    public final boolean v(@NotNull SportCastDisplayMode target) {
        Intrinsics.checkNotNullParameter(target, "target");
        return this.mode == target;
    }

    public final boolean w() {
        return this.notificationHelper.getSportNotificationSuppressed();
    }

    @NotNull
    public final String x() {
        return this.mode.name();
    }

    public final void y(boolean foreground) {
        this.notificationHelper.S(foreground);
    }

    public final void z() {
        SportCastDisplayMode sportCastDisplayMode = this.mode;
        if (sportCastDisplayMode != SportCastDisplayMode.FLOAT_WINDOW) {
            return;
        }
        b(this, this.reducer.e(sportCastDisplayMode, this.useFluidCloud), false, 2, null);
        this.lockParkedFromFloat = true;
        this.floatWindowDeferred = false;
        f2b.c("SportCastSurfaceCoordinator", "parkFloatForKeyguard: mode=" + this.mode);
    }

    public /* synthetic */ e3k(Context context, boolean z, com.heytap.sports.cast.notification.e eVar, SportFloatWindowHelper sportFloatWindowHelper, g3k g3kVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, z, (i & 4) != 0 ? new com.heytap.sports.cast.notification.e(context) : eVar, (i & 8) != 0 ? new SportFloatWindowHelper(context) : sportFloatWindowHelper, (i & 16) != 0 ? new g3k() : g3kVar);
    }
}
