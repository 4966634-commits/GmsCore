package com.heytap.accessory.pair.common;

/* loaded from: classes8.dex */
public enum FastPairRole {
    SEEKER,
    PROVIDER;

    public FastPairRole getRole(int i) {
        FastPairRole fastPairRole = SEEKER;
        return i == fastPairRole.ordinal() ? fastPairRole : PROVIDER;
    }
}
