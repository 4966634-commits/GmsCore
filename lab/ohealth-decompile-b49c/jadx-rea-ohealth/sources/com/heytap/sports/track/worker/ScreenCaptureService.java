package com.heytap.sports.track.worker;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcelable;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.sports.R$string;
import com.heytap.sports.track.worker.ScreenCaptureService;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.xt7;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J'\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003R\u001a\u0010\u0017\u001a\u00020\u00128\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u001d\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u0013\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010'\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/heytap/sports/track/worker/ScreenCaptureService;", "Landroid/app/Service;", "<init>", "()V", "", "onCreate", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "onDestroy", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "j", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "getNotificationChannelId", "()Ljava/lang/String;", "notificationChannelId", "Landroid/media/projection/MediaProjectionManager;", "Landroid/media/projection/MediaProjectionManager;", "g", "()Landroid/media/projection/MediaProjectionManager;", "(Landroid/media/projection/MediaProjectionManager;)V", "mediaProjectionManager", "Lcom/heytap/sports/track/worker/b;", "k", "Lcom/heytap/sports/track/worker/b;", "mediaEncoder", "Landroid/os/Handler;", CmcdData.STREAM_TYPE_LIVE, "Landroid/os/Handler;", "getHandle", "()Landroid/os/Handler;", "handle", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ScreenCaptureService extends Service {

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int n = 8;

    @NotNull
    public static final String o = "ACTION_CAPTURE_START";

    @NotNull
    public static final String p = "ACTION_CAPTURE_STOP";

    @NotNull
    public static final String q = "EXTRA_DATA";

    @NotNull
    public static final String r = "EXTRA_FILE_PATH";

    @NotNull
    public static final String s = "EXTRA_SOUND";

    /* renamed from: j, reason: from kotlin metadata */
    public MediaProjectionManager mediaProjectionManager;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public volatile b mediaEncoder;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String notificationChannelId = "screen_record";

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Handler handle = new Handler(Looper.getMainLooper());

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001a\u0010\u001b\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0016R\u001a\u0010\u001d\u001a\u00020\b8\u0006X\u0086D¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016¨\u0006\u001f"}, d2 = {"Lcom/heytap/sports/track/worker/ScreenCaptureService$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "saveName", "filePath", "", "sound", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Landroid/content/Intent;Ljava/lang/String;Ljava/lang/String;Z)V", "keep", "g", "(Landroid/content/Context;Z)V", "ACTION_CAPTURE_START", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "ACTION_CAPTURE_STOP", "c", "EXTRA_DATA", "d", "EXTRA_FILE_PATH", "e", "EXTRA_SOUND", "f", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.sports.track.worker.ScreenCaptureService$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull Context context, @NotNull Intent intent, @NotNull String saveName, @Nullable String filePath, boolean sound) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(saveName, "saveName");
            Intent intent2 = new Intent(context, (Class<?>) ScreenCaptureService.class);
            intent2.putExtra("intent", intent);
            intent2.putExtra(d(), saveName);
            intent2.putExtra(e(), filePath);
            intent2.putExtra(f(), sound);
            intent2.setAction(b());
            context.startForegroundService(intent2);
        }

        @NotNull
        public final String b() {
            return ScreenCaptureService.o;
        }

        @NotNull
        public final String c() {
            return ScreenCaptureService.p;
        }

        @NotNull
        public final String d() {
            return ScreenCaptureService.q;
        }

        @NotNull
        public final String e() {
            return ScreenCaptureService.r;
        }

        @NotNull
        public final String f() {
            return ScreenCaptureService.s;
        }

        public final void g(@NotNull Context context, boolean keep) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ScreenCaptureService.class);
            intent.setAction(c());
            intent.putExtra(d(), keep);
            context.startService(intent);
        }

        public Companion() {
        }
    }

    public static final void h(Intent intent, ScreenCaptureService screenCaptureService) {
        MediaProjection mediaProjection = null;
        try {
            try {
                Parcelable parcelableExtra = intent.getParcelableExtra("intent");
                Intent intent2 = parcelableExtra instanceof Intent ? (Intent) parcelableExtra : null;
                if (intent2 != null && (mediaProjection = screenCaptureService.g().getMediaProjection(-1, intent2)) != null) {
                    b bVar = screenCaptureService.mediaEncoder;
                    if (bVar != null) {
                        bVar.e(mediaProjection, screenCaptureService.handle);
                        String strM = bVar.m();
                        if (strM != null) {
                            LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(screenCaptureService);
                            Intent intent3 = new Intent(p);
                            intent3.putExtra(q, strM);
                            localBroadcastManager.sendBroadcast(intent3);
                        }
                    }
                    mediaProjection.stop();
                }
                screenCaptureService.stopForeground(true);
                screenCaptureService.stopSelf();
            } catch (Exception e) {
                iha.i(e);
                if (mediaProjection != null) {
                    mediaProjection.stop();
                }
                screenCaptureService.stopForeground(true);
                screenCaptureService.stopSelf();
            }
        } catch (Throwable th) {
            if (mediaProjection != null) {
                mediaProjection.stop();
            }
            screenCaptureService.stopForeground(true);
            screenCaptureService.stopSelf();
            throw th;
        }
    }

    @NotNull
    public final MediaProjectionManager g() {
        MediaProjectionManager mediaProjectionManager = this.mediaProjectionManager;
        if (mediaProjectionManager != null) {
            return mediaProjectionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mediaProjectionManager");
        return null;
    }

    public final void i(@NotNull MediaProjectionManager mediaProjectionManager) {
        Intrinsics.checkNotNullParameter(mediaProjectionManager, "<set-?>");
        this.mediaProjectionManager = mediaProjectionManager;
    }

    public final void j() {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationChannel notificationChannel = new NotificationChannel(this.notificationChannelId, "Endless Service notifications channel", 1);
        notificationChannel.setDescription("Endless Service channel");
        notificationChannel.enableLights(false);
        notificationChannel.setLightColor(SupportMenu.CATEGORY_MASK);
        notificationChannel.enableVibration(true);
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
        NotificationCompat.Builder contentText = new NotificationCompat.Builder(this, this.notificationChannelId).setSmallIcon(R$mipmap.icon_notifycation).setContentTitle(xt7.f(R$string.sports_track_record_notify_title)).setContentText(xt7.f(R$string.sports_track_record_notify_desc));
        Intrinsics.checkNotNullExpressionValue(contentText, "setContentText(...)");
        Notification notificationBuild = contentText.build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        startForeground(110, notificationBuild, 32);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(@Nullable Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        j();
        Object systemService = getSystemService("media_projection");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.projection.MediaProjectionManager");
        i((MediaProjectionManager) systemService);
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopForeground(true);
    }

    @Override // android.app.Service
    public int onStartCommand(@NotNull final Intent intent, int flags, int startId) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        f2b.o("track_diy", " onStartCommand > " + intent.getAction() + " ");
        String action = intent.getAction();
        String str = p;
        if (Objects.equals(action, str)) {
            boolean booleanExtra = intent.getBooleanExtra(q, false);
            b bVar = this.mediaEncoder;
            if (bVar != null) {
                bVar.n(booleanExtra);
            }
            if (booleanExtra) {
                return 2;
            }
            LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent(str));
            return 2;
        }
        String action2 = intent.getAction();
        String str2 = o;
        if (!Objects.equals(action2, str2)) {
            return 2;
        }
        b bVar2 = this.mediaEncoder;
        if (bVar2 != null) {
            b.o(bVar2, false, 1, null);
        }
        LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent(str2));
        String stringExtra = intent.getStringExtra(q);
        if (stringExtra == null) {
            stringExtra = "track";
        }
        boolean booleanExtra2 = intent.getBooleanExtra(s, true);
        String stringExtra2 = intent.getStringExtra(r);
        this.mediaEncoder = b.INSTANCE.d(stringExtra, booleanExtra2 ? stringExtra2 == null ? "" : stringExtra2 : null);
        ThreadUtils.doInBackground("capture", new Runnable() { // from class: com.oplus.aiunit.vision.xsh
            @Override // java.lang.Runnable
            public final void run() {
                ScreenCaptureService.h(intent, this);
            }
        });
        return 2;
    }
}
