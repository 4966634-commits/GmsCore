package com.heytap.health.watchpair.watchconnect.devicenocloud;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.watchconnect.devicenocloud.a;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.o06;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.tg0;
import com.oplus.aiunit.vision.uy6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class DetailDeviceInfoHelper {
    public static HashMap<String, Integer> a = new HashMap<>();
    public static HashMap<String, Map<String, Integer>> b = new HashMap<>();

    public class a implements odd<o06> {
        public o06 a = new o06();
        public final /* synthetic */ String b;
        public final /* synthetic */ Context c;

        public a(String str, Context context) {
            this.b = str;
            this.c = context;
        }

        @Override // com.oplus.aiunit.vision.odd
        public void a(add<o06> addVar) throws Exception {
            List<com.heytap.health.watchpair.watchconnect.devicenocloud.a> listC = DetailDeviceInfoHelper.c();
            if (listC == null || listC.size() == 0) {
                addVar.onError(new Throwable("parse config json failed"));
                return;
            }
            DetailDeviceInfoHelper.d();
            Iterator<com.heytap.health.watchpair.watchconnect.devicenocloud.a> it = listC.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                com.heytap.health.watchpair.watchconnect.devicenocloud.a next = it.next();
                if (TextUtils.equals(this.b, next.b())) {
                    a.C0459a c0459aA = next.a();
                    this.a.c(c0459aA.a());
                    ArrayList arrayList = new ArrayList();
                    this.a.d(arrayList);
                    List<a.b> listB = c0459aA.b();
                    int size = listB.size();
                    for (int i = 0; i < size; i++) {
                        a.b bVar = listB.get(i);
                        o06.b bVar2 = new o06.b();
                        bVar2.g(bVar.c());
                        bVar2.f(bVar.a());
                        String string = "empty".equals(bVar.b()) ? " " : this.c.getResources().getString(((Integer) DetailDeviceInfoHelper.a.get(bVar.b())).intValue());
                        if (string != null) {
                            bVar2.h(string);
                        } else {
                            bVar2.h(bVar.d());
                        }
                        arrayList.add(bVar2);
                    }
                }
            }
            addVar.onNext(this.a);
        }
    }

    public static ocd<o06> b(Context context, String str) {
        return ocd.q(new a(str, context));
    }

    public static List<com.heytap.health.watchpair.watchconnect.devicenocloud.a> c() {
        Gson gson = new Gson();
        ArrayList arrayList = new ArrayList();
        try {
            return (List) gson.fromJson(uy6.a(jf8.a(), tg0.P), new TypeToken<List<com.heytap.health.watchpair.watchconnect.devicenocloud.a>>() { // from class: com.heytap.health.watchpair.watchconnect.devicenocloud.DetailDeviceInfoHelper.2
            }.getType());
        } catch (Exception e) {
            gp4.b("DeviceInfoHelper", e.getMessage());
            return arrayList;
        }
    }

    public static HashMap<String, Integer> d() {
        a.put("elegant_black", Integer.valueOf(R$string.elegant_black));
        a.put("pink_gold", Integer.valueOf(R$string.pink_gold));
        a.put("silver_mist", Integer.valueOf(R$string.silver_mist_i));
        a.put("obsidian_black", Integer.valueOf(R$string.obsidian_black));
        a.put("glossy_gold", Integer.valueOf(R$string.glossy_gold));
        a.put("quiet_night", Integer.valueOf(R$string.quiet_night));
        a.put("quicksand_gold", Integer.valueOf(R$string.quicksand_gold));
        a.put("clear_cloud_blue", Integer.valueOf(R$string.clear_cloud_blue));
        a.put("quiet_night_band2", Integer.valueOf(R$string.quiet_night_band2));
        a.put("oppo_watch_black", Integer.valueOf(R$string.oppo_watch_black));
        a.put("oppo_watch_radiant", Integer.valueOf(R$string.oppo_watch_radiant));
        a.put("oplus_watch_black", Integer.valueOf(R$string.oplus_watch_black));
        a.put("oplus_watch_radiant", Integer.valueOf(R$string.oplus_watch_radiant));
        a.put("oplus_watch_blue", Integer.valueOf(R$string.oplus_watch_blue));
        a.put("bagel_watch_black", Integer.valueOf(R$string.bagel_watch_black));
        a.put("bagel_watch_radiant", Integer.valueOf(R$string.bagel_watch_radiant));
        a.put("starriver_watch_black", Integer.valueOf(R$string.starriver_watch_black));
        a.put("starriver_watch_blue", Integer.valueOf(R$string.starriver_watch_blue));
        a.put("chilie_watch_black", Integer.valueOf(R$string.chilie_watch_black));
        a.put("chilie_watch_blue", Integer.valueOf(R$string.chilie_watch_blue));
        return a;
    }
}
