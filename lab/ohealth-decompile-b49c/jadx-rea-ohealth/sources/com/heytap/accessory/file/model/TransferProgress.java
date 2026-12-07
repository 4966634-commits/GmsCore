package com.heytap.accessory.file.model;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TransferProgress {
    private long mConnectionId;
    private long mProgress;
    private int mTransactionId;

    public TransferProgress() {
        this.mConnectionId = -1L;
        this.mTransactionId = -1;
        this.mProgress = 0L;
    }

    public void fromJSON(Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject((String) obj);
        this.mConnectionId = jSONObject.getLong("connectionId");
        this.mTransactionId = jSONObject.getInt("transactionId");
        this.mProgress = jSONObject.getLong("progress");
    }

    public long getConnectionId() {
        return this.mConnectionId;
    }

    public long getProgress() {
        return this.mProgress;
    }

    public int getTransactionId() {
        return this.mTransactionId;
    }

    public JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("connectionId", this.mConnectionId);
        jSONObject.put("transactionId", this.mTransactionId);
        jSONObject.put("progress", this.mProgress);
        return jSONObject;
    }

    public TransferProgress(long j, int i, long j2) {
        this.mConnectionId = j;
        this.mTransactionId = i;
        this.mProgress = j2;
    }
}
