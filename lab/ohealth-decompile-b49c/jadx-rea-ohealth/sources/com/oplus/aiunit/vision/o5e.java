package com.oplus.aiunit.vision;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes2.dex */
public class o5e {
    public static /* synthetic */ void a(String str, add addVar) throws Throwable {
        c(str);
        addVar.onNext(Boolean.TRUE);
    }

    public static void b(String str, String str2, String str3) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            AssetManager assets = jf8.a().getAssets();
            StringBuilder sb = new StringBuilder();
            sb.append("handpaint");
            String str4 = File.separator;
            sb.append(str4);
            sb.append(str);
            sb.append(str4);
            sb.append(str2);
            InputStream inputStreamOpen = assets.open(sb.toString());
            try {
                fileOutputStream = new FileOutputStream(new File(str3, str2));
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i = inputStreamOpen.read(bArr);
                        if (i == -1) {
                            fileOutputStream.flush();
                            inputStreamOpen.close();
                            fileOutputStream.close();
                            ot9.a(inputStreamOpen, "PaintDefaultHelper");
                            ot9.a(fileOutputStream, "PaintDefaultHelper");
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i);
                    }
                } catch (IOException e) {
                    e = e;
                    inputStream = inputStreamOpen;
                    try {
                        hnp.b("PaintDefaultHelper", "[copyAssetsFile] --> error=" + e.getMessage());
                        ot9.a(inputStream, "PaintDefaultHelper");
                        ot9.a(fileOutputStream, "PaintDefaultHelper");
                    } catch (Throwable th) {
                        th = th;
                        ot9.a(inputStream, "PaintDefaultHelper");
                        ot9.a(fileOutputStream, "PaintDefaultHelper");
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpen;
                    ot9.a(inputStream, "PaintDefaultHelper");
                    ot9.a(fileOutputStream, "PaintDefaultHelper");
                    throw th;
                }
            } catch (IOException e2) {
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (IOException e3) {
            e = e3;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static void c(String str) throws Throwable {
        int iT = CreationDatabase.g().f().t(2, str);
        if (iT != 0) {
            hnp.a("PaintDefaultHelper", "paint count is " + iT + ", skip");
            return;
        }
        u51 u51VarG = onp.l().g();
        mq9 mq9VarA = u51VarG.f().a();
        List<w51> list = mq9VarA.c().get("paint");
        if (list == null) {
            hnp.g("PaintDefaultHelper", "defaultCreations = null");
            return;
        }
        for (int size = list.size() - 1; size >= 0; size += -1) {
            m5e m5eVar = (m5e) list.get(size);
            String strA = m5eVar.a();
            String strW = u51VarG.n().w();
            String strZ = u51VarG.n().z(strA);
            Proto.DeviceInfo deviceInfoH = onp.l().h();
            boolean zP = u51VarG.p();
            b(strA, yn8.a, strZ);
            if (zP) {
                in1.M(in1.b(BitmapFactory.decodeFile(new File(strZ, yn8.a).getAbsolutePath()), deviceInfoH.getScreenWidth(), deviceInfoH.getScreenHeight()), new File(strZ, "finishBitmap.bmp").getAbsolutePath());
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("timeType", Integer.valueOf(m5eVar.c()));
            jsonObject.addProperty("styleType", Integer.valueOf(m5eVar.b()));
            int i = size + 1;
            jsonObject.addProperty("animationType", Integer.valueOf(i));
            hp7.y(new File(strZ, yn8.c).getPath(), jsonObject.toString());
            File file = new File(strW, yn8.a());
            Bitmap bitmapV = in1.v(in1.b(yn8.b(strA), deviceInfoH.getScreenWidth(), deviceInfoH.getScreenHeight()), d(mq9VarA, m5eVar));
            if (bitmapV != null) {
                in1.I(bitmapV, file.getPath());
            }
            dc4 dc4Var = new dc4();
            dc4Var.a = str;
            dc4Var.e = "";
            dc4Var.g = CreationDatabase.g().f().k() - 1;
            dc4Var.h = 2;
            dc4Var.d = file.getPath();
            dc4Var.c = "";
            dc4Var.b = strA;
            dc4Var.i = m5eVar.c() + "-" + m5eVar.b() + "-" + i;
            CreationDatabase.g().f().o(dc4Var);
        }
    }

    public static Bitmap d(mq9 mq9Var, m5e m5eVar) {
        int[] iArr = mq9Var.b().get("paint");
        if (m5eVar.b() == 6) {
            return BitmapFactory.decodeResource(jf8.a().getResources(), iArr[0]);
        }
        if (m5eVar.b() == 7) {
            return BitmapFactory.decodeResource(jf8.a().getResources(), iArr[1]);
        }
        if (m5eVar.c() == 1) {
            return BitmapFactory.decodeResource(jf8.a().getResources(), iArr[2]);
        }
        return null;
    }

    public static ocd<Boolean> e(final String str) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.n5e
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                o5e.a(str, addVar);
            }
        });
    }

    public static boolean f(String str) {
        List<w51> list = onp.l().g().f().a().c().get("paint");
        if (list != null && list.size() != 0) {
            for (int i = 0; i < list.size(); i++) {
                if (TextUtils.equals(list.get(i).a(), str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
