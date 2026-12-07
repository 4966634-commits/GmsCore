package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.watchface.fluid.WfFileTransInfo;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J8\u0010\u000f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J:\u0010\u0015\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0010J>\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00072%\b\u0002\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0006J\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010\u0014J\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b \u0010\u0014J'\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b,\u0010-R \u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u0002030.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00101R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/oplus/aiunit/vision/wqo;", "", "<init>", "()V", "", "k", "()Z", "Lcom/heytap/health/watchface/fluid/WfFileTransInfo;", "info", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "result", "", "code", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/watchface/fluid/WfFileTransInfo;Lkotlin/jvm/functions/Function1;)V", "", "key", "g", "(Ljava/lang/String;)V", "r", "data", "u", "n", "(Lcom/heytap/health/watchface/fluid/WfFileTransInfo;)Z", "", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;)I", "j", "q", "o", "f", "Landroid/content/Context;", "context", "dplink", "requestCode", "Landroid/app/PendingIntent;", "e", "(Landroid/content/Context;Ljava/lang/String;I)Landroid/app/PendingIntent;", "Landroid/app/NotificationManager;", "nm", CmcdData.STREAMING_FORMAT_HLS, "(Landroid/content/Context;Landroid/app/NotificationManager;)V", CmcdData.OBJECT_TYPE_MANIFEST, "()Landroid/app/NotificationManager;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/oplus/aiunit/vision/cu2;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "cardCache", "Ljava/lang/Runnable;", "c", "autoCloseRunnables", "Landroid/os/Handler;", "d", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Landroid/os/Handler;", "autoCloseHandler", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWFluidCardManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WFluidCardManager.kt\ncom/heytap/health/watchface/fluid/WFluidCardManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,305:1\n1#2:306\n*E\n"})
/* loaded from: classes2.dex */
public final class wqo {

    @NotNull
    public static final wqo a = new wqo();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, CardCache> cardCache = new ConcurrentHashMap<>();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final ConcurrentHashMap<String, Runnable> autoCloseRunnables = new ConcurrentHashMap<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Lazy autoCloseHandler = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.tqo
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return wqo.d();
        }
    });
    public static final int e = 8;

    public static final Handler d() {
        HandlerThread handlerThread = new HandlerThread("wfluid_auto_close");
        handlerThread.start();
        return new Handler(handlerThread.getLooper());
    }

    public static final void p(String str) {
        autoCloseRunnables.remove(str);
        hnp.d("WFluidCardManager", "scheduleAutoClose: timeout key=" + str);
        a.g(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Unit t(WfFileTransInfo wfFileTransInfo, Function1 function1, boolean z) {
        if (z) {
            wqo wqoVar = a;
            if (wqoVar.q(wfFileTransInfo)) {
                wqoVar.o(wfFileTransInfo.getKey());
            } else {
                a.f(wfFileTransInfo.getKey());
            }
        }
        function1.invoke(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public final PendingIntent e(Context context, String dplink, int requestCode) {
        hnp.a("WFluidCardManager", "buildContentIntent: dplink=" + dplink);
        Intent intent = new Intent("com.heytap.health.action.router");
        intent.putExtra("action_launch_type", "SeedlingCard");
        intent.putExtra("extra_scheme_uri", dplink);
        intent.addFlags(268435456);
        hnp.a("WFluidCardManager", "buildContentIntent: intent=" + intent);
        PendingIntent activity = PendingIntent.getActivity(context, requestCode, intent, 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    public final void f(String key) {
        Runnable runnableRemove = autoCloseRunnables.remove(key);
        if (runnableRemove != null) {
            a.i().removeCallbacks(runnableRemove);
            hnp.a("WFluidCardManager", "cancelAutoClose: key=" + key);
        }
    }

    public final void g(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        f(key);
        int iL = l(key);
        hnp.d("WFluidCardManager", "closeFluid: key=" + key + " notificationId=" + iL + " hasCache=" + (cardCache.remove(key) != null));
        NotificationManager notificationManagerM = m();
        if (notificationManagerM != null) {
            notificationManagerM.cancel("268452027", iL);
        }
    }

    public final void h(Context context, NotificationManager nm) {
        if (nm.getNotificationChannel("com.heytap.health.watchface.nfc_fluid") != null) {
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel("com.heytap.health.watchface.nfc_fluid", context.getString(com.heytap.health.watch.watchface.R$string.watch_face_nfc_tap_to_share_title), 3);
        notificationChannel.setLockscreenVisibility(1);
        nm.createNotificationChannel(notificationChannel);
    }

    public final Handler i() {
        return (Handler) autoCloseHandler.getValue();
    }

    public final boolean j() {
        return Build.VERSION.SDK_INT >= 36 && xim.F() && xim.o() >= 37;
    }

    public final boolean k() {
        if (jf8.a() == null) {
            return true;
        }
        return !twc.a(r1);
    }

    public final int l(String key) {
        int iHashCode = key.hashCode();
        if (iHashCode == Integer.MIN_VALUE || iHashCode == 0) {
            return 108630;
        }
        return iHashCode;
    }

    public final NotificationManager m() {
        Context contextA = jf8.a();
        if (contextA == null) {
            return null;
        }
        Object systemService = contextA.getSystemService("notification");
        if (systemService instanceof NotificationManager) {
            return (NotificationManager) systemService;
        }
        return null;
    }

    @SuppressLint({"NewApi"})
    public final boolean n(WfFileTransInfo info) {
        NotificationManager notificationManagerM;
        Context contextA = jf8.a();
        if (contextA == null || (notificationManagerM = m()) == null) {
            return false;
        }
        h(contextA, notificationManagerM);
        int iL = l(info.getKey());
        CardCache cu2Var = cardCache.get(info.getKey());
        try {
            Notification.Builder when = new Notification.Builder(contextA, "com.heytap.health.watchface.nfc_fluid").setSmallIcon(R$mipmap.lib_base_ic_launcher).setContentTitle(info.getTitle()).setContentIntent(e(contextA, info.getDplink(), iL)).setOngoing(true).setOnlyAlertOnce(true).setShowWhen(false).setWhen(cu2Var != null ? cu2Var.getCreatedAtMillis() : System.currentTimeMillis());
            Intrinsics.checkNotNullExpressionValue(when, "setWhen(...)");
            if (info.getContent().length() > 0) {
                when.setContentText(info.getContent());
            }
            gnp gnpVar = gnp.a;
            when.setLargeIcon(gnpVar.j(contextA));
            Bundle extras = when.getExtras();
            Intrinsics.checkNotNullExpressionValue(extras, "getExtras(...)");
            gnpVar.b(contextA, extras, info);
            Notification notificationBuild = when.build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            notificationManagerM.notify("268452027", iL, notificationBuild);
            return true;
        } catch (Exception e2) {
            hnp.b("WFluidCardManager", "postNotification: " + e2.getMessage());
            return false;
        }
    }

    public final void o(final String key) {
        f(key);
        Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.vqo
            @Override // java.lang.Runnable
            public final void run() {
                wqo.p(key);
            }
        };
        autoCloseRunnables.put(key, runnable);
        i().postDelayed(runnable, 5000L);
        hnp.d("WFluidCardManager", "scheduleAutoClose: key=" + key + " delayMs=5000");
    }

    public final boolean q(WfFileTransInfo info) {
        return info.getAutoClose() || info.getCode() == 2;
    }

    public final void r(WfFileTransInfo info, Function1<? super Boolean, Unit> code) {
        if (!j()) {
            hnp.d("WFluidCardManager", "startFluid: not support live-update fluid");
            code.invoke(Boolean.FALSE);
            return;
        }
        if (k()) {
            hnp.d("WFluidCardManager", "startFluid: switchClose");
            code.invoke(Boolean.FALSE);
            return;
        }
        ConcurrentHashMap<String, CardCache> concurrentHashMap = cardCache;
        if (concurrentHashMap.size() >= 3) {
            hnp.g("WFluidCardManager", "startFluid: over max cards cacheSize=" + concurrentHashMap.size());
            code.invoke(Boolean.FALSE);
            return;
        }
        int iL = l(info.getKey());
        concurrentHashMap.put(info.getKey(), new CardCache(info, System.currentTimeMillis()));
        hnp.d("WFluidCardManager", "startFluid: key=" + info.getKey() + " notificationId=" + iL + " cacheSize=" + concurrentHashMap.size());
        boolean zN = n(info);
        if (!zN) {
            f(info.getKey());
            concurrentHashMap.remove(info.getKey());
        }
        code.invoke(Boolean.valueOf(zN));
    }

    public final void s(@NotNull final WfFileTransInfo info, @NotNull final Function1<? super Boolean, Unit> code) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(code, "code");
        hnp.d("WFluidCardManager", "startOrUpdateCard info=" + info + " notificationId=" + l(info.getKey()));
        Function1<? super Boolean, Unit> function1 = new Function1() { // from class: com.oplus.aiunit.vision.uqo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return wqo.t(info, code, ((Boolean) obj).booleanValue());
            }
        };
        if (cardCache.containsKey(info.getKey())) {
            u(info, function1);
        } else {
            r(info, function1);
        }
    }

    public final void u(WfFileTransInfo data, Function1<? super Boolean, Unit> code) {
        if (!j()) {
            if (code != null) {
                code.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (k()) {
            hnp.g("WFluidCardManager", "updateFluid: switchClose");
            if (code != null) {
                code.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        ConcurrentHashMap<String, CardCache> concurrentHashMap = cardCache;
        CardCache cu2Var = concurrentHashMap.get(data.getKey());
        if (cu2Var == null) {
            hnp.g("WFluidCardManager", "updateFluid: no cache key=" + data.getKey());
            if (code != null) {
                code.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        cu2Var.b(data);
        hnp.d("WFluidCardManager", "updateFluid: key=" + data.getKey() + " notificationId=" + l(data.getKey()) + " cacheSize=" + concurrentHashMap.size());
        if (code != null) {
            code.invoke(Boolean.valueOf(n(data)));
        }
    }
}
