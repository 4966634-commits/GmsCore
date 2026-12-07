package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.settings.R$array;
import com.heytap.health.sport.services.SportRecommendService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Properties;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class q7i implements t6i {
    public Context i;
    public v6i j;
    public String k;

    public q7i(Context context, v6i v6iVar) {
        this.i = context;
        this.j = v6iVar;
    }

    public static /* synthetic */ void b() {
        dxg.f("40202");
        u1.c().a("/operation/weekreport/reportlist/WeeklyListActivity").navigation();
    }

    @Override // com.oplus.aiunit.vision.t6i
    public void C() {
        if (xye.f()) {
            xye.g(new iv9() { // from class: com.oplus.aiunit.vision.p7i
                @Override // com.oplus.aiunit.vision.iv9
                public final void a() {
                    q7i.b();
                }
            });
            xye.i();
        } else {
            dxg.f("40202");
            u1.c().a("/operation/weekreport/reportlist/WeeklyListActivity").navigation();
        }
    }

    public final int O() {
        return R$array.settings_items_overseas_third;
    }

    public final String Z() {
        return "setting_item_overseas_third.properties";
    }

    @Override // com.oplus.aiunit.vision.t6i
    public void destroy() {
        this.j.q8(false);
    }

    @Override // com.oplus.aiunit.vision.t6i
    public void e() {
        if (!wrc.f(this.i)) {
            iin.e(this.i.getString(com.heytap.health.settings.R$string.settings_upgrade_network_error));
            return;
        }
        this.j.q8(false);
        Context context = this.i;
        al0.d(context, context.getPackageName());
    }

    public final void o0(List<i7i> list) {
        RegionUtils.AccountRegion accountRegionB = nl0.b(this.i);
        p0(list, "sign_out");
        if (nl0.f()) {
            p0(list, "privacy_data");
        }
        Object objNavigation = u1.c().a("/recommend/SportRecommendService").navigation();
        if (!(objNavigation instanceof SportRecommendService) || !((SportRecommendService) objNavigation).Z3()) {
            p0(list, "ai_trainer");
        }
        f2b.c("SettingPresenter", "removeExcessItems() called with: list = [" + list + "] oplus=" + ((xim.E() || xim.I() || xim.C()) ? false : true));
        if (!nl0.d() && accountRegionB != RegionUtils.AccountRegion.SG) {
            p0(list, "help_feedback");
        }
        if ((!nl0.d() && accountRegionB != RegionUtils.AccountRegion.SG) || !bm.a().isLogin()) {
            p0(list, "user_experience_plan");
        }
        q0(list);
    }

    public final void p0(List<i7i> list, String str) {
        Iterator<i7i> it = list.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(str, it.next().b())) {
                it.remove();
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.t6i
    public void pause() {
    }

    public final void q0(List<i7i> list) {
        ListIterator<i7i> listIterator = list.listIterator();
        i7i i7iVar = null;
        while (listIterator.hasNext()) {
            i7i next = listIterator.next();
            if (i7iVar != null && i7iVar.f() == next.f() && next.f() == 1) {
                listIterator.remove();
            }
            i7iVar = next;
        }
        while (listIterator.hasPrevious() && listIterator.previous().f() == 1) {
            listIterator.remove();
        }
    }

    public final List<i7i> r0(@Nullable String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray(DataCollection.CONTENT);
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    i7i i7iVar = new i7i();
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    int iOptInt = jSONObjectOptJSONObject.optInt("type");
                    String strOptString = jSONObjectOptJSONObject.optString("id");
                    String strOptString2 = jSONObjectOptJSONObject.optString("iconRes");
                    String strOptString3 = jSONObjectOptJSONObject.optString(DBHealthReviewPlan.TITLE);
                    boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("redDot");
                    String strOptString4 = jSONObjectOptJSONObject.optString("subText");
                    boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("arrow");
                    String strOptString5 = jSONObjectOptJSONObject.optString("textColor");
                    i7iVar.t(iOptInt);
                    i7iVar.n(strOptString);
                    i7iVar.m(strOptString2);
                    i7iVar.s(strOptString3);
                    i7iVar.p(zOptBoolean);
                    i7iVar.q(strOptString4);
                    i7iVar.k(zOptBoolean2);
                    if (TextUtils.isEmpty(strOptString5)) {
                        strOptString5 = "#FF000000";
                    }
                    i7iVar.r(strOptString5);
                    arrayList.add(i7iVar);
                }
            } catch (JSONException e) {
                f2b.g("SettingPresenter", e.getMessage());
            }
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.t6i
    public void resume() {
        bm.a().r();
    }

    @Override // com.oplus.aiunit.vision.bd1
    public void start() throws Resources.NotFoundException, IOException {
        List<i7i> listU = u();
        o0(listU);
        f2b.o("SettingPresenter", "start | item size=" + listU.size());
        this.j.v(listU);
        String strH = ml0.h();
        this.k = strH;
        this.j.H1(strH, false);
        this.j.Z9(xim.i());
    }

    public final List<i7i> u() throws Resources.NotFoundException, IOException {
        String strZ = Z();
        f2b.o("SettingPresenter", "generateSettingItems | name=" + strZ);
        Properties propertiesA = k1f.a(this.i, strZ);
        List<i7i> listR0 = r0(propertiesA == null ? null : propertiesA.getProperty("settingItems"));
        String[] stringArray = this.i.getResources().getStringArray(O());
        int size = listR0.size();
        int length = stringArray.length;
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            if (listR0.get(i2).f() != 1 && (i = i + 1) < length) {
                f2b.o("SettingPresenter", "current length less than title size");
                String str = stringArray[i];
                listR0.get(i2).s(str);
                if (this.i.getString(com.heytap.health.settings.R$string.settings_privacy_reset_permission_granted).equals(str)) {
                    listR0.get(i2).q(this.i.getString(com.heytap.health.settings.R$string.settings_privacy_reset_permission_granted_tips));
                }
            }
        }
        return listR0;
    }
}
