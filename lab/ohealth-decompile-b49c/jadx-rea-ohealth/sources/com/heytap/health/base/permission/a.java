package com.heytap.health.base.permission;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.permission.a;
import com.heytap.health.base.permission.b;
import com.oplus.aiunit.vision.f2b;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/heytap/health/base/permission/a;", "", "<init>", "()V", "", "", "permissions", "", "c", "(Ljava/util/List;)Z", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;)Z", "Landroid/content/Intent;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Landroid/content/Intent;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\rR\"\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00020\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\"R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/heytap/health/base/permission/a$a;", "", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Lcom/heytap/health/base/permission/a$b;", "callback", "", "j", "(Lcom/heytap/health/base/permission/a$b;)V", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.STREAMING_FORMAT_HLS, "()V", "g", "o", "", "notifyDeniedIfPending", CmcdData.STREAM_TYPE_LIVE, "(Z)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Landroidx/appcompat/app/AppCompatActivity;", "k", TtmlNode.TAG_P, "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/ref/WeakReference;", "activityRef", "Landroid/app/Application;", "b", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "c", "Z", "settingsPending", "d", "resultHandled", "Landroid/app/Application$ActivityLifecycleCallbacks;", "e", "Landroid/app/Application$ActivityLifecycleCallbacks;", "resumeCallback", "f", "Lcom/heytap/health/base/permission/a$b;", "pendingCallback", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.base.permission.a$a, reason: collision with other inner class name */
    public static final class C0319a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final WeakReference<AppCompatActivity> activityRef;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Application application;

        /* renamed from: c, reason: from kotlin metadata */
        public boolean settingsPending;

        /* renamed from: d, reason: from kotlin metadata */
        public boolean resultHandled;

        /* renamed from: e, reason: from kotlin metadata */
        @Nullable
        public Application.ActivityLifecycleCallbacks resumeCallback;

        /* renamed from: f, reason: from kotlin metadata */
        @Nullable
        public b pendingCallback;

        @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\n¨\u0006\u0013"}, d2 = {"com/heytap/health/base/permission/a$a$a", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityStarted", "(Landroid/app/Activity;)V", "resumed", "onActivityResumed", "onActivityPaused", "onActivityStopped", "outState", "onActivitySaveInstanceState", "destroyed", "onActivityDestroyed", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.health.base.permission.a$a$a, reason: collision with other inner class name */
        public static final class C0320a implements Application.ActivityLifecycleCallbacks {
            public C0320a() {
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity destroyed) {
                Intrinsics.checkNotNullParameter(destroyed, "destroyed");
                AppCompatActivity appCompatActivity = (AppCompatActivity) C0319a.this.activityRef.get();
                if (appCompatActivity != null && destroyed == appCompatActivity) {
                    f2b.c("OverlayPermissionCompat", "onActivityDestroyed: release OverlayRequestHelper");
                    C0319a.this.l(true);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity resumed) {
                Intrinsics.checkNotNullParameter(resumed, "resumed");
                AppCompatActivity appCompatActivity = (AppCompatActivity) C0319a.this.activityRef.get();
                if (appCompatActivity != null && resumed == appCompatActivity && C0319a.this.settingsPending && !C0319a.this.resultHandled) {
                    C0319a.this.h();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        }

        public C0319a(@NotNull AppCompatActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.activityRef = new WeakReference<>(activity);
            Application application = activity.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            this.application = application;
        }

        public static final void n(C0319a c0319a, int i, int i2, Intent intent) {
            c0319a.h();
        }

        public final void g(b callback) {
            callback.a();
        }

        public final void h() {
            AppCompatActivity appCompatActivityI;
            if (this.resultHandled) {
                return;
            }
            this.resultHandled = true;
            b bVar = this.pendingCallback;
            o();
            if (bVar == null || (appCompatActivityI = i()) == null) {
                return;
            }
            if (a.b(appCompatActivityI)) {
                g(bVar);
            } else {
                bVar.b();
            }
        }

        public final AppCompatActivity i() {
            AppCompatActivity appCompatActivity = this.activityRef.get();
            if (appCompatActivity == null) {
                return null;
            }
            if (!appCompatActivity.isFinishing() && !appCompatActivity.isDestroyed()) {
                return appCompatActivity;
            }
            l(false);
            return null;
        }

        public final void j(@NotNull b callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            AppCompatActivity appCompatActivityI = i();
            if (appCompatActivityI == null) {
                callback.b();
            } else if (a.b(appCompatActivityI)) {
                g(callback);
            } else {
                m(callback);
            }
        }

        public final void k() {
            if (this.resumeCallback != null) {
                return;
            }
            C0320a c0320a = new C0320a();
            this.resumeCallback = c0320a;
            this.application.registerActivityLifecycleCallbacks(c0320a);
        }

        public final void l(boolean notifyDeniedIfPending) {
            b bVar = (notifyDeniedIfPending && this.settingsPending && !this.resultHandled) ? this.pendingCallback : null;
            o();
            this.activityRef.clear();
            if (bVar != null) {
                bVar.b();
            }
        }

        public final void m(@NotNull b callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (this.settingsPending) {
                f2b.o("OverlayPermissionCompat", "requestManageOverlay: already pending");
                return;
            }
            AppCompatActivity appCompatActivityI = i();
            if (appCompatActivityI == null) {
                callback.b();
                return;
            }
            this.settingsPending = true;
            this.resultHandled = false;
            this.pendingCallback = callback;
            try {
                Intent intentA = a.a(appCompatActivityI);
                k();
                new com.heytap.health.base.permission.b(appCompatActivityI.getSupportFragmentManager()).d(intentA, 101, new b.InterfaceC0321b() { // from class: com.oplus.aiunit.vision.wyd
                    @Override // com.heytap.health.base.permission.b.InterfaceC0321b
                    public final void d(int i, int i2, Intent intent) {
                        a.C0319a.n(this.a, i, i2, intent);
                    }
                });
            } catch (Exception e) {
                f2b.g("OverlayPermissionCompat", "requestManageOverlay error: " + e.getMessage());
                o();
                callback.b();
            }
        }

        public final void o() {
            this.settingsPending = false;
            this.resultHandled = false;
            this.pendingCallback = null;
            p();
        }

        public final void p() {
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = this.resumeCallback;
            if (activityLifecycleCallbacks == null) {
                return;
            }
            this.application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            this.resumeCallback = null;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/heytap/health/base/permission/a$b;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a();

        void b();
    }

    @JvmStatic
    @NotNull
    public static final Intent a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName()));
    }

    @JvmStatic
    public static final boolean b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Settings.canDrawOverlays(context);
    }

    @JvmStatic
    public static final boolean c(@Nullable List<String> permissions) {
        return permissions != null && permissions.size() == 1 && Intrinsics.areEqual("android.permission.SYSTEM_ALERT_WINDOW", permissions.get(0));
    }
}
