package com.google.android.libraries.wear.companion.odsa.rest.ericsson.model;

import com.google.android.gms.internal.wear_companion.zzjbp;

/* loaded from: classes4.dex */
public class Euicc {

    @zzjbp(zza = "iccid")
    private String iccid;

    @zzjbp(zza = "matching-id")
    private String matchingId;

    @zzjbp(zza = "smdp-server")
    private String smdpFqdn;

    @zzjbp(zza = "state")
    private int state;

    @zzjbp(zza = "timestamp")
    private long timestamp;

    public enum State {
        New,
        Active,
        InProgress,
        NotFound,
        Error
    }

    public String getIccid() {
        return this.iccid;
    }

    public String getMatchingId() {
        return this.matchingId;
    }

    public String getSmdpFqdn() {
        return this.smdpFqdn;
    }

    public int getState() {
        return this.state;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public boolean isActiveState() {
        return this.state == State.Active.ordinal();
    }

    public boolean isValidState() {
        return (this.state == State.NotFound.ordinal() || this.state == State.Error.ordinal()) ? false : true;
    }
}
