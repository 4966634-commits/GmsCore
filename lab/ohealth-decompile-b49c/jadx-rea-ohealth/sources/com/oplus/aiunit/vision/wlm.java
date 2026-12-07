package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.log.dto.TraceConfigDto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class wlm {
    public static String a(TraceConfigDto traceConfigDto) throws JSONException {
        if (traceConfigDto == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.EXTRA_INTENT_ACTION, "enable_log_upload");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("traceId", traceConfigDto.getTraceId());
            jSONObject2.put(DBTableConstants.UserBoundDeviceTable.IMEI, traceConfigDto.getPhyid());
            jSONObject2.put("openId", traceConfigDto.getOpenid());
            jSONObject2.put("registrationId", "");
            jSONObject2.put("beginTime", traceConfigDto.getBeginTime());
            jSONObject2.put("endTime", traceConfigDto.getEndTime());
            jSONObject2.put(StravaActivity.FORCE, traceConfigDto.getForce());
            jSONObject2.put("tracePkg", traceConfigDto.getTracePkg());
            jSONObject2.put(DBPhysicalMentalAchievement.LEVEL, traceConfigDto.getLevel());
            jSONObject2.put("console", traceConfigDto.getConsole());
            jSONObject2.put("maxLogSize", traceConfigDto.getMaxLogSize());
            jSONObject2.put("configurationChecks", traceConfigDto.getTimesPerDay());
            jSONObject2.put("maxLogInCache", traceConfigDto.getQueueSize());
            jSONObject2.put("nearxTraceSimpleRate", traceConfigDto.getSample());
            jSONObject2.put("keyWords", traceConfigDto.getKeyWords());
            jSONObject2.put("isUpload", traceConfigDto.getIsUploaded());
            jSONObject2.put(DBDataCollection.BUSINESS, traceConfigDto.getBusiness());
            jSONObject2.put("source", traceConfigDto.getSrc());
            jSONObject.put(DBDataCollection.CONTENT, jSONObject2);
            return jSONObject.toString();
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static TraceConfigDto b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            TraceConfigDto traceConfigDto = new TraceConfigDto();
            traceConfigDto.setTraceId(jSONObject.optLong("traceId"));
            traceConfigDto.setEncryClientId(jSONObject.optString("encryClientId"));
            traceConfigDto.setForce(jSONObject.optInt(StravaActivity.FORCE));
            traceConfigDto.setTracePkg(jSONObject.optString("tracePkg"));
            traceConfigDto.setBeginTime(jSONObject.optLong("beginTime"));
            traceConfigDto.setEndTime(jSONObject.optLong("endTime"));
            traceConfigDto.setExactMatchTracePkg(jSONObject.optInt("exactMatchTracePkg"));
            traceConfigDto.setLevel(jSONObject.optInt(DBPhysicalMentalAchievement.LEVEL));
            traceConfigDto.setConsole(jSONObject.optInt("console"));
            traceConfigDto.setMaxLogSize(jSONObject.optInt("maxLogSize"));
            traceConfigDto.setTimesPerDay(jSONObject.optInt("timesPerDay"));
            traceConfigDto.setSample(jSONObject.optInt("sample"));
            traceConfigDto.setKeyWords(jSONObject.optString("keyWords"));
            traceConfigDto.setCommons(jSONObject.optString("commons"));
            traceConfigDto.setBusiness(jSONObject.optString(DBDataCollection.BUSINESS));
            traceConfigDto.setSrc(1);
            return traceConfigDto;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static synchronized List<TraceConfigDto> c(String str) {
        TraceConfigDto traceConfigDtoB;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (traceConfigDtoB = b(jSONObjectOptJSONObject.toString())) != null) {
                    arrayList.add(traceConfigDtoB);
                }
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static void d(long j) throws JSONException {
        String strG = cnh.a().g("opush-nx-dto-");
        String str = "";
        String strH = TextUtils.isEmpty("") ? cnh.a().h("opush-nx-dto-" + strG, "") : "";
        if (TextUtils.isEmpty(strH)) {
            return;
        }
        ArrayList<TraceConfigDto> arrayList = new ArrayList();
        String[] strArrSplit = strH.split("#");
        if (strArrSplit.length > 0) {
            for (String str2 : strArrSplit) {
                TraceConfigDto traceConfigDtoH = h(str2);
                if (traceConfigDtoH != null && j == traceConfigDtoH.getTraceId()) {
                    Log.d("HLog_TaskUtils", "删除指定info 信息 : " + str2);
                } else if (traceConfigDtoH != null) {
                    Log.d("HLog_TaskUtils", "不需要删除指定info 信息 : " + str2);
                    arrayList.add(traceConfigDtoH);
                }
            }
            if (arrayList.size() > 0) {
                Log.d("HLog_TaskUtils", "不需要删除指定info 信息 : " + arrayList);
                for (TraceConfigDto traceConfigDto : arrayList) {
                    if (traceConfigDto != null) {
                        String strA = a(traceConfigDto);
                        if (!TextUtils.isEmpty(strA)) {
                            str = "#" + strA;
                        }
                    }
                }
                Log.e("HLog_TaskUtils", "删除后existPushInfo pkgName : " + strG + " ; content : " + str);
                cnh cnhVarA = cnh.a();
                StringBuilder sb = new StringBuilder();
                sb.append("opush-nx-dto-");
                sb.append(strG);
                cnhVarA.n(sb.toString(), str);
            }
        }
    }

    public static List<TraceConfigDto> e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("#");
        if (strArrSplit.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            TraceConfigDto traceConfigDtoH = h(str2);
            if (traceConfigDtoH != null) {
                arrayList.add(traceConfigDtoH);
            }
        }
        return arrayList;
    }

    public static boolean f(TraceConfigDto traceConfigDto, String str) {
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("#");
            if (strArrSplit.length > 0) {
                for (String str2 : strArrSplit) {
                    TraceConfigDto traceConfigDtoH = h(str2);
                    if (traceConfigDtoH != null && traceConfigDto.getTraceId() == traceConfigDtoH.getTraceId()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void g(List<TraceConfigDto> list, String str) throws JSONException {
        List<TraceConfigDto> listE;
        if (list == null || list.size() == 0 || (listE = e(str)) == null || listE.size() <= 0) {
            return;
        }
        for (TraceConfigDto traceConfigDto : listE) {
            if (traceConfigDto != null) {
                long traceId = traceConfigDto.getTraceId();
                Iterator<TraceConfigDto> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        d(traceId);
                        break;
                    } else {
                        TraceConfigDto next = it.next();
                        if (next == null || traceId != next.getTraceId()) {
                        }
                    }
                }
            }
        }
    }

    public static TraceConfigDto h(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!"enable_log_upload".equalsIgnoreCase(jSONObject.optString(Constants.EXTRA_INTENT_ACTION))) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(DBDataCollection.CONTENT);
            TraceConfigDto traceConfigDto = new TraceConfigDto();
            traceConfigDto.setTraceId(jSONObjectOptJSONObject.optInt("traceId"));
            traceConfigDto.setPhyid(jSONObjectOptJSONObject.optString(DBTableConstants.UserBoundDeviceTable.IMEI));
            traceConfigDto.setEncryClientId(jSONObjectOptJSONObject.optString("openId"));
            traceConfigDto.setBeginTime(jSONObjectOptJSONObject.optLong("beginTime"));
            traceConfigDto.setEndTime(jSONObjectOptJSONObject.optLong("endTime"));
            traceConfigDto.setForce(jSONObjectOptJSONObject.optInt(StravaActivity.FORCE));
            traceConfigDto.setTracePkg(jSONObjectOptJSONObject.optString("tracePkg"));
            traceConfigDto.setLevel(jSONObjectOptJSONObject.optInt(DBPhysicalMentalAchievement.LEVEL));
            traceConfigDto.setConsole(jSONObjectOptJSONObject.optInt("console"));
            traceConfigDto.setMaxLogSize(jSONObjectOptJSONObject.optInt("maxLogSize"));
            traceConfigDto.setTimesPerDay(jSONObjectOptJSONObject.optInt("configurationChecks"));
            traceConfigDto.setQueueSize(jSONObjectOptJSONObject.optInt("configurationChecks"));
            traceConfigDto.setSample(jSONObjectOptJSONObject.optInt("nearxTraceSimpleRate"));
            traceConfigDto.setKeyWords(jSONObjectOptJSONObject.optString("keyWords"));
            traceConfigDto.setBusiness(jSONObjectOptJSONObject.optString(DBDataCollection.BUSINESS));
            traceConfigDto.setIsUploaded(jSONObjectOptJSONObject.optInt("isUpload", 0));
            traceConfigDto.setSrc(jSONObjectOptJSONObject.optInt("source"));
            return traceConfigDto;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static void i(List<TraceConfigDto> list) throws JSONException {
        String strG = cnh.a().g("opush-nx-dto-");
        if (list == null || list.size() == 0) {
            cnh.a().n("opush-nx-dto-" + strG, "");
            return;
        }
        g(list, TextUtils.isEmpty("") ? cnh.a().h("opush-nx-dto-" + strG, "") : "");
        String strH = cnh.a().h("opush-nx-dto-" + strG, "");
        for (TraceConfigDto traceConfigDto : list) {
            if (!f(traceConfigDto, strH)) {
                traceConfigDto.setSrc(1);
                String strA = a(traceConfigDto);
                if (!TextUtils.isEmpty(strA)) {
                    strH = strH + "#" + strA;
                }
            }
        }
        if (TextUtils.isEmpty(strH)) {
            return;
        }
        Log.e("HLog_TaskUtils", "existPushInfo pkgName : " + strG + " ; content : " + strH);
        cnh cnhVarA = cnh.a();
        StringBuilder sb = new StringBuilder();
        sb.append("opush-nx-dto-");
        sb.append(strG);
        cnhVarA.n(sb.toString(), strH);
    }
}
