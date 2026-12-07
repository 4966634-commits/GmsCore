package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import com.heytap.health.base.task.ThreadUtils;
import java.io.File;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public abstract class cfi {
    public boolean a = false;
    public WeakReference<AppCompatActivity> b;

    public cfi(AppCompatActivity appCompatActivity) {
        this.b = new WeakReference<>(appCompatActivity);
    }

    public abstract Uri b();

    public abstract String c();

    @Nullable
    public Uri d(String str) {
        if (this.b.get() == null) {
            f2b.o("ShareType", "activity has Recycle");
            return null;
        }
        AppCompatActivity appCompatActivity = this.b.get();
        File file = new File(str);
        if (file.exists()) {
            return FileProvider.getUriForFile(appCompatActivity, "com.heytap.health.international.sharefileprovider", file);
        }
        f2b.g("ShareType", "file for sharing is not exists");
        return null;
    }

    public final /* synthetic */ void e() {
        if (!wrc.e()) {
            Toast.makeText(jf8.a(), com.heytap.health.base.R$string.lib_base_network_error_and_tips, 0).show();
            return;
        }
        if (this.b.get() == null) {
            f2b.g("ShareType", "activity == null!");
            return;
        }
        if (TextUtils.isEmpty(c())) {
            f2b.g("ShareType", "ShareType == null!");
            return;
        }
        if (b() == null) {
            f2b.g("ShareType", "saveUri == null!");
            return;
        }
        AppCompatActivity appCompatActivity = this.b.get();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", b());
        intent.setType(c());
        if (this instanceof ebe) {
            intent.addFlags(268435457);
        }
        appCompatActivity.startActivity(Intent.createChooser(intent, ""));
    }

    public void f() {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.bfi
            @Override // java.lang.Runnable
            public final void run() {
                this.i.e();
            }
        });
    }
}
