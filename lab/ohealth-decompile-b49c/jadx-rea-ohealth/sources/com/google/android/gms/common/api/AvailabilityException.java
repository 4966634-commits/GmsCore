package com.google.android.gms.common.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.oplus.aiunit.vision.bg0;
import com.oplus.aiunit.vision.ise;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class AvailabilityException extends Exception {
    private final ArrayMap zaa;

    public AvailabilityException(@NonNull ArrayMap arrayMap) {
        this.zaa = arrayMap;
    }

    @NonNull
    public ConnectionResult getConnectionResult(@NonNull b<? extends a.d> bVar) {
        ArrayMap arrayMap = this.zaa;
        bg0<O> apiKey = bVar.getApiKey();
        Object obj = arrayMap.get(apiKey);
        String strB = apiKey.b();
        StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 58);
        sb.append("The given API (");
        sb.append(strB);
        sb.append(") was not part of the availability request.");
        ise.b(obj != null, sb.toString());
        return (ConnectionResult) ise.l((ConnectionResult) arrayMap.get(apiKey));
    }

    @Override // java.lang.Throwable
    @NonNull
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        ArrayMap arrayMap = this.zaa;
        boolean z = true;
        for (bg0 bg0Var : arrayMap.keySet()) {
            ConnectionResult connectionResult = (ConnectionResult) ise.l((ConnectionResult) arrayMap.get(bg0Var));
            z &= !connectionResult.isSuccess();
            String strB = bg0Var.b();
            String strValueOf = String.valueOf(connectionResult);
            StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 2 + strValueOf.length());
            sb.append(strB);
            sb.append(": ");
            sb.append(strValueOf);
            arrayList.add(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder();
        if (z) {
            sb2.append("None of the queried APIs are available. ");
        } else {
            sb2.append("Some of the queried APIs are unavailable. ");
        }
        sb2.append(TextUtils.join("; ", arrayList));
        return sb2.toString();
    }

    @NonNull
    public ConnectionResult getConnectionResult(@NonNull d<? extends a.d> dVar) {
        ArrayMap arrayMap = this.zaa;
        bg0<O> apiKey = dVar.getApiKey();
        Object obj = arrayMap.get(apiKey);
        String strB = apiKey.b();
        StringBuilder sb = new StringBuilder(String.valueOf(strB).length() + 58);
        sb.append("The given API (");
        sb.append(strB);
        sb.append(") was not part of the availability request.");
        ise.b(obj != null, sb.toString());
        return (ConnectionResult) ise.l((ConnectionResult) arrayMap.get(apiKey));
    }
}
