package com.lifesense.plugin.ble.device.ancs;

import android.app.NotificationManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.IBinder;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import androidx.autofill.HintConstants;
import androidx.media3.common.MimeTypes;
import com.lifesense.plugin.ble.b.a.a;
import com.lifesense.plugin.ble.data.other.PlaybackStatus;
import com.oplus.aiunit.vision.dpb;
import com.oplus.aiunit.vision.h9q;
import com.oplus.aiunit.vision.m5q;
import com.oplus.aiunit.vision.o9q;
import com.oplus.aiunit.vision.t9q;
import com.oplus.aiunit.vision.x5q;
import com.oplus.aiunit.vision.x8q;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class MediaPlayerService extends Service implements AudioManager.OnAudioFocusChangeListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener {
    public static ArrayList t = null;
    public static int u = -1;
    public static dpb v;
    public MediaPlayer i;
    public int j;
    public AudioManager k;
    public PhoneStateListener n;
    public TelephonyManager o;
    public PlaybackStatus p;
    public boolean q;
    public final IBinder l = new t9q(this);
    public boolean m = false;
    public BroadcastReceiver r = new x8q(this);
    public BroadcastReceiver s = new o9q(this);

    public static void h(String str) {
        m5q.c(null, str, 3);
        x5q.a().d(null, a.Player_Service, true, str, null);
    }

    public final void f() {
        this.o = (TelephonyManager) getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        h9q h9qVar = new h9q(this);
        this.n = h9qVar;
        this.o.listen(h9qVar, 32);
    }

    public final void g() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        dpb dpbVar = v;
        if (dpbVar == null || dpbVar.a() == null) {
            return;
        }
        h("init media player.....");
        if (this.i == null) {
            this.i = new MediaPlayer();
        }
        this.i.setOnCompletionListener(this);
        this.i.setOnErrorListener(this);
        this.i.setOnPreparedListener(this);
        this.i.setOnBufferingUpdateListener(this);
        this.i.setOnSeekCompleteListener(this);
        this.i.setOnInfoListener(this);
        this.i.reset();
        this.i.setAudioStreamType(3);
        try {
            this.i.setDataSource(v.a());
        } catch (IOException unused) {
            this.p = PlaybackStatus.Unknown;
            stopSelf();
        }
        this.i.prepareAsync();
    }

    public void i() throws IllegalStateException {
        if (this.i == null) {
            return;
        }
        h("pauseMedia:" + this.i.isPlaying());
        if (this.i.isPlaying()) {
            this.i.pause();
            this.j = this.i.getCurrentPosition();
        }
    }

    public final void j() {
        registerReceiver(this.r, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
    }

    public final void k() {
    }

    public final boolean l() {
        h("remove audio focus.....");
        return 1 == this.k.abandonAudioFocus(this);
    }

    public final void m() {
        ((NotificationManager) getSystemService("notification")).cancel(101);
    }

    public final boolean n() {
        h("request audio focus.....");
        AudioManager audioManager = (AudioManager) getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.k = audioManager;
        return audioManager.requestAudioFocus(this, 3, 1) == 1;
    }

    public void o() throws IllegalStateException {
        if (this.i == null) {
            return;
        }
        h("resumeMedia:" + this.i.isPlaying());
        if (this.i.isPlaying()) {
            return;
        }
        this.i.seekTo(this.j);
        this.i.start();
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        h("MediaPlayer callback >> onAudioFocusChange....;status=" + i + "; playPermission=" + this.q);
        if (this.q) {
            if (i == -3) {
                if (this.i.isPlaying()) {
                    this.i.setVolume(0.1f, 0.1f);
                    return;
                }
                return;
            }
            if (i == -2) {
                if (this.i.isPlaying()) {
                    this.i.pause();
                }
            } else {
                if (i == -1) {
                    if (this.i.isPlaying()) {
                        this.i.stop();
                    }
                    this.i.release();
                    this.i = null;
                    return;
                }
                if (i != 1) {
                    return;
                }
                MediaPlayer mediaPlayer = this.i;
                if (mediaPlayer == null) {
                    g();
                } else if (!mediaPlayer.isPlaying()) {
                    this.i.start();
                }
                this.i.setVolume(1.0f, 1.0f);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.l;
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
        h("MediaPlayer callback >> onBufferingUpdate....");
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        h("MediaPlayer callback >> onCompletion....");
        p();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        h("lifecycle onCreate...........");
        this.p = PlaybackStatus.Unknown;
        f();
        j();
        k();
    }

    @Override // android.app.Service
    public void onDestroy() {
        h("lifecycle onDestroy......");
        this.p = PlaybackStatus.Unknown;
        this.q = false;
        super.onDestroy();
        try {
            if (this.i != null) {
                q();
                this.i.release();
            }
            l();
            PhoneStateListener phoneStateListener = this.n;
            if (phoneStateListener != null) {
                this.o.listen(phoneStateListener, 0);
            }
            m();
            unregisterReceiver(this.r);
            unregisterReceiver(this.s);
        } catch (Exception unused) {
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        h("MediaPlayer callback >> onError....,what=" + i + "; extra=" + i2);
        return false;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        h("MediaPlayer callback >> onInfo....,what=" + i + "; extra=" + i2);
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
        h("MediaPlayer callback >> onPrepared...." + this.q);
        if (!this.q || this.i.isPlaying()) {
            return;
        }
        this.i.start();
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        h("MediaPlayer callback >> onSeekComplete....");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        h("lifecycle onStartCommand,intent=" + intent);
        try {
            int i3 = u;
            if (i3 == -1 || i3 >= t.size()) {
                h("stopSelf,no audio files...");
                this.p = PlaybackStatus.Unknown;
                stopSelf();
            } else {
                v = (dpb) t.get(u);
            }
        } catch (NullPointerException unused) {
            h("stopSelf,null pointer exception...");
            this.p = PlaybackStatus.Unknown;
            stopSelf();
        }
        boolean zN = n();
        h("try to request audio focus,status=" + zN);
        if (!zN) {
            h("stopSelf,failed to get focus...");
            this.p = PlaybackStatus.Unknown;
            stopSelf();
        }
        if (this.p == PlaybackStatus.Unknown) {
            this.p = PlaybackStatus.PLAYING;
            g();
        }
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        h("lifecycle onUnbind:" + intent.toString());
        m();
        return super.onUnbind(intent);
    }

    public void p() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Object obj;
        if (t == null) {
            return;
        }
        h("skipToNext,activeIndex=" + u + "; size=" + t.size());
        if (u == t.size() - 1) {
            u = 0;
            obj = t.get(0);
        } else {
            ArrayList arrayList = t;
            int i = u + 1;
            u = i;
            obj = arrayList.get(i);
        }
        v = (dpb) obj;
        q();
        this.i.reset();
        g();
    }

    public void q() throws IllegalStateException {
        if (this.i == null) {
            return;
        }
        h("stopMedia:" + this.i.isPlaying());
        MediaPlayer mediaPlayer = this.i;
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            this.i.stop();
        }
    }
}
