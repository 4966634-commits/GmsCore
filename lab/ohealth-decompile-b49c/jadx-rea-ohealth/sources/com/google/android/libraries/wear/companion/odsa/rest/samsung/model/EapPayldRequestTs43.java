package com.google.android.libraries.wear.companion.odsa.rest.samsung.model;

import androidx.annotation.Nullable;
import com.google.android.gms.internal.wear_companion.zzjbp;

/* loaded from: classes4.dex */
public class EapPayldRequestTs43 {

    @zzjbp(zza = "eap-relay-packet")
    private String eapRelayPacket;

    public EapPayldRequestTs43(String str) {
        this.eapRelayPacket = str;
    }

    public static EapPayldRequestTs43 make(@Nullable String str) {
        if (str != null) {
            return new EapPayldRequestTs43(str);
        }
        throw new IllegalArgumentException("akaChallengeRsp is null");
    }
}
