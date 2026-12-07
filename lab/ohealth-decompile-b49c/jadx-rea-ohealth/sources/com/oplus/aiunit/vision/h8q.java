package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import feedbackg.feedbacke;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class h8q {
    public static final HashMap<String, Integer> d = new HashMap<>();
    public FeedbackActivity a;
    public a b;
    public feedbacke c;

    public interface a {
    }

    public h8q(FeedbackActivity feedbackActivity, a aVar) {
        this.a = feedbackActivity;
        this.b = aVar;
    }

    @SuppressLint({"NewApi"})
    public void a() {
        ArrayList arrayList = new ArrayList();
        for (String str : d.keySet()) {
            if (this.a.checkSelfPermission(str) != 0) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            this.a.requestPermissions((String[]) arrayList.toArray(new String[arrayList.size()]), 1001);
            this.a.b = true;
        } else {
            a aVar = this.b;
            if (aVar != null) {
                FeedbackActivity.this.feedbackc();
            }
        }
    }
}
