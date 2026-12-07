package com.oplus.aiunit.vision;

import android.content.Context;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.annotation.NonNull;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public class boc {
    public final Context a;
    public final ync b;
    public final HandlerThread c;
    public final a d;
    public final kqo e;
    public boolean g;
    public fsb i;
    public PlaybackState j;
    public MediaMetadata k;
    public String l;
    public String m;
    public int f = -1;
    public final Map<String, fsb> h = Collections.synchronizedMap(new HashMap());

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            f2b.o("music_control", "MusicService handleMessage msg.what = " + message.what);
            switch (message.what) {
                case 1:
                    boc.this.E(message);
                    break;
                case 2:
                    boc.this.y(message);
                    break;
                case 3:
                    boc.this.x(message);
                    break;
                case 4:
                    boc.this.k(message.arg1);
                    break;
                case 5:
                    boc.this.s(message.arg1);
                    break;
                case 6:
                    boc.this.V();
                    break;
                case 7:
                    boc.this.L();
                    break;
                case 8:
                    boc.this.T();
                    break;
                case 9:
                    boc.this.W(message.arg1);
                    break;
                case 10:
                    boc.this.G(message);
                    break;
            }
        }
    }

    public boc(Context context, ync yncVar) {
        this.a = context;
        this.b = yncVar;
        this.e = new kqo(context, this);
        HandlerThread handlerThread = new HandlerThread("WearableMusicServiceHandler");
        this.c = handlerThread;
        handlerThread.start();
        this.d = new a(handlerThread.getLooper());
    }

    public boolean A() {
        PlaybackState playbackState;
        return (this.k == null || (playbackState = this.j) == null || playbackState.getState() != 3) ? false : true;
    }

    public final boolean B() {
        PlaybackState playbackState = this.j;
        return playbackState != null && playbackState.getState() == 3;
    }

    public final boolean C(MediaController mediaController) {
        fsb fsbVar = this.i;
        return (fsbVar == null || fsbVar.f() == null || mediaController != this.i.f()) ? false : true;
    }

    public final void D() {
        if (this.i != null) {
            P();
        }
        r();
    }

    public final void E(Message message) {
        Object obj = message.obj;
        if (obj == null) {
            f2b.o("music_control", "MusicService onActiveSessionsChanged controllers is null!");
            D();
            return;
        }
        List list = (List) obj;
        if (list.size() == 0) {
            f2b.o("music_control", "MusicService onActiveSessionsChanged controllers.size is 0!");
            D();
            return;
        }
        try {
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            for (int size = list.size() - 1; size >= 0; size--) {
                MediaController mediaController = (MediaController) list.get(size);
                if (mediaController != null) {
                    String packageName = mediaController.getPackageName();
                    if (c27.b(packageName)) {
                        f2b.o("music_control", "MusicService onActiveSessionChanged in black list!");
                    } else {
                        if (!this.h.containsKey(packageName)) {
                            this.h.put(packageName, new fsb(this, mediaController));
                        } else if (!C(mediaController)) {
                            fsb fsbVar = this.h.get(packageName);
                            fsb fsbVar2 = new fsb(this, mediaController);
                            this.h.put(packageName, fsbVar2);
                            if (this.i == fsbVar) {
                                this.i = fsbVar2;
                                this.j = fsbVar2.i();
                                this.k = fsbVar2.g();
                                f2b.o("music_control", "onActiveSessionsChanged replace controller, old:" + fsbVar.f() + ", new:" + fsbVar2.f() + ", state:" + this.j + ", metadata:" + this.k);
                            }
                            if (fsbVar != null) {
                                fsbVar.p();
                            }
                        }
                        if (mediaController.getPlaybackState() == null) {
                            i3 = size;
                        } else {
                            if (mediaController.getPlaybackState().getState() == 3) {
                                i = size;
                                i2 = i;
                            } else {
                                i2 = size;
                            }
                            i3 = i2;
                        }
                    }
                }
            }
            MediaController mediaControllerL = i != -1 ? (MediaController) list.get(i) : i2 != -1 ? (MediaController) list.get(i2) : i3 != -1 ? (MediaController) list.get(i3) : null;
            if (mediaControllerL == null) {
                f2b.o("music_control", "MusicService onActiveSessionsChanged mediaController is null!");
                D();
                return;
            }
            f2b.o("music_control", "MusicService onActiveSessionsChanged mediaController is: " + mediaControllerL);
            this.g = false;
            if (c27.a(mediaControllerL.getMetadata()) && i == -1) {
                f2b.o("music_control", "MusicService onActiveSessionsChanged empty metadata: " + mediaControllerL.getPackageName());
                mediaControllerL = l(mediaControllerL.getPackageName());
                if (mediaControllerL == null) {
                    f2b.o("music_control", "MusicService onActiveSessionsChanged another mediaController is null!");
                    if (this.i != null) {
                        P();
                        this.i = null;
                        o();
                        return;
                    }
                    return;
                }
            }
            fsb fsbVar3 = this.h.get(mediaControllerL.getPackageName());
            this.i = fsbVar3;
            this.j = fsbVar3.i();
            this.k = this.i.g();
            String strH = this.i.h();
            this.l = strH;
            this.m = ml0.d(strH);
            O(this.k, this.j);
        } catch (Exception e) {
            f2b.g("music_control", e.getMessage());
        }
    }

    public void F(List<MediaController> list) {
        Message messageObtainMessage = this.d.obtainMessage(1);
        messageObtainMessage.obj = list;
        this.d.sendMessage(messageObtainMessage);
    }

    public final void G(Message message) {
        MediaController.PlaybackInfo playbackInfoB;
        sy4 sy4Var = (sy4) message.obj;
        if (sy4Var == null || sy4Var.a() != this.i || (playbackInfoB = sy4Var.b()) == null) {
            return;
        }
        f2b.c("music_control", "MusicService onAudioInfoChanged " + sy4Var.a() + ", playbackInfo=" + playbackInfoB);
        int currentVolume = playbackInfoB.getCurrentVolume();
        int maxVolume = playbackInfoB.getMaxVolume();
        if (currentVolume < 0 || maxVolume < 0) {
            return;
        }
        d0i.n(currentVolume, maxVolume);
    }

    public void H(fsb fsbVar, MediaController.PlaybackInfo playbackInfo) {
        Message messageObtainMessage = this.d.obtainMessage(10);
        messageObtainMessage.obj = new sy4(fsbVar, playbackInfo);
        this.d.sendMessage(messageObtainMessage);
    }

    public void I() {
        if (u() != null) {
            u().removeCallbacksAndMessages(null);
        }
        this.c.quit();
        f2b.o("music_control", "MusicService onDestroy");
        r();
        kqo kqoVar = this.e;
        if (kqoVar != null) {
            kqoVar.e();
        }
    }

    public void J(fsb fsbVar, MediaMetadata mediaMetadata) {
        Message messageObtainMessage = this.d.obtainMessage(3);
        messageObtainMessage.obj = new ty4(fsbVar, mediaMetadata);
        this.d.sendMessage(messageObtainMessage);
    }

    public void K(fsb fsbVar, PlaybackState playbackState) {
        Message messageObtainMessage = this.d.obtainMessage(2);
        messageObtainMessage.obj = new uy4(fsbVar, playbackState);
        this.d.sendMessage(messageObtainMessage);
    }

    public final void L() {
        boolean zE;
        if (this.e == null || this.b == null) {
            f2b.v("music_control", "MusicService responseRequestTotalInfo mVolumeManager or mMusicNotificationListener is null");
            return;
        }
        f2b.o("music_control", "MusicService responseRequestTotalInfo mRegisterState = " + this.f);
        if (this.f == 0) {
            zE = true;
        } else {
            zE = NotificationListenerUtil.e(this.a);
            if (zE) {
                this.b.r();
            }
        }
        d0i.i(B(), this.j, this.k, this.l, this.m, t(this.i), v(this.i), zE);
    }

    public void M(int i) {
        Message messageObtainMessage = this.d.obtainMessage(4);
        messageObtainMessage.arg1 = i;
        this.d.sendMessage(messageObtainMessage);
    }

    public void N(int i) {
        Message messageObtainMessage = this.d.obtainMessage(5);
        messageObtainMessage.arg1 = i;
        this.d.sendMessage(messageObtainMessage);
    }

    public final void O(MediaMetadata mediaMetadata, PlaybackState playbackState) {
        if (this.e == null) {
            f2b.v("music_control", "MusicService sendMediaSessionInfo mVolumeManager is null");
            return;
        }
        this.k = mediaMetadata;
        this.j = playbackState;
        d0i.m(playbackState, mediaMetadata, this.l, this.m, t(this.i), v(this.i));
    }

    public final void P() {
        if (this.g) {
            f2b.o("music_control", "MusicService sendMusicCloseInfo mHasSendMusicCloseMsg is true. Ignore for send close info!");
        } else {
            d0i.j();
            this.g = true;
        }
    }

    public void Q() {
        this.d.sendMessage(this.d.obtainMessage(7));
    }

    public void R() {
        ync yncVar = this.b;
        if (yncVar != null) {
            yncVar.g();
        }
        this.d.sendMessage(this.d.obtainMessage(6));
    }

    public void S(int i) {
        Message messageObtainMessage = this.d.obtainMessage(9);
        messageObtainMessage.arg1 = i;
        this.d.sendMessage(messageObtainMessage);
    }

    public final void T() {
        if (this.e == null) {
            f2b.v("music_control", "MusicService sendTotalInfoIfPlaying mVolumeManager is null");
            return;
        }
        if (B()) {
            d0i.i(B(), this.j, this.k, this.l, this.m, t(this.i), v(this.i), true);
            return;
        }
        PlaybackState playbackState = this.j;
        f2b.o("music_control", "MusicService sendTotalInfoIfPlaying not playing: " + (playbackState == null ? -1 : playbackState.getState()));
    }

    public void U() {
        this.d.sendMessage(this.d.obtainMessage(8));
    }

    public final void V() {
        kqo kqoVar;
        if (!z() || (kqoVar = this.e) == null) {
            f2b.c("music_control", "MusicService sendVolumeInfo no media controller!");
            return;
        }
        int iB = kqoVar.b();
        int iC = this.e.c();
        f2b.o("music_control", "MusicService sendVolumeInfo maxVolume: " + iC + ", volume: " + iB);
        if (iB < 0 || iC < 0) {
            return;
        }
        d0i.n(iB, iC);
    }

    public final void W(int i) {
        fsb fsbVar = this.i;
        if (fsbVar == null || fsbVar.f() == null) {
            f2b.v("music_control", "MusicService setVolume mCurrentMediaController is null!");
        } else {
            this.i.f().setVolumeTo(i, 1);
        }
    }

    public final void X(fsb fsbVar) {
        fsb fsbVar2 = this.i;
        if (fsbVar == fsbVar2) {
            this.j = fsbVar2.i();
            this.k = this.i.g();
        } else {
            this.i = fsbVar;
            this.j = fsbVar.i();
            this.k = this.i.g();
            this.l = this.i.h();
            this.m = ml0.d(this.i.h());
        }
        if (this.e == null || this.k == null) {
            return;
        }
        d0i.l(this.j, this.k, this.l, this.m, t(fsbVar), v(fsbVar));
    }

    public final void Y(fsb fsbVar, @NonNull PlaybackState playbackState) {
        if (this.i != fsbVar) {
            f2b.v("music_control", "MusicService updatePlaybackState mediaPlayerWrapper is not the current wrapper!");
            return;
        }
        PlaybackState playbackState2 = this.j;
        if (playbackState2 != null && playbackState2.getState() == playbackState.getState() && this.j.getActions() == playbackState.getActions()) {
            f2b.o("music_control", "MusicService updatePlaybackState ignore for same state and actions!");
            return;
        }
        this.j = playbackState;
        if (this.e != null && this.k != null) {
            d0i.l(playbackState, this.k, this.l, this.m, t(fsbVar), v(fsbVar));
        }
        Iterator<Map.Entry<String, fsb>> it = this.h.entrySet().iterator();
        while (it.hasNext()) {
            fsb value = it.next().getValue();
            PlaybackState playbackStateI = value.i();
            if (playbackStateI != null && playbackStateI.getState() == 3) {
                f2b.o("music_control", "updatePlaybackState with playing controller exits: " + value.f());
                fsb fsbVar2 = this.h.get(value.h());
                this.i = fsbVar2;
                this.j = fsbVar2.i();
                this.k = this.i.g();
                String strH = value.h();
                this.l = strH;
                this.m = ml0.d(strH);
                O(this.k, this.j);
                return;
            }
        }
    }

    public final void k(int i) {
        fsb fsbVar = this.i;
        if (fsbVar == null || fsbVar.f() == null) {
            f2b.v("music_control", "MusicService adjustVolume mCurrentMediaController is null!");
        } else {
            this.i.f().adjustVolume(i, 1);
        }
    }

    public final MediaController l(String str) {
        Iterator<Map.Entry<String, fsb>> it = this.h.entrySet().iterator();
        while (it.hasNext()) {
            fsb value = it.next().getValue();
            if (value != null && !TextUtils.equals(value.h(), str)) {
                MediaController mediaControllerF = value.f();
                if (!c27.a(mediaControllerF.getMetadata())) {
                    return mediaControllerF;
                }
            }
        }
        return null;
    }

    public final void m() {
        n();
        o();
    }

    public final void n() {
        fsb fsbVar = this.i;
        if (fsbVar != null) {
            fsbVar.p();
            this.i = null;
        }
    }

    public final void o() {
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
    }

    public final void p() {
        if (this.h.size() > 0) {
            Set<Map.Entry<String, fsb>> setEntrySet = this.h.entrySet();
            synchronized (this.h) {
                try {
                    Iterator<Map.Entry<String, fsb>> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        fsb value = it.next().getValue();
                        if (value != null) {
                            value.p();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.h.clear();
        }
    }

    public void q(fsb fsbVar, MediaController mediaController) {
        this.h.remove(mediaController.getPackageName());
        if (fsbVar == this.i) {
            f2b.o("music_control", "MusicService clearMediaController sendMusicCloseInfo");
            P();
            m();
        }
    }

    public final void r() {
        p();
        n();
        o();
    }

    public final void s(int i) {
        if (i == 85) {
            i = B() ? 127 : 126;
        }
        int i2 = i;
        f2b.c("music_control", "MusicService dispatchMediaKeyEvent: " + i2);
        fsb fsbVar = this.i;
        if (fsbVar == null || fsbVar.f() == null) {
            f2b.v("music_control", "MusicService dispatchMediaKeyEvent mMediaPlayerWrapper or mediaController is null!");
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.i.f().dispatchMediaButtonEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, i2, 0));
        this.i.f().dispatchMediaButtonEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 1, i2, 0));
    }

    public final int t(fsb fsbVar) {
        if (fsbVar != null && fsbVar.f() != null && fsbVar.f().getPackageName() != null && fsbVar.f().getPlaybackInfo() != null) {
            return fsbVar.f().getPlaybackInfo().getCurrentVolume();
        }
        kqo kqoVar = this.e;
        if (kqoVar != null) {
            return kqoVar.b();
        }
        return -1;
    }

    public a u() {
        return this.d;
    }

    public final int v(fsb fsbVar) {
        return (fsbVar == null || fsbVar.f() == null || fsbVar.f().getPackageName() == null || fsbVar.f().getPlaybackInfo() == null) ? this.e != null ? 15 : -1 : fsbVar.f().getPlaybackInfo().getMaxVolume();
    }

    public void w(boolean z) {
        this.f = !z ? 1 : 0;
    }

    public final void x(Message message) {
        ty4 ty4Var = (ty4) message.obj;
        fsb fsbVarA = ty4Var.a();
        if (this.i == null) {
            f2b.o("music_control", "MusicService handleSendPlayInfoMsg mediaPlayerWrapper is null!");
            this.i = fsbVarA;
            this.k = ty4Var.b();
            this.j = fsbVarA.i();
            String strH = fsbVarA.h();
            this.l = strH;
            this.m = ml0.d(strH);
        }
        if (this.i != fsbVarA) {
            f2b.v("music_control", "MusicService handleSendPlayInfoMsg mediaPlayerWrapper is not the current wrapper!");
            return;
        }
        MediaMetadata mediaMetadataB = ty4Var.b();
        this.k = mediaMetadataB;
        if (this.e == null || mediaMetadataB == null) {
            return;
        }
        d0i.k(this.j, this.k, this.l, this.m, t(fsbVarA), v(fsbVarA));
    }

    public final void y(Message message) {
        uy4 uy4Var = (uy4) message.obj;
        fsb fsbVarA = uy4Var.a();
        if (fsbVarA != null && this.h.get(fsbVarA.h()) == fsbVarA) {
            if (this.i == null && !c27.a(fsbVarA.g())) {
                f2b.o("music_control", "MusicService handleSendPlayStateMsg mediaPlayerWrapper is null and replace!");
                this.i = fsbVarA;
                this.k = fsbVarA.g();
                this.j = fsbVarA.i();
                String strH = fsbVarA.h();
                this.l = strH;
                this.m = ml0.d(strH);
            }
            PlaybackState playbackStateB = uy4Var.b();
            if (playbackStateB != null) {
                fsb fsbVarA2 = uy4Var.a();
                if (playbackStateB.getState() == 3) {
                    X(fsbVarA2);
                } else {
                    Y(fsbVarA2, playbackStateB);
                }
            }
        }
    }

    public final boolean z() {
        fsb fsbVar = this.i;
        return (fsbVar == null || fsbVar.f() == null) ? false : true;
    }
}
