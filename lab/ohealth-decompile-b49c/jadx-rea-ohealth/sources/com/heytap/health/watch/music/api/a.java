package com.heytap.health.watch.music.api;

import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.health.watch.music.api.IMusicControlAidl;
import com.oplus.aiunit.vision.f2b;
import com.oplus.health.apiprovider.ClientManager;

/* loaded from: classes2.dex */
public class a {
    public static IMusicControlAidl a() {
        return (IMusicControlAidl) ClientManager.getInstance().getBuildService("music_control_api", new ClientManager.a() { // from class: com.oplus.aiunit.vision.hmc
            @Override // com.oplus.health.apiprovider.ClientManager.a
            public final Object a(IBinder iBinder) {
                return IMusicControlAidl.Stub.asInterface(iBinder);
            }
        });
    }

    public static boolean b() {
        IMusicControlAidl iMusicControlAidlA = a();
        if (iMusicControlAidlA == null) {
            return false;
        }
        try {
            return iMusicControlAidlA.isMusicPlaying();
        } catch (RemoteException e) {
            f2b.g("MusicControlApiManager", "[isPlaying] --> " + e.getMessage());
            return false;
        }
    }

    public static void c() {
        IMusicControlAidl iMusicControlAidlA = a();
        if (iMusicControlAidlA != null) {
            try {
                iMusicControlAidlA.pauseMusicIfPlaying();
            } catch (RemoteException e) {
                f2b.g("MusicControlApiManager", "[pauseMusicIfPlaying] --> " + e.getMessage());
            }
        }
    }
}
