package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import java.util.Calendar;

/* loaded from: classes8.dex */
public class vci {
    public u9i a;
    public AppCompatActivity b;
    public AlertDialog c;

    public vci(u9i u9iVar, AppCompatActivity appCompatActivity) {
        this.a = u9iVar;
        this.b = appCompatActivity;
    }

    public final Uri b(Context context, Bitmap bitmap) {
        String strInsertImage;
        try {
            strInsertImage = MediaStore.Images.Media.insertImage(context.getContentResolver(), bitmap, "IMG" + Calendar.getInstance().getTime(), (String) null);
        } catch (Exception e) {
            f2b.h("ShareDialogHelper", "bitmapToUri " + e.getMessage(), e);
            strInsertImage = "";
        }
        f2b.o("ShareDialogHelper", "bitmapToUri | uriString=" + strInsertImage + " bitmap=" + this.a.getBitmap());
        if (TextUtils.isEmpty(strInsertImage)) {
            return null;
        }
        try {
            return Uri.parse(strInsertImage);
        } catch (Exception unused) {
            return null;
        }
    }

    public void c() {
        AlertDialog alertDialog = this.c;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.c.dismiss();
        this.c = null;
    }

    public void d(int i, int i2, Intent intent) {
    }

    public void e() {
    }

    public void f() {
        g(null);
    }

    public void g(Runnable runnable) {
        Uri uriB = b(this.b, this.a.getBitmap());
        boolean z = ContextCompat.checkSelfPermission(this.b, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        f2b.o("ShareDialogHelper", "showAlertDialog | hasWritePermission=" + z + " imgUri=" + uriB);
        if (!z && uriB == null) {
            ActivityCompat.requestPermissions(this.b, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4369);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", uriB);
        intent.setType("image/*");
        this.b.startActivity(Intent.createChooser(intent, ""));
    }

    public void h(final String str, final String str2) {
        g(new Runnable() { // from class: com.oplus.aiunit.vision.uci
            @Override // java.lang.Runnable
            public final void run() {
                dxg.h(str, str2);
            }
        });
    }
}
