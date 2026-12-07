package com.heytap.health.menstrual_period.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUIDatePicker;
import com.coui.appcompat.picker.COUINumberPicker;
import com.heytap.health.menstrual_period.R$id;
import com.heytap.health.menstrual_period.R$layout;
import com.heytap.health.menstrual_period.R$plurals;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.ui.CycleChooseDialog;
import com.heytap.health.menstrual_period.viewmodel.CycleSettingViewModel;
import com.oplus.aiunit.vision.bsn;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.chrono.ChronoLocalDate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 *2\u00020\u0001:\u0005!*'+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J'\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u0004\u0018\u00010\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog;", "", "<init>", "()V", "", "g", "Landroid/content/Context;", "context", "Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$d;", "selectData", "", "isFromSetting", "o", "(Landroid/content/Context;Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$d;Z)V", "Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;", "settingStyle", "Landroid/view/ViewGroup;", "picker", "n", "(Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;Landroid/view/ViewGroup;Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$d;)V", CmcdData.OBJECT_TYPE_MANIFEST, "(Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$d;)V", "", "checkedDays", "Landroid/view/View;", "parentView", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/Integer;Landroid/view/View;Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;)Landroid/view/ViewGroup;", "Ljava/time/LocalDate;", "date", "j", "(Ljava/time/LocalDate;Landroid/view/View;)Landroid/view/ViewGroup;", "Lcom/oplus/aiunit/vision/bsn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/oplus/aiunit/vision/bsn;", "trackUtil", "Landroid/content/DialogInterface;", "b", "Landroid/content/DialogInterface;", "currentDialog", "c", "d", "CycleSettingStyle", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class CycleChooseDialog {
    public static final int d = 8;
    public static final LocalDate e = LocalDate.now().minusYears(2);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy trackUtil = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dj4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CycleChooseDialog.t();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public DialogInterface currentDialog;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;", "", "settingTitle", "", "settingDesc", "<init>", "(Ljava/lang/String;III)V", "getSettingTitle", "()I", "getSettingDesc", "PERIOD_SETTING", "CYCLE_SETTING", "LATEST_DATE_SETTING", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CycleSettingStyle {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CycleSettingStyle[] $VALUES;
        private final int settingDesc;
        private final int settingTitle;
        public static final CycleSettingStyle PERIOD_SETTING = new CycleSettingStyle("PERIOD_SETTING", 0, R$string.menstrual_continue_days_period, R$string.menstrual_period_continue_desc);
        public static final CycleSettingStyle CYCLE_SETTING = new CycleSettingStyle("CYCLE_SETTING", 1, R$string.menstrual_continue_days_cycle, R$string.menstrual_cycle_continue_desc);
        public static final CycleSettingStyle LATEST_DATE_SETTING = new CycleSettingStyle("LATEST_DATE_SETTING", 2, R$string.menstrual_latest_start_days, R$string.menstrual_null_str);

        private static final /* synthetic */ CycleSettingStyle[] $values() {
            return new CycleSettingStyle[]{PERIOD_SETTING, CYCLE_SETTING, LATEST_DATE_SETTING};
        }

        static {
            CycleSettingStyle[] cycleSettingStyleArr$values = $values();
            $VALUES = cycleSettingStyleArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(cycleSettingStyleArr$values);
        }

        private CycleSettingStyle(String str, int i, int i2, int i3) {
            this.settingTitle = i2;
            this.settingDesc = i3;
        }

        @NotNull
        public static EnumEntries<CycleSettingStyle> getEntries() {
            return $ENTRIES;
        }

        public static CycleSettingStyle valueOf(String str) {
            return (CycleSettingStyle) Enum.valueOf(CycleSettingStyle.class, str);
        }

        public static CycleSettingStyle[] values() {
            return (CycleSettingStyle[]) $VALUES.clone();
        }

        public final int getSettingDesc() {
            return this.settingDesc;
        }

        public final int getSettingTitle() {
            return this.settingTitle;
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006 "}, d2 = {"Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$b;", "Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$d;", "Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;", "settingStyle", "Ljava/time/LocalDate;", "selectDate", "Lkotlin/Function1;", "", "", "onSelectDate", "<init>", "(Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;Ljava/time/LocalDate;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;", "()Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;", "b", "Ljava/time/LocalDate;", "c", "()Ljava/time/LocalDate;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.menstrual_period.ui.CycleChooseDialog$b, reason: from toString */
    public static final /* data */ class DateSelectData implements d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CycleSettingStyle settingStyle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalDate selectDate;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<Long, Unit> onSelectDate;

        /* JADX WARN: Multi-variable type inference failed */
        public DateSelectData(@NotNull CycleSettingStyle settingStyle, @NotNull LocalDate selectDate, @NotNull Function1<? super Long, Unit> onSelectDate) {
            Intrinsics.checkNotNullParameter(settingStyle, "settingStyle");
            Intrinsics.checkNotNullParameter(selectDate, "selectDate");
            Intrinsics.checkNotNullParameter(onSelectDate, "onSelectDate");
            this.settingStyle = settingStyle;
            this.selectDate = selectDate;
            this.onSelectDate = onSelectDate;
        }

        @Override // com.heytap.health.menstrual_period.ui.CycleChooseDialog.d
        @NotNull
        /* renamed from: a, reason: from getter */
        public CycleSettingStyle getSettingStyle() {
            return this.settingStyle;
        }

        @NotNull
        public final Function1<Long, Unit> b() {
            return this.onSelectDate;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final LocalDate getSelectDate() {
            return this.selectDate;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DateSelectData)) {
                return false;
            }
            DateSelectData dateSelectData = (DateSelectData) other;
            return this.settingStyle == dateSelectData.settingStyle && Intrinsics.areEqual(this.selectDate, dateSelectData.selectDate) && Intrinsics.areEqual(this.onSelectDate, dateSelectData.onSelectDate);
        }

        public int hashCode() {
            return (((this.settingStyle.hashCode() * 31) + this.selectDate.hashCode()) * 31) + this.onSelectDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateSelectData(settingStyle=" + this.settingStyle + ", selectDate=" + this.selectDate + ", onSelectDate=" + this.onSelectDate + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$c;", "Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$d;", "Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;", "settingStyle", "", "selectDay", "Lkotlin/Function1;", "", "onSelectDay", "<init>", "(Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;ILkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;", "()Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;", "b", "I", "c", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.menstrual_period.ui.CycleChooseDialog$c, reason: from toString */
    public static final /* data */ class DaysSelectData implements d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CycleSettingStyle settingStyle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int selectDay;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function1<Integer, Unit> onSelectDay;

        /* JADX WARN: Multi-variable type inference failed */
        public DaysSelectData(@NotNull CycleSettingStyle settingStyle, int i, @NotNull Function1<? super Integer, Unit> onSelectDay) {
            Intrinsics.checkNotNullParameter(settingStyle, "settingStyle");
            Intrinsics.checkNotNullParameter(onSelectDay, "onSelectDay");
            this.settingStyle = settingStyle;
            this.selectDay = i;
            this.onSelectDay = onSelectDay;
        }

        @Override // com.heytap.health.menstrual_period.ui.CycleChooseDialog.d
        @NotNull
        /* renamed from: a, reason: from getter */
        public CycleSettingStyle getSettingStyle() {
            return this.settingStyle;
        }

        @NotNull
        public final Function1<Integer, Unit> b() {
            return this.onSelectDay;
        }

        /* renamed from: c, reason: from getter */
        public final int getSelectDay() {
            return this.selectDay;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DaysSelectData)) {
                return false;
            }
            DaysSelectData daysSelectData = (DaysSelectData) other;
            return this.settingStyle == daysSelectData.settingStyle && this.selectDay == daysSelectData.selectDay && Intrinsics.areEqual(this.onSelectDay, daysSelectData.onSelectDay);
        }

        public int hashCode() {
            return (((this.settingStyle.hashCode() * 31) + Integer.hashCode(this.selectDay)) * 31) + this.onSelectDay.hashCode();
        }

        @NotNull
        public String toString() {
            return "DaysSelectData(settingStyle=" + this.settingStyle + ", selectDay=" + this.selectDay + ", onSelectDay=" + this.onSelectDay + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$d;", "", "Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;", "settingStyle", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface d {
        @NotNull
        /* renamed from: a */
        CycleSettingStyle getSettingStyle();
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class e {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CycleSettingStyle.values().length];
            try {
                iArr[CycleSettingStyle.PERIOD_SETTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CycleSettingStyle.CYCLE_SETTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final String k(int i) {
        return w0h.h(R$plurals.menstrual_single_day, i);
    }

    public static final String l(int i) {
        return w0h.h(R$plurals.menstrual_single_day, i);
    }

    public static /* synthetic */ void p(CycleChooseDialog cycleChooseDialog, Context context, d dVar, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        cycleChooseDialog.o(context, dVar, z);
    }

    public static final void q(CycleChooseDialog cycleChooseDialog, CycleSettingStyle cycleSettingStyle, ViewGroup viewGroup, d dVar, DialogInterface dialogInterface, int i) {
        cycleChooseDialog.n(cycleSettingStyle, viewGroup, dVar);
    }

    public static final void r(CycleChooseDialog cycleChooseDialog, CycleSettingStyle cycleSettingStyle, d dVar, DialogInterface dialogInterface, int i) {
        cycleChooseDialog.m(cycleSettingStyle, dVar);
    }

    public static final void s(CycleChooseDialog cycleChooseDialog, DialogInterface dialogInterface) {
        cycleChooseDialog.currentDialog = null;
    }

    public static final bsn t() {
        return new bsn();
    }

    public final void g() {
        DialogInterface dialogInterface = this.currentDialog;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        this.currentDialog = null;
    }

    public final bsn h() {
        return (bsn) this.trackUtil.getValue();
    }

    public final ViewGroup i(Integer checkedDays, View parentView, CycleSettingStyle settingStyle) {
        COUINumberPicker cOUINumberPicker = (COUINumberPicker) parentView.findViewById(R$id.days_picker);
        COUIDatePicker cOUIDatePicker = (COUIDatePicker) parentView.findViewById(R$id.date_picker);
        if (cOUINumberPicker != null) {
            cOUINumberPicker.setVisibility(0);
        }
        if (cOUIDatePicker != null) {
            cOUIDatePicker.setVisibility(8);
        }
        if (settingStyle == CycleSettingStyle.PERIOD_SETTING) {
            if (cOUINumberPicker == null) {
                return null;
            }
            cOUINumberPicker.setMinValue(2);
            cOUINumberPicker.setMaxValue(15);
            cOUINumberPicker.setValue((checkedDays == null || checkedDays.intValue() <= 0) ? 5 : checkedDays.intValue());
            cOUINumberPicker.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.hj4
                @Override // com.coui.appcompat.picker.COUINumberPicker.c
                public final String a(int i) {
                    return CycleChooseDialog.k(i);
                }
            });
            return cOUINumberPicker;
        }
        if (cOUINumberPicker == null) {
            return null;
        }
        cOUINumberPicker.setMinValue(15);
        cOUINumberPicker.setMaxValue(90);
        cOUINumberPicker.setValue((checkedDays == null || checkedDays.intValue() <= 0) ? 28 : checkedDays.intValue());
        cOUINumberPicker.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.ij4
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i) {
                return CycleChooseDialog.l(i);
            }
        });
        return cOUINumberPicker;
    }

    public final ViewGroup j(LocalDate date, View parentView) {
        COUINumberPicker cOUINumberPicker = (COUINumberPicker) parentView.findViewById(R$id.days_picker);
        COUIDatePicker cOUIDatePicker = (COUIDatePicker) parentView.findViewById(R$id.date_picker);
        if (cOUINumberPicker != null) {
            cOUINumberPicker.setVisibility(8);
        }
        if (cOUIDatePicker != null) {
            cOUIDatePicker.setVisibility(0);
        }
        if (cOUIDatePicker == null) {
            return null;
        }
        LocalDate LAST_PERIOD_DAY_EARLIEST = e;
        Intrinsics.checkNotNullExpressionValue(LAST_PERIOD_DAY_EARLIEST, "LAST_PERIOD_DAY_EARLIEST");
        cOUIDatePicker.setMinDate(y45.E(LAST_PERIOD_DAY_EARLIEST, null, 1, null));
        LocalDate localDateNow = LocalDate.now();
        Intrinsics.checkNotNullExpressionValue(localDateNow, "now(...)");
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        Intrinsics.checkNotNullExpressionValue(zoneIdSystemDefault, "systemDefault(...)");
        cOUIDatePicker.setMaxDate(y45.D(localDateNow, zoneIdSystemDefault));
        if (date == null) {
            date = LocalDate.now();
        }
        if (date.compareTo((ChronoLocalDate) LAST_PERIOD_DAY_EARLIEST) >= 0) {
            cOUIDatePicker.z(date.getYear(), date.getMonthValue() - 1, date.getDayOfMonth());
            return cOUIDatePicker;
        }
        LocalDate localDateNow2 = LocalDate.now();
        cOUIDatePicker.z(localDateNow2.getYear(), localDateNow2.getMonthValue() - 1, localDateNow2.getDayOfMonth());
        return cOUIDatePicker;
    }

    public final void m(CycleSettingStyle settingStyle, d selectData) {
        int i = e.$EnumSwitchMapping$0[settingStyle.ordinal()];
        if (i == 1) {
            Intrinsics.checkNotNull(selectData, "null cannot be cast to non-null type com.heytap.health.menstrual_period.ui.CycleChooseDialog.DaysSelectData");
            ((DaysSelectData) selectData).b().invoke(Integer.valueOf(CycleSettingViewModel.ValueType.FORGET.getValue()));
            h().h();
        } else if (i != 2) {
            Intrinsics.checkNotNull(selectData, "null cannot be cast to non-null type com.heytap.health.menstrual_period.ui.CycleChooseDialog.DateSelectData");
            ((DateSelectData) selectData).b().invoke(Long.valueOf(CycleSettingViewModel.ValueType.FORGET.getValue()));
            h().f();
        } else {
            Intrinsics.checkNotNull(selectData, "null cannot be cast to non-null type com.heytap.health.menstrual_period.ui.CycleChooseDialog.DaysSelectData");
            ((DaysSelectData) selectData).b().invoke(Integer.valueOf(CycleSettingViewModel.ValueType.FORGET.getValue()));
            h().d();
        }
    }

    public final void n(CycleSettingStyle settingStyle, ViewGroup picker, d selectData) {
        int i = e.$EnumSwitchMapping$0[settingStyle.ordinal()];
        if (i == 1 || i == 2) {
            Intrinsics.checkNotNull(picker, "null cannot be cast to non-null type com.coui.appcompat.picker.COUINumberPicker");
            Intrinsics.checkNotNull(selectData, "null cannot be cast to non-null type com.heytap.health.menstrual_period.ui.CycleChooseDialog.DaysSelectData");
            ((DaysSelectData) selectData).b().invoke(Integer.valueOf(((COUINumberPicker) picker).getValue()));
            return;
        }
        Intrinsics.checkNotNull(picker, "null cannot be cast to non-null type com.coui.appcompat.picker.COUIDatePicker");
        COUIDatePicker cOUIDatePicker = (COUIDatePicker) picker;
        Intrinsics.checkNotNull(selectData, "null cannot be cast to non-null type com.heytap.health.menstrual_period.ui.CycleChooseDialog.DateSelectData");
        Function1<Long, Unit> function1B = ((DateSelectData) selectData).b();
        LocalDate localDateOf = LocalDate.of(cOUIDatePicker.getYear(), cOUIDatePicker.getMonth() + 1, cOUIDatePicker.getDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateOf, "of(...)");
        function1B.invoke(Long.valueOf(y45.E(localDateOf, null, 1, null)));
    }

    public final void o(@NotNull Context context, @NotNull final d selectData, boolean isFromSetting) {
        final ViewGroup viewGroupI;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectData, "selectData");
        g();
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.menstrual_cycle_choose_frag, (ViewGroup) null, false);
        View viewFindViewById = viewInflate.findViewById(R$id.choose_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = viewInflate.findViewById(R$id.choose_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        final CycleSettingStyle settingStyle = selectData.getSettingStyle();
        ((TextView) viewFindViewById).setText(w0h.j(settingStyle.getSettingTitle()));
        ((TextView) viewFindViewById2).setText(w0h.j(settingStyle.getSettingDesc()));
        if (settingStyle == CycleSettingStyle.LATEST_DATE_SETTING) {
            LocalDate selectDate = ((DateSelectData) selectData).getSelectDate();
            Intrinsics.checkNotNull(viewInflate);
            viewGroupI = j(selectDate, viewInflate);
        } else {
            Integer numValueOf = Integer.valueOf(((DaysSelectData) selectData).getSelectDay());
            Intrinsics.checkNotNull(viewInflate);
            viewGroupI = i(numValueOf, viewInflate, settingStyle);
        }
        if (viewGroupI != null) {
            AlertDialog alertDialogShow = new COUIAlertDialogBuilder(context).f0(80).setView(viewInflate).setPositiveButton(w0h.j(com.heytap.health.base.R$string.lib_base_dialog_confirm), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ej4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    CycleChooseDialog.q(this.i, settingStyle, viewGroupI, selectData, dialogInterface, i);
                }
            }).setNegativeButton(isFromSetting ? w0h.j(com.heytap.health.base.R$string.lib_base_share_dialog_cancel) : w0h.j(R$string.menstrual_forget), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.fj4
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    CycleChooseDialog.r(this.i, settingStyle, selectData, dialogInterface, i);
                }
            }).show();
            alertDialogShow.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.oplus.aiunit.vision.gj4
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    CycleChooseDialog.s(this.i, dialogInterface);
                }
            });
            this.currentDialog = alertDialogShow;
        } else {
            f2b.g("CycleChooseFrag", "genDialogView picker == null:" + settingStyle);
        }
    }
}
