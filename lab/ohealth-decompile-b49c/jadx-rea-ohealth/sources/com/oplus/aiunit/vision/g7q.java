package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.activity.FeedbackActivity;
import feedbackg.feedbacke;

/* loaded from: classes12.dex */
public class g7q implements feedbacke.c {
    public final /* synthetic */ FeedbackActivity a;

    public g7q(FeedbackActivity feedbackActivity) {
        this.a = feedbackActivity;
    }

    @Override // feedbackg.feedbacke.c
    public void a() {
        this.a.feedbackj.feedbacka(0);
        this.a.feedbackr.sendEmptyMessageDelayed(112, 1000L);
    }
}
