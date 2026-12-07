package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.picker.COUINumberPicker;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.sports.cast.realtime.SportEndCalibrationType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0001\u001bB1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/o8k;", "", "Landroid/app/Activity;", "activity", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/s8k;", "", "onConfirm", "Lkotlin/Function0;", "onUseOriginal", "<init>", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lcom/oplus/aiunit/vision/t8k;", "spec", "e", "(Lcom/oplus/aiunit/vision/t8k;)V", "c", "()V", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/t8k;)I", "d", "", "distanceInMiles", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/t8k;Z)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/app/Activity;", "b", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "Landroidx/appcompat/app/AlertDialog;", "Landroidx/appcompat/app/AlertDialog;", "dialog", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class o8k {
    public static final int f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Activity activity;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function1<SportEndCalibrationSelection, Unit> onConfirm;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onUseOriginal;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public AlertDialog dialog;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportEndCalibrationType.values().length];
            try {
                iArr[SportEndCalibrationType.DISTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportEndCalibrationType.FLOOR_LAYER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o8k(@NotNull Activity activity, @NotNull Function1<? super SportEndCalibrationSelection, Unit> onConfirm, @NotNull Function0<Unit> onUseOriginal) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onUseOriginal, "onUseOriginal");
        this.activity = activity;
        this.onConfirm = onConfirm;
        this.onUseOriginal = onUseOriginal;
    }

    public static final void f(SportEndCalibrationSpec sportEndCalibrationSpec, SportEndCalibrationPickerModel q8kVar, COUINumberPicker cOUINumberPicker, o8k o8kVar, DialogInterface dialogInterface, int i) {
        SportEndCalibrationSelection sportEndCalibrationSelection = new SportEndCalibrationSelection(sportEndCalibrationSpec.getType(), q8kVar.d(cOUINumberPicker.getValue()));
        f2b.c("SportEndCalibrationDialog", "confirm end calibration: " + sportEndCalibrationSelection);
        dialogInterface.dismiss();
        o8kVar.onConfirm.invoke(sportEndCalibrationSelection);
    }

    public static final void g(o8k o8kVar, DialogInterface dialogInterface) {
        o8kVar.onUseOriginal.invoke();
    }

    public final void c() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.dialog = null;
    }

    public final int d(SportEndCalibrationSpec spec) {
        int i = b.$EnumSwitchMapping$0[spec.getType().ordinal()];
        if (i == 1) {
            return com.heytap.sports.sportcast.R$string.sport_cast_calibrate_distance_message;
        }
        if (i == 2) {
            return com.heytap.sports.sportcast.R$string.sport_cast_calibrate_floor_message;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final void e(@NotNull final SportEndCalibrationSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        c();
        View viewInflate = LayoutInflater.from(this.activity).inflate(com.heytap.sports.sportcast.R$layout.sport_cast_end_calibration_select_dialog, (ViewGroup) null);
        final COUINumberPicker cOUINumberPicker = (COUINumberPicker) viewInflate.findViewById(com.heytap.sports.sportcast.R$id.sport_cast_end_calibration_picker);
        boolean z = spec.getType() == SportEndCalibrationType.DISTANCE && fwk.L();
        final SportEndCalibrationPickerModel q8kVarB = SportEndCalibrationPickerModel.INSTANCE.b(spec, z);
        cOUINumberPicker.setHasBackground(true);
        cOUINumberPicker.setMinValue(0);
        cOUINumberPicker.setMaxValue(RangesKt.coerceAtLeast(q8kVarB.getItemCount() - 1, 0));
        cOUINumberPicker.setDisplayedValues(q8kVarB.a(i(spec, z)));
        cOUINumberPicker.setValue(q8kVarB.getSelectedIndex());
        AlertDialog alertDialogCreate = new HealthAlertDialogBuilder(this.activity).f0(80).setTitle(h(spec)).setMessage(d(spec)).setView(viewInflate).setCancelable(true).setPositiveButton(com.heytap.health.base.R$string.lib_base_dialog_confirm, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.m8k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                o8k.f(spec, q8kVarB, cOUINumberPicker, this, dialogInterface, i);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.n8k
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                o8k.g(this.i, dialogInterface);
            }
        });
        this.dialog = alertDialogCreate;
        alertDialogCreate.show();
    }

    public final int h(SportEndCalibrationSpec spec) {
        int i = b.$EnumSwitchMapping$0[spec.getType().ordinal()];
        if (i == 1) {
            return com.heytap.sports.sportcast.R$string.sport_cast_calibrate_distance_title;
        }
        if (i == 2) {
            return com.heytap.sports.sportcast.R$string.sport_cast_calibrate_floor_title;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String i(SportEndCalibrationSpec spec, boolean distanceInMiles) {
        if (spec.getType() == SportEndCalibrationType.FLOOR_LAYER) {
            String string = this.activity.getString(com.heytap.sports.sportcast.R$string.sport_cast_floor_unit);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (distanceInMiles) {
            String string2 = this.activity.getString(com.heytap.sports.sportcast.R$string.sport_cast_distance_unit_mile);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = this.activity.getString(com.heytap.sports.sportcast.R$string.sport_cast_distance_unit);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }
}
