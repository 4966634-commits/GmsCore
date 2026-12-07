package com.heytap.health.healthecg.util;

import android.text.TextUtils;
import com.github.mikephil.charting.data.Entry;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengine.model.ECGRecord;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.po6;
import com.oplus.aiunit.vision.un6;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes10.dex */
public class ECGDataHelper {
    public static ArrayList<Entry> a(ECGRecord eCGRecord) {
        return b(eCGRecord, 1000.0f);
    }

    public static ArrayList<Entry> b(ECGRecord eCGRecord, float f) throws NumberFormatException {
        Map map;
        if (!TextUtils.isEmpty(eCGRecord.getData()) && (map = (Map) nk8.b(eCGRecord.getData(), new TypeToken<Map<String, String>>() { // from class: com.heytap.health.healthecg.util.ECGDataHelper.1
        }.getType())) != null) {
            String str = (String) map.get("ecg");
            if (str == null || str.length() <= 0) {
                return new ArrayList<>();
            }
            ArrayList<Entry> arrayList = new ArrayList<>();
            String[] strArrSplit = str.split(Consistents.CONTACT_DOS);
            int i = Integer.parseInt(strArrSplit[0]);
            float f2 = 0.0f;
            for (int i2 = i + 1; i2 < strArrSplit.length; i2 += i) {
                arrayList.add(new Entry(f2, Float.parseFloat(strArrSplit[i2])));
                f2 = (float) (f2 + 0.004d);
            }
            po6.b(arrayList, eCGRecord.getHand(), eCGRecord.getAvgHeartRate(), f, eCGRecord.getDeviceVersion());
            un6.a("ECGDataHelper", "已解析一次心电数据");
            return arrayList;
        }
        return new ArrayList<>();
    }
}
