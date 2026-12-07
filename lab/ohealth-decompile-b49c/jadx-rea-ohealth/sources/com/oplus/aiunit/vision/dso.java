package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.wallet.NfcBaseActivity;
import com.oppo.lib.common.R;

/* loaded from: classes10.dex */
public class dso {

    public class a implements DialogInterface.OnClickListener {
        public final /* synthetic */ boolean i;
        public final /* synthetic */ Context j;

        public a(boolean z, Context context) {
            this.i = z;
            this.j = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            if (this.i) {
                ((NfcBaseActivity) this.j).finish();
            }
        }
    }

    public static boolean a() {
        if (lo4.managerApi.isCurrentConnected()) {
            return true;
        }
        jin.f(jf8.a()).n(jf8.a(), R.string.wallet_disconnect_error);
        return false;
    }

    public static String b() {
        return aso.a(lo4.managerApi.getCurrActiveMac()).P5();
    }

    public static void c(Context context, boolean z) {
        new COUIAlertDialogBuilder(context).setTitle(R.string.wallet_watch_nfc_error_title).setMessage(R.string.wallet_watch_nfc_error_des).setPositiveButton(R.string.sure, new a(z, context)).setCancelable(!z).show();
    }
}
