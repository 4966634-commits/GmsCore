package com.heytap.health.settings.watch.warranty;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.health.connect.client.records.metadata.DeviceTypes;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.oplus.aiunit.vision.bo2;
import com.oplus.aiunit.vision.ci3;
import com.oplus.aiunit.vision.f1h;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hso;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nz6;
import com.oplus.aiunit.vision.oz6;
import com.oplus.aiunit.vision.yo2;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.NoSuchPaddingException;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class WarrantyCardRepository {
    public final String a = "WarrantyCardManager";

    public static class a {
        public String a;
        public String b;
        public String c;
        public String d;
    }

    public final oz6 a(String str) {
        if (TextUtils.isEmpty(str)) {
            f2b.c("WarrantyCardManager", "Old logic: Account area");
            return oz6.a();
        }
        String upperCase = str.trim().toUpperCase();
        f2b.c("WarrantyCardManager", "New logic: Account area");
        return oz6.b(upperCase);
    }

    public final Map<String, String> b(String str, String str2, oz6 oz6Var) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        nz6 nz6Var = new nz6(oz6Var);
        HashMap map = new HashMap();
        map.put("appId", nz6Var.d());
        map.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
        String strC = nz6Var.c(str2);
        if (strC != null) {
            map.put(TtmlNode.TAG_BODY, strC.replace(" ", "").replaceAll("\n", ""));
        }
        return nz6Var.a(str, map);
    }

    public final hso c(String str) {
        return (hso) k3h.h(hso.class, str);
    }

    public List<UserDeviceInfo> d() {
        return lo4.managerApi.getBoundDeviceInfos();
    }

    @SuppressLint({"CheckResult"})
    public void e(String str, int i, String str2, final ci3<Integer> ci3Var) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        oz6 oz6VarA = a(str2);
        final nz6 nz6Var = new nz6(oz6VarA);
        JsonObject jsonObject = new JsonObject();
        if (!TextUtils.isEmpty(str)) {
            jsonObject.addProperty(DBTableConstants.DBWeightBodyFatTable.SN, str);
        }
        jsonObject.addProperty("type", Integer.valueOf(i));
        Map<String, String> mapB = b("/api/watch/get", jsonObject.toString(), oz6VarA);
        f2b.o("WarrantyCardManager", "queryRegisterState->Begin->esaHelper.getAppId() == " + nz6Var.d());
        c(str2).a(mapB).h(new yo2<String>() { // from class: com.heytap.health.settings.watch.warranty.WarrantyCardRepository.1
            @Override // com.oplus.aiunit.vision.yo2
            public void onFailure(@NotNull bo2<String> bo2Var, @NotNull Throwable th) {
                f2b.c("WarrantyCardManager", "Query warranty card info fail, error:" + th.getMessage() + ", Url:" + bo2Var.request().url());
                ci3Var.onResult(-1);
            }

            @Override // com.oplus.aiunit.vision.yo2
            public void onResponse(@NotNull bo2<String> bo2Var, @NotNull f1h<String> f1hVar) {
                if (!f1hVar.f()) {
                    try {
                        f2b.c("WarrantyCardManager", "Query register state fail, response=" + nz6Var.b(f1hVar.d().string()));
                    } catch (Exception unused) {
                    }
                    ci3Var.onResult(-1);
                    return;
                }
                try {
                    f2b.o("WarrantyCardManager", "queryRegisterState->end->esaHelper.getAppId() == " + nz6Var.d());
                    String strB = nz6Var.b(f1hVar.a());
                    f2b.o("WarrantyCardManager", "Query warranty card result:" + strB);
                    ApiResponse apiResponse = (ApiResponse) new Gson().fromJson(strB, new TypeToken<ApiResponse<List<a>>>() { // from class: com.heytap.health.settings.watch.warranty.WarrantyCardRepository.1.1
                    }.getType());
                    if (!apiResponse.isSuccess()) {
                        ci3Var.onResult(-1);
                        return;
                    }
                    if (apiResponse.getData() != null && ((List) apiResponse.getData()).size() != 0) {
                        ci3Var.onResult(1);
                        return;
                    }
                    ci3Var.onResult(0);
                } catch (Throwable unused2) {
                    ci3Var.onResult(-1);
                }
            }
        });
    }

    @SuppressLint({"CheckResult"})
    public void f(a aVar, int i, String str, final ci3<Boolean> ci3Var) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", Integer.valueOf(i));
        jsonObject.addProperty(DBTableConstants.DBWeightBodyFatTable.SN, aVar.b);
        jsonObject.addProperty("code", aVar.a);
        jsonObject.addProperty(DBTableConstants.UserBoundDeviceTable.IMEI, aVar.a);
        jsonObject.addProperty("modelName", aVar.c);
        jsonObject.addProperty("softwareVersion", aVar.d);
        Map<String, String> mapB = b("/api/watch/submit", jsonObject.toString(), a(str));
        StringBuilder sb = new StringBuilder();
        sb.append("Start register warranty card, deviceType=");
        sb.append(i == 100 ? DeviceTypes.WATCH : "BAND");
        sb.append(" deviceSn=");
        sb.append(aVar.b);
        sb.append(", imei:");
        sb.append(aVar.a);
        f2b.c("WarrantyCardManager", sb.toString());
        c(str).b(mapB).h(new yo2<String>() { // from class: com.heytap.health.settings.watch.warranty.WarrantyCardRepository.2
            @Override // com.oplus.aiunit.vision.yo2
            public void onFailure(@NotNull bo2<String> bo2Var, @NotNull Throwable th) {
                ci3Var.onResult(Boolean.FALSE);
            }

            @Override // com.oplus.aiunit.vision.yo2
            public void onResponse(@NotNull bo2<String> bo2Var, @NotNull f1h<String> f1hVar) {
                if (!f1hVar.f()) {
                    ci3Var.onResult(Boolean.FALSE);
                    return;
                }
                try {
                    String strB = new nz6(oz6.a()).b(f1hVar.a());
                    f2b.o("WarrantyCardManager", "Register card result:" + strB);
                    ci3Var.onResult(Boolean.valueOf(((ApiResponse) new Gson().fromJson(strB, new TypeToken<ApiResponse<String>>() { // from class: com.heytap.health.settings.watch.warranty.WarrantyCardRepository.2.1
                    }.getType())).isSuccess()));
                } catch (Throwable unused) {
                    ci3Var.onResult(Boolean.FALSE);
                }
            }
        });
    }
}
