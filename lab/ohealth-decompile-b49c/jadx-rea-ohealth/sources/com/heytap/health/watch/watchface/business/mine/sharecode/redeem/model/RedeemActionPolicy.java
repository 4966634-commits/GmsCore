package com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/model/RedeemActionPolicy;", "", "<init>", "(Ljava/lang/String;I)V", "APPLY_ONLY", "APPLY_AND_EDIT", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class RedeemActionPolicy {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RedeemActionPolicy[] $VALUES;
    public static final RedeemActionPolicy APPLY_ONLY = new RedeemActionPolicy("APPLY_ONLY", 0);
    public static final RedeemActionPolicy APPLY_AND_EDIT = new RedeemActionPolicy("APPLY_AND_EDIT", 1);

    private static final /* synthetic */ RedeemActionPolicy[] $values() {
        return new RedeemActionPolicy[]{APPLY_ONLY, APPLY_AND_EDIT};
    }

    static {
        RedeemActionPolicy[] redeemActionPolicyArr$values = $values();
        $VALUES = redeemActionPolicyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(redeemActionPolicyArr$values);
    }

    private RedeemActionPolicy(String str, int i) {
    }

    @NotNull
    public static EnumEntries<RedeemActionPolicy> getEntries() {
        return $ENTRIES;
    }

    public static RedeemActionPolicy valueOf(String str) {
        return (RedeemActionPolicy) Enum.valueOf(RedeemActionPolicy.class, str);
    }

    public static RedeemActionPolicy[] values() {
        return (RedeemActionPolicy[]) $VALUES.clone();
    }
}
