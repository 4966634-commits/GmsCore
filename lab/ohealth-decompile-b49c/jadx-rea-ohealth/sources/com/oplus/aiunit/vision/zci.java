package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.media3.common.MimeTypes;
import com.cloud.sdk.cloudstorage.http.FileSyncModel;
import com.heytap.health.base.share.ShareType;
import com.oplus.aiunit.vision.jdi;
import java.io.File;

/* loaded from: classes8.dex */
public class zci {
    public static final String a = "zci";
    public static zci b;

    public static Uri b(File file) {
        StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().build());
        return Uri.parse("file://" + file.getAbsolutePath());
    }

    public static zci d() {
        if (b == null) {
            synchronized (zci.class) {
                try {
                    if (b == null) {
                        b = new zci();
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public void a(AppCompatActivity appCompatActivity) {
        new jdi.c(appCompatActivity).i().h();
    }

    public final jdi.c c(AppCompatActivity appCompatActivity, Bitmap bitmap) {
        jdi.c cVar = new jdi.c(appCompatActivity);
        cVar.l("image/*");
        cVar.j(bitmap);
        return cVar;
    }

    public void e(AppCompatActivity appCompatActivity, Bitmap bitmap, x9i x9iVar) {
        c(appCompatActivity, bitmap).m(x9iVar).i().t();
    }

    public void f(AppCompatActivity appCompatActivity, Bitmap bitmap, String str) {
        f2b.c(a, " shareBitmap");
        jdi.c cVar = new jdi.c(appCompatActivity);
        cVar.l("image/*");
        cVar.j(bitmap);
        cVar.i().w(str);
    }

    public void g(AppCompatActivity appCompatActivity, Bitmap bitmap, String str, String str2, String str3, String str4, String str5) {
        f2b.c(a, " shareBitmap");
        jdi.c cVar = new jdi.c(appCompatActivity);
        cVar.l("image/*");
        cVar.j(bitmap);
        cVar.i().y(str, str2, str3, str4, str5);
    }

    public void h(AppCompatActivity appCompatActivity, ShareType shareType, Bitmap bitmap, x9i x9iVar) {
        c(appCompatActivity, bitmap).m(x9iVar).i().v(shareType, bitmap);
    }

    public void i(Activity activity, String str, String str2) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType(FileSyncModel.TextMime);
        activity.startActivity(Intent.createChooser(intent, str2));
    }

    public void j(AppCompatActivity appCompatActivity, Bitmap bitmap, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            f2b.g(a, "url for sharing is empty");
            return;
        }
        jdi.c cVar = new jdi.c(appCompatActivity);
        cVar.l("url/*");
        cVar.j(bitmap);
        cVar.n(str);
        cVar.k(str2);
        cVar.o(str3);
        cVar.i().A();
    }

    public void k(AppCompatActivity appCompatActivity, String str) {
        File file = new File(str);
        if (!file.exists()) {
            f2b.g(a, "file for sharing is not exists");
            return;
        }
        ContentResolver contentResolver = appCompatActivity.getContentResolver();
        Uri uriB = null;
        try {
            Uri uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            Cursor cursorQuery = contentResolver.query(uri, new String[]{"_display_name", "_id"}, "_display_name = ? ", new String[]{file.getName()}, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToNext()) {
                        uriB = ContentUris.withAppendedId(uri, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")));
                    }
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        } catch (Exception e) {
            f2b.f(e.getMessage());
        }
        if (uriB == null) {
            uriB = b(file);
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", uriB);
        intent.setFlags(1);
        intent.setType(MimeTypes.VIDEO_MP4);
        appCompatActivity.startActivity(Intent.createChooser(intent, ""));
    }

    public void l(Activity activity, String str, String str2) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(activity, activity.getPackageName() + ".provider", new File(str)));
        intent.setFlags(1);
        intent.putExtra("android.intent.extra.TEXT", str2);
        intent.setType("application/zip");
        activity.startActivity(Intent.createChooser(intent, str2));
    }
}
