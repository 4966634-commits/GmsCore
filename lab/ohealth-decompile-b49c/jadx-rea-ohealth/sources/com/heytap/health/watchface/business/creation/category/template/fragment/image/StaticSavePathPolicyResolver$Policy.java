package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/fragment/image/StaticSavePathPolicyResolver$Policy", "", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/StaticSavePathPolicyResolver$Policy;", "<init>", "(Ljava/lang/String;I)V", "MULTI_FG_ONLY", "MULTI_VIDEO_SLOT", "BORDER_BG_ONLY", "MASK_SHADE_SPLIT", "PENETRATION_DOF_SPLIT", "BG_ONLY", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class StaticSavePathPolicyResolver$Policy {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StaticSavePathPolicyResolver$Policy[] $VALUES;
    public static final StaticSavePathPolicyResolver$Policy MULTI_FG_ONLY = new StaticSavePathPolicyResolver$Policy("MULTI_FG_ONLY", 0);
    public static final StaticSavePathPolicyResolver$Policy MULTI_VIDEO_SLOT = new StaticSavePathPolicyResolver$Policy("MULTI_VIDEO_SLOT", 1);
    public static final StaticSavePathPolicyResolver$Policy BORDER_BG_ONLY = new StaticSavePathPolicyResolver$Policy("BORDER_BG_ONLY", 2);
    public static final StaticSavePathPolicyResolver$Policy MASK_SHADE_SPLIT = new StaticSavePathPolicyResolver$Policy("MASK_SHADE_SPLIT", 3);
    public static final StaticSavePathPolicyResolver$Policy PENETRATION_DOF_SPLIT = new StaticSavePathPolicyResolver$Policy("PENETRATION_DOF_SPLIT", 4);
    public static final StaticSavePathPolicyResolver$Policy BG_ONLY = new StaticSavePathPolicyResolver$Policy("BG_ONLY", 5);

    private static final /* synthetic */ StaticSavePathPolicyResolver$Policy[] $values() {
        return new StaticSavePathPolicyResolver$Policy[]{MULTI_FG_ONLY, MULTI_VIDEO_SLOT, BORDER_BG_ONLY, MASK_SHADE_SPLIT, PENETRATION_DOF_SPLIT, BG_ONLY};
    }

    static {
        StaticSavePathPolicyResolver$Policy[] staticSavePathPolicyResolver$PolicyArr$values = $values();
        $VALUES = staticSavePathPolicyResolver$PolicyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(staticSavePathPolicyResolver$PolicyArr$values);
    }

    private StaticSavePathPolicyResolver$Policy(String str, int i) {
    }

    @NotNull
    public static EnumEntries<StaticSavePathPolicyResolver$Policy> getEntries() {
        return $ENTRIES;
    }

    public static StaticSavePathPolicyResolver$Policy valueOf(String str) {
        return (StaticSavePathPolicyResolver$Policy) Enum.valueOf(StaticSavePathPolicyResolver$Policy.class, str);
    }

    public static StaticSavePathPolicyResolver$Policy[] values() {
        return (StaticSavePathPolicyResolver$Policy[]) $VALUES.clone();
    }
}
