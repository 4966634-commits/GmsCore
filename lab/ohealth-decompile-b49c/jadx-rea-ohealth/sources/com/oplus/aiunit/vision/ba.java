package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.ipc.support.AcIpcResponse;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class ba extends l9 {
    public uj b;
    public int c;
    public long d;

    public ba(JSONObject jSONObject, Context context, uj ujVar) {
        super(jSONObject, context);
        this.b = ujVar;
        try {
            this.c = jSONObject.getInt("errorCount");
            this.d = jSONObject.getLong("errorFreq");
        } catch (Exception e) {
            AcLogUtil.e("AcFailCtrlSty", "parse config failed! " + e);
            this.c = 10;
            this.d = 60000L;
        }
        AcLogUtil.i("AcFailCtrlSty", "init maxFailCount: " + this.c + ", controlFeq: " + this.d);
    }

    @Override // com.oplus.aiunit.vision.go9
    public void a(String str, AcIpcResponse acIpcResponse) {
        if (acIpcResponse.getCode() != ResponseEnum.SUCCESS.code) {
            h(str, f(str) + 1);
            if (g(str) == 0) {
                i(str, System.currentTimeMillis());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.go9
    public String b() {
        return fa.c;
    }

    @Override // com.oplus.aiunit.vision.go9
    public void c(String str) {
    }

    @Override // com.oplus.aiunit.vision.go9
    public boolean d(String str) {
        int iF = f(str);
        long jG = g(str);
        long jCurrentTimeMillis = System.currentTimeMillis() - jG;
        AcLogUtil.i("AcFailCtrlSty", "isInterrupted invoke, apiName: " + str + ", failCount: " + iF + ", firstFailTime: " + jG + ", duration: " + jCurrentTimeMillis);
        if (jCurrentTimeMillis < 0) {
            e(str);
            return false;
        }
        if (jG <= 0 || jCurrentTimeMillis <= this.d) {
            return iF >= this.c;
        }
        e(str);
        return false;
    }

    public final void e(String str) {
        this.b.a(this.a).d(ea.b(str));
        this.b.a(this.a).d(ea.c(str));
    }

    public final int f(String str) {
        return ((Integer) this.b.a(this.a).b(ea.b(str), 0)).intValue();
    }

    public final long g(String str) {
        return ((Long) this.b.a(this.a).b(ea.c(str), 0L)).longValue();
    }

    public final void h(String str, int i) {
        this.b.a(this.a).c(ea.b(str), Integer.valueOf(i));
        AcLogUtil.i("AcFailCtrlSty", "updateCount apiName: " + str + ", count: " + i);
    }

    public final void i(String str, long j) {
        this.b.a(this.a).c(ea.c(str), Long.valueOf(j));
        AcLogUtil.i("AcFailCtrlSty", "updateTime apiName: " + str + ", time: " + j);
    }
}
