package com.heytap.health.watchpair.view;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.heytap.health.devicemanager.processor.bean.Params;
import com.heytap.health.devicemanager.util.DeviceUtilsKt;
import com.heytap.health.manager.DeviceIdManager;
import com.heytap.health.watchpair.R$dimen;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$id;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$styleable;
import com.heytap.health.watchpair.ability.OobeAbility;
import com.oplus.aiunit.vision.c7e;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;

/* loaded from: classes2.dex */
public class WatchView extends ConstraintLayout {
    public float A;
    public float B;
    public float C;
    public float D;
    public OobeAbility.b E;
    public Params F;
    public final float G;
    public float H;
    public Runnable I;
    public final Queue<c7e> L;
    public String i;
    public ImageView j;
    public ImageView k;
    public FrameLayout l;
    public String m;
    public String n;
    public ImageView o;
    public MediaPlayer.OnCompletionListener p;
    public boolean q;
    public double r;
    public Surface s;
    public MediaPlayer t;
    public c7e u;
    public boolean v;
    public ValueAnimator w;
    public float x;
    public float y;
    public float z;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), WatchView.this.o(view.getWidth()));
        }
    }

    public class b extends ViewOutlineProvider {
        public final /* synthetic */ double a;

        public b(double d) {
            this.a = d;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (DeviceUtilsKt.i(WatchView.this.E).M7()) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (float) (this.a / 2.0d));
            }
        }
    }

    public class c implements TextureView.SurfaceTextureListener {
        public c() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            gp4.d("WatchView", WatchView.this.i + "_ onSurfaceTextureAvailable ");
            if (WatchView.this.t != null) {
                WatchView.this.s = new Surface(surfaceTexture);
                WatchView.this.t.setSurface(WatchView.this.s);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) throws IllegalStateException {
            gp4.d("WatchView", WatchView.this.i + "_ onSurfaceTextureDestroyed ");
            if (WatchView.this.t == null || !WatchView.this.t.isPlaying()) {
                return true;
            }
            WatchView.this.t.stop();
            WatchView.this.t.reset();
            WatchView.this.t.release();
            WatchView.this.t = null;
            WatchView.this.s = null;
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i, int i2) {
            gp4.d("WatchView", WatchView.this.i + "_ onSurfaceTextureSizeChanged ");
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
        }
    }

    public WatchView(Context context) {
        this(context, null);
    }

    private MediaPlayer getMediaPlayer() {
        if (this.t == null) {
            s();
        }
        return this.t;
    }

    private void setBuffViewColor(ImageView imageView) {
        if (DeviceUtilsKt.i(this.E).M7()) {
            imageView.setBackgroundResource(R$drawable.watch_round_buff);
        } else {
            imageView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    private void setFaceViewVisibility(int i) {
        this.k.setVisibility(i);
    }

    public void A(@NonNull c7e c7eVar) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.v = true;
        gp4.a("WatchView", this.i + "_playVideo " + c7eVar);
        this.u = c7eVar;
        z(c7eVar.a(), false);
    }

    public void B() {
        K();
        setFaceViewVisibility(0);
        this.l.setVisibility(8);
    }

    public void C(Runnable runnable) {
        if (runnable == null) {
            this.I = null;
        } else if (TextUtils.isEmpty(DeviceIdManager.a.g(this.n, this.m))) {
            this.I = runnable;
        } else {
            runnable.run();
        }
    }

    public void D() {
        B();
        setBuffViewColor(this.k);
    }

    public void E(String str, String str2) throws Resources.NotFoundException {
        gp4.d("WatchView", this.i + "_deviceMac:" + d7b.a(str) + " setDeviceModel: " + str2);
        this.m = str2;
        this.n = str;
        this.E = gjd.c(str2);
        this.r = AudioStats.AUDIO_AMPLITUDE_NONE;
        if (this.q) {
            int iD = oth.d(getContext());
            double dimension = getResources().getDimension(R$dimen.pair_settings_background_hei);
            double dA = (dimension / oth.a(getContext(), 620.0f)) * iD;
            if (dA < dimension) {
                this.r = dA / dimension;
            }
        }
        F(this.j, getResources().getDimension(R$dimen.pair_settings_background_wid), getResources().getDimension(R$dimen.pair_settings_background_hei), this.r);
        this.x = this.j.getLayoutParams().width;
        this.y = this.j.getLayoutParams().height;
        r(false);
        I();
    }

    public final void F(View view, double d, double d2, double d3) {
        if (d == AudioStats.AUDIO_AMPLITUDE_NONE || d2 == AudioStats.AUDIO_AMPLITUDE_NONE) {
            view.setVisibility(8);
            return;
        }
        view.setVisibility(0);
        if (d3 != AudioStats.AUDIO_AMPLITUDE_NONE) {
            if (view == this.j) {
                d2 = Math.floor(d2 * d3);
                d = Math.floor(d * d3);
            } else {
                d2 = Math.ceil(d2 * d3);
                d = Math.ceil(d * d3);
            }
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) d;
        layoutParams.height = (int) d2;
    }

    public final void G() {
        setFaceViewVisibility(8);
        this.l.setVisibility(0);
    }

    public void H() {
        gp4.d("WatchView", this.i + "_startPoll isPlaying " + this.v);
        if (this.v) {
            return;
        }
        c7e c7eVarPoll = this.L.poll();
        this.u = c7eVarPoll;
        if (c7eVarPoll != null) {
            A(c7eVarPoll);
            return;
        }
        gp4.b("WatchView", this.i + "_startPoll poll is null");
    }

    public void I() {
        J(true);
    }

    public void J(boolean z) {
        Runnable runnable;
        Context context = getContext();
        if ((context instanceof Activity) && ((Activity) context).isDestroyed()) {
            gp4.b("WatchView", this.i + "_activity isDestroyed");
            return;
        }
        String strG = DeviceIdManager.a.g(this.n, this.m);
        gp4.a("WatchView", this.m + " updateId setBlackFace:" + z + " " + strG);
        OobeAbility.b bVar = this.E;
        if (bVar == null) {
            gp4.b("WatchView", this.i + "_updateId ability is null");
            return;
        }
        bVar.O5(this, strG, z);
        if (!TextUtils.isEmpty(strG) || (runnable = this.I) == null) {
            return;
        }
        runnable.run();
    }

    public void K() throws IllegalStateException {
        gp4.d("WatchView", this.i + "_videoDestroy " + this.u);
        Surface surface = this.s;
        if (surface != null) {
            surface.release();
        }
        MediaPlayer mediaPlayer = this.t;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            this.t.reset();
            this.t.release();
            this.t = null;
        }
        Queue<c7e> queue = this.L;
        if (queue != null) {
            queue.clear();
        }
        this.u = null;
        this.v = false;
    }

    public void L(float f, float f2) {
        ViewGroup.LayoutParams layoutParams = getShellView().getLayoutParams();
        float f3 = f != 0.0f ? f / layoutParams.width : f2 / layoutParams.height;
        layoutParams.width = (int) Math.floor(layoutParams.width * f3);
        layoutParams.height = (int) Math.floor(layoutParams.height * f3);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) getFaceView().getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) Math.ceil(((ViewGroup.MarginLayoutParams) layoutParams2).width * f3);
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) Math.ceil(((ViewGroup.MarginLayoutParams) layoutParams2).height * f3);
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) Math.ceil(((ViewGroup.MarginLayoutParams) layoutParams2).topMargin * f3);
        ViewGroup.LayoutParams layoutParams3 = this.l.getLayoutParams();
        layoutParams3.width = (int) Math.ceil(layoutParams3.width * f3);
        layoutParams3.height = (int) Math.ceil(layoutParams3.height * f3);
        requestLayout();
    }

    public void M(float f, long j) {
        this.H = f;
        final ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
        final ViewGroup.LayoutParams layoutParams2 = getShellView().getLayoutParams();
        final ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) getFaceView().getLayoutParams();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, f);
        this.w = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(j);
        this.w.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.z3p
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.i.x(layoutParams2, layoutParams3, layoutParams, valueAnimator);
            }
        });
        this.w.start();
    }

    public String getDeviceMac() {
        return this.n;
    }

    public String getDeviceModel() {
        return this.m;
    }

    public ImageView getFaceView() {
        return this.k;
    }

    public ImageView getShellView() {
        return this.j;
    }

    public float getShellViewInitHeight() {
        return this.y;
    }

    public float getShellViewInitWidth() {
        return this.x;
    }

    public final void n(View view) {
        view.setClipToOutline(true);
        view.setOutlineProvider(new a());
    }

    public final float o(int i) {
        float fA = oth.a(getContext(), this.F.getFaceRadius());
        double d = this.r;
        if (d != AudioStats.AUDIO_AMPLITUDE_NONE) {
            fA = (float) Math.ceil(fA * d);
        }
        float f = this.z;
        return (f <= 0.0f || i <= 0) ? fA : (fA * i) / f;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        J(false);
    }

    public final boolean p() {
        Params params = this.F;
        return params != null && params.getFaceWidth() > 0.0f && this.F.getFaceRadius() > 0.0f;
    }

    public final void q(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.WatchView);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.WatchView_wv_face_res, 0);
            this.q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.WatchView_wv_autosize, this.q);
            typedArrayObtainStyledAttributes.recycle();
            LayoutInflater.from(context).inflate(R$layout.view_watchview, (ViewGroup) this, true);
            this.l = (FrameLayout) findViewById(R$id.video_layout);
            this.k = (ImageView) findViewById(R$id.set_hand_img_band2);
            this.j = (ImageView) findViewById(R$id.iv_oobe_watch_bg);
            ml0.v(this.k, false);
            ml0.v(this.j, false);
            if (resourceId != 0) {
                getFaceView().setImageResource(resourceId);
            }
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }

    public void r(boolean z) throws Resources.NotFoundException {
        this.F = this.E.X2();
        gp4.d("WatchView", this.i + "_face size:" + this.F);
        double dA = (double) ((float) oth.a(getContext(), this.F.getFaceWidth()));
        double dA2 = (double) ((float) oth.a(getContext(), this.F.getFaceHeight()));
        F(this.l, dA, dA2, this.r);
        this.C = this.l.getLayoutParams().width;
        this.D = this.l.getLayoutParams().height;
        F(this.k, dA, dA2, this.r);
        this.z = this.k.getLayoutParams().width;
        this.A = this.k.getLayoutParams().height;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.k.getLayoutParams();
        if (DeviceUtilsKt.i(this.E).F7()) {
            int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.dip_64);
            double d = this.r;
            if (d != AudioStats.AUDIO_AMPLITUDE_NONE) {
                dimensionPixelSize = (int) Math.ceil(dimensionPixelSize * d);
            }
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = dimensionPixelSize;
            layoutParams.verticalBias = 0.0f;
        } else {
            layoutParams.verticalBias = 0.5f;
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
        }
        this.B = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        if (p()) {
            n(this.k);
        } else {
            this.k.setClipToOutline(false);
        }
        if (z) {
            requestLayout();
        }
        float f = this.H;
        if (f != 1.0f) {
            M(f, 0L);
        }
    }

    public final void s() {
        setFaceViewVisibility(8);
        gp4.a("WatchView", this.i + "_sdkVersion:" + Build.VERSION.SDK_INT);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        double dA = (double) oth.a(getContext(), this.E.X2().getFaceWidth());
        double d = this.r;
        if (d != AudioStats.AUDIO_AMPLITUDE_NONE) {
            dA = Math.ceil(dA * d);
        }
        TextureView textureView = new TextureView(getContext());
        if (p()) {
            n(textureView);
        } else {
            textureView.setOutlineProvider(new b(dA));
            if (DeviceUtilsKt.i(this.E).M7()) {
                textureView.setClipToOutline(true);
            }
        }
        textureView.setSurfaceTextureListener(new c());
        this.l.removeAllViews();
        this.l.addView(textureView);
        ImageView imageView = new ImageView(getContext());
        this.o = imageView;
        imageView.setVisibility(8);
        this.o.setLayoutParams(layoutParams);
        setBuffViewColor(this.o);
        if (p()) {
            n(this.o);
        }
        ml0.v(this.o, false);
        this.l.addView(this.o);
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.t = mediaPlayer;
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.oplus.aiunit.vision.v3p
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) throws IllegalStateException {
                this.i.t(mediaPlayer2);
            }
        });
        this.t.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.oplus.aiunit.vision.w3p
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer2, int i, int i2) {
                return this.i.v(mediaPlayer2, i, i2);
            }
        });
        this.t.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.oplus.aiunit.vision.x3p
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                this.i.w(mediaPlayer2);
            }
        });
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        this.p = onCompletionListener;
    }

    public void setOrtherTag(String str) {
        this.i = str;
    }

    public final /* synthetic */ void t(MediaPlayer mediaPlayer) throws IllegalStateException {
        gp4.d("WatchView", this.i + "_ onPrepared ");
        MediaPlayer mediaPlayer2 = this.t;
        if (mediaPlayer2 != null) {
            mediaPlayer2.start();
            return;
        }
        gp4.e("WatchView", this.i + "_ onPrepared mMediaPlayer is null");
    }

    public final /* synthetic */ void u() {
        this.o.setTag(Boolean.TRUE);
        this.o.setVisibility(8);
    }

    public final /* synthetic */ boolean v(MediaPlayer mediaPlayer, int i, int i2) {
        ImageView imageView;
        gp4.a("WatchView", this.i + "_info" + i);
        if (i != 3 || (imageView = this.o) == null || imageView.getVisibility() != 0) {
            return false;
        }
        this.o.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.y3p
            @Override // java.lang.Runnable
            public final void run() {
                this.i.u();
            }
        }, 50L);
        return false;
    }

    public final /* synthetic */ void w(MediaPlayer mediaPlayer) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        gp4.a("WatchView", this.i + "_onCompletion");
        if (this.u != null) {
            if (this.L.peek() != null) {
                c7e c7eVarPoll = this.L.poll();
                if (c7eVarPoll != null) {
                    A(c7eVarPoll);
                    return;
                }
            } else if (this.u.b()) {
                A(this.u);
                return;
            }
        }
        this.v = false;
        MediaPlayer.OnCompletionListener onCompletionListener = this.p;
        if (onCompletionListener != null) {
            onCompletionListener.onCompletion(mediaPlayer);
        }
    }

    public final /* synthetic */ void x(ViewGroup.LayoutParams layoutParams, ConstraintLayout.LayoutParams layoutParams2, ViewGroup.LayoutParams layoutParams3, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        layoutParams.width = (int) Math.floor(this.x * fFloatValue);
        layoutParams.height = (int) Math.floor(this.y * fFloatValue);
        getShellView().setLayoutParams(layoutParams);
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) Math.ceil(this.z * fFloatValue);
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) Math.ceil(this.A * fFloatValue);
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) Math.ceil(this.B * fFloatValue);
        getFaceView().setLayoutParams(layoutParams2);
        layoutParams3.width = (int) Math.ceil(this.C * fFloatValue);
        layoutParams3.height = (int) Math.ceil(this.D * fFloatValue);
        this.l.setLayoutParams(layoutParams3);
    }

    public void y(c7e c7eVar) {
        gp4.a("WatchView", this.i + "_offerVideo " + c7eVar);
        this.L.offer(c7eVar);
    }

    public void z(int i, boolean z) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        gp4.a("WatchView", this.i + "_ playVideo() called with: res = [" + i + "]");
        G();
        MediaPlayer mediaPlayer = getMediaPlayer();
        ImageView imageView = this.o;
        if (imageView != null) {
            Object tag = imageView.getTag();
            gp4.d("WatchView", this.i + "_playVideo: " + tag);
            if (tag == null || ((tag instanceof Boolean) && !((Boolean) tag).booleanValue())) {
                gp4.d("WatchView", this.i + "_playVideo: show");
                this.o.setVisibility(0);
            }
        }
        try {
            mediaPlayer.reset();
            Uri uri = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + i);
            this.t.setLooping(z);
            this.t.setDataSource(getContext(), uri);
            this.t.prepareAsync();
        } catch (Exception e) {
            this.v = false;
            gp4.b("WatchView", this.i + "_ set source error " + e.getMessage());
        }
    }

    public WatchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WatchView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = "";
        this.q = true;
        this.G = 1.0f;
        this.H = 1.0f;
        this.I = null;
        this.L = new LinkedList();
        q(context, attributeSet);
    }
}
