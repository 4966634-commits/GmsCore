package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.phycialmental.DBPhysicalMentalAchievement;
import com.heytap.health.dataShare.StravaActivity;
import com.heytap.log.dto.TraceConfigDto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ckc {
    public long a;
    public com.heytap.log.a c;
    public String d;
    public final String f;
    public final String g;
    public long b = 0;
    public boolean e = false;

    public ckc(com.heytap.log.a aVar, String str) {
        this.a = 604800000L;
        this.c = aVar;
        this.a = aVar.p().i() * 86400000;
        this.f = str;
        this.g = "opush-nx-dto-" + str;
        g();
    }

    public synchronized void a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (l(r(str))) {
                return;
            }
            if (TextUtils.isEmpty(this.d)) {
                this.d = cnh.a().h(this.g, "");
            }
            this.d += "#" + str;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void b() {
        this.c.h("NearX-HLog_MultiConfigManager", "checkAllPushTask");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < this.b + 15000) {
            this.c.h("NearX-HLog_MultiConfigManager", "检查是否需要上传太频繁,忽略");
            return;
        }
        this.b = jCurrentTimeMillis;
        if (TextUtils.isEmpty(this.d)) {
            this.d = cnh.a().h(this.g, "");
        }
        this.c.h("NearX-HLog_MultiConfigManager", "checkAllPushTask existPushInfo : " + this.d);
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        c();
        for (String str : this.d.split("#")) {
            this.c.g("NearX-HLog_MultiConfigManager", "任务info : " + str);
            TraceConfigDto traceConfigDtoR = r(str);
            this.c.g("NearX-HLog_MultiConfigManager", "dto " + traceConfigDtoR);
            if (traceConfigDtoR != null) {
                if (traceConfigDtoR.getIsUploaded() == 1) {
                    this.c.h("NearX-HLog_MultiConfigManager", "checkAllPushTask dto 已经上传或者kit任务 : " + traceConfigDtoR.getTraceId());
                } else {
                    String strC = this.c.p().c();
                    if (TextUtils.isEmpty(strC) || !strC.equalsIgnoreCase(traceConfigDtoR.getBusiness())) {
                        this.c.g("NearX-HLog_MultiConfigManager", "checkAllPushTask 任务 business 不匹配 : " + traceConfigDtoR.getBusiness());
                    } else if (System.currentTimeMillis() > traceConfigDtoR.getEndTime()) {
                        if (traceConfigDtoR.getSrc() == 1) {
                            this.c.g("NearX-HLog_MultiConfigManager", "kit 任务ID : " + traceConfigDtoR.getTraceId());
                            if (ll0.t()) {
                                this.c.g("NearX-HLog_MultiConfigManager", "是系统应用,采用SDK模式上传");
                                this.c.B(traceConfigDtoR, false);
                            } else {
                                com.heytap.log.a aVar = this.c;
                                StringBuilder sb = new StringBuilder();
                                sb.append("KitStrategyHelper:");
                                sb.append(this.c.o());
                                sb.append(" isCanUseKitMode : ");
                                sb.append(this.c.o() != null && this.c.o().z());
                                aVar.g("NearX-HLog_MultiConfigManager", sb.toString());
                                if (this.c.o() != null && this.c.o().z()) {
                                    this.c.g("NearX-HLog_MultiConfigManager", "开始触发kit 任务ID : " + traceConfigDtoR.getTraceId() + " 上传");
                                    this.c.o().E(traceConfigDtoR.getBusiness(), traceConfigDtoR.getTraceId() + "");
                                    o(traceConfigDtoR.getTraceId());
                                }
                            }
                        } else {
                            this.c.B(traceConfigDtoR, false);
                        }
                    }
                }
            }
        }
    }

    public void c() {
        if (TextUtils.isEmpty(this.d)) {
            this.d = cnh.a().h(this.g, "");
        }
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        String[] strArrSplit = this.d.split("#");
        if (strArrSplit.length > 0) {
            for (String str : strArrSplit) {
                TraceConfigDto traceConfigDtoR = r(str);
                if (traceConfigDtoR != null && System.currentTimeMillis() - traceConfigDtoR.getEndTime() > this.a) {
                    f(traceConfigDtoR.getTraceId());
                    cnh.a().n(this.g, this.d);
                }
            }
        }
    }

    public String d(TraceConfigDto traceConfigDto) throws JSONException {
        if (traceConfigDto == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.EXTRA_INTENT_ACTION, "enable_log_upload");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(DataCollection.BUSINESS, traceConfigDto.getBusiness());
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
            jSONObject2.put("source", traceConfigDto.getSrc());
            jSONObject2.put("isUpload", traceConfigDto.getIsUploaded());
            jSONObject.put(DataCollection.CONTENT, jSONObject2);
            return jSONObject.toString();
        } catch (JSONException e) {
            this.c.s().e("NearX-HLog_MultiConfigManager", e.toString());
            return "";
        }
    }

    public void e() {
        cnh.a().n(this.g, "");
        this.d = "";
    }

    public void f(long j) throws JSONException {
        String str = "";
        if (TextUtils.isEmpty(this.d)) {
            this.d = cnh.a().h(this.g, "");
        }
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        ArrayList<TraceConfigDto> arrayList = new ArrayList();
        String[] strArrSplit = this.d.split("#");
        if (strArrSplit.length > 0) {
            for (String str2 : strArrSplit) {
                TraceConfigDto traceConfigDtoR = r(str2);
                if (traceConfigDtoR != null && j == traceConfigDtoR.getTraceId()) {
                    this.c.h("NearX-HLog_MultiConfigManager", "删除指定info 信息 : " + str2);
                    this.c.h("NearX-HLog_MultiConfigManager", "删除指定traceid 信息 : " + j);
                    this.c.h("NearX-HLog_MultiConfigManager", "删除指定existPushInfo 信息 : " + this.d);
                } else if (traceConfigDtoR != null) {
                    this.c.h("NearX-HLog_MultiConfigManager", "不需要删除指定info 信息 : " + str2);
                    arrayList.add(traceConfigDtoR);
                }
            }
            if (arrayList.size() >= 0) {
                this.c.h("NearX-HLog_MultiConfigManager", "不需要删除指定info 信息 : " + arrayList);
                for (TraceConfigDto traceConfigDto : arrayList) {
                    if (traceConfigDto != null) {
                        String strD = d(traceConfigDto);
                        if (!TextUtils.isEmpty(strD)) {
                            str = str + "#" + strD;
                        }
                    }
                }
                this.d = str;
                this.c.h("NearX-HLog_MultiConfigManager", "删除后existPushInfo 信息 : " + this.d);
                cnh.a().n(this.g, this.d);
            }
        }
    }

    public void g() {
        if (TextUtils.isEmpty(this.d)) {
            this.d = cnh.a().h(this.g, "");
            this.c.h("HLog", "findCurrentTraceDto existPushInfo : " + this.d);
        }
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        String[] strArrSplit = this.d.split("#");
        if (strArrSplit.length > 0) {
            TraceConfigDto traceConfigDto = null;
            for (String str : strArrSplit) {
                TraceConfigDto traceConfigDtoR = r(str);
                if (traceConfigDtoR != null && (traceConfigDto == null || (traceConfigDtoR.getTraceId() > traceConfigDto.getTraceId() && this.c.p().c().equalsIgnoreCase(traceConfigDtoR.getBusiness())))) {
                    traceConfigDto = traceConfigDtoR;
                }
            }
            if (traceConfigDto != null) {
                this.c.n().s(traceConfigDto);
            }
        }
    }

    public synchronized void h(long j) {
        try {
            if (TextUtils.isEmpty(this.d) || this.e) {
                this.e = false;
                this.d = cnh.a().h(this.g, "");
            }
            this.c.h("HLog", "findCurrentTraceDto existPushInfo : " + this.d);
            if (!TextUtils.isEmpty(this.d)) {
                String[] strArrSplit = this.d.split("#");
                if (strArrSplit.length > 0) {
                    TraceConfigDto traceConfigDto = null;
                    for (String str : strArrSplit) {
                        TraceConfigDto traceConfigDtoR = r(str);
                        if (traceConfigDtoR != null && traceConfigDtoR.getIsUploaded() != 1 && ((traceConfigDto == null && traceConfigDtoR.isEffort()) || (traceConfigDtoR.isEffort() && traceConfigDtoR.getTraceId() > traceConfigDto.getTraceId() && this.c.p().c().equalsIgnoreCase(traceConfigDtoR.getBusiness())))) {
                            traceConfigDto = traceConfigDtoR;
                        }
                    }
                    if (traceConfigDto == null || !traceConfigDto.isEffort()) {
                        this.c.n().s(null);
                    } else {
                        this.c.h("NearX-HLog_MultiConfigManager", "开始生效的配置 : " + traceConfigDto);
                        this.c.n().s(traceConfigDto);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public TraceConfigDto i(long j) {
        if (TextUtils.isEmpty(this.d)) {
            this.d = cnh.a().h(this.g, "");
        }
        if (TextUtils.isEmpty(this.d)) {
            return null;
        }
        for (String str : this.d.split("#")) {
            TraceConfigDto traceConfigDtoR = r(str);
            if (traceConfigDtoR != null && j == traceConfigDtoR.getTraceId()) {
                return traceConfigDtoR;
            }
        }
        return null;
    }

    public void j() {
        this.d = cnh.a().h(this.g, "");
        this.c.h("HLog", "flushCurrentTraceDto existPushInfo : " + this.d);
        h(0L);
    }

    public List<TraceConfigDto> k() {
        if (TextUtils.isEmpty(this.d)) {
            this.d = cnh.a().h(this.g, "");
        }
        if (TextUtils.isEmpty(this.d)) {
            return null;
        }
        String[] strArrSplit = this.d.split("#");
        if (strArrSplit.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : strArrSplit) {
            TraceConfigDto traceConfigDtoR = r(str);
            if (traceConfigDtoR != null) {
                arrayList.add(traceConfigDtoR);
            }
        }
        return arrayList;
    }

    public boolean l(TraceConfigDto traceConfigDto) {
        if (TextUtils.isEmpty(this.d)) {
            this.d = cnh.a().h(this.g, "");
        }
        if (!TextUtils.isEmpty(this.d)) {
            String[] strArrSplit = this.d.split("#");
            if (strArrSplit.length > 0) {
                for (String str : strArrSplit) {
                    TraceConfigDto traceConfigDtoR = r(str);
                    if (traceConfigDtoR != null && traceConfigDto.getTraceId() == traceConfigDtoR.getTraceId()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean m(long j) {
        TraceConfigDto traceConfigDtoI = i(j);
        if (traceConfigDtoI != null && ll0.t() && traceConfigDtoI.getSrc() == 1) {
            return true;
        }
        return (traceConfigDtoI == null || traceConfigDtoI.getSrc() == 1) ? false : true;
    }

    public boolean n(long j) {
        if (TextUtils.isEmpty(this.d)) {
            this.d = cnh.a().h(this.g, "");
        }
        if (!TextUtils.isEmpty(this.d)) {
            String[] strArrSplit = this.d.split("#");
            if (strArrSplit.length > 0) {
                for (String str : strArrSplit) {
                    TraceConfigDto traceConfigDtoR = r(str);
                    if (traceConfigDtoR != null && j == traceConfigDtoR.getTraceId()) {
                        this.c.h("NearX-HLog_MultiConfigManager", "traceId " + traceConfigDtoR.getTraceId() + " have already exsited in local !");
                        if (traceConfigDtoR.getIsUploaded() == 0) {
                            return true;
                        }
                        this.c.h("NearX-HLog_MultiConfigManager", "traceId " + traceConfigDtoR.getTraceId() + " have already uploaded in local !");
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public void o(long j) {
        p(i(j));
    }

    public synchronized void p(TraceConfigDto traceConfigDto) {
        if (traceConfigDto != null) {
            try {
                if (TextUtils.isEmpty(this.d)) {
                    this.d = cnh.a().h(this.g, "");
                }
                if (!TextUtils.isEmpty(this.d)) {
                    ArrayList<TraceConfigDto> arrayList = new ArrayList();
                    String[] strArrSplit = this.d.split("#");
                    if (strArrSplit.length > 0) {
                        for (String str : strArrSplit) {
                            TraceConfigDto traceConfigDtoR = r(str);
                            if (traceConfigDtoR != null && traceConfigDto.getTraceId() == traceConfigDtoR.getTraceId()) {
                                traceConfigDtoR.setIsUploaded(1);
                            }
                            if (traceConfigDtoR != null) {
                                arrayList.add(traceConfigDtoR);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            StringBuilder sb = new StringBuilder();
                            for (TraceConfigDto traceConfigDto2 : arrayList) {
                                if (traceConfigDto2 != null) {
                                    String strD = d(traceConfigDto2);
                                    if (!TextUtils.isEmpty(strD)) {
                                        sb.append("#");
                                        sb.append(strD);
                                    }
                                }
                            }
                            this.d = sb.toString();
                            cnh.a().n(this.g, this.d);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q(List<TraceConfigDto> list) {
        List<TraceConfigDto> listK;
        if (list == null || list.size() == 0 || (listK = k()) == null || listK.size() <= 0) {
            return;
        }
        for (TraceConfigDto traceConfigDto : listK) {
            if (traceConfigDto != null) {
                long traceId = traceConfigDto.getTraceId();
                Iterator<TraceConfigDto> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        f(traceId);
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

    public TraceConfigDto r(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!"enable_log_upload".equalsIgnoreCase(jSONObject.optString(Constants.EXTRA_INTENT_ACTION))) {
                return null;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(DataCollection.CONTENT);
            TraceConfigDto traceConfigDto = new TraceConfigDto();
            traceConfigDto.setBusiness(jSONObjectOptJSONObject.optString(DataCollection.BUSINESS));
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
            traceConfigDto.setQueueSize(jSONObjectOptJSONObject.optInt("maxLogInCache"));
            traceConfigDto.setSample(jSONObjectOptJSONObject.optInt("nearxTraceSimpleRate"));
            traceConfigDto.setKeyWords(jSONObjectOptJSONObject.optString("keyWords"));
            traceConfigDto.setIsUploaded(jSONObjectOptJSONObject.optInt("isUpload", 0));
            traceConfigDto.setSrc(jSONObjectOptJSONObject.optInt("source", 0));
            return traceConfigDto;
        } catch (JSONException e) {
            this.c.s().e("NearX-HLog_MultiConfigManager", e.toString());
            return null;
        }
    }

    public void s() {
        if (TextUtils.isEmpty(this.d)) {
            return;
        }
        cnh.a().n(this.g, this.d);
    }

    public boolean t() {
        String strH = cnh.a().h(this.g, "");
        this.d = strH;
        this.c.h("NearX-HLog_MultiConfigManager", strH);
        this.c.h("HLog", "updateMemoryCache existPushInfo : " + this.d);
        return true;
    }

    public void u(TraceConfigDto traceConfigDto) {
        if (l(traceConfigDto)) {
            return;
        }
        v(d(traceConfigDto));
    }

    public void v(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(str);
    }

    public void w(List<TraceConfigDto> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (TraceConfigDto traceConfigDto : list) {
            if (traceConfigDto != null) {
                traceConfigDto.setSrc(0);
            }
            u(traceConfigDto);
        }
        s();
    }
}
