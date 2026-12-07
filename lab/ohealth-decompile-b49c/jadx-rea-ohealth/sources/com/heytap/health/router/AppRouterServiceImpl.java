package com.heytap.health.router;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.app.AppRouterService;
import com.heytap.health.main.protocol.ProtocolCheckUpdateHelper;
import com.heytap.health.statement.userset.UserSetRegionListActivity;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f8o;
import com.oplus.aiunit.vision.j63;
import com.oplus.aiunit.vision.jrg;
import com.oplus.aiunit.vision.nl0;

@Route(path = "/app/AppRouterServiceImpl")
/* loaded from: classes11.dex */
public class AppRouterServiceImpl implements AppRouterService {
    public Context i;

    @Override // com.heytap.health.base.app.AppRouterService
    public void A(Activity activity) {
        new ProtocolCheckUpdateHelper().p(activity);
    }

    @Override // com.heytap.health.base.app.AppRouterService
    public void E0(Activity activity, DialogInterface.OnClickListener onClickListener) {
        jrg.a(activity, onClickListener);
    }

    @Override // com.heytap.health.base.app.AppRouterService
    public void X0(Activity activity, String str) {
        j63.h(activity, bm.a().f());
    }

    @Override // com.heytap.health.base.app.AppRouterService
    public int d3(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) UserSetRegionListActivity.class);
        intent.putExtra("finish_with_result", true);
        intent.putExtra("selected_country_code", str);
        activity.startActivityForResult(intent, 4000);
        return 4000;
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        this.i = context;
    }

    @Override // com.heytap.health.base.app.AppRouterService
    public String u0() throws Throwable {
        String strA = nl0.a(this.i);
        String strA2 = f8o.a(this.i, strA);
        f2b.c("AppRouterServiceImpl", "getCurrentCountryName =" + strA + " name=" + strA2);
        return strA2;
    }
}
