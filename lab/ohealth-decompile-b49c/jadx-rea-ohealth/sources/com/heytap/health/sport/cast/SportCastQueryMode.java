package com.heytap.health.sport.cast;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/sport/cast/SportCastQueryMode;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "EACH_INQUIRY", "ALWAYS_ALLOW", "ALWAYS_OFF", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SportCastQueryMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SportCastQueryMode[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    private final int value;
    public static final SportCastQueryMode EACH_INQUIRY = new SportCastQueryMode("EACH_INQUIRY", 0, 0);
    public static final SportCastQueryMode ALWAYS_ALLOW = new SportCastQueryMode("ALWAYS_ALLOW", 1, 1);
    public static final SportCastQueryMode ALWAYS_OFF = new SportCastQueryMode("ALWAYS_OFF", 2, 2);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/sport/cast/SportCastQueryMode$a;", "", "<init>", "()V", "", "value", "Lcom/heytap/health/sport/cast/SportCastQueryMode;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/heytap/health/sport/cast/SportCastQueryMode;", "sport_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportCastQueryMode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastQueryMode.kt\ncom/heytap/health/sport/cast/SportCastQueryMode$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,25:1\n295#2,2:26\n*S KotlinDebug\n*F\n+ 1 SportCastQueryMode.kt\ncom/heytap/health/sport/cast/SportCastQueryMode$Companion\n*L\n22#1:26,2\n*E\n"})
    /* renamed from: com.heytap.health.sport.cast.SportCastQueryMode$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SportCastQueryMode a(int value) {
            SportCastQueryMode next;
            Iterator<SportCastQueryMode> it = SportCastQueryMode.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getValue() == value) {
                    break;
                }
            }
            SportCastQueryMode sportCastQueryMode = next;
            return sportCastQueryMode == null ? SportCastQueryMode.EACH_INQUIRY : sportCastQueryMode;
        }

        public Companion() {
        }
    }

    private static final /* synthetic */ SportCastQueryMode[] $values() {
        return new SportCastQueryMode[]{EACH_INQUIRY, ALWAYS_ALLOW, ALWAYS_OFF};
    }

    static {
        SportCastQueryMode[] sportCastQueryModeArr$values = $values();
        $VALUES = sportCastQueryModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sportCastQueryModeArr$values);
        INSTANCE = new Companion(null);
    }

    private SportCastQueryMode(String str, int i, int i2) {
        this.value = i2;
    }

    @NotNull
    public static EnumEntries<SportCastQueryMode> getEntries() {
        return $ENTRIES;
    }

    public static SportCastQueryMode valueOf(String str) {
        return (SportCastQueryMode) Enum.valueOf(SportCastQueryMode.class, str);
    }

    public static SportCastQueryMode[] values() {
        return (SportCastQueryMode[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
