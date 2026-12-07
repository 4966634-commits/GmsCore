package com.heytap.health.menstrual_period.datahandler;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.menstrual.data.DateType;
import com.heytap.health.menstrual.data.PeriodCloseStatus;
import com.heytap.health.menstrual_period.R$color;
import com.heytap.health.menstrual_period.R$string;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0002\u0012\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/heytap/health/menstrual_period/datahandler/ButtonStateHelper;", "", "<init>", "()V", "", "Lcom/oplus/aiunit/vision/xh4;", "cycleList", "Ljava/time/LocalDate;", "date", "Lcom/heytap/health/menstrual_period/datahandler/ButtonStateHelper$ButtonState;", "c", "(Ljava/util/List;Ljava/time/LocalDate;)Lcom/heytap/health/menstrual_period/datahandler/ButtonStateHelper$ButtonState;", "curCycle", "Lcom/heytap/health/menstrual/data/DateType;", "dateType", "", "b", "(Ljava/time/LocalDate;Lcom/oplus/aiunit/vision/xh4;Ljava/util/List;Ljava/util/List;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/time/LocalDate;Lcom/oplus/aiunit/vision/xh4;Ljava/util/List;)Z", "Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "Lcom/heytap/health/menstrual_period/datahandler/CycleDataHandler;", "cycleDataHandler", "ButtonState", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButtonStateHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ButtonStateHelper.kt\ncom/heytap/health/menstrual_period/datahandler/ButtonStateHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,147:1\n295#2,2:148\n2746#2,3:150\n*S KotlinDebug\n*F\n+ 1 ButtonStateHelper.kt\ncom/heytap/health/menstrual_period/datahandler/ButtonStateHelper\n*L\n102#1:148,2\n115#1:150,3\n*E\n"})
/* loaded from: classes10.dex */
public final class ButtonStateHelper {
    public static final int c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final CycleDataHandler cycleDataHandler = new CycleDataHandler();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/menstrual_period/datahandler/ButtonStateHelper$ButtonState;", "", "btnText", "", "btnColor", "textColor", "<init>", "(Ljava/lang/String;IIII)V", "getBtnText", "()I", "getBtnColor", "getTextColor", "HIGHLIGHT_START", "UNHIGHLIGHT_START", "HIGHLIGHT_END", "UNHIGHLIGHT_END", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ButtonState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ButtonState[] $VALUES;
        public static final ButtonState HIGHLIGHT_END;
        public static final ButtonState HIGHLIGHT_START;
        public static final ButtonState UNHIGHLIGHT_END;
        public static final ButtonState UNHIGHLIGHT_START;
        private final int btnColor;
        private final int btnText;
        private final int textColor;

        private static final /* synthetic */ ButtonState[] $values() {
            return new ButtonState[]{HIGHLIGHT_START, UNHIGHLIGHT_START, HIGHLIGHT_END, UNHIGHLIGHT_END};
        }

        static {
            int i = R$string.menstrual_start_record;
            int i2 = R$color.menstrual_ff688e;
            int i3 = R$color.menstrual_edit_btn_bg;
            HIGHLIGHT_START = new ButtonState("HIGHLIGHT_START", 0, i, i2, i3);
            int i4 = R$color.menstrual_8_14000000;
            int i5 = R$color.menstrual_8A_000000;
            UNHIGHLIGHT_START = new ButtonState("UNHIGHLIGHT_START", 1, i, i4, i5);
            int i6 = R$string.menstrual_stop_record;
            HIGHLIGHT_END = new ButtonState("HIGHLIGHT_END", 2, i6, i2, i3);
            UNHIGHLIGHT_END = new ButtonState("UNHIGHLIGHT_END", 3, i6, i4, i5);
            ButtonState[] buttonStateArr$values = $values();
            $VALUES = buttonStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(buttonStateArr$values);
        }

        private ButtonState(String str, int i, int i2, int i3, int i4) {
            this.btnText = i2;
            this.btnColor = i3;
            this.textColor = i4;
        }

        @NotNull
        public static EnumEntries<ButtonState> getEntries() {
            return $ENTRIES;
        }

        public static ButtonState valueOf(String str) {
            return (ButtonState) Enum.valueOf(ButtonState.class, str);
        }

        public static ButtonState[] values() {
            return (ButtonState[]) $VALUES.clone();
        }

        public final int getBtnColor() {
            return this.btnColor;
        }

        public final int getBtnText() {
            return this.btnText;
        }

        public final int getTextColor() {
            return this.textColor;
        }
    }

    public final boolean a(LocalDate date, Cycle curCycle, List<Cycle> cycleList) {
        Object next;
        int status;
        Iterator<T> it = curCycle.e().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Period period = (Period) next;
            if (y45.n(date, y45.A(period.getStartDate(), null, 1, null), y45.A(period.getEndDate(), null, 1, null))) {
                break;
            }
        }
        Period period2 = (Period) next;
        if (period2 == null) {
            return false;
        }
        PeriodCloseStatus closeStatus = period2.getCloseStatus();
        if (closeStatus != null && ((status = closeStatus.getStatus()) == PeriodCloseStatus.MANUAL_CLOSE.getStatus() || status == PeriodCloseStatus.AUTO_CLOSE.getStatus())) {
            return false;
        }
        if (period2.getCloseStatus() == PeriodCloseStatus.PREDICT && Intrinsics.areEqual(y45.A(period2.getEndDate(), null, 1, null), date)) {
            f2b.o("CycleButtonStateHelper", "canShowHighlightEnd predict last day");
            return true;
        }
        List<Period> listE = curCycle.e();
        if (!(listE instanceof Collection) || !listE.isEmpty()) {
            Iterator<T> it2 = listE.iterator();
            while (it2.hasNext()) {
                if (((Period) it2.next()).getCloseStatus() == PeriodCloseStatus.PREDICT) {
                    break;
                }
            }
            if (period2.getCloseStatus() == PeriodCloseStatus.OPENING && Intrinsics.areEqual(y45.A(period2.getEndDate(), null, 1, null), date)) {
                f2b.o("CycleButtonStateHelper", "canShowHighlightEnd period last day");
                return true;
            }
        } else if (period2.getCloseStatus() == PeriodCloseStatus.OPENING) {
            f2b.o("CycleButtonStateHelper", "canShowHighlightEnd period last day");
            return true;
        }
        return false;
    }

    public final boolean b(LocalDate date, Cycle curCycle, List<Cycle> cycleList, List<? extends DateType> dateType) {
        if (curCycle.e().isEmpty()) {
            f2b.o("CycleButtonStateHelper", "date:" + date + " no period, show highlightStart");
            return true;
        }
        if (curCycle.e().size() == 1 && ((Period) CollectionsKt.first((List) curCycle.e())).getCloseStatus() == PeriodCloseStatus.PREDICT) {
            f2b.o("CycleButtonStateHelper", "predict cycle, all highlight");
            return true;
        }
        long endDate = curCycle.getEndDate();
        CycleDataHandler cycleDataHandler = this.cycleDataHandler;
        LocalDate localDateT = y45.t(curCycle.getEndDate(), 1);
        Intrinsics.checkNotNullExpressionValue(localDateT, "plusDays(...)");
        List<DateType> listS = cycleDataHandler.s(localDateT, cycleList);
        DateType dateType2 = DateType.PREDICT_PERIOD;
        if (!dateType.contains(dateType2)) {
            if (!listS.contains(dateType2)) {
                return false;
            }
            LocalDate localDateR = y45.r(endDate, 2);
            Intrinsics.checkNotNullExpressionValue(localDateR, "minusDays(...)");
            if (!y45.n(date, localDateR, y45.A(endDate, null, 1, null))) {
                return false;
            }
        }
        f2b.o("CycleButtonStateHelper", "date:" + date + " match predict, show highlightStart");
        return true;
    }

    @NotNull
    public final ButtonState c(@Nullable List<Cycle> cycleList, @Nullable LocalDate date) {
        if (date == null) {
            f2b.g("CycleButtonStateHelper", "getBtnState date == null!");
            return ButtonState.UNHIGHLIGHT_START;
        }
        f2b.c("CycleButtonStateHelper", "getBtnState date:" + date);
        List<DateType> listS = this.cycleDataHandler.s(date, cycleList);
        Cycle cycleU = this.cycleDataHandler.u(cycleList, date);
        if (cycleU == null) {
            return ButtonState.HIGHLIGHT_START;
        }
        f2b.o("CycleButtonStateHelper", "getBtnState " + listS);
        return !listS.contains(DateType.PERIOD) ? b(date, cycleU, cycleList, listS) ? ButtonState.HIGHLIGHT_START : ButtonState.UNHIGHLIGHT_START : a(date, cycleU, cycleList) ? ButtonState.HIGHLIGHT_END : ButtonState.UNHIGHLIGHT_END;
    }
}
