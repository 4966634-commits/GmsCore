package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.feq.FreqStrategyType;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.platform.usercenter.account.ams.ipc.support.AcIpcResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class fa {

    @Deprecated
    public static final String b = FreqStrategyType.SUCCESS.getValue();

    @Deprecated
    public static final String c = FreqStrategyType.FAIL.getValue();
    public final List<go9> a;

    public fa(List<go9> list) {
        if (list != null && !list.isEmpty()) {
            this.a = new ArrayList(list);
        } else {
            AcLogUtil.w("AcFreqController", "AcFreqController created with empty strategies");
            this.a = new ArrayList();
        }
    }

    public static fa c(Context context, String str, ho9 ho9Var, FreqStrategyType... freqStrategyTypeArr) {
        JSONObject jSONObjectC = ho9Var.c(context, str);
        ArrayList arrayList = new ArrayList();
        for (FreqStrategyType freqStrategyType : freqStrategyTypeArr) {
            go9 go9VarB = ho9Var.b(freqStrategyType, jSONObjectC, context);
            if (go9VarB != null) {
                arrayList.add(go9VarB);
            } else {
                AcLogUtil.w("AcFreqController", "Failed to create strategy: " + freqStrategyType);
            }
        }
        return new fa(arrayList);
    }

    public void a(String str, AcIpcResponse acIpcResponse) {
        Iterator<go9> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(str, acIpcResponse);
        }
    }

    public String b(String str) {
        for (go9 go9Var : this.a) {
            if (go9Var.d(str)) {
                AcLogUtil.i("AcFreqController", str + " request is interrupted by " + go9Var.b());
                return go9Var.b();
            }
        }
        Iterator<go9> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().c(str);
        }
        return null;
    }
}
