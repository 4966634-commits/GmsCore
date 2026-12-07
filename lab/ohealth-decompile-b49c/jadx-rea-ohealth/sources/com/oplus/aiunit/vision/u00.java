package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.annotation.NonNull;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.util.List;

/* loaded from: classes2.dex */
public class u00 extends h6 {
    public String b;

    @Override // com.oplus.aiunit.vision.h6
    @NonNull
    public zb4 c() {
        return new zb4(onp.l().g().e().getAlbumWfUnique(), 4, "album", null);
    }

    public final /* synthetic */ void d(String str, add addVar) throws Throwable {
        u51 u51VarG = onp.l().g();
        List<dc4> listW = CreationDatabase.g().f().w(4, str);
        if (listW == null || listW.size() == 0) {
            hnp.a("AlbumDefaultResLoader", "[init] add default preview");
            j(jf8.a(), u51VarG.h(), -1, u51VarG, null);
        }
        addVar.onNext(Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.h6
    public ocd<Boolean> e(final String str, List<BaseWatchFaceBean> list) {
        this.b = str;
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.t00
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.d(str, addVar);
            }
        });
    }

    public final dc4 g(int i, String str) {
        String strB = p6b.b(String.format("album_style_%1d_", Integer.valueOf(i)));
        String str2 = this.b;
        dc4 dc4Var = new dc4();
        dc4Var.e = str;
        dc4Var.d = str;
        dc4Var.b = strB;
        dc4Var.h = 4;
        dc4Var.a = str2;
        return dc4Var;
    }

    public final String h(int i) {
        return String.format("album_style_%1d_", Integer.valueOf(i)) + System.currentTimeMillis() + ".jpg";
    }

    public dc4 i(int i, String str) {
        hnp.a("AlbumDefaultResLoader", "[saveImage]  previewPath " + str);
        dc4 dc4VarG = g(i, str);
        CreationDatabase.g().f().o(dc4VarG);
        return dc4VarG;
    }

    public void j(Context context, Proto.DeviceInfo deviceInfo, int i, u51 u51Var, Bitmap bitmap) throws Throwable {
        mq9 mq9VarA = u51Var.f().a();
        int[] iArr = mq9VarA.b().get("album");
        int[] iArrG = mq9VarA.g();
        if (iArr == null || iArrG == null) {
            hnp.a("AlbumDefaultResLoader", "[saveAlbumPreviewSync] timeStyle == null || bgStyle == null");
            return;
        }
        String strJ = u51Var.n().j();
        File file = new File(strJ);
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                file2.delete();
            }
        }
        int i2 = 0;
        while (i2 < iArr.length) {
            Bitmap bitmapDecodeResource = (i == -1 || i2 == 2) ? BitmapFactory.decodeResource(context.getResources(), iArr[i2]) : in1.p(in1.f(context, iArr[i2], i));
            boolean z = bitmap == null;
            if (!z) {
                bitmapDecodeResource = in1.n(bitmapDecodeResource, deviceInfo.getScreenWidth(), deviceInfo.getScreenHeight());
            }
            Bitmap bitmapV = in1.v(z ? BitmapFactory.decodeResource(context.getResources(), iArrG[i2]) : bitmap, bitmapDecodeResource);
            String str = strJ + "/" + h(i2);
            hnp.a("AlbumDefaultResLoader", "[saveAlbumPreviewSync] previewPath " + str);
            in1.I(bitmapV, str);
            i(i2, str);
            i2++;
        }
    }
}
