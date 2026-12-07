package com.heytap.health.band.utils.photo;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.band.widget.ucrop.MinCropView;
import com.heytap.health.band.widget.ucrop.MinOverlayView;
import com.heytap.health.band.widget.ucrop.MineCropImageView;
import com.heytap.health.base.base.BaseActivity;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ac0;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.ed7;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jz1;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.sv0;
import com.oplus.aiunit.vision.wdd;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.view.TransformImageView;

/* loaded from: classes8.dex */
public class CropActivity extends BaseActivity implements View.OnClickListener {
    public static final Bitmap.CompressFormat s = Bitmap.CompressFormat.JPEG;
    public static String t = "crop_height";
    public MinCropView i;
    public COUIButton j;
    public COUIButton k;
    public int l;
    public int m;
    public MineCropImageView n;
    public MinOverlayView o;
    public Bitmap.CompressFormat p = s;
    public int q = 90;
    public TransformImageView.TransformImageListener r = new a();

    public class a implements TransformImageView.TransformImageListener {
        public a() {
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.TransformImageListener
        public void onLoadComplete() {
            CropActivity.this.i.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.TransformImageListener
        public void onLoadFailure(@NonNull Exception exc) {
            CropActivity.this.finish();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.TransformImageListener
        public void onRotate(float f) {
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.TransformImageListener
        public void onScale(float f) {
        }
    }

    public class b implements BitmapCropCallback {
        public b() {
        }

        @Override // com.yalantis.ucrop.callback.BitmapCropCallback
        public void onBitmapCropped(@NonNull Uri uri, int i, int i2, int i3, int i4) {
            CropActivity.this.wa(uri);
        }

        @Override // com.yalantis.ucrop.callback.BitmapCropCallback
        public void onCropFailure(@NonNull Throwable th) {
            CropActivity.this.ya(th);
            CropActivity.this.finish();
        }
    }

    public class c implements a04<Uri> {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Uri uri) {
            if (uri != null) {
                CropActivity.this.za(uri);
            } else {
                CropActivity.this.ya(new Throwable(ed7.c(R$string.band_make_bmpfail)));
            }
        }
    }

    public class d implements odd<Uri> {
        public final /* synthetic */ Uri a;

        public d(Uri uri) {
            this.a = uri;
        }

        @Override // com.oplus.aiunit.vision.odd
        public void a(add<Uri> addVar) {
            try {
                addVar.onNext(jz1.m(this.a, CropActivity.this));
            } catch (Exception unused) {
                addVar.onNext(null);
            }
        }
    }

    private void ra() {
        float f = this.m;
        float f2 = this.l;
        this.n.setRotateEnabled(false);
        if (f > 0.0f && f2 > 0.0f) {
            this.n.setTargetAspectRatio(f / f2);
        }
        int i = this.m;
        int i2 = this.l;
        if (i > 0 && i2 > 0) {
            this.n.setMinResultImageSizeX(i);
            this.n.setMinResultImageSizeY(i2);
        }
        int i3 = this.m;
        int i4 = this.l;
        if (i3 <= 0 || i4 <= 0) {
            return;
        }
        this.n.setMaxResultImageSizeX(i3);
        this.n.setMaxResultImageSizeY(i4);
    }

    public static Intent ta(Context context, Uri uri, Uri uri2, int i, int i2) {
        Intent intent = new Intent(context, (Class<?>) CropActivity.class);
        intent.putExtra("img_path", uri);
        intent.putExtra("img_outuri", uri2);
        intent.putExtra("crop_width", i);
        intent.putExtra(t, i2);
        return intent;
    }

    private void ua() {
        MinCropView minCropView = (MinCropView) findViewById(R$id.ziv_photo);
        this.i = minCropView;
        this.n = minCropView.getCropImageView();
        MinOverlayView overlayView = this.i.getOverlayView();
        this.o = overlayView;
        overlayView.setCropGridColumnCount(0);
        this.o.setCropGridRowCount(0);
        this.n.setTransformImageListener(this.r);
    }

    public final void Aa(boolean z) {
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.iv_back) {
            finish();
        } else if (id == R$id.iv_submit) {
            sa();
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.band_photo_crop);
        va();
        xa(getIntent());
    }

    public void sa() {
        Aa(true);
        this.n.cropAndSaveImage(this.p, this.q, new b());
    }

    public void va() {
        this.j = (COUIButton) findViewById(R$id.iv_back);
        this.k = (COUIButton) findViewById(R$id.iv_submit);
        this.j.setOnClickListener(this);
        this.k.setOnClickListener(this);
        ua();
    }

    public final void wa(Uri uri) {
        ((wdd) ocd.q(new d(uri)).D0(mqh.d()).h0(oc0.b()).P0(sv0.b(ac0.j(this, Lifecycle.Event.ON_DESTROY)))).d(new c());
    }

    public final void xa(@NonNull Intent intent) {
        this.m = intent.getIntExtra("crop_width", 0);
        this.l = intent.getIntExtra(t, 0);
        ra();
        try {
            Uri uri = (Uri) intent.getParcelableExtra("img_outuri");
            Uri uri2 = (Uri) intent.getParcelableExtra("img_path");
            if (uri2 == null || uri == null) {
                ya(new NullPointerException("需要定义输入输出流"));
                finish();
            } else {
                try {
                    this.n.setImageUri(uri2, uri);
                } catch (Exception e) {
                    ya(e);
                    finish();
                }
            }
        } catch (Exception unused) {
        }
    }

    public void ya(Throwable th) {
        Aa(false);
        iin.e(th.getMessage());
        finish();
    }

    public final void za(Uri uri) {
        Aa(false);
        Intent intent = new Intent();
        intent.putExtra("band_face_bmp", uri);
        setResult(-1, intent);
        finish();
    }
}
