package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.libraries.wear.companion.notification.service.CompanionNotificationListenerService;
import com.heytap.health.watch.commonnotification.HeytapNotificationListenerService;
import com.heytap.health.watch.notification.HealthNotificationBean;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.wearable.music.proto.MusicProto;
import com.oplus.aiunit.vision.boc;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class ync implements es9, MediaSessionManager.OnActiveSessionsChangedListener {
    public Context a;
    public boc b;
    public boolean c = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f2b.v("music_control", "MusicNotificationListener onDestroy");
            d0i.j();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d0i.i(false, null, null, null, null, 0, 0, false);
        }
    }

    public static ync l() {
        f2b.o("music_control", "MusicNotificationListener newInstance");
        return new ync();
    }

    @Override // com.oplus.aiunit.vision.es9
    public void a(@NotNull HealthNotificationBean healthNotificationBean, @NotNull Bundle bundle) {
    }

    @Override // com.oplus.aiunit.vision.es9
    public void b(@NonNull HeytapNotificationListenerService heytapNotificationListenerService) {
        f2b.o("music_control", "MusicNotificationListener onCreate");
        Context contextA = jf8.a();
        this.a = contextA;
        this.b = new boc(contextA, this);
        r();
    }

    @Override // com.oplus.aiunit.vision.es9
    public void c(@NonNull HealthNotificationBean healthNotificationBean) {
        g();
    }

    @Override // com.oplus.aiunit.vision.es9
    public void d(@NonNull HealthNotificationBean healthNotificationBean) {
        g();
    }

    @Override // com.oplus.aiunit.vision.es9
    public void e(@NotNull HealthNotificationBean healthNotificationBean) {
    }

    public void f(int i) {
        g();
        boc bocVar = this.b;
        if (bocVar == null) {
            f2b.v("music_control", "MusicNotificationListener adjustVolume mMusicService is null");
        } else {
            bocVar.M(i);
        }
    }

    public void g() {
        if (this.c || this.b == null || !NotificationListenerUtil.e(this.a)) {
            return;
        }
        f2b.o("music_control", "not register, have permission, try again");
        r();
    }

    public void h(int i) {
        g();
        boc bocVar = this.b;
        if (bocVar == null) {
            f2b.v("music_control", "MusicNotificationListener dispatchMediaKeyEvent mMusicService is null");
        } else {
            bocVar.N(i);
        }
    }

    public final ComponentName i() {
        String currentConnectId = lo4.managerApi.getCurrentConnectId();
        if (TextUtils.isEmpty(currentConnectId)) {
            return null;
        }
        return ((Boolean) ur5.d(currentConnectId).a(new z5o())).booleanValue() ? new ComponentName(this.a, (Class<?>) CompanionNotificationListenerService.class) : new ComponentName(this.a, (Class<?>) HeytapNotificationListenerService.class);
    }

    public final void j(boolean z) {
        boc bocVar = this.b;
        if (bocVar == null) {
            f2b.v("music_control", "MusicNotificationListener handleRegisterResult mMusicService is null");
        } else {
            bocVar.w(z);
        }
    }

    public boolean k() {
        boc bocVar = this.b;
        if (bocVar != null) {
            return bocVar.A();
        }
        return false;
    }

    public void m() {
        f2b.o("music_control", "MusicNotificationListener onCompanionCreate");
        Context contextA = jf8.a();
        this.a = contextA;
        this.b = new boc(contextA, this);
        r();
    }

    public void n() {
        onDestroy();
    }

    public void o() {
        if (this.b != null) {
            d0i.j();
        }
    }

    @Override // android.media.session.MediaSessionManager.OnActiveSessionsChangedListener
    public void onActiveSessionsChanged(@Nullable List<MediaController> list) {
        boc bocVar = this.b;
        if (bocVar != null) {
            bocVar.F(list);
        }
    }

    @Override // com.oplus.aiunit.vision.es9
    public void onDestroy() {
        u();
        boc bocVar = this.b;
        if (bocVar != null) {
            bocVar.I();
            this.b = null;
        }
        new Thread(new a()).start();
    }

    public void p() {
        boc bocVar = this.b;
        if (bocVar != null) {
            bocVar.U();
        }
    }

    public void q(MusicProto.VolumeInfo volumeInfo) {
        g();
        boc bocVar = this.b;
        if (bocVar == null) {
            f2b.v("music_control", "MusicNotificationListener onSlideVolume mMusicService is null");
        } else {
            bocVar.S(volumeInfo.getCurrentVolume());
        }
    }

    public void r() {
        try {
            boc bocVar = this.b;
            if (bocVar == null) {
                this.c = false;
                return;
            }
            boc.a aVarU = bocVar.u();
            MediaSessionManager mediaSessionManager = (MediaSessionManager) jf8.a().getSystemService("media_session");
            if (mediaSessionManager == null) {
                f2b.v("music_control", "MusicNotificationListener registerMediaSessionListener mediaSessionManager is null!");
                return;
            }
            ComponentName componentNameI = i();
            if (componentNameI == null) {
                return;
            }
            mediaSessionManager.addOnActiveSessionsChangedListener(this, componentNameI, aVarU);
            j(true);
            List<MediaController> activeSessions = mediaSessionManager.getActiveSessions(componentNameI);
            if (activeSessions.size() > 0) {
                onActiveSessionsChanged(activeSessions);
            }
            this.c = true;
        } catch (Exception e) {
            f2b.v("music_control", "MusicNotificationListener registerMediaSessionListener Exception: " + e.getMessage());
            if (e instanceof SecurityException) {
                j(false);
            }
            this.c = false;
        }
    }

    public void s() {
        g();
        boc bocVar = this.b;
        if (bocVar != null) {
            bocVar.Q();
        } else {
            f2b.v("music_control", "MusicNotificationListener responseRequestTotalInfo mMusicService is null!");
            mbn.a().b().execute(new b());
        }
    }

    public void t() {
        g();
        boc bocVar = this.b;
        if (bocVar == null) {
            f2b.v("music_control", "MusicNotificationListener sendTotalInfoIfPlaying mMusicService is null");
        } else {
            bocVar.U();
        }
    }

    public final void u() {
        MediaSessionManager mediaSessionManager = (MediaSessionManager) jf8.a().getSystemService("media_session");
        if (mediaSessionManager == null) {
            f2b.v("music_control", "MusicNotificationListener unRegisterMediaSessionListener mediaSessionManager is null!");
        } else {
            mediaSessionManager.removeOnActiveSessionsChangedListener(this);
        }
    }
}
