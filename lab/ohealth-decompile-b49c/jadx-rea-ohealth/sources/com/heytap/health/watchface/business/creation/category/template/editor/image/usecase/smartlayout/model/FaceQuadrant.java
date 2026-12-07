package com.heytap.health.watchface.business.creation.category.template.editor.image.usecase.smartlayout.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/editor/image/usecase/smartlayout/model/FaceQuadrant;", "", "<init>", "(Ljava/lang/String;I)V", "ZS", "YS", "ZX", "YX", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class FaceQuadrant {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FaceQuadrant[] $VALUES;
    public static final FaceQuadrant ZS = new FaceQuadrant("ZS", 0);
    public static final FaceQuadrant YS = new FaceQuadrant("YS", 1);
    public static final FaceQuadrant ZX = new FaceQuadrant("ZX", 2);
    public static final FaceQuadrant YX = new FaceQuadrant("YX", 3);

    private static final /* synthetic */ FaceQuadrant[] $values() {
        return new FaceQuadrant[]{ZS, YS, ZX, YX};
    }

    static {
        FaceQuadrant[] faceQuadrantArr$values = $values();
        $VALUES = faceQuadrantArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(faceQuadrantArr$values);
    }

    private FaceQuadrant(String str, int i) {
    }

    @NotNull
    public static EnumEntries<FaceQuadrant> getEntries() {
        return $ENTRIES;
    }

    public static FaceQuadrant valueOf(String str) {
        return (FaceQuadrant) Enum.valueOf(FaceQuadrant.class, str);
    }

    public static FaceQuadrant[] values() {
        return (FaceQuadrant[]) $VALUES.clone();
    }
}
