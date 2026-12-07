package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwner;
import com.heytap.health.network.core.BaseResponse;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class w5f implements lv9 {
    public BaseResponse<zim> a;

    private String c(BaseResponse<zim> baseResponse) {
        if (baseResponse == null) {
            return AbstractJsonLexerKt.NULL;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{ \"errorCode\": ");
        sb.append(baseResponse.getErrorCode());
        sb.append(", \"message\": \"");
        sb.append(baseResponse.getMessage());
        zim body = baseResponse.getBody();
        if (body == null) {
            sb.append("\", \"body\": null }");
        } else {
            sb.append("\", \"body\": { \"systemVersionCode\": ");
            sb.append(body.a);
            sb.append(" } }");
        }
        return sb.toString();
    }

    @Override // com.oplus.aiunit.vision.lv9
    public void a(LifecycleOwner lifecycleOwner, bed<BaseResponse<zim>> bedVar) {
        if (this.a == null) {
            zim zimVar = new zim();
            zimVar.a = 9;
            BaseResponse<zim> baseResponse = new BaseResponse<>();
            this.a = baseResponse;
            baseResponse.setMessage("success");
            this.a.setErrorCode(0);
            this.a.setBody(zimVar);
        }
        f2b.c("QuerySystemVersionNoCImpl", "querySystemVersion | has cache data, mResponse = " + c(this.a));
        ((wdd) ocd.d0(this.a).h0(oc0.b()).P0(kfh.b(lifecycleOwner))).subscribe(bedVar);
    }

    @Override // com.oplus.aiunit.vision.lv9
    public int b() {
        zim body;
        BaseResponse<zim> baseResponse = this.a;
        if (baseResponse == null || (body = baseResponse.getBody()) == null) {
            return 0;
        }
        return body.a;
    }
}
