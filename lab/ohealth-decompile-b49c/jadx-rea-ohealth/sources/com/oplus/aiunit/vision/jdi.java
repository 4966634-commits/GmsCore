package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.media3.common.MimeTypes;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.share.ShareType;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.y2a;
import com.oplus.aiunit.vision.zde;
import com.oplus.gallery.openapi.OpenApiConstants;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;

/* loaded from: classes8.dex */
public class jdi implements u9i {
    public static final String q = "com.oplus.aiunit.vision.jdi";
    public static final String r = jf8.a().getFilesDir() + hp7.a + "/tempSharePic/";
    public Uri a;
    public String b;
    public String c;
    public String d;
    public AppCompatActivity e;
    public int f;
    public Bitmap g;
    public String i;
    public String j;
    public String k;
    public vci m;
    public y2a n;
    public Uri o;
    public kgd p;
    public String l = "";
    public boolean h = false;

    public class a implements zde.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.hdi
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) throws Throwable {
                    this.a.e(addVar);
                }
            }).D0(mqh.d()).h0(oc0.b()).p0().P0(kfh.b(jdi.this.e))).d(new a04() { // from class: com.oplus.aiunit.vision.idi
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.f((aai) obj);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }

        public final /* synthetic */ void e(add addVar) throws Throwable {
            addVar.onNext(new aai(2, jdi.u(), new File(jdi.this.j(hp7.a))));
            addVar.onComplete();
        }

        public final /* synthetic */ void f(aai aaiVar) throws Throwable {
            if (aaiVar.b() != null && aaiVar.a() != null) {
                Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                intent.setData(Uri.fromFile(aaiVar.a()));
                jdi.this.e.sendBroadcast(intent);
                iin.e(aaiVar.b());
            }
            jdi.this.i();
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ShareType.values().length];
            a = iArr;
            try {
                iArr[ShareType.LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ShareType.SYSTEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class c {
        public AppCompatActivity a;
        public Uri b;
        public String c;
        public String d;
        public String e;
        public int f = -1;
        public Bitmap g;
        public String h;
        public kgd i;

        public c(AppCompatActivity appCompatActivity) {
            this.a = appCompatActivity;
        }

        public jdi i() {
            return new jdi(this);
        }

        public c j(Bitmap bitmap) {
            this.g = bitmap;
            return this;
        }

        public c k(String str) {
            this.e = str;
            return this;
        }

        public c l(String str) {
            this.c = str;
            if (TextUtils.isEmpty(str)) {
                this.c = "*/*";
            }
            return this;
        }

        public c m(kgd kgdVar) {
            this.i = kgdVar;
            return this;
        }

        public c n(@NonNull String str) {
            this.d = str;
            return this;
        }

        public c o(String str) {
            this.h = str;
            return this;
        }
    }

    public jdi(@NonNull c cVar) {
        this.e = cVar.a;
        this.a = cVar.b;
        this.b = cVar.c;
        this.c = cVar.d;
        this.d = cVar.e;
        this.f = cVar.f;
        this.k = cVar.h;
        this.g = cVar.g;
        this.m = new vci(this, this.e);
    }

    public static /* synthetic */ void d(add addVar) {
        addVar.onNext(new aai(2, null));
        addVar.onComplete();
    }

    public static String u() {
        return (Build.VERSION.SDK_INT < 31 || ml0.c(OpenApiConstants.GALLERY_PACKAGE_NAME)) ? jf8.a().getResources().getString(com.heytap.health.base.R$string.lib_base_share_save_success) : jf8.a().getResources().getString(com.heytap.health.base.R$string.lib_base_share_save_success_nogallery, hp7.a);
    }

    public void A() {
        if (g()) {
            f2b.c(q, "shareUrl");
            p();
        }
    }

    public final boolean g() {
        if (this.e == null) {
            f2b.g(q, "activity is null.");
            return false;
        }
        if (TextUtils.equals(FileSyncModel.TextMime, this.b)) {
            if (!TextUtils.isEmpty(this.d)) {
                return true;
            }
            f2b.g(q, "Share text context is empty.");
            return false;
        }
        if (TextUtils.equals("image/*", this.b)) {
            if (this.g != null) {
                return true;
            }
            f2b.g(q, "Bitmap is null");
            return false;
        }
        if (TextUtils.equals("*/*", this.b)) {
            if (this.a != null) {
                return true;
            }
            f2b.g(q, "Share file path is null.");
            return false;
        }
        if (!TextUtils.equals("url/*", this.b) || !TextUtils.isEmpty(this.k)) {
            return true;
        }
        f2b.g(q, "webUrl is empty");
        return false;
    }

    @Override // com.oplus.aiunit.vision.u9i
    public Bitmap getBitmap() {
        return this.g;
    }

    public void h() {
        File file = new File(r);
        if (!file.exists()) {
            f2b.o(q, "share_save_path not exist!");
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return;
        }
        f2b.o(q, "has " + fileArrListFiles.length + " file in this dir");
        for (File file2 : fileArrListFiles) {
            file2.delete();
            f2b.o(q, "file delete success!");
        }
    }

    public void i() {
        this.m.c();
        Bitmap bitmap = this.g;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.g.recycle();
        this.g = null;
    }

    public final String j(String str) throws Throwable {
        String str2 = q;
        f2b.o(str2, "save image local");
        y2a y2aVarV = new y2a.a(MediaStore.Downloads.EXTERNAL_CONTENT_URI).q(new SimpleDateFormat("'DOWN_LOAD'_yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date(System.currentTimeMillis()))).s(Environment.DIRECTORY_DOWNLOADS + "/SportHealth/LocalShare/").r(MimeTypes.IMAGE_JPEG).v();
        this.n = y2aVarV;
        Uri uriB = s1a.b(y2aVarV, this.g);
        this.o = uriB;
        if (uriB == null) {
            f2b.o(str2, "get bitmap path ,uri is null");
            return "";
        }
        f2b.o(str2, "parse path begin");
        return DataCollection.CONTENT.equalsIgnoreCase(this.o.getScheme()) ? l(this.o) : "";
    }

    public final Uri k() throws IOException {
        Context contextA = jf8.a();
        File fileU = hp7.u(this.g, r, 100, true);
        Objects.requireNonNull(fileU);
        String path = fileU.getPath();
        f2b.c(q, "getBitmapPath, filePath :" + path);
        return m(contextA, new File(path));
    }

    public final String l(Uri uri) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = jf8.a().getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            } catch (Exception e) {
                f2b.g(q, "getDataColumn exception:" + e.getMessage());
                if (cursorQuery == null) {
                    return "";
                }
            }
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                if (cursorQuery == null) {
                    return "";
                }
                cursorQuery.close();
                return "";
            }
            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
            f2b.o(q, "getDataColumn success, s=" + string);
            cursorQuery.close();
            return string;
        } finally {
        }
    }

    public final Uri m(Context context, File file) {
        if (file == null || !file.exists()) {
            return null;
        }
        return FileProvider.getUriForFile(context, "com.heytap.health.international.sharefileprovider", file);
    }

    public final /* synthetic */ void n(aai aaiVar) throws Throwable {
        if (aaiVar.b() == null) {
            s(3);
        } else {
            iin.e(aaiVar.b());
            i();
        }
    }

    public final void o(ShareType shareType, Bitmap bitmap) {
        if (!wrc.e()) {
            Toast.makeText(jf8.a(), com.heytap.health.base.R$string.lib_base_network_error_and_tips, 0).show();
            return;
        }
        if (g()) {
            f2b.o(q, "share bitmap to sdk,share type is " + shareType);
            int i = b.a[shareType.ordinal()];
            if (i == 1) {
                ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fdi
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.i.t();
                    }
                });
            } else {
                if (i != 2) {
                    return;
                }
                ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.gdi
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        this.i.z();
                    }
                });
            }
        }
    }

    public final void p() {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType(FileSyncModel.TextMime);
        intent.putExtra("android.intent.extra.TEXT", this.k);
        intent.putExtra("android.intent.extra.SUBJECT", this.c);
        this.e.startActivity(Intent.createChooser(intent, ""));
    }

    public void q(int i, int i2, Intent intent) {
        this.m.d(i, i2, intent);
    }

    public void r() {
        this.m.e();
    }

    public final void s(int i) {
        new zde.d(this.e, 1).o(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).n(new a()).t();
    }

    public void t() {
        if (g()) {
            kgd kgdVar = this.p;
            if (kgdVar != null) {
                kgdVar.a(0);
            }
            ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.cdi
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) {
                    jdi.d(addVar);
                }
            }).D0(mqh.d()).h0(oc0.b()).p0().P0(kfh.b(this.e))).b(new a04() { // from class: com.oplus.aiunit.vision.ddi
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.n((aai) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.edi
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    f2b.g(jdi.q, "saveBitmap exception, message:" + ((Throwable) obj).getMessage());
                }
            });
        }
    }

    public void v(ShareType shareType, Bitmap bitmap) {
        o(shareType, bitmap);
    }

    public void w(String str) {
        if (g()) {
            f2b.c(q, "shareEntry");
            this.i = str;
            this.m.f();
        }
    }

    public void x(String str, String str2, String str3, String str4) {
        if (g()) {
            f2b.c(q, "shareEntry");
            this.j = str;
            this.l = str2;
            this.m.h(str3, str4);
        }
    }

    public void y(String str, String str2, String str3, String str4, String str5) {
        if (g()) {
            f2b.c(q, "shareEntry");
            this.i = str;
            this.j = str2;
            this.l = str3;
            this.m.h(str4, str5);
        }
    }

    public final void z() throws IOException {
        Uri uriK = k();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.STREAM", uriK);
        this.e.startActivity(Intent.createChooser(intent, ""));
    }
}
