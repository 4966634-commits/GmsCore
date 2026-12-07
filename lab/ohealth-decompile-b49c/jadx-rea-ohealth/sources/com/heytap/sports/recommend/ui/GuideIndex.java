package com.heytap.sports.recommend.ui;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/sports/recommend/ui/GuideIndex;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "GUIDE_1", "GUIDE_2", "GUIDE_3", "GUIDE_4", "GUIDE_END", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class GuideIndex {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GuideIndex[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final GuideIndex GUIDE_1 = new GuideIndex("GUIDE_1", 0, 0);
    public static final GuideIndex GUIDE_2 = new GuideIndex("GUIDE_2", 1, 1);
    public static final GuideIndex GUIDE_3 = new GuideIndex("GUIDE_3", 2, 2);
    public static final GuideIndex GUIDE_4 = new GuideIndex("GUIDE_4", 3, 3);
    public static final GuideIndex GUIDE_END = new GuideIndex("GUIDE_END", 4, 4);
    private final int value;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/heytap/sports/recommend/ui/GuideIndex$a;", "", "<init>", "()V", "", "value", "Lcom/heytap/sports/recommend/ui/GuideIndex;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/sports/recommend/ui/GuideIndex;", "index", "b", "(Lcom/heytap/sports/recommend/ui/GuideIndex;)I", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSettingGuide.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingGuide.kt\ncom/heytap/sports/recommend/ui/GuideIndex$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,324:1\n1310#2,2:325\n*S KotlinDebug\n*F\n+ 1 SettingGuide.kt\ncom/heytap/sports/recommend/ui/GuideIndex$Companion\n*L\n79#1:325,2\n*E\n"})
    /* renamed from: com.heytap.sports.recommend.ui.GuideIndex$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        /* renamed from: com.heytap.sports.recommend.ui.GuideIndex$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C0490a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[GuideIndex.values().length];
                try {
                    iArr[GuideIndex.GUIDE_1.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[GuideIndex.GUIDE_2.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[GuideIndex.GUIDE_3.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[GuideIndex.GUIDE_4.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[GuideIndex.GUIDE_END.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final GuideIndex a(int value) {
            for (GuideIndex guideIndex : GuideIndex.values()) {
                if (guideIndex.getValue() == value) {
                    return guideIndex;
                }
            }
            return null;
        }

        public final int b(@NotNull GuideIndex index) {
            Intrinsics.checkNotNullParameter(index, "index");
            int i = C0490a.$EnumSwitchMapping$0[index.ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                return 1;
            }
            if (i == 5) {
                return 3;
            }
            throw new NoWhenBranchMatchedException();
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ GuideIndex[] $values() {
        return new GuideIndex[]{GUIDE_1, GUIDE_2, GUIDE_3, GUIDE_4, GUIDE_END};
    }

    static {
        GuideIndex[] guideIndexArr$values = $values();
        $VALUES = guideIndexArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(guideIndexArr$values);
        INSTANCE = new Companion(null);
    }

    private GuideIndex(String str, int i, int i2) {
        this.value = i2;
    }

    @NotNull
    public static EnumEntries<GuideIndex> getEntries() {
        return $ENTRIES;
    }

    public static GuideIndex valueOf(String str) {
        return (GuideIndex) Enum.valueOf(GuideIndex.class, str);
    }

    public static GuideIndex[] values() {
        return (GuideIndex[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
