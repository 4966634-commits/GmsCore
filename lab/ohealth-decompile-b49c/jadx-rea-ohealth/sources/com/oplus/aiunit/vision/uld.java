package com.oplus.aiunit.vision;

import com.heytap.health.band.watchface.utils.dialFetch.BaseDialFetchApi;

/* loaded from: classes8.dex */
public class uld extends BaseDialFetchApi {
    @Override // com.heytap.health.band.watchface.utils.dialFetch.BaseDialFetchApi
    public String v() {
        return "oppoBand";
    }

    @Override // com.heytap.health.band.watchface.utils.dialFetch.BaseDialFetchApi
    public String y(String str) {
        return v0h.d(v()) + "json/local_dialtype.json";
    }
}
