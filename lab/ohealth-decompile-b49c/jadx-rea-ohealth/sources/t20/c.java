package t20;

import android.text.TextUtils;
import com.heytap.health.watch.watchface.utils.obb.DefaultObbResourceFetcher;
import com.heytap.health.watch.watchface.utils.obb.ObbResourceInfo;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.hp7;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.vbd;
import com.oplus.aiunit.vision.vj6;
import com.oplus.aiunit.vision.wbd;
import com.oplus.aiunit.vision.yj6;
import java.io.File;

/* loaded from: classes2.dex */
public final class c {
    public static final String a = jf8.a().getFilesDir() + "/WatchFace";

    public class a implements wbd {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ a04 c;
        public final /* synthetic */ a04 d;

        public a(String str, String str2, a04 a04Var, a04 a04Var2) {
            this.a = str;
            this.b = str2;
            this.c = a04Var;
            this.d = a04Var2;
        }

        @Override // com.oplus.aiunit.vision.wbd
        public void a(Throwable th) {
            hnp.b("WfObbResourceUtil", "[updateObbResource] fetcher error: " + th.getMessage());
            c.h(this.d, new Throwable("DefaultObbResourceFetcher failed " + th.getMessage()));
        }

        @Override // com.oplus.aiunit.vision.wbd
        public void b(ObbResourceInfo obbResourceInfo) throws Throwable {
            hnp.a("WfObbResourceUtil", "[updateObbResource] fetcher response = " + obbResourceInfo.toString());
            c.k(obbResourceInfo, this.a, this.b, this.c, this.d);
        }
    }

    public class b implements vj6 {
        public final /* synthetic */ a04 a;
        public final /* synthetic */ a04 b;
        public final /* synthetic */ String c;

        public b(a04 a04Var, a04 a04Var2, String str) {
            this.a = a04Var;
            this.b = a04Var2;
            this.c = str;
        }

        @Override // com.oplus.aiunit.vision.vj6
        public void a() {
            c.h(this.b, new Throwable("download failed, url = " + this.c));
        }

        @Override // com.oplus.aiunit.vision.vj6
        public void b(float f) {
            c.i(this.a, Float.valueOf(f));
        }
    }

    public static /* synthetic */ void a(int i, String str, a04 a04Var, Float f) throws Throwable {
        if (f.floatValue() == 100.0f) {
            vbd.d(i, str);
            vbd.b(System.currentTimeMillis());
        }
        a04Var.accept(f);
    }

    public static void e(String str, String str2, String str3, a04<? super Float> a04Var, a04<? super Throwable> a04Var2) throws Throwable {
        yj6.e().d(str, str2, str3, new b(a04Var, a04Var2, str));
    }

    public static void f(String str, String str2, a04<? super Float> a04Var, a04<? super Throwable> a04Var2) {
        hnp.a("WfObbResourceUtil", "downloadExtension downloadPath = " + str);
        j(str, str2, a04Var, a04Var2);
    }

    public static int g(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        String str2 = str.split("\\.")[1];
        try {
            return Integer.valueOf(str2).intValue();
        } catch (Exception e) {
            hnp.g("WfObbResourceUtil", "[onServerResponse] versionStr " + str2 + " ,e " + e.getMessage());
            return -1;
        }
    }

    public static void h(a04<? super Throwable> a04Var, Throwable th) {
        try {
            a04Var.accept(th);
        } catch (Throwable th2) {
            hnp.g("WfObbResourceUtil", "[onError] e " + th2.getMessage());
        }
    }

    public static void i(a04<? super Float> a04Var, Float f) {
        try {
            a04Var.accept(f);
        } catch (Throwable th) {
            hnp.g("WfObbResourceUtil", "[onNext] accept exception " + th.getMessage());
        }
    }

    public static void j(String str, String str2, a04<? super Float> a04Var, a04<? super Throwable> a04Var2) {
        new DefaultObbResourceFetcher().a(str2, new a(str, str2, a04Var, a04Var2));
    }

    public static void k(ObbResourceInfo obbResourceInfo, String str, final String str2, final a04<? super Float> a04Var, a04<? super Throwable> a04Var2) throws Throwable {
        hnp.a("WfObbResourceUtil", "[verifyToDownload] info " + obbResourceInfo);
        if (obbResourceInfo == null || TextUtils.isEmpty(obbResourceInfo.getFileName()) || TextUtils.isEmpty(obbResourceInfo.getFileUrl())) {
            h(a04Var2, new Throwable("error:info==null||info.getFileName()=null||info.getFileUrl()=null."));
            return;
        }
        String fileName = obbResourceInfo.getFileName();
        final int iG = g(fileName);
        if (iG == -1) {
            h(a04Var2, new Throwable("error:lastVersion = -1"));
            return;
        }
        if (iG <= vbd.a(str2, -1)) {
            i(a04Var, Float.valueOf(100.0f));
            return;
        }
        String fileUrl = obbResourceInfo.getFileUrl();
        if (TextUtils.isEmpty(fileUrl)) {
            h(a04Var2, new Throwable("error:fileUrl = null"));
            hnp.g("WfObbResourceUtil", "[verifyToDownload] fileUrl ==null.");
            return;
        }
        hp7.i(new File(str + "/resource/watchface/" + str2));
        e(fileUrl, str, fileName, new a04() { // from class: com.oplus.aiunit.vision.nop
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                t20.c.a(iG, str2, a04Var, (Float) obj);
            }
        }, a04Var2);
    }
}
