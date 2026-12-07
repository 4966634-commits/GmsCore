package com.heytap.health.watch.watchface.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeVideoBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.wearable.support.watchface.ai.AiGLSurfaceViewRendererView;
import com.oplus.aiunit.vision.gz;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.zuo;
import java.io.IOException;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class WatchFaceView extends FrameLayout {
    public final Context i;
    public final ImageView j;
    public final RoundedImageView k;
    public final ViewStub l;
    public AiGLSurfaceViewRendererView m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public float r;

    public class a extends ViewOutlineProvider {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.a);
            hnp.a("WatchFaceView", "setRoundRect radius " + this.a);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (WatchFaceView.this.q) {
                outline.setOval(0, 0, view.getWidth(), view.getHeight());
            } else {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), WatchFaceView.this.p);
            }
        }
    }

    public WatchFaceView(Context context) {
        this(context, null);
    }

    public static float j(Proto.DeviceInfo deviceInfo) {
        return tkp.b(deviceInfo.getModel()).T5();
    }

    private void setImageViewSize(Proto.DeviceInfo deviceInfo) {
        ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
        float f = this.o;
        float f2 = this.r;
        layoutParams.height = (int) (f * f2);
        layoutParams.width = (int) (this.n * f2);
        this.k.setLayoutParams(layoutParams);
        this.k.setImageResource(R$color.watch_face_base_black);
    }

    private void setVideoViewSize(int i) {
        ViewGroup.LayoutParams layoutParams = this.m.getLayoutParams();
        float f = this.o;
        float f2 = this.r;
        layoutParams.height = (int) (f * f2);
        layoutParams.width = (int) (this.n * f2);
        this.m.setLayoutParams(layoutParams);
        if (this.q) {
            this.m.setOutlineProvider(new a(i));
            this.m.setClipToOutline(true);
        }
    }

    public WindowVisibilityImageView c() {
        WindowVisibilityImageView windowVisibilityImageView = new WindowVisibilityImageView(this.i);
        windowVisibilityImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.k.getLayoutParams();
        windowVisibilityImageView.setLayoutParams(new FrameLayout.LayoutParams(layoutParams.width, layoutParams.height, 17));
        windowVisibilityImageView.setOutlineProvider(new b());
        windowVisibilityImageView.setClipToOutline(true);
        FrameLayout frameLayout = (FrameLayout) findViewById(R$id.fl_watch_face);
        frameLayout.addView(windowVisibilityImageView, frameLayout.indexOfChild(this.j));
        return windowVisibilityImageView;
    }

    public final void d(Proto.DeviceInfo deviceInfo) {
        int screenWidth = deviceInfo.getScreenWidth();
        int screenHeight = deviceInfo.getScreenHeight();
        this.n = h(screenWidth / 3.0f);
        this.o = h(screenHeight / 3.0f);
        this.p = h(deviceInfo.getScreenRadius() / 3.0f);
        Proto.ScreenType screenType = deviceInfo.getScreenType();
        this.q = screenType == Proto.ScreenType.SCREEN_TYPE_OVAL;
        this.r = j(deviceInfo);
        if (this.q) {
            this.p = this.n / 2;
            this.k.setOval(true);
            this.k.setCornerRadius(this.p);
        } else if (screenType == Proto.ScreenType.SCREEN_TYPE_SQUARE) {
            this.k.setOval(false);
            e(deviceInfo);
        }
        setImageViewSize(deviceInfo);
    }

    public final void e(Proto.DeviceInfo deviceInfo) {
        if (((Boolean) ur5.e(deviceInfo.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.yzo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((DeviceModel) obj).i8());
            }
        })).booleanValue()) {
            int iRound = Math.round(((this.n * this.r) * deviceInfo.getScreenRadius()) / Math.max(deviceInfo.getScreenWidth(), 1));
            this.p = iRound;
            this.k.setCornerRadius(iRound);
        }
    }

    public void f(Proto.DeviceInfo deviceInfo) {
        zuo zuoVar = zuo.a;
        zuoVar.a(this, deviceInfo);
        zuoVar.a(this.j, deviceInfo);
        zuoVar.a(findViewById(R$id.fl_watch_face), deviceInfo);
    }

    public void g(Proto.DeviceInfo deviceInfo, Bitmap bitmap, Bitmap bitmap2) {
        if (deviceInfo == null) {
            if (bitmap2 != null) {
                setWatchFaceImage(bitmap2);
                return;
            }
            return;
        }
        d(deviceInfo);
        f(deviceInfo);
        if (bitmap != null) {
            this.j.setImageBitmap(bitmap);
        } else {
            this.j.setImageResource(i(deviceInfo));
        }
        if (bitmap2 != null) {
            this.k.setImageBitmap(bitmap2);
        }
    }

    public ImageView getIvWatchFaceImage() {
        return this.k;
    }

    public int getLayout() {
        return R$layout.watch_face_view_general_watch_face;
    }

    public final int h(float f) {
        return ((int) Math.ceil((f * this.i.getResources().getDisplayMetrics().density) + 0.5f)) + 2;
    }

    public final int i(Proto.DeviceInfo deviceInfo) {
        String model = deviceInfo.getModel();
        return tkp.b(model).b4(deviceInfo.getScreenType());
    }

    public void k(OutfitAlternativeVideoBean outfitAlternativeVideoBean) {
        gz renderer = this.m.getRenderer();
        if (renderer != null) {
            renderer.A(0);
            renderer.C(outfitAlternativeVideoBean.mainColor);
            renderer.D(outfitAlternativeVideoBean.secondColor);
            renderer.E(outfitAlternativeVideoBean.forceWhite ? Color.parseColor("#FFFFFF") : outfitAlternativeVideoBean.thirdColor);
        }
    }

    public void l() {
        if (this.m == null) {
            AiGLSurfaceViewRendererView aiGLSurfaceViewRendererView = (AiGLSurfaceViewRendererView) this.l.inflate();
            this.m = aiGLSurfaceViewRendererView;
            aiGLSurfaceViewRendererView.setZOrderMediaOverlay(false);
            setVideoViewSize(this.p);
        }
    }

    public void m() throws IllegalStateException {
        AiGLSurfaceViewRendererView aiGLSurfaceViewRendererView = this.m;
        if (aiGLSurfaceViewRendererView != null) {
            aiGLSurfaceViewRendererView.p();
        }
    }

    public void n(OutfitAlternativeVideoBean outfitAlternativeVideoBean, String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        l();
        k(outfitAlternativeVideoBean);
        if (!this.m.h(String.format(Locale.getDefault(), "shader/ai/videoDisplay%d.frag", Integer.valueOf(outfitAlternativeVideoBean.aiShaderType)))) {
            if (!this.m.h(String.format(Locale.getDefault(), "shader/ai/videoDisplay%d.frag", 0))) {
                hnp.b("WatchFaceView", "[playVideo] --> ai video init error");
            }
        }
        this.m.setVideoURI(Uri.parse(str));
        this.m.r(true);
    }

    public void o() {
        setWatchFaceInfo(Proto.DeviceInfo.newBuilder().setScreenType(Proto.ScreenType.SCREEN_TYPE_SQUARE).setScreenWidth(402).setScreenHeight(476).build());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() throws IllegalStateException {
        super.onDetachedFromWindow();
        AiGLSurfaceViewRendererView aiGLSurfaceViewRendererView = this.m;
        if (aiGLSurfaceViewRendererView != null) {
            aiGLSurfaceViewRendererView.u();
        }
    }

    public void p(Context context, Proto.DeviceInfo deviceInfo) {
        u51 u51VarJ = onp.l().j(deviceInfo);
        String strB = (u51VarJ == null || u51VarJ.o() == null) ? "" : u51VarJ.o().b();
        int i = i(deviceInfo);
        hnp.a("WatchFaceView", "watchIdFilePath " + strB);
        if8.b(context, strB, i, this.j);
    }

    public void setWatchFaceDrawable(Drawable drawable) {
        this.k.setImageDrawable(drawable);
    }

    public void setWatchFaceFrameBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            this.j.setImageBitmap(bitmap);
        }
    }

    public void setWatchFaceImage(Bitmap bitmap) {
        this.k.setImageBitmap(bitmap);
    }

    public void setWatchFaceInfo(Proto.DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            deviceInfo = rc8.a.c();
        }
        if (deviceInfo == null) {
            return;
        }
        d(deviceInfo);
        p(this.i, deviceInfo);
    }

    public WatchFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WatchFaceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = null;
        this.n = 402;
        this.o = 476;
        this.q = false;
        this.r = 1.0f;
        View.inflate(context, getLayout(), this);
        this.i = context;
        this.j = (ImageView) findViewById(R$id.iv_watch_face_background);
        this.k = (RoundedImageView) findViewById(R$id.iv_watch_face_content);
        this.l = (ViewStub) findViewById(R$id.vb_ai_video);
    }
}
