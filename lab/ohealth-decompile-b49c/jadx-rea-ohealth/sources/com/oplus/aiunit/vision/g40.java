package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import java.io.File;
import java.util.List;

/* loaded from: classes2.dex */
public class g40 {
    public static /* synthetic */ void a(String str, add addVar) throws Throwable {
        List<dc4> listW = CreationDatabase.g().f().w(4, str);
        if (listW == null || listW.size() == 0) {
            hnp.a("AlbumResHelper", "[init] add default preview");
            Context contextA = jf8.a();
            u51 u51VarG = onp.l().g();
            mq9 mq9VarA = u51VarG.f().a();
            g(contextA, -1, mq9VarA.b().get("album"), mq9VarA.g(), u51VarG.n(), null);
        }
        addVar.onNext(Boolean.TRUE);
    }

    public static /* synthetic */ void b(Context context, int i, ufl uflVar, Bitmap bitmap, add addVar) throws Throwable {
        mq9 mq9VarA = onp.l().g().f().a();
        g(context, i, mq9VarA.b().get("album"), mq9VarA.g(), uflVar, bitmap);
        addVar.onNext(Boolean.TRUE);
    }

    public static dc4 c(int i, String str) {
        String strB = p6b.b(String.format("album_style_%1d_", Integer.valueOf(i)));
        String strD = d();
        dc4 dc4Var = new dc4();
        dc4Var.e = str;
        dc4Var.d = str;
        dc4Var.b = strB;
        dc4Var.h = 4;
        dc4Var.a = strD;
        return dc4Var;
    }

    public static String d() {
        return onp.l().h().getDeviceMac();
    }

    public static ocd<Boolean> e(final String str) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.f40
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                g40.a(str, addVar);
            }
        });
    }

    public static void f(final Context context, final ufl uflVar, final Bitmap bitmap, final int i, a04<Object> a04Var) {
        ocd.q(new odd() { // from class: com.oplus.aiunit.vision.e40
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                g40.b(context, i, uflVar, bitmap, addVar);
            }
        }).D0(mqh.d()).h0(mqh.d()).d(a04Var);
    }

    public static void g(Context context, int i, int[] iArr, int[] iArr2, ufl uflVar, Bitmap bitmap) throws Throwable {
        if (iArr == null || iArr2 == null) {
            hnp.a("AlbumResHelper", "[saveAlbumPreviewSync] timeStyle == null || bgStyle == null");
            return;
        }
        String strJ = uflVar.j();
        File file = new File(strJ);
        int i2 = 0;
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                file2.delete();
            }
        }
        while (i2 < iArr.length) {
            Bitmap bitmapV = in1.v(bitmap != null ? bitmap : BitmapFactory.decodeResource(context.getResources(), iArr2[i2]), (i == -1 || i2 == 2) ? BitmapFactory.decodeResource(context.getResources(), iArr[i2]) : in1.p(in1.f(context, iArr[i2], i)));
            String str = strJ + "/" + String.format("album_style_%1d_", Integer.valueOf(i2)) + System.currentTimeMillis() + ".jpg";
            hnp.a("AlbumResHelper", "[saveAlbumPreviewSync] previewPath " + str);
            in1.I(bitmapV, str);
            h(i2, str);
            i2++;
        }
    }

    public static dc4 h(int i, String str) {
        hnp.a("AlbumResHelper", "[saveImage]  previewPath " + str);
        dc4 dc4VarC = c(i, str);
        CreationDatabase.g().f().o(dc4VarC);
        return dc4VarC;
    }
}
