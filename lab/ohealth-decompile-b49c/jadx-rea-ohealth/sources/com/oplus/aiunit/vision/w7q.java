package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.oplus.aiunit.vision.z6q;
import feedbackg.feedbacke;

/* loaded from: classes12.dex */
public class w7q implements feedbacke.c {
    public final /* synthetic */ FeedbackActivity a;

    public w7q(FeedbackActivity feedbackActivity) {
        this.a = feedbackActivity;
    }

    @Override // feedbackg.feedbacke.c
    public void a() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences sharedPreferencesA = i8q.a(this.a);
        if (sharedPreferencesA != null && (editorEdit = sharedPreferencesA.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("key_privacy_behavior_agree", true)) != null) {
            editorPutBoolean.apply();
        }
        z6q.d dVar = this.a.feedbacks;
        if (dVar != null) {
            dVar.returnNetworkStatus(true);
        }
        z6q.c cVar = this.a.feedbackt;
        if (cVar != null) {
            cVar.a(true);
        }
        this.a.feedbackd();
        FeedbackActivity feedbackActivity = this.a;
        feedbackActivity.feedbacks = null;
        feedbackActivity.feedbackt = null;
    }
}
