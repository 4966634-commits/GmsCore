package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.ipc.support.AcIpcResponse;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class wj extends l9 {
    public uj b;
    public int c;
    public long d;

    public wj(JSONObject jSONObject, Context context, uj ujVar) {
        super(jSONObject, context);
        this.b = ujVar;
        try {
            this.c = jSONObject.getInt("successCount");
            this.d = jSONObject.getLong("successFreq");
        } catch (Exception e) {
            AcLogUtil.e("AcSuccessCtrlSty", "parse config failed! " + e);
            this.c = 2;
            this.d = 60000L;
        }
        AcLogUtil.i("AcSuccessCtrlSty", "init maxSuccessCount: " + this.c + ", controlFeq: " + this.d);
    }

    private void e(String str) {
        this.b.b(this.a).d(ea.g(str));
        this.b.b(this.a).d(ea.h(str));
    }

    private void h(String str, int i) {
        this.b.b(this.a).c(ea.g(str), Integer.valueOf(i));
        AcLogUtil.i("AcSuccessCtrlSty", "updateCount apiName: " + str + ", count: " + i);
    }

    private void i(String str, long j) {
        this.b.b(this.a).c(ea.h(str), Long.valueOf(j));
        AcLogUtil.i("AcSuccessCtrlSty", "updateTime apiName: " + str + ", time: " + j);
    }

    @Override // com.oplus.aiunit.vision.go9
    public void a(String str, AcIpcResponse acIpcResponse) {
        if (acIpcResponse.getCode() == ResponseEnum.SUCCESS.code) {
            h(str, g(str) + 1);
            if (f(str) == 0) {
                i(str, System.currentTimeMillis());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.go9
    public String b() {
        return fa.b;
    }

    @Override // com.oplus.aiunit.vision.go9
    public void c(String str) {
    }

    @Override // com.oplus.aiunit.vision.go9
    public boolean d(String str) {
        int iG = g(str);
        long jF = f(str);
        long jCurrentTimeMillis = System.currentTimeMillis() - jF;
        AcLogUtil.i("AcSuccessCtrlSty", "isInterrupted invoke, apiName: " + str + ", successCount: " + iG + ", firstSuccessTime: " + jF + ", duration: " + jCurrentTimeMillis);
        if (jCurrentTimeMillis < 0) {
            e(str);
            return false;
        }
        if (jF <= 0 || jCurrentTimeMillis <= this.d) {
            return iG >= this.c;
        }
        e(str);
        return false;
    }

    public final long f(String str) {
        return ((Long) this.b.b(this.a).b(ea.h(str), 0L)).longValue();
    }

    public final int g(String str) {
        return ((Integer) this.b.b(this.a).b(ea.g(str), 0)).intValue();
    }
}
