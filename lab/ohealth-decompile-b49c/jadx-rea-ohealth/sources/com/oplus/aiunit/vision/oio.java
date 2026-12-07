package com.oplus.aiunit.vision;

import android.content.res.AssetManager;
import androidx.media3.common.MimeTypes;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes2.dex */
public class oio {
    public static void a(int i, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream = null;
        try {
            AssetManager assets = jf8.a().getAssets();
            StringBuilder sb = new StringBuilder();
            sb.append(MimeTypes.BASE_TYPE_VIDEO);
            String str3 = File.separator;
            sb.append(str3);
            sb.append(i);
            sb.append(str3);
            sb.append(str);
            InputStream inputStreamOpen = assets.open(sb.toString());
            try {
                fileOutputStream = new FileOutputStream(new File(str2, str));
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int i2 = inputStreamOpen.read(bArr);
                        if (i2 == -1) {
                            fileOutputStream.flush();
                            inputStreamOpen.close();
                            fileOutputStream.close();
                            ot9.a(inputStreamOpen, "VideoResHelper");
                            ot9.a(fileOutputStream, "VideoResHelper");
                            return;
                        }
                        fileOutputStream.write(bArr, 0, i2);
                    }
                } catch (IOException e) {
                    e = e;
                    inputStream = inputStreamOpen;
                    try {
                        hnp.b("VideoResHelper", "[copyAssetsFile] --> error=" + e.getMessage());
                        ot9.a(inputStream, "VideoResHelper");
                        ot9.a(fileOutputStream, "VideoResHelper");
                    } catch (Throwable th) {
                        th = th;
                        ot9.a(inputStream, "VideoResHelper");
                        ot9.a(fileOutputStream, "VideoResHelper");
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamOpen;
                    ot9.a(inputStream, "VideoResHelper");
                    ot9.a(fileOutputStream, "VideoResHelper");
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

    public static void b(int i, String str, String str2, String str3) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        try {
            AssetManager assets = jf8.a().getAssets();
            StringBuilder sb = new StringBuilder();
            sb.append(MimeTypes.BASE_TYPE_VIDEO);
            String str4 = File.separator;
            sb.append(str4);
            sb.append(i);
            sb.append(str4);
            sb.append(str);
            sb.append(str4);
            sb.append(str2);
            inputStreamOpen = assets.open(sb.toString());
            try {
                fileOutputStream = new FileOutputStream(new File(str3, str2));
            } catch (IOException e) {
                e = e;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
            }
        } catch (IOException e2) {
            e = e2;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int i2 = inputStreamOpen.read(bArr);
                if (i2 == -1) {
                    fileOutputStream.flush();
                    inputStreamOpen.close();
                    fileOutputStream.close();
                    ot9.a(inputStreamOpen, "VideoResHelper");
                    ot9.a(fileOutputStream, "VideoResHelper");
                    return;
                }
                fileOutputStream.write(bArr, 0, i2);
            }
        } catch (IOException e3) {
            e = e3;
            inputStream = inputStreamOpen;
            try {
                hnp.b("VideoResHelper", "[copyAssetsResFile] --> error=" + e.getMessage());
                ot9.a(inputStream, "VideoResHelper");
                ot9.a(fileOutputStream, "VideoResHelper");
            } catch (Throwable th3) {
                th = th3;
                ot9.a(inputStream, "VideoResHelper");
                ot9.a(fileOutputStream, "VideoResHelper");
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = inputStreamOpen;
            ot9.a(inputStream, "VideoResHelper");
            ot9.a(fileOutputStream, "VideoResHelper");
            throw th;
        }
    }

    public static void c(String str) throws Throwable {
        int iT = CreationDatabase.g().f().t(8, str);
        if (iT != 0) {
            hnp.d("VideoResHelper", "video count is " + iT + ", skip");
            return;
        }
        u51 u51VarK = onp.l().k(str);
        if (u51VarK == null) {
            hnp.b("VideoResHelper", "[createDefaultVideo] dataManager=null");
            return;
        }
        List<w51> list = u51VarK.f().a().c().get(MimeTypes.BASE_TYPE_VIDEO);
        if (list == null) {
            hnp.b("VideoResHelper", "[createDefaultVideo] defaultCreations = null");
            return;
        }
        Proto.DeviceInfo deviceInfoH = u51VarK.h();
        if (deviceInfoH == null) {
            hnp.b("VideoResHelper", "[createDefaultVideo] deviceInfo is null");
            return;
        }
        for (int size = list.size() - 1; size >= 0; size += -1) {
            String strA = ((weo) list.get(size)).a();
            String strL = u51VarK.n().L();
            String strN = u51VarK.n().N(strA);
            b(deviceInfoH.getScreenWidth(), strA, "bg.png", strN);
            b(deviceInfoH.getScreenWidth(), strA, "config.json", strN);
            b(deviceInfoH.getScreenWidth(), strA, "video.mp4", strN);
            a(deviceInfoH.getScreenWidth(), strA + ".png", strL);
            dc4 dc4Var = new dc4();
            dc4Var.a = str;
            dc4Var.e = "";
            dc4Var.g = CreationDatabase.g().f().k() - 1;
            dc4Var.h = 8;
            dc4Var.d = strL + File.separator + strA + ".png";
            dc4Var.c = "";
            dc4Var.b = strA;
            dc4Var.i = "";
            CreationDatabase.g().f().o(dc4Var);
        }
    }
}
