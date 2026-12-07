package com.heytap.sporthealth.blib.weiget.player;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.MediaController;
import android.widget.TextView;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.weiget.IJmediaController;
import com.heytap.sporthealth.blib.weiget.player.PlayPause;
import com.oplus.aiunit.vision.qxn;
import com.oplus.aiunit.vision.xt7;
import java.util.Formatter;
import java.util.Locale;

/* loaded from: classes10.dex */
public class JMediaController extends FrameLayout implements IJmediaController, PlayPause.OnStateChangeListener {
    public final COUISeekBar.l A;
    public MediaController.MediaPlayerControl i;
    public Context j;
    public ViewGroup k;
    public View l;
    public COUISeekBar m;
    public boolean n;
    public boolean o;
    public StringBuilder p;
    public Formatter q;
    public ToolsLayout r;
    public PlayPause s;
    public COUISeekBar.l t;
    public TextView u;
    public TextView v;
    public Activity w;
    public boolean x;
    public final Runnable y;
    public final Runnable z;

    public JMediaController(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.y = new Runnable() { // from class: com.oplus.aiunit.vision.jha
            @Override // java.lang.Runnable
            public final void run() {
                this.i.hide();
            }
        };
        this.z = new Runnable() { // from class: com.heytap.sporthealth.blib.weiget.player.JMediaController.1
            @Override // java.lang.Runnable
            public void run() {
                int iQ = JMediaController.this.q();
                if (!JMediaController.this.o && JMediaController.this.n && JMediaController.this.i.isPlaying()) {
                    JMediaController jMediaController = JMediaController.this;
                    jMediaController.postDelayed(jMediaController.z, 1000 - (iQ % 1000));
                }
            }
        };
        this.A = new COUISeekBar.l() { // from class: com.heytap.sporthealth.blib.weiget.player.JMediaController.2
            @Override // com.coui.appcompat.seekbar.COUISeekBar.l
            public void X6(COUISeekBar cOUISeekBar, int i, boolean z) {
                if (z) {
                    JMediaController jMediaController = JMediaController.this;
                    jMediaController.removeCallbacks(jMediaController.z);
                    if (JMediaController.this.t != null) {
                        JMediaController.this.t.X6(cOUISeekBar, i, z);
                    }
                    int duration = (int) ((JMediaController.this.i.getDuration() * i) / 1000);
                    JMediaController.this.i.seekTo(duration);
                    if (JMediaController.this.v != null) {
                        JMediaController.this.v.setText(JMediaController.this.s(duration));
                    }
                }
            }

            @Override // com.coui.appcompat.seekbar.COUISeekBar.l
            public void y6(COUISeekBar cOUISeekBar) {
                JMediaController.this.i.start();
                JMediaController.this.o = false;
                JMediaController.this.q();
                JMediaController.this.b();
                JMediaController.this.c(3000);
                JMediaController jMediaController = JMediaController.this;
                jMediaController.post(jMediaController.z);
                if (JMediaController.this.t != null) {
                    JMediaController.this.t.y6(cOUISeekBar);
                }
            }

            @Override // com.coui.appcompat.seekbar.COUISeekBar.l
            public void z9(COUISeekBar cOUISeekBar) {
                JMediaController.this.i.pause();
                JMediaController.this.c(3600000);
                if (JMediaController.this.t != null) {
                    JMediaController.this.t.z9(cOUISeekBar);
                }
                JMediaController.this.o = true;
                JMediaController jMediaController = JMediaController.this;
                jMediaController.removeCallbacks(jMediaController.z);
            }
        };
        this.j = context;
        this.w = xt7.h(this);
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.PlayPause.OnStateChangeListener
    public void a(boolean z) {
        if (z) {
            this.i.start();
        } else {
            this.i.pause();
        }
        c(3000);
    }

    @Override // com.heytap.sporthealth.blib.weiget.IJmediaController
    public void b() {
        if (this.l == null) {
            return;
        }
        if (this.i.isPlaying()) {
            this.s.e();
        } else {
            this.s.d();
        }
    }

    public void c(int i) {
        if (!this.n && this.k != null) {
            r(true);
            this.r.setVisibility(0);
            this.n = true;
        }
        b();
        post(this.z);
        removeCallbacks(this.y);
        if (i != 0) {
            postDelayed(this.y, i);
        }
    }

    @Override // com.heytap.sporthealth.blib.weiget.IJmediaController
    public void hide() {
        if (this.k != null && this.n) {
            this.r.setVisibility(8);
            qxn.d(this.w);
            this.n = false;
        }
    }

    public boolean isShowing() {
        return this.n;
    }

    public <T extends View> T m(int i) {
        return (T) this.l.findViewById(i);
    }

    public void n() {
        if (this.k == null) {
            return;
        }
        this.r.setVisibilityByTag("toolbar");
        qxn.d(this.w);
        this.n = false;
    }

    public final void o(View view) {
        COUISeekBar cOUISeekBar = (COUISeekBar) view.findViewById(R$id.sbar_media_progress);
        this.m = cOUISeekBar;
        cOUISeekBar.setMax(1000);
        this.m.setOnSeekBarChangeListener(this.A);
        this.r = (ToolsLayout) view.findViewById(R$id.tool_layout);
        PlayPause playPause = (PlayPause) view.findViewById(R$id.play_pause);
        this.s = playPause;
        playPause.f(this);
        this.u = (TextView) m(R$id.lib_ui_tools_video_totaltime);
        this.v = (TextView) m(R$id.lib_ui_tools_video_progresstime);
        this.p = new StringBuilder();
        this.q = new Formatter(this.p, Locale.getDefault());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.z);
        removeCallbacks(this.y);
        removeAllViews();
    }

    public View p() {
        View viewInflate = ((LayoutInflater) this.j.getSystemService("layout_inflater")).inflate(R$layout.lib_ui_media_controller, (ViewGroup) this, false);
        this.l = viewInflate;
        o(viewInflate);
        return this.l;
    }

    public final int q() {
        return r(false);
    }

    public final int r(boolean z) {
        MediaController.MediaPlayerControl mediaPlayerControl = this.i;
        if (mediaPlayerControl == null || this.o) {
            return 0;
        }
        int currentPosition = mediaPlayerControl.getCurrentPosition();
        int duration = this.i.getDuration();
        if (this.m != null && duration > 0) {
            long j = (currentPosition * 1000) / duration;
            if (z || j > r2.getProgress() || this.m.getProgress() - j > this.m.getMax() / 4) {
                this.m.setProgress((int) j);
            }
        }
        TextView textView = this.u;
        if (textView != null) {
            textView.setText(s(duration));
        }
        TextView textView2 = this.v;
        if (textView2 != null) {
            textView2.setText(s(currentPosition));
        }
        return currentPosition;
    }

    public final String s(int i) {
        int i2 = i / 1000;
        int i3 = i2 % 60;
        int i4 = (i2 / 60) % 60;
        int i5 = i2 / 3600;
        this.p.setLength(0);
        return i5 > 0 ? this.q.format("%d:%02d:%02d", Integer.valueOf(i5), Integer.valueOf(i4), Integer.valueOf(i3)).toString() : this.q.format("%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i3)).toString();
    }

    @Override // com.heytap.sporthealth.blib.weiget.IJmediaController
    public void setAnchorView(ViewGroup viewGroup) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        removeAllViews();
        addView(p(), layoutParams);
        if (this.k == null) {
            viewGroup.addView(this, -1, -1);
            this.k = viewGroup;
        }
    }

    @Override // com.heytap.sporthealth.blib.weiget.IJmediaController
    public void setMediaPlayer(MediaController.MediaPlayerControl mediaPlayerControl) {
        this.i = mediaPlayerControl;
        TextView textView = this.v;
        if (textView != null) {
            textView.setText(s(mediaPlayerControl.getDuration()));
        }
        b();
    }

    public void setOnVideoProgressChangeListener(COUISeekBar.l lVar) {
        this.t = lVar;
    }

    public void setWithLinkageWithWatch(boolean z) {
        this.x = z;
    }

    @Override // com.heytap.sporthealth.blib.weiget.IJmediaController
    public void show() {
        c(3000);
    }

    public JMediaController(Context context) {
        this(context, null);
    }
}
