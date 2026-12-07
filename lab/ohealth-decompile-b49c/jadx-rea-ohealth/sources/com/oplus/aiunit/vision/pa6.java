package com.oplus.aiunit.vision;

import android.os.Message;
import android.text.TextUtils;
import com.oplus.aiunit.vision.k3o;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class pa6 {
    public String a;
    public boolean b;
    public int c = 2000;
    public int d = 3600000;
    public int e = 86400000;
    public com.heytap.log.a f;
    public Random g;

    public pa6(com.heytap.log.a aVar) {
        this.b = false;
        this.f = aVar;
        this.a = "discrete_" + aVar.p().c();
        this.b = b(aVar);
        aVar.h("Discrete", "enableDiscrete : " + this.b);
    }

    public void a() {
        cnh.a().l(this.a, 0L);
    }

    public boolean b(com.heytap.log.a aVar) {
        String strG = cnh.a().g("hlogcfg_" + aVar.p().c());
        aVar.h("Discrete", "isDiscreteEnable 本地读取的离散配置信息: " + strG);
        e(aVar, strG);
        return this.b;
    }

    public final long c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.g == null) {
            this.g = new Random();
        }
        long jF = cnh.a().f(this.a, 0L);
        if (jF > 0) {
            if (jF < jCurrentTimeMillis) {
                a();
                this.f.h("Discrete", "makeRandomDiscreteLen 离散时间已过，立即执行请求！");
                return 0L;
            }
            long j = jF - jCurrentTimeMillis;
            this.f.h("Discrete", "makeRandomDiscreteLen 离上次约定的离散时间还差 ：" + j);
            cnh.a().l(this.a, jCurrentTimeMillis + j);
            return j;
        }
        int iNextInt = this.g.nextInt((this.d - this.c) + 1) + this.c;
        long j2 = iNextInt;
        long j3 = jCurrentTimeMillis + j2;
        cnh.a().l(this.a, j3);
        this.f.h("Discrete", "makeRandomDiscreteLen raiseLen : " + iNextInt);
        this.f.h("Discrete", "makeRandomDiscreteLen discreteTime : " + j3);
        return j2;
    }

    public boolean d(k3o.i iVar, Message message) {
        if (!this.b || iVar == null || message == null) {
            return false;
        }
        long jC = c();
        this.f.h("Discrete", "needDiscrete 逻辑将在" + jC + "毫秒后开始请求cdn");
        iVar.sendMessageDelayed(message, jC);
        return true;
    }

    public void e(com.heytap.log.a aVar, String str) {
        if (TextUtils.isEmpty(str)) {
            this.b = false;
            this.d = 0;
            return;
        }
        try {
            cnh.a().n("hlogcfg_" + aVar.p().c(), str);
            int iOptInt = new JSONObject(str).optInt("discreteLen");
            if (iOptInt == 0) {
                this.b = false;
                a();
                return;
            }
            int i = iOptInt * 60000;
            this.d = i;
            if (i < this.c) {
                this.b = false;
                a();
                return;
            }
            if (i > this.e) {
                aVar.h("Discrete", "业务设置的离散时间段超过一天 : " + this.d + "毫秒, 不生效，仅提供1天生效");
                this.d = this.e;
            }
            this.b = true;
        } catch (JSONException unused) {
        }
    }
}
