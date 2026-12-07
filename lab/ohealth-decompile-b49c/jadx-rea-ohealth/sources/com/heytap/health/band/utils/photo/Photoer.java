package com.heytap.health.band.utils.photo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.heytap.health.base.base.BaseActivity;
import com.oplus.aiunit.vision.bwa;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.inp;
import com.oplus.aiunit.vision.jz1;
import com.oplus.aiunit.vision.sie;
import com.oplus.aiunit.vision.tie;
import com.oplus.aiunit.vision.u1;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class Photoer {
    public tie a;
    public sie b = new sie();
    public int c;
    public int d;
    public Uri e;
    public Uri f;
    public d g;
    public String h;

    public static class Bmp implements Serializable {
        public Bitmap bitmap;
        public Uri bmpFileUri;
        public Uri showUri;

        public Bmp(Uri uri, Bitmap bitmap, Uri uri2) {
            this.bitmap = bitmap;
            this.bmpFileUri = uri;
            this.showUri = uri2;
        }
    }

    public class a implements Runnable {
        public final /* synthetic */ Activity i;
        public final /* synthetic */ Uri j;

        /* renamed from: com.heytap.health.band.utils.photo.Photoer$a$a, reason: collision with other inner class name */
        public class RunnableC0317a implements Runnable {
            public final /* synthetic */ Bitmap i;

            public RunnableC0317a(Bitmap bitmap) {
                this.i = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                Photoer.this.g.a(this.i != null ? 1 : 2, 1, this.i);
            }
        }

        public a(Activity activity, Uri uri) {
            this.i = activity;
            this.j = uri;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.i != null) {
                this.i.runOnUiThread(new RunnableC0317a(jz1.e(this.j, Photoer.this.b != null ? Photoer.this.b : new sie(), this.i)));
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Activity i;
        public final /* synthetic */ Uri j;

        public class a implements Runnable {
            public final /* synthetic */ String i;

            public a(String str) {
                this.i = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                Photoer.this.g.a(this.i != null ? 1 : 2, 2, this.i);
            }
        }

        public b(Activity activity, Uri uri) {
            this.i = activity;
            this.j = uri;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.i != null) {
                this.i.runOnUiThread(new a(jz1.b(this.j, Photoer.this.b != null ? Photoer.this.b : new sie(), this.i)));
            }
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ Activity i;
        public final /* synthetic */ Uri j;
        public final /* synthetic */ Intent k;

        public class a implements Runnable {
            public final /* synthetic */ int i;
            public final /* synthetic */ Uri j;
            public final /* synthetic */ Bitmap k;

            public a(int i, Uri uri, Bitmap bitmap) {
                this.i = i;
                this.j = uri;
                this.k = bitmap;
            }

            @Override // java.lang.Runnable
            public void run() {
                Photoer.this.g.a(this.i, 3, new Bmp(this.j, this.k, c.this.j));
            }
        }

        public c(Activity activity, Uri uri, Intent intent) {
            this.i = activity;
            this.j = uri;
            this.k = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.i != null) {
                Bitmap bitmapE = jz1.e(this.j, Photoer.this.b != null ? Photoer.this.b : new sie(), this.i);
                if (bitmapE != null) {
                    f2b.o("photoer", "img size ; w = " + bitmapE.getWidth() + ";y = " + bitmapE.getHeight());
                } else {
                    f2b.g("photoer", "img is null");
                }
                Uri uri = (Uri) this.k.getParcelableExtra("band_face_bmp");
                this.i.runOnUiThread(new a(uri != null ? 1 : 2, uri, bitmapE));
            }
        }
    }

    public interface d {
        void a(int i, int i2, Object obj);
    }

    public final Uri c(Context context, File file) {
        return FileProvider.getUriForFile(context, context.getApplicationContext().getPackageName() + ".provider", file);
    }

    public final Uri d(File file) {
        return Uri.fromFile(file);
    }

    public boolean e(Activity activity, int i, int i2, Intent intent) {
        d dVar = this.g;
        if (dVar == null) {
            return false;
        }
        if (i2 == 0 && (10045 == i || 10046 == i || 10047 == i)) {
            dVar.a(0, this.d, null);
            return true;
        }
        if (i2 == -1) {
            if (10045 == i) {
                try {
                    tie tieVar = this.a;
                    ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("photo_select_list");
                    if (!bwa.a(stringArrayListExtra)) {
                        this.e = Uri.parse(stringArrayListExtra.get(0));
                    }
                    tie tieVar2 = this.a;
                    if (tieVar2 == null || !tieVar2.c()) {
                        f(activity, intent);
                    } else {
                        o(activity, this.e, tieVar, 10047);
                    }
                } catch (Exception e) {
                    f2b.h("Photoer", e.getMessage(), e);
                }
                dxg.f("1001316");
            } else {
                if (10046 == i) {
                    tie tieVar3 = this.a;
                    Uri uri = this.e;
                    if (uri == null || tieVar3 == null || !tieVar3.c() || tieVar3.a() <= 0 || tieVar3.b() <= 0) {
                        f(activity, intent);
                    } else {
                        o(activity, uri, tieVar3, 10047);
                    }
                    return true;
                }
                if (i == 10047) {
                    f(activity, intent);
                    return true;
                }
            }
        }
        return false;
    }

    public final void f(Activity activity, Intent intent) {
        d dVar = this.g;
        if (dVar == null) {
            return;
        }
        Uri uri = this.f;
        if (uri == null) {
            uri = this.e;
        }
        int i = this.d;
        if (i == 0) {
            dVar.a(1, i, uri);
            return;
        }
        if (i == 1) {
            new Thread(new a(activity, uri)).start();
        } else if (i == 2) {
            new Thread(new b(activity, uri)).start();
        } else if (i == 3) {
            new Thread(new c(activity, uri, intent)).start();
        }
    }

    public void g(BaseActivity baseActivity) {
        this.e = null;
        this.f = null;
        int i = this.c;
        if (i == 0) {
            m(baseActivity, this.a, 10045);
        } else if (i == 1) {
            n(baseActivity, this.a, 10046);
        }
    }

    public Photoer h(String str) {
        this.h = str;
        return this;
    }

    public Photoer i(d dVar) {
        this.g = dVar;
        return this;
    }

    public Photoer j(tie tieVar) {
        this.a = tieVar;
        return this;
    }

    public Photoer k(int i) {
        this.d = i;
        return this;
    }

    public Photoer l(int i) {
        this.c = i;
        return this;
    }

    public final boolean m(Activity activity, tie tieVar, int i) {
        this.a = tieVar;
        u1.c().a("/photo/AlbumWatchFaceSelectActivity").withInt("photo_max_size", 1).navigation(activity, i);
        return true;
    }

    public final void n(BaseActivity baseActivity, tie tieVar, int i) {
        inp.a("DialAlbumActivity", "startCameraForResult reqCode " + i + " param " + tieVar);
        try {
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            this.e = c(baseActivity, jz1.h(jz1.k(this.h)));
            intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
            intent.putExtra("android.intent.extras.CAMERA_FACING", 0);
            intent.putExtra("output", this.e);
            intent.addFlags(1);
            baseActivity.startActivityForResult(intent, i);
        } catch (Exception unused) {
        }
    }

    public void o(Activity activity, Uri uri, tie tieVar, int i) {
        Uri uriD = d(jz1.h(jz1.k(this.h)));
        this.f = uriD;
        activity.startActivityForResult(CropActivity.ta(activity, uri, uriD, tieVar.a(), tieVar.b()), i);
    }
}
