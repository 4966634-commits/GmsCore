package com.heytap.health.watchface.business.creation.category.template.editor.action;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/action/CloudProbeResult;", "", "<init>", "(Ljava/lang/String;I)V", "SUPPORTED", "NOT_SUPPORTED", "PHONE_NOT_SUPPORTED", "ERROR", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CloudProbeResult {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CloudProbeResult[] $VALUES;
    public static final CloudProbeResult SUPPORTED = new CloudProbeResult("SUPPORTED", 0);
    public static final CloudProbeResult NOT_SUPPORTED = new CloudProbeResult("NOT_SUPPORTED", 1);
    public static final CloudProbeResult PHONE_NOT_SUPPORTED = new CloudProbeResult("PHONE_NOT_SUPPORTED", 2);
    public static final CloudProbeResult ERROR = new CloudProbeResult("ERROR", 3);

    private static final /* synthetic */ CloudProbeResult[] $values() {
        return new CloudProbeResult[]{SUPPORTED, NOT_SUPPORTED, PHONE_NOT_SUPPORTED, ERROR};
    }

    static {
        CloudProbeResult[] cloudProbeResultArr$values = $values();
        $VALUES = cloudProbeResultArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cloudProbeResultArr$values);
    }

    private CloudProbeResult(String str, int i) {
    }

    @NotNull
    public static EnumEntries<CloudProbeResult> getEntries() {
        return $ENTRIES;
    }

    public static CloudProbeResult valueOf(String str) {
        return (CloudProbeResult) Enum.valueOf(CloudProbeResult.class, str);
    }

    public static CloudProbeResult[] values() {
        return (CloudProbeResult[]) $VALUES.clone();
    }
}
