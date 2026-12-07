package com.heytap.mspsdk.proxy;

import android.content.Context;
import android.text.TextUtils;
import androidx.navigation.NavInflater;
import com.heytap.mspsdk.log.MspLog;
import com.oplus.aiunit.vision.jkm;
import com.oplus.aiunit.vision.kkm;
import com.oplus.aiunit.vision.p2i;
import java.util.List;

/* loaded from: classes9.dex */
public class c implements kkm, p2i {
    public final com.heytap.mspsdk.core.b a;

    public c(com.heytap.mspsdk.core.b bVar) {
        this.a = bVar;
    }

    @Override // com.oplus.aiunit.vision.p2i
    public jkm b(Context context, List<jkm> list) {
        if (list != null && !list.isEmpty()) {
            for (jkm jkmVar : list) {
                if (TextUtils.equals(jkmVar.g(), this.a.h())) {
                    MspLog.iIgnore("ApiProxy", "filter target = " + jkmVar);
                    return jkmVar;
                }
            }
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.kkm
    public jkm c(Context context, jkm jkmVar) {
        String strG = jkmVar.g();
        com.heytap.mspsdk.core.b bVar = this.a;
        if (bVar != null) {
            strG = bVar.h();
        }
        String strF = jkmVar.f();
        String strE = jkmVar.e();
        if (!TextUtils.isEmpty(strF) && strF.contains(NavInflater.APPLICATION_ID_PLACEHOLDER)) {
            String strReplace = strF.replace(NavInflater.APPLICATION_ID_PLACEHOLDER, strG);
            MspLog.v("ApiProxy", "replace package = " + strReplace);
            return jkm.c(strG, strReplace);
        }
        if (TextUtils.isEmpty(strE)) {
            return jkmVar;
        }
        if (strE.contains(NavInflater.APPLICATION_ID_PLACEHOLDER)) {
            strE = strE.replace(NavInflater.APPLICATION_ID_PLACEHOLDER, strG);
            MspLog.v("ApiProxy", "replace package = " + strE);
        }
        return jkm.a(strG, strE);
    }
}
