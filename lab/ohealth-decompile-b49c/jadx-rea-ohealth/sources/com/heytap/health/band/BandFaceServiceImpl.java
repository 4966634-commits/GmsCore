package com.heytap.health.band;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.band.BandFaceServiceImpl;
import com.heytap.health.band.bean.DialOnlineBean;
import com.heytap.health.bandface.data.BandFace$watchface;
import com.heytap.health.device.tab.watchface.IBandFaceService;
import com.heytap.health.device.tab.watchface.a;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.cto;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.e86;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.m21;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.n11;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.u11;
import com.oplus.aiunit.vision.utn;
import com.oplus.aiunit.vision.v11;
import com.oplus.aiunit.vision.v6b;
import com.oplus.aiunit.vision.vji;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

@Route(path = "/band/bandface/BandfaceServiceImpl")
/* loaded from: classes8.dex */
public class BandFaceServiceImpl implements IBandFaceService {
    public static final String l = jf8.a().getFilesDir() + "/band/a/%s/album.png";
    public static final String m = jf8.a().getFilesDir() + "/band/%s.png";
    public static final String n = jf8.a().getFilesDir() + "/band/c/%s/clock.png";
    public List<com.heytap.health.device.tab.watchface.a> i = new ArrayList();
    public final HashMap<String, String> j = new HashMap<>();
    public final n11 k = new a();

    public class a extends n11 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void a(String str, List<cto> list) {
            f2b.o("BandFaceServiceImpl", "[getFaceCacheList] mac = " + d7b.a(str));
            BandFaceServiceImpl.this.s4(str, list);
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void b(String str, List<cto> list) {
            f2b.o("BandFaceServiceImpl", "[addFaceComplete] -->  mac = " + d7b.a(str));
            BandFaceServiceImpl.this.s4(str, list);
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void d(String str, List<cto> list, int i) {
            f2b.o("BandFaceServiceImpl", "[getFaceSuccess] mac = " + d7b.a(str));
            BandFaceServiceImpl.this.s4(str, list);
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void e(String str, List<cto> list) {
            f2b.o("BandFaceServiceImpl", "[syncFaceComplete] mac = " + d7b.a(str));
            BandFaceServiceImpl.this.s4(str, list);
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void f(String str, int i, int i2) {
            f2b.v("BandFaceServiceImpl", "[bandFaceFail] mac = " + d7b.a(str) + ",mode = " + i);
        }

        @Override // com.oplus.aiunit.vision.n11, com.oplus.aiunit.vision.r11
        public void g(String str, List<cto> list) {
            f2b.o("BandFaceServiceImpl", "[syncCurrentSuccess] mac = " + d7b.a(str));
            BandFaceServiceImpl.this.s4(str, list);
        }
    }

    public class b extends vji<Bitmap> {
        public final /* synthetic */ cto l;
        public final /* synthetic */ Context m;
        public final /* synthetic */ String n;
        public final /* synthetic */ String o;
        public final /* synthetic */ String p;
        public final /* synthetic */ add q;

        public b(cto ctoVar, Context context, String str, String str2, String str3, add addVar) {
            this.l = ctoVar;
            this.m = context;
            this.n = str;
            this.o = str2;
            this.p = str3;
            this.q = addVar;
        }

        @Override // com.oplus.aiunit.vision.ff1, com.oplus.aiunit.vision.ikm
        public void h(@Nullable Drawable drawable) throws Throwable {
            super.h(drawable);
            DialOnlineBean dialOnlineBean = new DialOnlineBean();
            String str = String.format(BandFaceServiceImpl.l, v6b.a(this.n));
            File file = new File(str);
            if (!file.exists()) {
                BandFaceServiceImpl.t4(BandFaceServiceImpl.n4(R$drawable.band_face_album_default_preview), str);
            }
            dialOnlineBean.previewImg = file.getAbsolutePath();
            dialOnlineBean.hasChoosed = this.l.r();
            dialOnlineBean.dialKey = this.p;
            this.q.onNext(dialOnlineBean);
        }

        @Override // com.oplus.aiunit.vision.ikm
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void f(@NonNull Bitmap bitmap, @Nullable utn<? super Bitmap> utnVar) throws Throwable {
            Bitmap bitmapR4 = BandFaceServiceImpl.r4(bitmap, BandFaceServiceImpl.this.m4(this.l, this.m));
            if (bitmapR4 == null) {
                h(null);
                return;
            }
            String str = String.format(BandFaceServiceImpl.m, v6b.a(this.n) + this.o);
            BandFaceServiceImpl.t4(bitmapR4, str);
            DialOnlineBean dialOnlineBean = new DialOnlineBean();
            dialOnlineBean.previewImg = str;
            dialOnlineBean.hasChoosed = this.l.r();
            dialOnlineBean.dialKey = this.p;
            this.q.onNext(dialOnlineBean);
        }
    }

    public static /* synthetic */ void R(cto ctoVar, String str, add addVar, int i, DialOnlineBean dialOnlineBean, String str2) {
        if (i != 0) {
            addVar.onError(new Throwable("load exception."));
            return;
        }
        DialOnlineBean dialOnlineBean2 = new DialOnlineBean();
        dialOnlineBean2.hasChoosed = ctoVar.r();
        dialOnlineBean2.previewImg = dialOnlineBean.getPreviewImg();
        dialOnlineBean2.dialKey = str;
        addVar.onNext(dialOnlineBean2);
    }

    public static /* synthetic */ List f4(Object[] objArr) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArr) {
            if (obj instanceof DialOnlineBean) {
                DialOnlineBean dialOnlineBean = (DialOnlineBean) obj;
                a.C0341a c0341a = new a.C0341a();
                c0341a.d(dialOnlineBean.dialKey);
                c0341a.c(dialOnlineBean.previewImg);
                if (dialOnlineBean.hasChoosed) {
                    arrayList.add(0, c0341a);
                } else {
                    arrayList.add(c0341a);
                }
            }
        }
        return arrayList;
    }

    public static Bitmap n4(@DrawableRes int i) throws Resources.NotFoundException {
        Drawable drawable = jf8.a().getResources().getDrawable(i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(252, 588, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, 252, 588);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static Bitmap r4(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null || bitmap.isRecycled() || bitmap2 == null || bitmap2.isRecycled()) {
            f2b.g("BandFaceServiceImpl", "[mergeBitmap] --> error");
            return null;
        }
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(bitmapCopy);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        canvas.drawBitmap(bitmap2, new Rect(0, 0, bitmap2.getWidth(), bitmap2.getHeight()), new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), (Paint) null);
        return bitmapCopy;
    }

    public static void t4(Bitmap bitmap, String str) throws Throwable {
        StringBuilder sb;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                File file = new File(str);
                if (!file.exists()) {
                    f2b.c("BandFaceServiceImpl", file.getAbsolutePath() + " mkdirs mkStatus = " + file.getParentFile().mkdirs() + " nfStatus = " + file.createNewFile());
                }
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            try {
                fileOutputStream.close();
            } catch (Exception e2) {
                e = e2;
                sb = new StringBuilder();
                sb.append("[saveBitmap] 2 ");
                sb.append(e.getMessage());
                f2b.g("BandFaceServiceImpl", sb.toString());
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            f2b.g("BandFaceServiceImpl", "[saveBitmap] 2 " + e.getMessage());
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception e4) {
                    e = e4;
                    sb = new StringBuilder();
                    sb.append("[saveBitmap] 2 ");
                    sb.append(e.getMessage());
                    f2b.g("BandFaceServiceImpl", sb.toString());
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (Exception e5) {
                    f2b.g("BandFaceServiceImpl", "[saveBitmap] 2 " + e5.getMessage());
                }
            }
            throw th;
        }
    }

    @Override // com.heytap.health.device.tab.watchface.IBandFaceService
    public void U(Context context, String str, String str2) {
        this.j.put(str, str2);
        u11.v(str).x(this.k);
    }

    @Override // com.heytap.health.device.tab.watchface.IBandFaceService
    public void V1(com.heytap.health.device.tab.watchface.a aVar) {
        for (int size = this.i.size() - 1; size >= 0; size--) {
            if (this.i.get(size) == aVar) {
                this.i.remove(size);
            }
        }
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        m21.a(context);
    }

    public final Bitmap m4(cto ctoVar, Context context) throws Resources.NotFoundException {
        int styleId = ctoVar.j().getVisual().getStyleId();
        int i = R$drawable.band_album_style0;
        if (styleId == 1) {
            i = R$drawable.band_album_style1;
        } else if (styleId == 2) {
            i = R$drawable.band_album_style2;
        }
        Drawable drawable = context.getResources().getDrawable(i);
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public final /* synthetic */ void o4(int i, final cto ctoVar, String str, final String str2, final add addVar) throws Throwable {
        if (i == 0) {
            e86.a().d(str, str2, jf8.a(), new v11.g() { // from class: com.oplus.aiunit.vision.a21
                @Override // com.oplus.aiunit.vision.v11.g
                public final void a(int i2, DialOnlineBean dialOnlineBean, String str3) {
                    BandFaceServiceImpl.R(ctoVar, str2, addVar, i2, dialOnlineBean, str3);
                }
            });
            return;
        }
        if (i != 1) {
            if (i == 2) {
                DialOnlineBean dialOnlineBean = new DialOnlineBean();
                String str3 = String.format(n, v6b.a(str));
                File file = new File(str3);
                if (!file.exists()) {
                    t4(n4(R$drawable.band_face_world_clock_default_preview), str3);
                }
                dialOnlineBean.previewImg = file.getAbsolutePath();
                dialOnlineBean.hasChoosed = ctoVar.r();
                dialOnlineBean.dialKey = str2;
                addVar.onNext(dialOnlineBean);
                return;
            }
            return;
        }
        Context contextA = jf8.a();
        String watchDialId = ctoVar.j().getWatchDialId();
        String str4 = String.format(m, v6b.a(str) + watchDialId);
        if (!new File(str4).exists()) {
            com.bumptech.glide.a.t(contextA).e().Q0(v11.h(watchDialId)).F0(new b(ctoVar, contextA, str, watchDialId, str2, addVar));
            return;
        }
        DialOnlineBean dialOnlineBean2 = new DialOnlineBean();
        dialOnlineBean2.previewImg = str4;
        dialOnlineBean2.hasChoosed = ctoVar.r();
        dialOnlineBean2.dialKey = str2;
        addVar.onNext(dialOnlineBean2);
    }

    public final /* synthetic */ void p4(String str, List list) throws Throwable {
        f2b.c("BandFaceServiceImpl", "simpleWatchFaceBeans " + list);
        Iterator<com.heytap.health.device.tab.watchface.a> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().a(str, this.j.get(str), list);
        }
    }

    @Override // com.heytap.health.device.tab.watchface.IBandFaceService
    public void q2(com.heytap.health.device.tab.watchface.a aVar) {
        this.i.add(aVar);
    }

    public final /* synthetic */ void q4(String str, Throwable th) throws Throwable {
        f2b.g("BandFaceServiceImpl", "[zip accept] --> " + th.getMessage());
        Iterator<com.heytap.health.device.tab.watchface.a> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().b(str, this.j.get(str));
        }
    }

    public final void s4(final String str, List<cto> list) {
        if (this.i.size() == 0 || list == null || list.isEmpty()) {
            f2b.g("BandFaceServiceImpl", "[notifyFaceViewChange] --> error");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (final cto ctoVar : list) {
            BandFace$watchface bandFace$watchfaceJ = ctoVar.j();
            final String watchDialId = bandFace$watchfaceJ.getWatchDialId();
            final int type = bandFace$watchfaceJ.getType();
            final BandFaceServiceImpl bandFaceServiceImpl = this;
            arrayList.add(ocd.q(new odd() { // from class: com.oplus.aiunit.vision.w11
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.o4(type, ctoVar, str, watchDialId, addVar);
                }
            }));
            this = bandFaceServiceImpl;
        }
        final BandFaceServiceImpl bandFaceServiceImpl2 = this;
        ocd.c1(arrayList, new g98() { // from class: com.oplus.aiunit.vision.x11
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return BandFaceServiceImpl.f4((Object[]) obj);
            }
        }).D0(mqh.d()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.y11
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.p4(str, (List) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.z11
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.q4(str, (Throwable) obj);
            }
        });
    }
}
