package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzjbp;

/* loaded from: classes4.dex */
public class ResponseBase {

    @zzjbp(zza = "aka-challenge")
    private String akaChallenge;

    @zzjbp(zza = "message-id")
    private int messageId;

    @zzjbp(zza = "response-code")
    private int responseCode;

    public String getAkaChallenge() {
        return this.akaChallenge;
    }

    public int getMessageId() {
        return this.messageId;
    }

    public int getResponseCode() {
        return this.responseCode;
    }
}
