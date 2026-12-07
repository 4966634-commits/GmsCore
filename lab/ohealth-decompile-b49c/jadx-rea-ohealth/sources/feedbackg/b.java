package feedbackg;

import android.view.View;

/* loaded from: classes12.dex */
public class b implements View.OnClickListener {
    public final /* synthetic */ feedbacke i;

    public b(feedbacke feedbackeVar) {
        this.i = feedbackeVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.i.j.a();
        this.i.dismiss();
    }
}
