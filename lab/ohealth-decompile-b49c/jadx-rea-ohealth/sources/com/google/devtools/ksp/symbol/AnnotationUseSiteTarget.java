package com.google.devtools.ksp.symbol;

import androidx.browser.trusted.sharing.ShareTarget;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/google/devtools/ksp/symbol/AnnotationUseSiteTarget;", "", "(Ljava/lang/String;I)V", "FILE", "PROPERTY", "FIELD", ShareTarget.METHOD_GET, "SET", "RECEIVER", "PARAM", "SETPARAM", "DELEGATE", "ALL", "api"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AnnotationUseSiteTarget {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AnnotationUseSiteTarget[] $VALUES;
    public static final AnnotationUseSiteTarget FILE = new AnnotationUseSiteTarget("FILE", 0);
    public static final AnnotationUseSiteTarget PROPERTY = new AnnotationUseSiteTarget("PROPERTY", 1);
    public static final AnnotationUseSiteTarget FIELD = new AnnotationUseSiteTarget("FIELD", 2);
    public static final AnnotationUseSiteTarget GET = new AnnotationUseSiteTarget(ShareTarget.METHOD_GET, 3);
    public static final AnnotationUseSiteTarget SET = new AnnotationUseSiteTarget("SET", 4);
    public static final AnnotationUseSiteTarget RECEIVER = new AnnotationUseSiteTarget("RECEIVER", 5);
    public static final AnnotationUseSiteTarget PARAM = new AnnotationUseSiteTarget("PARAM", 6);
    public static final AnnotationUseSiteTarget SETPARAM = new AnnotationUseSiteTarget("SETPARAM", 7);
    public static final AnnotationUseSiteTarget DELEGATE = new AnnotationUseSiteTarget("DELEGATE", 8);
    public static final AnnotationUseSiteTarget ALL = new AnnotationUseSiteTarget("ALL", 9);

    private static final /* synthetic */ AnnotationUseSiteTarget[] $values() {
        return new AnnotationUseSiteTarget[]{FILE, PROPERTY, FIELD, GET, SET, RECEIVER, PARAM, SETPARAM, DELEGATE, ALL};
    }

    static {
        AnnotationUseSiteTarget[] annotationUseSiteTargetArr$values = $values();
        $VALUES = annotationUseSiteTargetArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(annotationUseSiteTargetArr$values);
    }

    private AnnotationUseSiteTarget(String str, int i) {
    }

    @NotNull
    public static EnumEntries<AnnotationUseSiteTarget> getEntries() {
        return $ENTRIES;
    }

    public static AnnotationUseSiteTarget valueOf(String str) {
        return (AnnotationUseSiteTarget) Enum.valueOf(AnnotationUseSiteTarget.class, str);
    }

    public static AnnotationUseSiteTarget[] values() {
        return (AnnotationUseSiteTarget[]) $VALUES.clone();
    }
}
