package com.heytap.health.settings.me.setting;

import android.content.Context;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.setting.a;
import com.oplus.aiunit.vision.al0;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.u6i;
import com.oplus.aiunit.vision.w6i;
import com.oplus.aiunit.vision.wrc;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class b implements u6i {
    public Context i;
    public w6i j;
    public String k;
    public a.C0379a l;

    public b(Context context, w6i w6iVar) {
        this.i = context;
        this.j = w6iVar;
    }

    private void O(boolean z) {
        if (this.l.i() == z) {
            return;
        }
        this.l.k(z);
        w6i w6iVar = this.j;
        if (w6iVar != null) {
            w6iVar.u9(this.l);
        }
    }

    private String b(int i) {
        return this.i.getString(i);
    }

    private void u(String str, boolean z) {
        this.l.l(str);
        this.l.j("");
        this.l.k(z);
        w6i w6iVar = this.j;
        if (w6iVar != null) {
            w6iVar.u9(this.l);
        }
    }

    @Override // com.oplus.aiunit.vision.u6i
    public void destroy() {
        O(false);
    }

    @Override // com.oplus.aiunit.vision.u6i
    public void e() {
        if (!wrc.f(this.i)) {
            iin.e(this.i.getString(R$string.settings_upgrade_network_error));
            return;
        }
        O(false);
        Context context = this.i;
        al0.d(context, context.getPackageName());
    }

    @Override // com.oplus.aiunit.vision.u6i
    public void pause() {
    }

    @Override // com.oplus.aiunit.vision.u6i
    public void resume() {
    }

    @Override // com.oplus.aiunit.vision.bd1
    public void start() {
        ArrayList arrayList = new ArrayList();
        a aVar = new a();
        aVar.d(1);
        aVar.f(0);
        aVar.e(b(R$string.settings_user_agreement));
        arrayList.add(aVar);
        a aVar2 = new a();
        aVar2.d(2);
        aVar2.f(0);
        aVar2.e(b(R$string.settings_privacy_statement));
        arrayList.add(aVar2);
        a aVar3 = new a();
        aVar3.d(3);
        aVar3.f(0);
        aVar3.e(b(R$string.settings_health_cloud_sync));
        arrayList.add(aVar3);
        if (ml0.j()) {
            a aVar4 = new a();
            aVar4.d(4);
            aVar4.f(0);
            aVar4.e(b(R$string.settings_developer_model));
            arrayList.add(aVar4);
        }
        a.C0379a c0379a = new a.C0379a();
        this.l = c0379a;
        c0379a.d(5);
        this.l.f(1);
        this.l.e(b(R$string.settings_version_number));
        arrayList.add(this.l);
        a aVar5 = new a();
        aVar5.d(6);
        aVar5.f(2);
        aVar5.e(b(R$string.settings_clear_cache));
        arrayList.add(aVar5);
        this.j.v(arrayList);
        String strH = ml0.h();
        this.k = strH;
        u(strH, false);
    }
}
