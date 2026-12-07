package com.heytap.accessory.stream.model;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class CancelStreamRequest {
    private long mConnectionId;
    private int mTransactionId;

    public CancelStreamRequest() {
    }

    public void fromJSON(Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject((String) obj);
        this.mConnectionId = jSONObject.getLong("connectionId");
        this.mTransactionId = jSONObject.getInt("TransactionId");
    }

    public long getConnectionId() {
        return this.mConnectionId;
    }

    public int getTransactionId() {
        return this.mTransactionId;
    }

    public JSONObject toJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("connectionId", this.mConnectionId);
        jSONObject.put("TransactionId", this.mTransactionId);
        return jSONObject;
    }

    public CancelStreamRequest(long j, int i) {
        this.mConnectionId = j;
        this.mTransactionId = i;
    }
}
