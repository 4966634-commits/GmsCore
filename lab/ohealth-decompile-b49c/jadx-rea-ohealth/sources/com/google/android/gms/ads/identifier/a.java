package com.google.android.gms.ads.identifier;

import android.net.Uri;
import com.oplus.aiunit.vision.yxq;
import java.util.Map;

/* loaded from: classes3.dex */
public final class a extends Thread {
    public final /* synthetic */ Map i;

    public a(AdvertisingIdClient advertisingIdClient, Map map) {
        this.i = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Map map = this.i;
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
        for (String str : map.keySet()) {
            builderBuildUpon.appendQueryParameter(str, (String) map.get(str));
        }
        yxq.a(builderBuildUpon.build().toString());
    }
}
