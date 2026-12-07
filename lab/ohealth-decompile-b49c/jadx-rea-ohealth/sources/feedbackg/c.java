package feedbackg;

import android.content.DialogInterface;
import android.view.KeyEvent;

/* loaded from: classes12.dex */
public class c implements DialogInterface.OnKeyListener {
    public final /* synthetic */ feedbacke i;

    public c(feedbacke feedbackeVar) {
        this.i = feedbackeVar;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4 || keyEvent.getAction() != 0) {
            return false;
        }
        this.i.l.a();
        return false;
    }
}
