package com.heytap.health.network.core.h5api;

import androidx.annotation.Keep;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes10.dex */
public class H5ApiQueryKeyRspBody {
    private int encryptionAlgorithm;
    private String key;
    private int keyLength;
    private long version;

    public int getEncryptionAlgorithm() {
        return this.encryptionAlgorithm;
    }

    public String getKey() {
        return this.key;
    }

    public int getKeyLength() {
        return this.keyLength;
    }

    public long getVersion() {
        return this.version;
    }

    public void setEncryptionAlgorithm(int i) {
        this.encryptionAlgorithm = i;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setKeyLength(int i) {
        this.keyLength = i;
    }

    public void setVersion(long j) {
        this.version = j;
    }

    public String toString() {
        return "H5ApiQueryKeyRspBody{encryptionAlgorithm=" + this.encryptionAlgorithm + ", keyLength=" + this.keyLength + ", key='" + this.key + "', version=" + this.version + AbstractJsonLexerKt.END_OBJ;
    }
}
