package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.health.wallet.entrance.ui.activities.AccessCardEntryActivity;
import com.heytap.health.wallet.model.response.PayCardInfo;
import com.oppo.lib.common.R;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes10.dex */
public class jh6 implements ou2 {
    public WeakReference<Context> a;

    public jh6(WeakReference<Context> weakReference) {
        this.a = weakReference;
    }

    @Override // com.oplus.aiunit.vision.ou2
    public int a() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.ou2
    public void b(List<PayCardInfo> list) throws Resources.NotFoundException {
        WeakReference<Context> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        if (list.size() >= 5) {
            d(this.a.get());
        } else {
            this.a.get().startActivity(new Intent(this.a.get(), (Class<?>) AccessCardEntryActivity.class));
        }
    }

    public final void d(Context context) throws Resources.NotFoundException {
        new COUIAlertDialogBuilder(context).setTitle(jf8.a().getString(R.string.entrance_card_up_limited, 5)).setPositiveButton(R.string.sure, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ih6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).show();
    }

    @Override // com.oplus.aiunit.vision.ou2
    public String getTitle() {
        return jf8.a().getString(R.string.entrance_card);
    }
}
