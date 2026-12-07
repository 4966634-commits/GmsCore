package com.oplus.aiunit.vision;

import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.outfits.bean.OutfitAlternativeVideoBean;
import com.heytap.health.watch.watchface.proto.Proto;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/* loaded from: classes2.dex */
public class zrd {
    public final HashMap<String, Integer> a;
    public final HashMap<String, b> b;

    public static class a {
        public static final zrd a = new zrd();
    }

    public interface b {
        void a();

        void onLoadComplete();
    }

    public static /* synthetic */ void d(CountDownLatch countDownLatch, Float f) {
        if (f.floatValue() == 100.0f) {
            hnp.g("Outfit2ResHelper", "[downLoadAiRes] download success");
            countDownLatch.countDown();
        }
    }

    public static /* synthetic */ void f(CountDownLatch countDownLatch, Throwable th) {
        hnp.b("Outfit2ResHelper", "[downLoadAiRes] download error");
        countDownLatch.countDown();
    }

    public static void g(String str, String str2, ZipOutputStream zipOutputStream) throws Exception {
        if (zipOutputStream == null) {
            return;
        }
        File file = new File(str + str2);
        if (!file.isFile()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                g(file2.getParent() + File.separator, file2.getName(), zipOutputStream);
            }
            return;
        }
        ZipEntry zipEntry = new ZipEntry(str2);
        FileInputStream fileInputStream = new FileInputStream(file);
        zipOutputStream.putNextEntry(zipEntry);
        byte[] bArr = new byte[4096];
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i == -1) {
                zipOutputStream.closeEntry();
                qoh.a(fileInputStream);
                return;
            }
            zipOutputStream.write(bArr, 0, i);
        }
    }

    public static zrd p() {
        return a.a;
    }

    public static File q(String str, String str2) {
        String strReplace = str2.replace("\\", "/");
        String[] strArrSplit = strReplace.split("/");
        File file = new File(str);
        if (strArrSplit.length <= 1) {
            return new File(file, strReplace);
        }
        int i = 0;
        while (i < strArrSplit.length - 1) {
            File file2 = new File(file, strArrSplit[i]);
            i++;
            file = file2;
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, strArrSplit[strArrSplit.length - 1]);
    }

    public static boolean x(String str, String str2) throws IOException {
        try {
            ZipFile zipFile = new ZipFile(str);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            byte[] bArr = new byte[1024];
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                File file = new File(str2);
                String canonicalPath = new File(file, zipEntryNextElement.getName()).getCanonicalPath();
                String canonicalPath2 = file.getCanonicalPath();
                if (!canonicalPath.startsWith(canonicalPath2)) {
                    throw new IOException("Zip Path Security Exception, filePath is=" + canonicalPath + " targetPath is=" + canonicalPath2);
                }
                if (zipEntryNextElement.isDirectory()) {
                    String str3 = str2 + zipEntryNextElement.getName();
                    hnp.a("Outfit2ResHelper", "dirStr=" + str3);
                    new File(str3.trim()).mkdir();
                } else {
                    try {
                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(q(str2, zipEntryNextElement.getName())));
                        try {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntryNextElement));
                            while (true) {
                                try {
                                    int i = bufferedInputStream.read(bArr, 0, 1024);
                                    if (i == -1) {
                                        try {
                                            break;
                                        } catch (IOException e) {
                                            hnp.b("Outfit2ResHelper", e.getMessage());
                                            return false;
                                        }
                                    }
                                    bufferedOutputStream.write(bArr, 0, i);
                                } catch (IOException e2) {
                                    hnp.b("Outfit2ResHelper", e2.getMessage());
                                    return false;
                                }
                            }
                            bufferedInputStream.close();
                            bufferedOutputStream.close();
                        } catch (IOException e3) {
                            hnp.b("Outfit2ResHelper", e3.getMessage());
                            return false;
                        }
                    } catch (FileNotFoundException e4) {
                        hnp.b("Outfit2ResHelper", e4.getMessage());
                        return false;
                    }
                }
            }
            try {
                zipFile.close();
                return true;
            } catch (IOException e5) {
                hnp.b("Outfit2ResHelper", e5.getMessage());
                return false;
            }
        } catch (IOException e6) {
            hnp.f("Outfit2ResHelper", "upZipFile " + e6.getMessage());
            return false;
        }
    }

    public static void y(String str, String str2) throws Exception {
        ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(str2));
        File file = new File(str);
        g(file.getParent() + File.separator, file.getName(), zipOutputStream);
        zipOutputStream.finish();
        zipOutputStream.close();
    }

    public final void h() {
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        if (deviceInfoH == null) {
            return;
        }
        String deviceMac = deviceInfoH.getDeviceMac();
        r(deviceMac).D0(mqh.d()).h0(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.trd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.d("Outfit2ResHelper", "[checkAiRes2] --> initDefault finish");
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.urd
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.b("Outfit2ResHelper", "[checkAiRes2] --> onError" + ((Throwable) obj).getMessage());
            }
        });
        k(deviceInfoH, deviceMac);
    }

    public synchronized void i(@Nullable b bVar) {
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        if (deviceInfoH == null) {
            if (bVar != null) {
                bVar.a();
            }
            return;
        }
        String deviceMac = deviceInfoH.getDeviceMac();
        Integer num = this.a.get(deviceMac);
        if (num == null) {
            f2b.o("Outfit2ResHelper", "[checkAiRes2] --> NONE");
            if (bVar != null) {
                this.b.put(deviceMac, bVar);
            }
            h();
        } else if (num.intValue() == 1) {
            f2b.o("Outfit2ResHelper", "[checkAiRes2] --> LOADING");
            if (bVar != null) {
                this.b.put(deviceMac, bVar);
            }
        } else if (num.intValue() == 2) {
            f2b.o("Outfit2ResHelper", "[checkAiRes2] --> READY");
            if (bVar != null) {
                bVar.onLoadComplete();
            }
        } else {
            f2b.o("Outfit2ResHelper", "[checkAiRes2] --> NONE");
            if (bVar != null) {
                this.b.put(deviceMac, bVar);
            }
            h();
        }
    }

    public void j(String str) {
        HashMap<String, Integer> map = this.a;
        if (map != null) {
            map.put(str, 0);
        }
    }

    public final void k(Proto.DeviceInfo deviceInfo, final String str) {
        sq9 sq9VarG = onp.l().g().g();
        if (sq9VarG != null) {
            sq9VarG.a(deviceInfo).D0(mqh.d()).h0(mqh.d()).d(new a04() { // from class: com.oplus.aiunit.vision.vrd
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.u(str, (az) obj);
                }
            });
        }
    }

    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void u(String str, az azVar) throws InterruptedException {
        String strB = azVar.b();
        String strA = azVar.a();
        u51 u51VarK = onp.l().k(str);
        if (u51VarK == null) {
            hnp.b("Outfit2ResHelper", "[downLoadAiRes] --> dataManager is null");
            return;
        }
        ufl uflVar = new ufl(u51VarK.h());
        if (TextUtils.equals(enh.a(str + strB, uflVar), strA)) {
            hnp.d("Outfit2ResHelper", "[downLoadAiRes] --> ai res is updated");
            this.a.put(str, 2);
            b bVarRemove = this.b.remove(str);
            if (bVarRemove != null) {
                bVarRemove.onLoadComplete();
                return;
            }
            return;
        }
        Integer num = this.a.get(str);
        if (num != null && num.intValue() == 1) {
            hnp.a("Outfit2ResHelper", "[downLoadAiRes] --> mac=" + str + " , ai res is downing, wait onComplete.");
            return;
        }
        this.a.put(str, 1);
        boolean zX = false;
        try {
            StringBuilder sb = new StringBuilder();
            String str2 = t20.c.a;
            sb.append(str2);
            sb.append("/assets/");
            sb.append(strB);
            String string = sb.toString();
            if (new File(string).exists()) {
                hp7.i(new File(uflVar.c()));
                zX = x(string, uflVar.c());
            } else {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                t20.c.f(str2, "wf_assets", new a04() { // from class: com.oplus.aiunit.vision.xrd
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) {
                        zrd.d(countDownLatch, (Float) obj);
                    }
                }, new a04() { // from class: com.oplus.aiunit.vision.yrd
                    @Override // com.oplus.aiunit.vision.a04
                    public final void accept(Object obj) {
                        zrd.f(countDownLatch, (Throwable) obj);
                    }
                });
                countDownLatch.await(30L, TimeUnit.SECONDS);
                boolean zExists = new File(string).exists();
                hnp.d("Outfit2ResHelper", "[downLoadAiRes] before uncompress check " + string + " exists:" + zExists);
                if (zExists) {
                    hp7.i(new File(uflVar.c()));
                    zX = x(string, uflVar.c());
                }
            }
        } catch (Exception e) {
            hnp.g("Outfit2ResHelper", "[downLoadAiRes] zip uncompress error." + e.getMessage());
        }
        if (zX) {
            n(str, strB, strA, uflVar);
        } else {
            o(str);
        }
    }

    public final void m(String str, String str2, String str3) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        try {
            inputStreamOpen = jf8.a().getAssets().open("ai/" + str);
            try {
                fileOutputStream = new FileOutputStream(new File(str2, str3));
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
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i == -1) {
                    fileOutputStream.flush();
                    inputStreamOpen.close();
                    fileOutputStream.close();
                    ot9.a(inputStreamOpen, "Outfit2ResHelper");
                    ot9.a(fileOutputStream, "Outfit2ResHelper");
                    return;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e3) {
            e = e3;
            inputStream = inputStreamOpen;
            try {
                hnp.b("Outfit2ResHelper", "[copyAssetsFile] --> error=" + e.getMessage());
                ot9.a(inputStream, "Outfit2ResHelper");
                ot9.a(fileOutputStream, "Outfit2ResHelper");
            } catch (Throwable th3) {
                th = th3;
                ot9.a(inputStream, "Outfit2ResHelper");
                ot9.a(fileOutputStream, "Outfit2ResHelper");
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = inputStreamOpen;
            ot9.a(inputStream, "Outfit2ResHelper");
            ot9.a(fileOutputStream, "Outfit2ResHelper");
            throw th;
        }
    }

    public final void n(String str, String str2, String str3, ufl uflVar) {
        this.a.put(str, 2);
        enh.l(str + str2, str3, uflVar);
        b bVarRemove = this.b.remove(str);
        if (bVarRemove != null) {
            bVarRemove.onLoadComplete();
        }
    }

    public final void o(String str) {
        this.a.put(str, 0);
        b bVarRemove = this.b.remove(str);
        if (bVarRemove != null) {
            bVarRemove.a();
        }
    }

    public ocd<Boolean> r(final String str) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.wrd
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.v(str, addVar);
            }
        });
    }

    public boolean s(String str) {
        List<w51> list = onp.l().g().f().a().c().get("outfits");
        if (list != null && list.size() != 0) {
            for (int i = 0; i < list.size(); i++) {
                if (TextUtils.equals(list.get(i).a(), str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean t() {
        Integer num;
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        return (deviceInfoH == null || (num = this.a.get(deviceInfoH.getDeviceMac())) == null || num.intValue() != 2) ? false : true;
    }

    public final /* synthetic */ void v(String str, add addVar) throws Throwable {
        List<dc4> listQ = CreationDatabase.g().f().q(1, str);
        if (listQ != null && listQ.size() > 0) {
            addVar.onNext(Boolean.TRUE);
            return;
        }
        hnp.d("Outfit2ResHelper", "[confirmDefaultStyle] --> insert default style");
        u51 u51VarG = onp.l().g();
        ufl uflVarN = u51VarG.n();
        String strV = uflVarN.v();
        String strC = uflVarN.c();
        Map<String, List<w51>> mapC = u51VarG.f().a().c();
        List<w51> list = mapC.get("outfits");
        if (mapC.size() == 0) {
            addVar.onNext(Boolean.FALSE);
            hnp.g("Outfit2ResHelper", "[confirmDefaultStyle] --> insert default style");
        } else {
            w(str, list, strV, strC);
            addVar.onNext(Boolean.TRUE);
        }
    }

    public final void w(String str, List<w51> list, String str2, String str3) throws Throwable {
        for (int i = 0; i < list.size(); i++) {
            btd btdVar = (btd) list.get(i);
            String strA = btdVar.a();
            String str4 = strA + ".png";
            m(btdVar.f(), str2, str4);
            dc4 dc4Var = new dc4();
            dc4Var.a = str;
            String str5 = "";
            dc4Var.e = "";
            dc4Var.g = i;
            dc4Var.h = 1;
            dc4Var.d = str2 + str4;
            dc4Var.c = str2 + str4;
            dc4Var.b = strA;
            OutfitAlternativeVideoBean outfitAlternativeVideoBean = new OutfitAlternativeVideoBean();
            outfitAlternativeVideoBean.backgroundImgPath = str3 + btdVar.c();
            String strD = btdVar.d();
            if (!TextUtils.isEmpty(strD)) {
                str5 = str3 + strD;
            }
            outfitAlternativeVideoBean.backgroundPath = str5;
            outfitAlternativeVideoBean.aiShaderType = btdVar.b();
            outfitAlternativeVideoBean.mainColor = Color.parseColor(btdVar.e());
            outfitAlternativeVideoBean.secondColor = Color.parseColor(btdVar.g());
            outfitAlternativeVideoBean.thirdColor = Color.parseColor(btdVar.h());
            outfitAlternativeVideoBean.timeFilePath = str3 + btdVar.i();
            dc4Var.i = nk8.g(outfitAlternativeVideoBean);
            CreationDatabase.g().f().o(dc4Var);
        }
    }

    public zrd() {
        this.a = new HashMap<>();
        this.b = new HashMap<>();
    }
}
