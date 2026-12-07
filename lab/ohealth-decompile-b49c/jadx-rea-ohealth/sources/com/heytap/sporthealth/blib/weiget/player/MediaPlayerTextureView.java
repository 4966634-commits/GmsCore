package com.heytap.sporthealth.blib.weiget.player;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.MediaController;
import androidx.media3.common.MimeTypes;
import com.heytap.health.base.R$string;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sporthealth.blib.weiget.IJmediaController;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xt7;
import java.io.File;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes10.dex */
public class MediaPlayerTextureView extends TextureView implements TextureView.SurfaceTextureListener, MediaController.MediaPlayerControl, GestureDetector.OnDoubleTapListener, GestureDetector.OnGestureListener {
    public MediaPlayer.OnPreparedListener A;
    public MediaPlayer.OnPreparedListener B;
    public String C;
    public Surface D;
    public MediaPlayer.OnVideoSizeChangedListener E;
    public MediaPlayer.OnErrorListener F;
    public int G;
    public int H;
    public int I;
    public int L;
    public int M;
    public Map<String, String> Q;
    public float R;
    public Window W;
    public int d0;
    public IJmediaController e0;
    public final int i;
    public boolean j;
    public final AudioManager k;
    public final WindowManager.LayoutParams l;
    public final GestureDetector m;
    public MediaPlayer n;
    public Context o;
    public int p;
    public int q;
    public int r;
    public SurfaceTexture s;
    public Uri t;
    public IVideoState u;
    public GestureDetector.OnGestureListener v;
    public float w;
    public int x;
    public MediaPlayer.OnCompletionListener y;
    public MediaPlayer.OnBufferingUpdateListener z;

    public interface IVideoState {
        void F3();

        void K2();

        void W4();
    }

    public MediaPlayerTextureView(Context context) {
        this(context, null);
    }

    public final void A() {
        IJmediaController iJmediaController = this.e0;
        if (iJmediaController != null) {
            if (iJmediaController.isShowing()) {
                this.e0.hide();
            } else {
                this.e0.show();
            }
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        return true;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        if (this.r == 0) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.r = mediaPlayer.getAudioSessionId();
            mediaPlayer.release();
        }
        return this.r;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        return this.d0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        if (w()) {
            return this.n.getCurrentPosition();
        }
        return 0;
    }

    public float getCurrentVolume() {
        return this.w;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        if (w()) {
            return this.n.getDuration();
        }
        return -1;
    }

    public MediaPlayer getMediaPlayer() {
        return this.n;
    }

    public int getProgress() {
        MediaPlayer mediaPlayer = this.n;
        if (mediaPlayer == null) {
            return 0;
        }
        return mediaPlayer.getCurrentPosition();
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        return w() && this.n.isPlaying();
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) throws IllegalStateException {
        if (isPlaying()) {
            pause();
        } else {
            start();
        }
        IJmediaController iJmediaController = this.e0;
        if (iJmediaController == null) {
            return true;
        }
        iJmediaController.show();
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        GestureDetector.OnGestureListener onGestureListener = this.v;
        if (onGestureListener == null) {
            return true;
        }
        onGestureListener.onDown(motionEvent);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        GestureDetector.OnGestureListener onGestureListener = this.v;
        if (onGestureListener != null) {
            return onGestureListener.onFling(motionEvent, motionEvent2, f, f2);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        GestureDetector.OnGestureListener onGestureListener = this.v;
        if (onGestureListener != null) {
            onGestureListener.onLongPress(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        GestureDetector.OnGestureListener onGestureListener = this.v;
        if (onGestureListener != null) {
            return onGestureListener.onScroll(motionEvent, motionEvent2, f, f2);
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
        GestureDetector.OnGestureListener onGestureListener = this.v;
        if (onGestureListener != null) {
            onGestureListener.onShowPress(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        if (this.e0 == null || !w()) {
            return true;
        }
        A();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        GestureDetector.OnGestureListener onGestureListener = this.v;
        if (onGestureListener == null) {
            return true;
        }
        onGestureListener.onSingleTapUp(motionEvent);
        return true;
    }

    @Override // android.view.TextureView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.s = surfaceTexture;
        this.I = getMeasuredWidth();
        this.L = getMeasuredHeight();
        x();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) throws IllegalStateException {
        this.s = null;
        IJmediaController iJmediaController = this.e0;
        if (iJmediaController != null) {
            iJmediaController.hide();
        }
        this.l.screenBrightness = this.R;
        y(true);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) throws IllegalStateException {
        this.I = i;
        this.L = i2;
        boolean z = this.H == 3;
        if (this.n != null && z) {
            int i3 = this.M;
            if (i3 != 0) {
                seekTo(i3);
            }
            start();
        }
        t();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.v != null && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.v.onSingleTapUp(motionEvent);
        }
        return this.m.onTouchEvent(motionEvent);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() throws IllegalStateException {
        if (w() && this.n.isPlaying()) {
            this.n.pause();
            this.G = 4;
            IVideoState iVideoState = this.u;
            if (iVideoState != null) {
                iVideoState.K2();
            }
            IJmediaController iJmediaController = this.e0;
            if (iJmediaController != null && iJmediaController.isShowing()) {
                this.e0.b();
            }
        }
        this.H = 4;
    }

    public void release() throws IllegalStateException {
        y(true);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i) {
        if (!w()) {
            this.M = i;
        } else {
            this.n.seekTo(i, 3);
            this.M = 0;
        }
    }

    public void setGestureListener(GestureDetector.OnGestureListener onGestureListener) {
        this.v = onGestureListener;
    }

    public void setMediaController(IJmediaController iJmediaController) {
        IJmediaController iJmediaController2 = this.e0;
        if (iJmediaController2 != null) {
            iJmediaController2.hide();
        }
        this.e0 = iJmediaController;
        v();
    }

    public void setOnMediaPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        this.B = onPreparedListener;
    }

    public void setTryView(boolean z) {
        this.j = z;
    }

    public void setVideoPath(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.C = str;
        this.H = 3;
        setVideoURI(Uri.parse(str));
    }

    public void setVideoState(IVideoState iVideoState) {
        this.u = iVideoState;
    }

    public void setVideoURI(Uri uri) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        z(uri, null);
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void start() throws IllegalStateException {
        if (w()) {
            this.n.start();
            this.G = 3;
            IVideoState iVideoState = this.u;
            if (iVideoState != null) {
                iVideoState.F3();
            }
            IJmediaController iJmediaController = this.e0;
            if (iJmediaController != null && iJmediaController.isShowing()) {
                this.e0.b();
            }
        }
        this.H = 3;
    }

    public final void t() {
        if (getMediaPlayer() == null) {
            return;
        }
        this.p = getMediaPlayer().getVideoWidth();
        int videoHeight = getMediaPlayer().getVideoHeight();
        this.q = videoHeight;
        u(this.p, videoHeight);
    }

    public final void u(int i, int i2) {
        int i3;
        int i4;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.I = i;
        this.L = i2;
        double d = i2 / i;
        int i5 = (int) (measuredWidth * d);
        if (measuredHeight > i5) {
            i4 = i5;
            i3 = measuredWidth;
        } else {
            i3 = (int) (measuredHeight / d);
            i4 = measuredHeight;
        }
        Matrix matrix = new Matrix();
        getTransform(matrix);
        matrix.setScale(i3 / measuredWidth, i4 / measuredHeight);
        matrix.postTranslate((measuredWidth - i3) / 2, (measuredHeight - i4) / 2);
        setTransform(matrix);
    }

    public final void v() {
        IJmediaController iJmediaController;
        if (this.n == null || (iJmediaController = this.e0) == null) {
            return;
        }
        iJmediaController.setMediaPlayer(this);
        this.e0.setAnchorView(getParent() instanceof ViewGroup ? (ViewGroup) getParent() : (ViewGroup) xt7.h(this).findViewById(R.id.content));
        this.e0.setEnabled(w());
    }

    public final boolean w() {
        int i;
        return (this.n == null || (i = this.G) == -1 || i == 0 || i == 1) ? false : true;
    }

    public final void x() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (this.t == null || this.s == null) {
            return;
        }
        y(false);
        try {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.n = mediaPlayer;
            int i = this.r;
            if (i != 0) {
                mediaPlayer.setAudioSessionId(i);
            } else {
                this.r = mediaPlayer.getAudioSessionId();
            }
            this.n.setOnErrorListener(this.F);
            this.n.setOnPreparedListener(this.A);
            this.n.setOnCompletionListener(this.y);
            this.n.setOnVideoSizeChangedListener(this.E);
            this.n.setDataSource(this.o, this.t, this.Q);
            this.n.setOnBufferingUpdateListener(this.z);
            Surface surface = new Surface(this.s);
            this.D = surface;
            this.n.setSurface(surface);
            this.n.setScreenOnWhilePlaying(true);
            this.n.prepareAsync();
            v();
        } catch (IOException unused) {
            this.G = -1;
            this.H = -1;
            this.F.onError(this.n, 1, 0);
        } catch (IllegalArgumentException unused2) {
            this.G = -1;
            this.H = -1;
            this.F.onError(this.n, 1, 0);
        }
    }

    public final void y(boolean z) throws IllegalStateException {
        MediaPlayer mediaPlayer = this.n;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.n.clearOnSubtitleDataListener();
            this.n.clearOnMediaTimeDiscontinuityListener();
            this.n.reset();
            this.n.release();
            this.n = null;
            this.G = 0;
            if (z) {
                this.H = 0;
            }
            Surface surface = this.D;
            if (surface != null && surface.isValid()) {
                this.D.release();
            }
            this.k.abandonAudioFocus(null);
        }
    }

    public void z(Uri uri, Map<String, String> map) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.t = uri;
        this.Q = map;
        this.M = 0;
        x();
        requestLayout();
        invalidate();
    }

    public MediaPlayerTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MediaPlayerTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.y = new MediaPlayer.OnCompletionListener() { // from class: com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView.1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                MediaPlayerTextureView.this.G = 5;
                MediaPlayerTextureView.this.H = 5;
                if (MediaPlayerTextureView.this.e0 != null) {
                    MediaPlayerTextureView.this.e0.hide();
                }
                if (MediaPlayerTextureView.this.u != null) {
                    MediaPlayerTextureView.this.u.W4();
                }
                MediaPlayerTextureView.this.k.abandonAudioFocus(null);
            }
        };
        this.z = new MediaPlayer.OnBufferingUpdateListener() { // from class: com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView.2
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(MediaPlayer mediaPlayer, int i2) {
                MediaPlayerTextureView.this.d0 = i2;
            }
        };
        this.A = new MediaPlayer.OnPreparedListener() { // from class: com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView.3
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
                MediaPlayerTextureView.this.G = 2;
                if (MediaPlayerTextureView.this.B != null) {
                    MediaPlayerTextureView.this.B.onPrepared(mediaPlayer);
                }
                MediaPlayerTextureView.this.p = mediaPlayer.getVideoWidth();
                MediaPlayerTextureView.this.q = mediaPlayer.getVideoHeight();
                if (MediaPlayerTextureView.this.e0 != null) {
                    MediaPlayerTextureView.this.e0.setEnabled(true);
                    MediaPlayerTextureView.this.e0.c(0);
                }
                int i2 = MediaPlayerTextureView.this.M;
                if (i2 != 0) {
                    MediaPlayerTextureView.this.seekTo(i2);
                }
                if (MediaPlayerTextureView.this.p == 0 || MediaPlayerTextureView.this.q == 0) {
                    if (MediaPlayerTextureView.this.H == 3) {
                        MediaPlayerTextureView.this.start();
                        return;
                    }
                    return;
                }
                MediaPlayerTextureView mediaPlayerTextureView = MediaPlayerTextureView.this;
                mediaPlayerTextureView.u(mediaPlayerTextureView.p, MediaPlayerTextureView.this.q);
                if (MediaPlayerTextureView.this.I != MediaPlayerTextureView.this.p || MediaPlayerTextureView.this.L != MediaPlayerTextureView.this.q) {
                    MediaPlayerTextureView.this.start();
                    return;
                }
                if (MediaPlayerTextureView.this.H == 3) {
                    MediaPlayerTextureView.this.start();
                    if (MediaPlayerTextureView.this.e0 != null) {
                        MediaPlayerTextureView.this.e0.show();
                        return;
                    }
                    return;
                }
                if (MediaPlayerTextureView.this.isPlaying()) {
                    return;
                }
                if ((i2 != 0 || MediaPlayerTextureView.this.getCurrentPosition() > 0) && MediaPlayerTextureView.this.e0 != null) {
                    MediaPlayerTextureView.this.e0.c(0);
                }
            }
        };
        this.E = new MediaPlayer.OnVideoSizeChangedListener() { // from class: com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView.4
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i2, int i3) {
                MediaPlayerTextureView.this.p = mediaPlayer.getVideoWidth();
                MediaPlayerTextureView.this.q = mediaPlayer.getVideoHeight();
                if (MediaPlayerTextureView.this.p == 0 || MediaPlayerTextureView.this.q == 0) {
                    return;
                }
                MediaPlayerTextureView.this.requestLayout();
            }
        };
        this.F = new MediaPlayer.OnErrorListener() { // from class: com.heytap.sporthealth.blib.weiget.player.MediaPlayerTextureView.5
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
                f2b.c("MediaPlayerTextureView", "Error: " + i2 + Consistents.CONTACT_DOS + i3);
                MediaPlayerTextureView.this.G = -1;
                MediaPlayerTextureView.this.H = -1;
                if (MediaPlayerTextureView.this.e0 != null) {
                    MediaPlayerTextureView.this.e0.hide();
                }
                if (MediaPlayerTextureView.this.getWindowToken() == null) {
                    return true;
                }
                new File(MediaPlayerTextureView.this.C);
                Activity activityH = xt7.h(MediaPlayerTextureView.this);
                xt7.m(xt7.f(R$string.lib_base_share_network_not_connected));
                if (activityH == null) {
                    return true;
                }
                activityH.finish();
                return true;
            }
        };
        this.o = context;
        setSurfaceTextureListener(this);
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        Window window = xt7.h(this).getWindow();
        this.W = window;
        WindowManager.LayoutParams attributes = window.getAttributes();
        this.l = attributes;
        this.R = attributes.screenBrightness;
        AudioManager audioManager = (AudioManager) this.o.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.k = audioManager;
        this.x = audioManager.getStreamMaxVolume(3);
        this.i = audioManager.getStreamVolume(3);
        this.G = 0;
        this.H = 0;
        GestureDetector gestureDetector = new GestureDetector(this.o, this);
        this.m = gestureDetector;
        gestureDetector.setOnDoubleTapListener(this);
    }
}
