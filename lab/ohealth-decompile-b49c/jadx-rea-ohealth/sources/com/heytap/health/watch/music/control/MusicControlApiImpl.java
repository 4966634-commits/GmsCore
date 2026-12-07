package com.heytap.health.watch.music.control;

import android.text.TextUtils;
import com.heytap.health.watch.music.api.IMusicControlAidl;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.imc;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import java.io.PrintWriter;

/* loaded from: classes2.dex */
public class MusicControlApiImpl {
    public static volatile MusicControlApiImpl b;
    public final IMusicControlAidl.Stub a = new IMusicControlAidl.Stub() { // from class: com.heytap.health.watch.music.control.MusicControlApiImpl.1
        @Override // com.heytap.health.watch.music.api.IMusicControlAidl
        public boolean getMusicControlSwitch(String str) {
            return NotificationListenerUtil.e(jf8.a());
        }

        @Override // com.heytap.health.watch.music.api.IMusicControlAidl
        public boolean isMusicPlaying() {
            return imc.a().b();
        }

        @Override // com.heytap.health.watch.music.api.IMusicControlAidl
        public void pauseMusicIfPlaying() {
            imc.a().i();
        }

        @Override // com.heytap.health.watch.music.api.IMusicControlAidl
        public void sendMusicControlDisable(String str) {
            if (TextUtils.isEmpty(str) || !lo4.managerApi.isConnected(str)) {
                return;
            }
            imc.a().g();
        }

        @Override // com.heytap.health.watch.music.api.IMusicControlAidl
        public void sendMusicControlEnable(String str) {
            if (TextUtils.isEmpty(str) || !lo4.managerApi.isConnected(str)) {
                return;
            }
            imc.a().h();
        }
    };

    public static MusicControlApiImpl c() {
        if (b == null) {
            synchronized (MusicControlApiImpl.class) {
                try {
                    if (b == null) {
                        b = new MusicControlApiImpl();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(PrintWriter printWriter, String[] strArr) {
        try {
            printWriter.println("isMusicPlaying: " + this.a.isMusicPlaying());
        } catch (Exception e) {
            f2b.g("MusicControlApiImpl", "[dump] --> " + e.getMessage());
        }
    }

    public IMusicControlAidl.Stub b() {
        return this.a;
    }
}
