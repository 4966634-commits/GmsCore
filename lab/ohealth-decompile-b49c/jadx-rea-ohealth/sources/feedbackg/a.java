package feedbackg;

import android.view.View;

/* loaded from: classes12.dex */
public class a implements View.OnClickListener {
    public final /* synthetic */ feedbacke i;

    public a(feedbacke feedbackeVar) {
        this.i = feedbackeVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.i.k.a();
        this.i.dismiss();
    }
}
