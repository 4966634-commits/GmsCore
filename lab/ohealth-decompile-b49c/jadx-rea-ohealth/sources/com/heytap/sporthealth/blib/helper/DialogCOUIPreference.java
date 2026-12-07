package com.heytap.sporthealth.blib.helper;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.preference.DialogPreference;
import androidx.preference.Preference;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.preference.COUIEditTextPreference;
import com.heytap.sporthealth.blib.helper.DialogCOUIPreference;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\r\u001a\u00020\u00062\u001e\u0010\f\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010*\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R*\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR9\u0010&\u001a\u0019\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00060\u001c¢\u0006\u0002\b\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R.\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00106\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/DialogCOUIPreference;", "Lcom/coui/appcompat/preference/COUIEditTextPreference;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "onClick", "()V", "Lkotlin/Function3;", "", "", "onChange", "I", "(Lkotlin/jvm/functions/Function3;)V", "", "Lkotlin/Pair;", "q", "(Ljava/lang/Object;)Lkotlin/Pair;", "Lkotlin/Function0;", "", "v", "Lkotlin/jvm/functions/Function0;", "getInterceptClick", "()Lkotlin/jvm/functions/Function0;", "setInterceptClick", "(Lkotlin/jvm/functions/Function0;)V", "interceptClick", "Lkotlin/Function2;", "Landroidx/preference/DialogPreference;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "Lkotlin/ExtensionFunctionType;", "w", "Lkotlin/jvm/functions/Function2;", "getDialogCreater", "()Lkotlin/jvm/functions/Function2;", "K", "(Lkotlin/jvm/functions/Function2;)V", "dialogCreater", "Lkotlin/Function1;", "x", "Lkotlin/jvm/functions/Function1;", "B", "()Lkotlin/jvm/functions/Function1;", "L", "(Lkotlin/jvm/functions/Function1;)V", "onPickerScrollListener", "Landroidx/appcompat/app/AlertDialog;", "y", "Landroidx/appcompat/app/AlertDialog;", "u", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "dialog", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DialogCOUIPreference extends COUIEditTextPreference {

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Function0<Boolean> interceptClick;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public Function2<? super DialogPreference, ? super COUIAlertDialogBuilder, Unit> dialogCreater;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public Function1<Object, Unit> onPickerScrollListener;

    /* renamed from: y, reason: from kotlin metadata */
    @Nullable
    public AlertDialog dialog;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogCOUIPreference(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setPersistent(false);
        this.dialogCreater = new Function2() { // from class: com.oplus.aiunit.vision.w86
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DialogCOUIPreference.r((DialogPreference) obj, (COUIAlertDialogBuilder) obj2);
            }
        };
        this.onPickerScrollListener = new Function1() { // from class: com.oplus.aiunit.vision.x86
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DialogCOUIPreference.H(obj);
            }
        };
    }

    public static final void C(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    public static final Unit H(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static final boolean J(Function3 function3, Preference preference, Object obj) {
        String string = obj.toString();
        List listSplit$default = StringsKt.split$default((CharSequence) string, new String[]{":"}, false, 0, 6, (Object) null);
        Pair pair = TuplesKt.to(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))));
        function3.invoke(Integer.valueOf(((Number) pair.component1()).intValue()), Integer.valueOf(((Number) pair.component2()).intValue()), string);
        return true;
    }

    public static final Unit r(DialogPreference dialogPreference, COUIAlertDialogBuilder it) {
        Intrinsics.checkNotNullParameter(dialogPreference, "<this>");
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @NotNull
    public final Function1<Object, Unit> B() {
        return this.onPickerScrollListener;
    }

    public final void I(@NotNull final Function3<? super Integer, ? super Integer, ? super String, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.oplus.aiunit.vision.y86
            @Override // androidx.preference.Preference.OnPreferenceChangeListener
            public final boolean onPreferenceChange(Preference preference, Object obj) {
                return DialogCOUIPreference.J(onChange, preference, obj);
            }
        });
    }

    public final void K(@NotNull Function2<? super DialogPreference, ? super COUIAlertDialogBuilder, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.dialogCreater = function2;
    }

    public final void L(@NotNull Function1<Object, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.onPickerScrollListener = function1;
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public void onClick() {
        Function0<Boolean> function0 = this.interceptClick;
        if (function0 == null || !function0.invoke().booleanValue()) {
            COUIAlertDialogBuilder negativeButton = new COUIAlertDialogBuilder(getContext()).setTitle(getDialogTitle()).setMessage(getDialogMessage()).setNegativeButton(getNegativeButtonText(), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.v86
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    DialogCOUIPreference.C(dialogInterface, i);
                }
            });
            Function2<? super DialogPreference, ? super COUIAlertDialogBuilder, Unit> function2 = this.dialogCreater;
            Intrinsics.checkNotNull(negativeButton);
            function2.invoke(this, negativeButton);
            this.dialog = negativeButton.show();
        }
    }

    @NotNull
    public final Pair<Integer, Integer> q(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        List listSplit$default = StringsKt.split$default((CharSequence) obj.toString(), new String[]{":"}, false, 0, 6, (Object) null);
        return TuplesKt.to(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))));
    }

    @Nullable
    /* renamed from: u, reason: from getter */
    public final AlertDialog getDialog() {
        return this.dialog;
    }
}
