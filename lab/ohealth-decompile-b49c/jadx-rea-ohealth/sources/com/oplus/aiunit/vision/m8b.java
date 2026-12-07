package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class m8b implements sr9 {
    @Override // com.oplus.aiunit.vision.sr9
    public void a(ls9 ls9Var, com.heytap.webview.extension.jsapi.a aVar, js9 js9Var, String str) {
        b(ls9Var.getActivity(), aVar.d(DBDataCollection.CONTENT));
        js9Var.b(new JSONObject());
    }

    public final void b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Toast.makeText(context.getApplicationContext(), str, 0).show();
    }
}
