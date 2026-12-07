package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.db.CreationDatabase;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watchface.utils.RsWfPacker;
import java.io.File;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class h6 {
    public zb4 a = c();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(String str, add addVar) throws Throwable {
        List<dc4> listW = CreationDatabase.g().f().w(this.a.c(), str);
        hnp.a("AbsDefaultResLoader", "[onLoad] creationRecords " + listW);
        if (listW == null || listW.size() == 0) {
            b(str);
        }
        addVar.onNext(Boolean.TRUE);
    }

    public void b(String str) throws Throwable {
        u51 u51VarG = onp.l().g();
        List<w51> list = u51VarG.f().a().c().get(this.a.b());
        if (list == null) {
            hnp.g("AbsDefaultResLoader", "defaultCreations = null");
            return;
        }
        Context contextA = jf8.a();
        String strA = this.a.a();
        String strB = this.a.b();
        for (int size = list.size() - 1; size >= 0; size--) {
            String strA2 = list.get(size).a();
            File file = new File(strA + "/resource/" + strA2);
            if (!file.exists()) {
                file.mkdirs();
            }
            lp7.a(contextA, strB + "/resource/" + strA2, strA + "/resource/" + strA2);
            lp7.b(contextA, strB + "/resource/" + strA2 + ".png", strA + "/resource/" + strA2 + ".png");
            try {
                File file2 = new File(strA + "/zip");
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                String str2 = strA + "/resource" + File.separator + strA2;
                if (u51VarG.p()) {
                    RsWfPacker.b().a(str2, strA + "/zip/" + strA2 + ".bin");
                } else {
                    zrd.y(str2, strA + "/zip/" + strA2 + ".zip");
                }
            } catch (Exception e) {
                hnp.g("AbsDefaultResLoader", "zipFolder = exception " + e.getMessage());
            }
            String str3 = strA + "/resource" + File.separator + strA2 + ".png";
            dc4 dc4Var = new dc4();
            dc4Var.a = str;
            dc4Var.e = "";
            dc4Var.g = CreationDatabase.g().f().k() - 1;
            dc4Var.h = this.a.c();
            dc4Var.d = str3;
            dc4Var.c = "";
            dc4Var.b = strA2;
            CreationDatabase.g().f().o(dc4Var);
        }
    }

    @NonNull
    public abstract zb4 c();

    public ocd<Boolean> e(final String str, List<BaseWatchFaceBean> list) {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.g6
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.d(str, addVar);
            }
        });
    }
}
