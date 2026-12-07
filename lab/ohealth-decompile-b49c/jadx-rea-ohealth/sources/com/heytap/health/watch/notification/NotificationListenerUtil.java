package com.heytap.health.watch.notification;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.commonnotification.HeytapNotificationListenerService;
import com.heytap.health.watch.notification.INotificationBooleanCallback;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pwc;
import com.oplus.aiunit.vision.rwc;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/watch/notification/NotificationListenerUtil;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public class NotificationListenerUtil {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static Boolean b;

    @Nullable
    public static PermissionAgreeStatus c;

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000bJH\u0010\u0016\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ:\u0010\u001c\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0010H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJH\u0010 \u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2%\b\u0002\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0010H\u0007¢\u0006\u0004\b \u0010\u0017J\u0017\u0010!\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\u001bJ\u0015\u0010\"\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u001bJ0\u0010#\u001a\u00020\u00142!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u0010¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\u001bJ\u0015\u0010(\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b(\u0010\u001bJ\u001f\u0010+\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b/\u0010&J!\u00100\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u0010&J\u000f\u00102\u001a\u000201H\u0003¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u000201H\u0002¢\u0006\u0004\b4\u00103J!\u00105\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b5\u0010&J\u0017\u00106\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b6\u0010\u001bR\u0014\u00107\u001a\u00020)8\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u00109\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u00108R\u0014\u0010:\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u00108R\u0014\u0010;\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u00108R\u0014\u0010<\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u00108R\u0014\u0010=\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\b=\u00108R\u0014\u0010>\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\b>\u00108R\u0014\u0010?\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\b?\u00108R\u0014\u0010@\u001a\u00020)8\u0002X\u0082T¢\u0006\u0006\n\u0004\b@\u00108R\u0018\u0010A\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010C\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lcom/heytap/health/watch/notification/NotificationListenerUtil$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "g", "(Landroid/content/Context;)Z", "Lcom/heytap/health/watch/notification/PermissionAgreeStatus;", "e", "()Lcom/heytap/health/watch/notification/PermissionAgreeStatus;", "Landroid/app/Activity;", "activity", "", "requestCode", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "result", "", "code", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/app/Activity;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)V", CmcdData.STREAM_TYPE_LIVE, "(Landroid/app/Activity;Ljava/lang/Integer;)V", "w", "(Landroid/content/Context;)V", CmcdData.STREAMING_FORMAT_SS, "(Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)V", "o", "(Landroid/app/Activity;)V", "n", "v", "y", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lkotlin/jvm/functions/Function1;)V", "q", "(Ljava/lang/Integer;Landroid/app/Activity;)V", "t", "u", "", "componentNameStr", "f", "(Landroid/content/Context;Ljava/lang/String;)Z", CmcdData.STREAMING_FORMAT_HLS, "()Z", "r", "k", "Landroid/content/Intent;", "d", "()Landroid/content/Intent;", "c", TtmlNode.TAG_P, "x", "TAG", "Ljava/lang/String;", "SETTING_ENABLED_NOTIFICATION_LISTENERS", "COMPONENT_PACKAGE", "COMPONENT_NAME", "COMPONENT_NAME_WUYI", "COMPONENT", "COMPONENT_WUYI", "FRAGMENT_ARGS", "FRAGMENT_ARGS_SHOW", "lastPermissionStatus", "Ljava/lang/Boolean;", "lastAgreeStatus", "Lcom/heytap/health/watch/notification/PermissionAgreeStatus;", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNotificationListenerUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationListenerUtil.kt\ncom/heytap/health/watch/notification/NotificationListenerUtil$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,456:1\n1#2:457\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void j(Function1<? super Boolean, Unit> function1, int i, Handler handler, long j, int i2) {
            b.a.b(new NotificationListenerUtil$Companion$needSecondAuth$tryGetStatus$1(function1, i2, i, handler, j));
        }

        public final Intent c() {
            Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
            intent.putExtra(":settings:fragment_args_key", "com.heytap.health.international/com.heytap.health.watch.commonnotification.HeytapNotificationListenerService");
            Bundle bundle = new Bundle();
            bundle.putString(":settings:fragment_args_key", "com.heytap.health.international/com.heytap.health.watch.commonnotification.HeytapNotificationListenerService");
            Unit unit = Unit.INSTANCE;
            intent.putExtra(":settings:show_fragment_args", bundle);
            return intent;
        }

        @RequiresApi(30)
        public final Intent d() {
            Intent intent = new Intent("android.settings.NOTIFICATION_LISTENER_DETAIL_SETTINGS");
            intent.putExtra("android.provider.extra.NOTIFICATION_LISTENER_COMPONENT_NAME", "com.heytap.health.international/com.heytap.health.watch.commonnotification.HeytapNotificationListenerService");
            return intent;
        }

        @JvmStatic
        @NotNull
        public final PermissionAgreeStatus e() {
            PermissionAgreeStatus permissionAgreeStatus;
            pwc pwcVarA = rwc.a(lo4.managerApi.getCurrActiveMac());
            boolean zT6 = pwcVarA.t6();
            boolean zP4 = pwcVarA.P4();
            Context contextA = jf8.a();
            if (zP4) {
                Intrinsics.checkNotNull(contextA);
                boolean zF = f(contextA, "com.google.android.libraries.wear.companion.notification.service.CompanionNotificationListenerService");
                boolean zF2 = f(contextA, "com.heytap.health.watch.commonnotification.HeytapNotificationListenerService");
                permissionAgreeStatus = new PermissionAgreeStatus(zT6, true, zF && zF2, zF, zF2);
            } else {
                Intrinsics.checkNotNull(contextA);
                boolean zF3 = f(contextA, "com.heytap.health.watch.commonnotification.HeytapNotificationListenerService");
                permissionAgreeStatus = new PermissionAgreeStatus(zT6, false, zF3, zF3, zF3);
            }
            f2b.o("NTF_NotificationListenerUtil", "isAllPermissionAgree: " + permissionAgreeStatus);
            if (!Intrinsics.areEqual(permissionAgreeStatus, NotificationListenerUtil.c)) {
                NotificationListenerUtil.c = permissionAgreeStatus;
                f2b.o("NTF_NotificationListenerUtil", "isAllPermissionAgree: permission status change");
                Bundle bundle = new Bundle();
                bundle.putBoolean("SYNC_PERMISSION", true);
                c.a.g(bundle);
            }
            return permissionAgreeStatus;
        }

        public final boolean f(Context context, String componentNameStr) {
            ComponentName componentName = new ComponentName(context, componentNameStr);
            Object systemService = context.getSystemService("notification");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            boolean zIsNotificationListenerAccessGranted = ((NotificationManager) systemService).isNotificationListenerAccessGranted(componentName);
            f2b.o("NTF_NotificationListenerUtil", "isListenerEnabledBySystem: " + componentNameStr + ", granted=" + zIsNotificationListenerAccessGranted);
            return zIsNotificationListenerAccessGranted;
        }

        @JvmStatic
        public final boolean g(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            boolean z = !h() ? !f(context, "com.heytap.health.watch.commonnotification.HeytapNotificationListenerService") : !f(context, "com.google.android.libraries.wear.companion.notification.service.CompanionNotificationListenerService");
            if (!Intrinsics.areEqual(Boolean.valueOf(z), NotificationListenerUtil.b)) {
                NotificationListenerUtil.b = Boolean.valueOf(z);
                f2b.o("NTF_NotificationListenerUtil", "isNotificationListenerEnabled: permission status change");
                Bundle bundle = new Bundle();
                bundle.putBoolean("SYNC_PERMISSION", true);
                c.a.g(bundle);
            }
            return z;
        }

        public final boolean h() {
            return rwc.a(lo4.managerApi.getCurrActiveMac()).T1();
        }

        public final void i(@NotNull Function1<? super Boolean, Unit> code) {
            Intrinsics.checkNotNullParameter(code, "code");
            if (h()) {
                j(code, 5, new Handler(Looper.getMainLooper()), 300L, 0);
            } else {
                code.invoke(Boolean.FALSE);
            }
        }

        public final void k(Integer requestCode, Activity activity) {
            Intent intentC = c();
            if (requestCode != null) {
                activity.startActivityForResult(intentC, requestCode.intValue());
            } else {
                activity.startActivity(intentC);
            }
        }

        @JvmStatic
        public final void l(@NotNull Activity activity, @Nullable Integer requestCode) throws SecurityException {
            Intrinsics.checkNotNullParameter(activity, "activity");
            w(activity);
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    r(requestCode, activity);
                } else {
                    k(requestCode, activity);
                }
            } catch (Exception e) {
                f2b.g("NTF_NotificationListenerUtil", "[openNotificationListenSettings] --> " + e.getMessage());
            }
        }

        @JvmStatic
        public final void m(@NotNull Activity activity, @Nullable Integer requestCode, @Nullable final Function1<? super Boolean, Unit> code) throws SecurityException {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (h()) {
                b.a.c(new INotificationBooleanCallback.Stub() { // from class: com.heytap.health.watch.notification.NotificationListenerUtil$Companion$openNotificationListenSettings$1
                    @Override // com.heytap.health.watch.notification.INotificationBooleanCallback
                    public void onResult(boolean result) {
                        f2b.o("NTF_NotificationListenerUtil", "onResult: " + result);
                        Function1<Boolean, Unit> function1 = code;
                        if (function1 != null) {
                            function1.invoke(Boolean.valueOf(result));
                        }
                    }
                });
            } else {
                v(activity);
                p(requestCode, activity);
            }
        }

        @JvmStatic
        public final void n(@NotNull Activity activity, @Nullable Integer requestCode, @Nullable Function1<? super Boolean, Unit> code) throws SecurityException {
            Intrinsics.checkNotNullParameter(activity, "activity");
            String str = h() ? "com.heytap.health.international/com.google.android.libraries.wear.companion.notification.service.CompanionNotificationListenerService" : "com.heytap.health.international/com.heytap.health.watch.commonnotification.HeytapNotificationListenerService";
            v(activity);
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    Intent intent = new Intent("android.settings.NOTIFICATION_LISTENER_DETAIL_SETTINGS");
                    intent.putExtra("android.provider.extra.NOTIFICATION_LISTENER_COMPONENT_NAME", str);
                    if (requestCode != null) {
                        activity.startActivityForResult(intent, requestCode.intValue());
                        return;
                    } else {
                        activity.startActivity(intent);
                        return;
                    }
                }
                Intent intent2 = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                intent2.putExtra(":settings:fragment_args_key", str);
                Bundle bundle = new Bundle();
                bundle.putString(":settings:fragment_args_key", str);
                Unit unit = Unit.INSTANCE;
                intent2.putExtra(":settings:show_fragment_args", bundle);
                if (requestCode != null) {
                    activity.startActivityForResult(intent2, requestCode.intValue());
                } else {
                    activity.startActivity(intent2);
                }
            } catch (Exception e) {
                f2b.g("NTF_NotificationListenerUtil", "[openNotificationListenSettings] --> " + e.getMessage());
            }
        }

        @JvmStatic
        public final void o(@NotNull Activity activity) throws SecurityException {
            Intrinsics.checkNotNullParameter(activity, "activity");
            x(activity);
            p(null, activity);
        }

        public final void p(Integer requestCode, Activity activity) {
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    Intent intent = new Intent("android.settings.NOTIFICATION_LISTENER_DETAIL_SETTINGS");
                    intent.putExtra("android.provider.extra.NOTIFICATION_LISTENER_COMPONENT_NAME", "com.heytap.health.international/com.heytap.health.watch.commonnotification.HeytapNotificationListenerService");
                    if (requestCode != null) {
                        activity.startActivityForResult(intent, requestCode.intValue());
                        return;
                    } else {
                        activity.startActivity(intent);
                        return;
                    }
                }
                Intent intent2 = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
                intent2.putExtra(":settings:fragment_args_key", "com.heytap.health.international/com.heytap.health.watch.commonnotification.HeytapNotificationListenerService");
                Bundle bundle = new Bundle();
                bundle.putString(":settings:fragment_args_key", "com.heytap.health.international/com.heytap.health.watch.commonnotification.HeytapNotificationListenerService");
                Unit unit = Unit.INSTANCE;
                intent2.putExtra(":settings:show_fragment_args", bundle);
                if (requestCode != null) {
                    activity.startActivityForResult(intent2, requestCode.intValue());
                } else {
                    activity.startActivity(intent2);
                }
            } catch (Exception e) {
                f2b.g("NTF_NotificationListenerUtil", "[openNotificationListenSettings] --> " + e.getMessage());
            }
        }

        public final void q(@Nullable Integer requestCode, @NotNull Activity activity) throws SecurityException {
            Intrinsics.checkNotNullParameter(activity, "activity");
            x(activity);
            p(requestCode, activity);
        }

        @RequiresApi(30)
        public final void r(Integer requestCode, Activity activity) {
            try {
                Intent intentD = d();
                if (requestCode != null) {
                    activity.startActivityForResult(intentD, requestCode.intValue());
                } else {
                    activity.startActivity(intentD);
                }
            } catch (Exception e) {
                f2b.g("NTF_NotificationListenerUtil", "[openNotificationListenSettings] --> " + e.getMessage());
                k(requestCode, activity);
            }
        }

        @JvmStatic
        public final void s(@NotNull Activity activity, @NotNull final Function1<? super Boolean, Unit> code) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(code, "code");
            b bVar = b.a;
            bVar.e(true);
            bVar.c(new INotificationBooleanCallback.Stub() { // from class: com.heytap.health.watch.notification.NotificationListenerUtil$Companion$openWuyiApListenSettings$1
                @Override // com.heytap.health.watch.notification.INotificationBooleanCallback
                public void onResult(boolean result) {
                    f2b.o("NTF_NotificationListenerUtil", "openWuyiApListenSettings onResult: " + result);
                    code.invoke(Boolean.valueOf(result));
                }
            });
        }

        public final void t(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            b.a.e(true);
        }

        public final void u(@NotNull Context context) throws SecurityException {
            Intrinsics.checkNotNullParameter(context, "context");
            x(context);
        }

        @JvmStatic
        public final void v(@NotNull Context context) throws SecurityException {
            Intrinsics.checkNotNullParameter(context, "context");
            f2b.o("NTF_NotificationListenerUtil", "runAllNotificationService");
            b.a.e(true);
            x(context);
        }

        @JvmStatic
        public final void w(@Nullable Context context) throws SecurityException {
            boolean z;
            if (context == null) {
                f2b.g("NTF_NotificationListenerUtil", "[runNotificationService] --> context is null");
                return;
            }
            ComponentName componentName = new ComponentName(context, (Class<?>) HeytapNotificationListenerService.class);
            PackageManager packageManager = context.getPackageManager();
            Object systemService = context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) systemService).getRunningServices(Integer.MAX_VALUE);
            if (runningServices != null) {
                Iterator<ActivityManager.RunningServiceInfo> it = runningServices.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().service, componentName)) {
                        z = true;
                        break;
                    }
                }
                z = false;
            } else {
                z = false;
            }
            f2b.o("NTF_NotificationListenerUtil", "[runNotificationService] --> running status=" + z);
            if (z) {
                return;
            }
            f2b.o("NTF_NotificationListenerUtil", "[runNotificationService] --> restart notificationComponent");
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        }

        public final void x(Context context) throws SecurityException {
            boolean z;
            ComponentName componentName = new ComponentName(context, (Class<?>) HeytapNotificationListenerService.class);
            PackageManager packageManager = context.getPackageManager();
            Object systemService = context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) systemService).getRunningServices(Integer.MAX_VALUE);
            if (runningServices != null) {
                Iterator<ActivityManager.RunningServiceInfo> it = runningServices.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().service, componentName)) {
                        z = true;
                        break;
                    }
                }
                z = false;
            } else {
                z = false;
            }
            f2b.o("NTF_NotificationListenerUtil", "[runOwenNotificationService] --> running status=" + z);
            if (z) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        }

        public final void y(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            f2b.o("NTF_NotificationListenerUtil", "stopAllNotificationService");
            b.a.e(false);
            ComponentName componentName = new ComponentName(context, (Class<?>) HeytapNotificationListenerService.class);
            PackageManager packageManager = context.getPackageManager();
            f2b.o("NTF_NotificationListenerUtil", "[stopOwenNotificationService] --> stopOwenNotificationService");
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final boolean e(@NotNull Context context) {
        return INSTANCE.g(context);
    }

    @JvmStatic
    public static final void f(@NotNull Activity activity, @Nullable Integer num, @Nullable Function1<? super Boolean, Unit> function1) throws SecurityException {
        INSTANCE.n(activity, num, function1);
    }
}
