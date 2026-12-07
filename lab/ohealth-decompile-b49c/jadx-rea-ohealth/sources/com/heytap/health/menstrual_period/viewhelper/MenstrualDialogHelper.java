package com.heytap.health.menstrual_period.viewhelper;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.menstrual_period.R$id;
import com.heytap.health.menstrual_period.R$layout;
import com.heytap.health.menstrual_period.R$plurals;
import com.heytap.health.menstrual_period.R$string;
import com.heytap.health.menstrual_period.ui.CycleChooseDialog;
import com.heytap.health.menstrual_period.viewhelper.MenstrualDialogHelper;
import com.heytap.health.menstrual_period.viewmodel.CycleSettingViewModel;
import com.oplus.aiunit.vision.bsn;
import com.oplus.aiunit.vision.dsn;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.y45;
import java.time.LocalDate;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002\",B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0003J=\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/heytap/health/menstrual_period/viewhelper/MenstrualDialogHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/heytap/health/menstrual_period/viewmodel/CycleSettingViewModel;", "viewModel", "Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;", "settingStyle", "Lkotlin/Function0;", "", "onClickBtn", "k", "(Landroid/content/Context;Lcom/heytap/health/menstrual_period/viewmodel/CycleSettingViewModel;Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$CycleSettingStyle;Lkotlin/jvm/functions/Function0;)V", "Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$d;", "selectData", "o", "(Landroid/content/Context;Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog$d;)V", "g", "Lcom/heytap/health/menstrual_period/viewhelper/MenstrualDialogHelper$DialogType;", "dialogType", "", "periodDays", "cycleDays", "onClickFinish", TtmlNode.TAG_P, "(Landroid/content/Context;Lcom/heytap/health/menstrual_period/viewhelper/MenstrualDialogHelper$DialogType;IILkotlin/jvm/functions/Function0;)V", "j", "(II)Lcom/heytap/health/menstrual_period/viewhelper/MenstrualDialogHelper$DialogType;", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/heytap/health/menstrual_period/viewhelper/MenstrualDialogHelper$DialogType;II)Ljava/lang/String;", "Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/health/menstrual_period/ui/CycleChooseDialog;", "cycleChooseDialog", "Lcom/oplus/aiunit/vision/dsn;", "b", "Lcom/oplus/aiunit/vision/dsn;", "trackUtil", "c", "DialogType", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class MenstrualDialogHelper {
    public static final int d = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy cycleChooseDialog = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rzb
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MenstrualDialogHelper.f();
        }
    });

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final dsn trackUtil = new dsn();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/menstrual_period/viewhelper/MenstrualDialogHelper$DialogType;", "", "<init>", "(Ljava/lang/String;I)V", "DIALOG_5", "DIALOG_28", "DIALOG_5_28", "NONE", "menstrual_period_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DialogType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DialogType[] $VALUES;
        public static final DialogType DIALOG_5 = new DialogType("DIALOG_5", 0);
        public static final DialogType DIALOG_28 = new DialogType("DIALOG_28", 1);
        public static final DialogType DIALOG_5_28 = new DialogType("DIALOG_5_28", 2);
        public static final DialogType NONE = new DialogType("NONE", 3);

        private static final /* synthetic */ DialogType[] $values() {
            return new DialogType[]{DIALOG_5, DIALOG_28, DIALOG_5_28, NONE};
        }

        static {
            DialogType[] dialogTypeArr$values = $values();
            $VALUES = dialogTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(dialogTypeArr$values);
        }

        private DialogType(String str, int i) {
        }

        @NotNull
        public static EnumEntries<DialogType> getEntries() {
            return $ENTRIES;
        }

        public static DialogType valueOf(String str) {
            return (DialogType) Enum.valueOf(DialogType.class, str);
        }

        public static DialogType[] values() {
            return (DialogType[]) $VALUES.clone();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CycleChooseDialog.CycleSettingStyle.values().length];
            try {
                iArr[CycleChooseDialog.CycleSettingStyle.LATEST_DATE_SETTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CycleChooseDialog.CycleSettingStyle.CYCLE_SETTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CycleChooseDialog.CycleSettingStyle.PERIOD_SETTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DialogType.values().length];
            try {
                iArr2[DialogType.DIALOG_5.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DialogType.DIALOG_28.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DialogType.DIALOG_5_28.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final CycleChooseDialog f() {
        return new CycleChooseDialog();
    }

    public static final Unit l(CycleSettingViewModel cycleSettingViewModel, Function0 function0, long j) {
        new bsn().e(y45.A(j, null, 1, null));
        cycleSettingViewModel.L(j);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit m(CycleSettingViewModel cycleSettingViewModel, Function0 function0, int i) {
        new bsn().c(i);
        cycleSettingViewModel.K(i);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit n(CycleSettingViewModel cycleSettingViewModel, Function0 function0, int i) {
        new bsn().g(i);
        cycleSettingViewModel.M(i);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void q(Function0 function0, DialogInterface dialogInterface, int i) {
        function0.invoke();
    }

    public final void g() {
        h().g();
    }

    public final CycleChooseDialog h() {
        return (CycleChooseDialog) this.cycleChooseDialog.getValue();
    }

    public final String i(DialogType dialogType, int periodDays, int cycleDays) {
        int i = b.$EnumSwitchMapping$1[dialogType.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return "";
        }
        int i2 = R$string.menstrual_cycle_predict_all;
        int i3 = R$plurals.menstrual_single_day;
        if (periodDays == -1) {
            periodDays = 5;
        }
        String strH = w0h.h(i3, periodDays);
        if (cycleDays == -1) {
            cycleDays = 28;
        }
        return w0h.n(i2, strH, w0h.h(i3, cycleDays));
    }

    @NotNull
    public final DialogType j(int periodDays, int cycleDays) {
        f2b.o("MenstrualDialogHelper", "getDialogType " + periodDays + ", :" + cycleDays);
        return (periodDays <= 0 || cycleDays <= 0) ? (periodDays > 0 || cycleDays > 0) ? cycleDays > 0 ? DialogType.DIALOG_5 : DialogType.DIALOG_28 : DialogType.DIALOG_5_28 : DialogType.NONE;
    }

    public final void k(@NotNull Context context, @NotNull final CycleSettingViewModel viewModel, @NotNull CycleChooseDialog.CycleSettingStyle settingStyle, @NotNull final Function0<Unit> onClickBtn) {
        LocalDate localDateNow;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(settingStyle, "settingStyle");
        Intrinsics.checkNotNullParameter(onClickBtn, "onClickBtn");
        f2b.g("MenstrualDialogHelper", "showDateSettingDialog " + settingStyle);
        int i = b.$EnumSwitchMapping$0[settingStyle.ordinal()];
        if (i == 1) {
            CycleChooseDialog cycleChooseDialogH = h();
            Long value = viewModel.D().getValue();
            if (value == null || (localDateNow = y45.A(value.longValue(), null, 1, null)) == null) {
                localDateNow = LocalDate.now();
            }
            Intrinsics.checkNotNull(localDateNow);
            CycleChooseDialog.p(cycleChooseDialogH, context, new CycleChooseDialog.DateSelectData(settingStyle, localDateNow, new Function1() { // from class: com.oplus.aiunit.vision.tzb
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MenstrualDialogHelper.l(viewModel, onClickBtn, ((Long) obj).longValue());
                }
            }), false, 4, null);
            return;
        }
        if (i == 2) {
            CycleChooseDialog cycleChooseDialogH2 = h();
            Integer value2 = viewModel.y().getValue();
            CycleChooseDialog.p(cycleChooseDialogH2, context, new CycleChooseDialog.DaysSelectData(settingStyle, value2 != null ? value2.intValue() : 28, new Function1() { // from class: com.oplus.aiunit.vision.uzb
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MenstrualDialogHelper.m(viewModel, onClickBtn, ((Integer) obj).intValue());
                }
            }), false, 4, null);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            CycleChooseDialog cycleChooseDialogH3 = h();
            Integer value3 = viewModel.F().getValue();
            CycleChooseDialog.p(cycleChooseDialogH3, context, new CycleChooseDialog.DaysSelectData(settingStyle, value3 != null ? value3.intValue() : 5, new Function1() { // from class: com.oplus.aiunit.vision.vzb
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MenstrualDialogHelper.n(viewModel, onClickBtn, ((Integer) obj).intValue());
                }
            }), false, 4, null);
        }
    }

    public final void o(@NotNull Context context, @NotNull CycleChooseDialog.d selectData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectData, "selectData");
        h().o(context, selectData, true);
    }

    public final void p(@NotNull Context context, @Nullable DialogType dialogType, int periodDays, int cycleDays, @NotNull final Function0<Unit> onClickFinish) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onClickFinish, "onClickFinish");
        f2b.o("MenstrualDialogHelper", "showSettingDialog context:" + context + ", dialogType:" + dialogType);
        if (dialogType != null) {
            try {
                if (dialogType != DialogType.NONE) {
                    View viewInflate = LayoutInflater.from(context).inflate(R$layout.menstrual_dialog_show_content, (ViewGroup) null, false);
                    ((TextView) viewInflate.findViewById(R$id.statement_ua_content)).setText(i(dialogType, periodDays, cycleDays));
                    new AlertDismissDialog.Builder(context).setTitle(w0h.j(R$string.menstrual_cycle_predict)).setView(viewInflate).setPositiveButton(w0h.j(R$string.menstrual_i_know), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.szb
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            MenstrualDialogHelper.q(onClickFinish, dialogInterface, i);
                        }
                    }).show();
                    return;
                }
            } catch (Exception e) {
                f2b.o("MenstrualDialogHelper", "showSettingDialog error:" + e.getMessage());
                return;
            }
        }
        f2b.g("MenstrualDialogHelper", "showSettingDialog dialogType error");
        onClickFinish.invoke();
    }
}
