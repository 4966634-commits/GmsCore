package com.heytap.sports.recommend.service;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/heytap/sports/recommend/service/FeatureAvailabilitySyncResult;", "", "<init>", "(Ljava/lang/String;I)V", "SENT_FROM_FRESH_CACHE", "SENT_FROM_NETWORK", "SENT_FROM_STALE_CACHE", "REFRESHED_FROM_NETWORK_NO_TARGET", "SKIPPED_NO_COUNTRY", "SKIPPED_NO_DATA", "SKIPPED_NO_TARGET", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FeatureAvailabilitySyncResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FeatureAvailabilitySyncResult[] $VALUES;
    public static final FeatureAvailabilitySyncResult SENT_FROM_FRESH_CACHE = new FeatureAvailabilitySyncResult("SENT_FROM_FRESH_CACHE", 0);
    public static final FeatureAvailabilitySyncResult SENT_FROM_NETWORK = new FeatureAvailabilitySyncResult("SENT_FROM_NETWORK", 1);
    public static final FeatureAvailabilitySyncResult SENT_FROM_STALE_CACHE = new FeatureAvailabilitySyncResult("SENT_FROM_STALE_CACHE", 2);
    public static final FeatureAvailabilitySyncResult REFRESHED_FROM_NETWORK_NO_TARGET = new FeatureAvailabilitySyncResult("REFRESHED_FROM_NETWORK_NO_TARGET", 3);
    public static final FeatureAvailabilitySyncResult SKIPPED_NO_COUNTRY = new FeatureAvailabilitySyncResult("SKIPPED_NO_COUNTRY", 4);
    public static final FeatureAvailabilitySyncResult SKIPPED_NO_DATA = new FeatureAvailabilitySyncResult("SKIPPED_NO_DATA", 5);
    public static final FeatureAvailabilitySyncResult SKIPPED_NO_TARGET = new FeatureAvailabilitySyncResult("SKIPPED_NO_TARGET", 6);

    private static final /* synthetic */ FeatureAvailabilitySyncResult[] $values() {
        return new FeatureAvailabilitySyncResult[]{SENT_FROM_FRESH_CACHE, SENT_FROM_NETWORK, SENT_FROM_STALE_CACHE, REFRESHED_FROM_NETWORK_NO_TARGET, SKIPPED_NO_COUNTRY, SKIPPED_NO_DATA, SKIPPED_NO_TARGET};
    }

    static {
        FeatureAvailabilitySyncResult[] featureAvailabilitySyncResultArr$values = $values();
        $VALUES = featureAvailabilitySyncResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(featureAvailabilitySyncResultArr$values);
    }

    private FeatureAvailabilitySyncResult(String str, int i) {
    }

    @NotNull
    public static EnumEntries<FeatureAvailabilitySyncResult> getEntries() {
        return $ENTRIES;
    }

    public static FeatureAvailabilitySyncResult valueOf(String str) {
        return (FeatureAvailabilitySyncResult) Enum.valueOf(FeatureAvailabilitySyncResult.class, str);
    }

    public static FeatureAvailabilitySyncResult[] values() {
        return (FeatureAvailabilitySyncResult[]) $VALUES.clone();
    }
}
