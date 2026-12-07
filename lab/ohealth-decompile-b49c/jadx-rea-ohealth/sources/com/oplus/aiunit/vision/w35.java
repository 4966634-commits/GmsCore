package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public class w35 {
    public static final pa4 c = new pa4();
    public static final String d = d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");
    public static final String e = d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");
    public static final ltn<CrashlyticsReport, byte[]> f = new ltn() { // from class: com.oplus.aiunit.vision.v35
        @Override // com.oplus.aiunit.vision.ltn
        public final Object apply(Object obj) {
            return w35.c.M((CrashlyticsReport) obj).getBytes(Charset.forName("UTF-8"));
        }
    };
    public final cxg a;
    public final ltn<CrashlyticsReport, byte[]> b;

    public w35(cxg cxgVar, ltn<CrashlyticsReport, byte[]> ltnVar) {
        this.a = cxgVar;
        this.b = ltnVar;
    }

    public static w35 b(Context context, c8i c8iVar, pfd pfdVar) {
        run.f(context);
        fun funVarG = run.c().g(new v52(d, e));
        hx6 hx6VarB = hx6.b("json");
        ltn<CrashlyticsReport, byte[]> ltnVar = f;
        return new w35(new cxg(funVarG.a("FIREBASE_CRASHLYTICS_REPORT", CrashlyticsReport.class, hx6VarB, ltnVar), c8iVar.a(), pfdVar), ltnVar);
    }

    public static String d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    @NonNull
    public nkm<va4> c(@NonNull va4 va4Var, boolean z) {
        return this.a.i(va4Var, z).a();
    }
}
