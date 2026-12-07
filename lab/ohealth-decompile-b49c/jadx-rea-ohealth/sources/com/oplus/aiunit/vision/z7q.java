package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.media3.datasource.cache.CacheDataSink;
import com.customer.feedback.sdk.util.LogUtil;
import java.io.File;

/* loaded from: classes12.dex */
public class z7q implements Runnable {
    public final /* synthetic */ String i;
    public final /* synthetic */ d8q j;

    public z7q(d8q d8qVar, String str) {
        this.j = d8qVar;
        this.i = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strB;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            x7q x7qVar = x7q.d;
            x7qVar.getClass();
            synchronized (x7q.d) {
                try {
                    String str = x7qVar.a;
                    strB = str != null ? s7q.b(str, jCurrentTimeMillis, CacheDataSink.DEFAULT_FRAGMENT_SIZE) : "";
                } finally {
                }
            }
            if (TextUtils.isEmpty(strB)) {
                LogUtil.d("feedbackc.feedbackh", "file is not exists");
                return;
            }
            File file = new File(strB);
            float length = file.length() / 1024.0f;
            if (file.exists() && length != 0.0f) {
                LogUtil.d("feedbackc.feedbackh", "file upload size is " + length);
                byte[] bArrA = this.j.a(strB, this.i);
                file.delete();
                if (bArrA == null) {
                    LogUtil.d("feedbackc.feedbackh", "buf after return  = null");
                    return;
                }
                LogUtil.d("feedbackc.feedbackh", "upload log return json = " + new String(bArrA, "UTF-8"));
                return;
            }
            LogUtil.d("feedbackc.feedbackh", "file is not exists or file hasn't content!");
        } catch (Exception unused) {
            LogUtil.e("feedbackc.feedbackh", "startUpload Exception");
        }
    }
}
