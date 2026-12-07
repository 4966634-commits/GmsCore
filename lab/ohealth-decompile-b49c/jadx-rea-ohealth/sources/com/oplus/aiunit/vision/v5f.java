package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwner;
import com.heytap.health.network.core.BaseResponse;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes2.dex */
public class v5f implements lv9 {
    public BaseResponse<zim> a;

    public class a implements a04<BaseResponse<zim>> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(BaseResponse<zim> baseResponse) throws Exception {
            f2b.c("QuerySystemVersionImpl", "querySystemVersion | doOnNext, response = " + v5f.this.f(baseResponse));
            if (baseResponse.getErrorCode() == 0) {
                v5f.this.a = baseResponse;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lv9
    public void a(LifecycleOwner lifecycleOwner, bed<BaseResponse<zim>> bedVar) {
        if (this.a == null) {
            ajm ajmVar = new ajm();
            ajmVar.a = 1;
            ajmVar.b = e();
            f2b.c("QuerySystemVersionImpl", "querySystemVersion | mResponseCache == null, post request");
            ((wdd) ((bjm) k3h.b(bjm.class)).a(ajmVar).D0(mqh.d()).h0(oc0.b()).E(new a()).P0(kfh.b(lifecycleOwner))).subscribe(bedVar);
            return;
        }
        f2b.c("QuerySystemVersionImpl", "querySystemVersion | has cache data, mResponse = " + f(this.a));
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

    public final int e() {
        return xim.E() ? 1 : -1;
    }

    public final String f(BaseResponse<zim> baseResponse) {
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
}
