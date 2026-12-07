package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.customer.feedback.sdk.widget.ContainerView;
import com.oplus.aiunit.vision.z6q;
import feedbackg.feedbacke;

/* loaded from: classes12.dex */
public class r7q implements feedbacke.b {
    public final /* synthetic */ FeedbackActivity a;

    public r7q(FeedbackActivity feedbackActivity) {
        this.a = feedbackActivity;
    }

    @Override // feedbackg.feedbacke.b
    public void a() {
        ContainerView containerView = this.a.feedbackj;
        if (containerView != null) {
            containerView.feedbacka(1);
        }
        z6q.d dVar = this.a.feedbacks;
        if (dVar != null) {
            dVar.returnNetworkStatus(false);
        }
        z6q.c cVar = this.a.feedbackt;
        if (cVar != null) {
            cVar.a(false);
        }
        this.a.finish();
        FeedbackActivity feedbackActivity = this.a;
        feedbackActivity.feedbacks = null;
        feedbackActivity.feedbackt = null;
    }
}
