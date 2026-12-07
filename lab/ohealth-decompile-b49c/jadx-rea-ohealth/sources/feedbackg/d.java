package feedbackg;

import android.content.DialogInterface;

/* loaded from: classes12.dex */
public class d implements DialogInterface.OnCancelListener {
    public final /* synthetic */ feedbacke i;

    public d(feedbacke feedbackeVar) {
        this.i = feedbackeVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        feedbacke feedbackeVar = this.i;
        feedbackeVar.j = null;
        feedbackeVar.l = null;
    }
}
