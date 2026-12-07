package com.heytap.sports.fatmax;

import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/heytap/sports/fatmax/FatMaxTrendPage;", "", "", "index", "<init>", "(Ljava/lang/String;II)V", "I", "getIndex", "()I", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "DAY", "WEEK", "MONTH", "YEAR", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class FatMaxTrendPage {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FatMaxTrendPage[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final int index;
    public static final FatMaxTrendPage DAY = new FatMaxTrendPage("DAY", 0, 0);
    public static final FatMaxTrendPage WEEK = new FatMaxTrendPage("WEEK", 1, 1);
    public static final FatMaxTrendPage MONTH = new FatMaxTrendPage("MONTH", 2, 2);
    public static final FatMaxTrendPage YEAR = new FatMaxTrendPage("YEAR", 3, 3);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/sports/fatmax/FatMaxTrendPage$a;", "", "<init>", "()V", "", "index", "Lcom/heytap/sports/fatmax/FatMaxTrendPage;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/sports/fatmax/FatMaxTrendPage;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nFatMaxTrendPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FatMaxTrendPage.kt\ncom/heytap/sports/fatmax/FatMaxTrendPage$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,19:1\n1310#2,2:20\n*S KotlinDebug\n*F\n+ 1 FatMaxTrendPage.kt\ncom/heytap/sports/fatmax/FatMaxTrendPage$Companion\n*L\n15#1:20,2\n*E\n"})
    /* renamed from: com.heytap.sports.fatmax.FatMaxTrendPage$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FatMaxTrendPage a(int index) {
            FatMaxTrendPage fatMaxTrendPage;
            FatMaxTrendPage[] fatMaxTrendPageArrValues = FatMaxTrendPage.values();
            int length = fatMaxTrendPageArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    fatMaxTrendPage = null;
                    break;
                }
                fatMaxTrendPage = fatMaxTrendPageArrValues[i];
                if (fatMaxTrendPage.getIndex() == index) {
                    break;
                }
                i++;
            }
            return fatMaxTrendPage == null ? FatMaxTrendPage.DAY : fatMaxTrendPage;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ FatMaxTrendPage[] $values() {
        return new FatMaxTrendPage[]{DAY, WEEK, MONTH, YEAR};
    }

    static {
        FatMaxTrendPage[] fatMaxTrendPageArr$values = $values();
        $VALUES = fatMaxTrendPageArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(fatMaxTrendPageArr$values);
        INSTANCE = new Companion(null);
    }

    private FatMaxTrendPage(String str, int i, int i2) {
        this.index = i2;
    }

    @NotNull
    public static EnumEntries<FatMaxTrendPage> getEntries() {
        return $ENTRIES;
    }

    public static FatMaxTrendPage valueOf(String str) {
        return (FatMaxTrendPage) Enum.valueOf(FatMaxTrendPage.class, str);
    }

    public static FatMaxTrendPage[] values() {
        return (FatMaxTrendPage[]) $VALUES.clone();
    }

    public final int getIndex() {
        return this.index;
    }
}
