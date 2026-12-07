package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.datasource.cache.CacheDataSink;
import com.customer.feedback.sdk.util.LogUtil;
import java.io.File;

/* loaded from: classes12.dex */
public class k7q implements Runnable {
    public final /* synthetic */ String i;
    public final /* synthetic */ d8q j;

    public k7q(String str, d8q d8qVar) {
        this.i = str;
        this.j = d8qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (new File(this.i).length() > CacheDataSink.DEFAULT_FRAGMENT_SIZE) {
                Context context = z6q.f;
                LogUtil.d("FeedbackHelper", String.format("customerLog %.2fM is oversize 5M,can't upload.", Float.valueOf((r1 / 1024) / 1024.0f)));
            } else {
                Context context2 = z6q.f;
                LogUtil.d("FeedbackHelper", "start upload customerLog.");
                this.j.a(f8q.a(this.i, false), q7q.d);
            }
        } catch (Exception e) {
            Context context3 = z6q.f;
            LogUtil.e("FeedbackHelper", "exceptionInfo:" + e);
        }
    }
}
