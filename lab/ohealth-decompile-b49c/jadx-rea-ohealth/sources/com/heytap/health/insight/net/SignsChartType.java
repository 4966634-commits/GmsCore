package com.heytap.health.insight.net;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/insight/net/SignsChartType;", "", "chartType", "", "maxVer", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;I)V", "getChartType", "()Ljava/lang/String;", "getMaxVer", "()I", "COMBINED_SIGN", "HORIZON", "COLOR", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SignsChartType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SignsChartType[] $VALUES;

    @NotNull
    private final String chartType;
    private final int maxVer;
    public static final SignsChartType COMBINED_SIGN = new SignsChartType("COMBINED_SIGN", 0, "lineBar", 1);
    public static final SignsChartType HORIZON = new SignsChartType("HORIZON", 1, "horizonBar", 0);
    public static final SignsChartType COLOR = new SignsChartType("COLOR", 2, "zoneBar", 0);

    private static final /* synthetic */ SignsChartType[] $values() {
        return new SignsChartType[]{COMBINED_SIGN, HORIZON, COLOR};
    }

    static {
        SignsChartType[] signsChartTypeArr$values = $values();
        $VALUES = signsChartTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(signsChartTypeArr$values);
    }

    private SignsChartType(String str, int i, String str2, int i2) {
        this.chartType = str2;
        this.maxVer = i2;
    }

    @NotNull
    public static EnumEntries<SignsChartType> getEntries() {
        return $ENTRIES;
    }

    public static SignsChartType valueOf(String str) {
        return (SignsChartType) Enum.valueOf(SignsChartType.class, str);
    }

    public static SignsChartType[] values() {
        return (SignsChartType[]) $VALUES.clone();
    }

    @NotNull
    public final String getChartType() {
        return this.chartType;
    }

    public final int getMaxVer() {
        return this.maxVer;
    }
}
