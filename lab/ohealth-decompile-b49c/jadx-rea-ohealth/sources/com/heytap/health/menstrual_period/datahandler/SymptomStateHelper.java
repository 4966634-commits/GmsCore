package com.heytap.health.menstrual_period.datahandler;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual_period.data.SymptomType;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"Lcom/heytap/health/menstrual_period/datahandler/SymptomStateHelper;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "SymptomState", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class SymptomStateHelper {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/health/menstrual_period/datahandler/SymptomStateHelper$SymptomState;", "", "<init>", "(Ljava/lang/String;I)V", "CHECKED", "NORMAL", "UNCHECKED", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SymptomState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SymptomState[] $VALUES;
        public static final SymptomState CHECKED = new SymptomState("CHECKED", 0);
        public static final SymptomState NORMAL = new SymptomState("NORMAL", 1);
        public static final SymptomState UNCHECKED = new SymptomState("UNCHECKED", 2);

        private static final /* synthetic */ SymptomState[] $values() {
            return new SymptomState[]{CHECKED, NORMAL, UNCHECKED};
        }

        static {
            SymptomState[] symptomStateArr$values = $values();
            $VALUES = symptomStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(symptomStateArr$values);
        }

        private SymptomState(String str, int i) {
        }

        @NotNull
        public static EnumEntries<SymptomState> getEntries() {
            return $ENTRIES;
        }

        public static SymptomState valueOf(String str) {
            return (SymptomState) Enum.valueOf(SymptomState.class, str);
        }

        public static SymptomState[] values() {
            return (SymptomState[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/heytap/health/menstrual_period/datahandler/SymptomStateHelper$a;", "", "<init>", "()V", "Lcom/heytap/health/menstrual_period/datahandler/SymptomStateHelper$SymptomState;", "checkState", "Lcom/heytap/health/menstrual_period/data/SymptomType;", "symptomType", "d", "(Lcom/heytap/health/menstrual_period/datahandler/SymptomStateHelper$SymptomState;Lcom/heytap/health/menstrual_period/data/SymptomType;)Lcom/heytap/health/menstrual_period/datahandler/SymptomStateHelper$SymptomState;", "", "symptomValue", "Lcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;", "symptomValueBase", "c", "(ILcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;Lcom/heytap/health/menstrual_period/data/SymptomType;)Lcom/heytap/health/menstrual_period/datahandler/SymptomStateHelper$SymptomState;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(ILcom/heytap/health/menstrual_period/data/SymptomType$SymptomValueBase;)Lcom/heytap/health/menstrual_period/datahandler/SymptomStateHelper$SymptomState;", "b", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.menstrual_period.datahandler.SymptomStateHelper$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SymptomState a(int symptomValue, SymptomType.SymptomValueBase symptomValueBase) {
            SymptomType.PhysicalSymptom.Companion companion = SymptomType.PhysicalSymptom.INSTANCE;
            return companion.b(symptomValue) ? SymptomState.NORMAL : companion.c(symptomValue) ? symptomValueBase == SymptomType.PhysicalSymptom.VALUE.Normal ? SymptomState.NORMAL : SymptomState.UNCHECKED : (companion.a(symptomValue) && symptomValueBase == SymptomType.PhysicalSymptom.VALUE.Normal) ? SymptomState.UNCHECKED : SymptomState.NORMAL;
        }

        public final SymptomState b(int symptomValue, SymptomType.SymptomValueBase symptomValueBase) {
            SymptomType.Skin.Companion companion = SymptomType.Skin.INSTANCE;
            return companion.c(symptomValue) ? SymptomState.NORMAL : companion.b(symptomValue) ? symptomValueBase == SymptomType.Skin.VALUE.Good ? SymptomState.NORMAL : SymptomState.UNCHECKED : (companion.a(symptomValue) && symptomValueBase == SymptomType.Skin.VALUE.Good) ? SymptomState.UNCHECKED : SymptomState.NORMAL;
        }

        @NotNull
        public final SymptomState c(int symptomValue, @NotNull SymptomType.SymptomValueBase symptomValueBase, @NotNull SymptomType symptomType) {
            Intrinsics.checkNotNullParameter(symptomValueBase, "symptomValueBase");
            Intrinsics.checkNotNullParameter(symptomType, "symptomType");
            return symptomType.isValueChecked(symptomValueBase, symptomValue) ? SymptomState.CHECKED : symptomType instanceof SymptomType.PhysicalSymptom ? a(symptomValue, symptomValueBase) : symptomType instanceof SymptomType.Skin ? b(symptomValue, symptomValueBase) : (symptomValue == 0 || symptomType.isMultiChoice()) ? SymptomState.NORMAL : SymptomState.UNCHECKED;
        }

        @NotNull
        public final SymptomState d(@NotNull SymptomState checkState, @NotNull SymptomType symptomType) {
            Intrinsics.checkNotNullParameter(checkState, "checkState");
            Intrinsics.checkNotNullParameter(symptomType, "symptomType");
            SymptomState symptomState = SymptomState.CHECKED;
            return checkState == symptomState ? symptomType.isMultiChoice() ? SymptomState.NORMAL : SymptomState.UNCHECKED : symptomState;
        }

        public Companion() {
        }
    }
}
