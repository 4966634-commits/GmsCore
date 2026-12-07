package com.oplus.aiunit.vision;

import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a7\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\r\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000e\u001a]\u0010\u0015\u001a\u00020\n*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u00072\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a<\u0010\u001a\u001a\u00020\u0019*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u001a\u0010\u001b\u001aX\u0010 \u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0017\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00040\u001c¢\u0006\u0002\b\u001e2\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0004\b \u0010!\u001aM\u0010\"\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00072\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u00072\b\b\u0002\u0010\u0018\u001a\u00020\u00072\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00040\u001c¢\u0006\u0004\b\"\u0010#\u001a]\u0010-\u001a\u00020\n*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00072\u000e\u0010'\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010&2\u0012\b\u0002\u0010(\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0001\u0018\u00010&2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.¨\u0006/"}, d2 = {"Landroid/app/Activity;", "", DBHealthReviewPlan.TITLE, DBHealthReviewPlan.DESC, "", "o", "(Landroid/app/Activity;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lkotlin/Function0;", "onClick", "Landroidx/appcompat/app/AlertDialog;", "k", "(Landroid/app/Activity;ILjava/lang/Integer;Lkotlin/jvm/functions/Function0;)Landroidx/appcompat/app/AlertDialog;", CmcdData.STREAM_TYPE_LIVE, "(Landroid/app/Activity;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function0;)Landroidx/appcompat/app/AlertDialog;", "recommend", "second", "third", "Lkotlin/Function2;", "Landroid/content/DialogInterface;", Constants.EXTRA_INTENT_ACTION, "y", "(Landroid/app/Activity;Ljava/lang/Integer;Ljava/lang/CharSequence;IIILkotlin/jvm/functions/Function2;)Landroidx/appcompat/app/AlertDialog;", "negativeRes", "positiveRes", "", "x", "(Landroid/app/Activity;ILjava/lang/CharSequence;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "Lkotlin/ExtensionFunctionType;", "builder", TtmlNode.TAG_P, "(Landroid/app/Activity;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Landroidx/appcompat/app/AlertDialog;", "t", "(Landroid/app/Activity;ILjava/lang/CharSequence;IILkotlin/jvm/functions/Function1;)Landroidx/appcompat/app/AlertDialog;", "", "message", "", "items", "summaries", "", "checkboxStates", "Landroid/content/DialogInterface$OnClickListener;", "listener", "D", "(Landroid/app/Activity;Ljava/lang/Object;Ljava/lang/Integer;[Ljava/lang/CharSequence;[Ljava/lang/CharSequence;[ZLandroid/content/DialogInterface$OnClickListener;)Landroidx/appcompat/app/AlertDialog;", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSimplifyDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimplifyDialog.kt\ncom/heytap/sporthealth/blib/helper/SimplifyDialogKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n*L\n1#1,281:1\n351#2,11:282\n351#2,11:294\n1#3:293\n41#4,2:305\n115#4:307\n74#4,4:308\n43#4:312\n*S KotlinDebug\n*F\n+ 1 SimplifyDialog.kt\ncom/heytap/sporthealth/blib/helper/SimplifyDialogKt\n*L\n22#1:282,11\n133#1:294,11\n208#1:305,2\n209#1:307\n209#1:308,4\n208#1:312\n*E\n"})
/* loaded from: classes10.dex */
public final class kki {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Function0<Unit> {
        public final /* synthetic */ CancellableContinuation<Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CancellableContinuation<? super Unit> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        public final void a() {
            CancellableContinuation<Unit> cancellableContinuation = this.i;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Unit.INSTANCE));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Function1<Boolean, Unit> {
        public final /* synthetic */ CancellableContinuation<Boolean> i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(CancellableContinuation<? super Boolean> cancellableContinuation) {
            this.i = cancellableContinuation;
        }

        public final void a(boolean z) {
            CancellableContinuation<Boolean> cancellableContinuation = this.i;
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.valueOf(z)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    public static final void A(Function2 function2, AlertDialog alertDialog, View view) {
        function2.invoke(alertDialog, 0);
    }

    public static final void B(Function2 function2, AlertDialog alertDialog, View view) {
        function2.invoke(alertDialog, 1);
    }

    public static final void C(Function2 function2, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNull(dialogInterface);
        function2.invoke(dialogInterface, 2);
    }

    @NotNull
    public static final AlertDialog D(@NotNull Activity activity, @Nullable Object obj, @Nullable Integer num, @NotNull CharSequence[] items, @Nullable CharSequence[] charSequenceArr, @NotNull boolean[] checkboxStates, @NotNull final DialogInterface.OnClickListener listener) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(checkboxStates, "checkboxStates");
        Intrinsics.checkNotNullParameter(listener, "listener");
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activity, com.support.dialog.R$style.COUIAlertDialog_BottomAssignment);
        if (obj != null) {
            if (obj instanceof Integer) {
                cOUIAlertDialogBuilder.setTitle(((Number) obj).intValue());
            } else {
                cOUIAlertDialogBuilder.setTitle(obj.toString());
            }
        }
        if (num != null) {
            cOUIAlertDialogBuilder.setMessage(num.intValue());
        }
        cOUIAlertDialogBuilder.setAdapter(new x53(activity, com.support.dialog.R$layout.coui_select_dialog_singlechoice, items, charSequenceArr, checkboxStates, null, false), listener);
        cOUIAlertDialogBuilder.setNegativeButton(com.heytap.health.base.R$string.lib_base_close, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.aki
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                kki.E(listener, dialogInterface, i);
            }
        });
        cOUIAlertDialogBuilder.setCancelable(false);
        AlertDialog alertDialogShow = cOUIAlertDialogBuilder.show();
        Intrinsics.checkNotNullExpressionValue(alertDialogShow, "show(...)");
        return alertDialogShow;
    }

    public static final void E(DialogInterface.OnClickListener onClickListener, DialogInterface dialogInterface, int i) {
        onClickListener.onClick(null, Integer.MIN_VALUE);
    }

    @NotNull
    public static final AlertDialog k(@NotNull Activity activity, int i, @Nullable Integer num, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return l(activity, w0h.j(i), num != null ? w0h.j(num.intValue()) : null, function0);
    }

    @NotNull
    public static final AlertDialog l(@NotNull Activity activity, @NotNull CharSequence title, @Nullable CharSequence charSequence, @Nullable final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(title, "title");
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activity);
        cOUIAlertDialogBuilder.setTitle(title);
        if (charSequence != null) {
            cOUIAlertDialogBuilder.setMessage(charSequence);
        }
        AlertDialog alertDialogShow = cOUIAlertDialogBuilder.setCancelable(false).setCancelable(false).setPositiveButton(com.heytap.health.base.R$string.lib_base_dialog_ok, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.bki
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                kki.n(function0, dialogInterface, i);
            }
        }).show();
        Intrinsics.checkNotNullExpressionValue(alertDialogShow, "show(...)");
        return alertDialogShow;
    }

    public static /* synthetic */ AlertDialog m(Activity activity, int i, Integer num, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        return k(activity, i, num, function0);
    }

    public static final void n(Function0 function0, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Nullable
    public static final Object o(@NotNull Activity activity, @NotNull CharSequence charSequence, @Nullable CharSequence charSequence2, @NotNull Continuation<? super Unit> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        l(activity, charSequence, charSequence2, new a(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    @NotNull
    public static final AlertDialog p(@NotNull Activity activity, int i, @Nullable CharSequence charSequence, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> builder, @NotNull final Function2<? super DialogInterface, ? super Integer, Unit> action) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(action, "action");
        COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(activity).setTitle(i);
        if (!t8n.b(charSequence)) {
            title.setMessage(charSequence);
        }
        Intrinsics.checkNotNull(title);
        builder.invoke(title);
        final AlertDialog alertDialogCreate = title.create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.show();
        Button button = alertDialogCreate.getButton(-3);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.eki
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    kki.q(action, alertDialogCreate, view);
                }
            });
        }
        Button button2 = alertDialogCreate.getButton(-2);
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fki
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    kki.r(action, alertDialogCreate, view);
                }
            });
        }
        Button button3 = alertDialogCreate.getButton(-1);
        if (button3 != null) {
            button3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gki
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    kki.s(action, alertDialogCreate, view);
                }
            });
        }
        TextView textView = (TextView) alertDialogCreate.findViewById(R.id.message);
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        return alertDialogCreate;
    }

    public static final void q(Function2 function2, AlertDialog alertDialog, View view) {
        function2.invoke(alertDialog, -3);
    }

    public static final void r(Function2 function2, AlertDialog alertDialog, View view) {
        function2.invoke(alertDialog, -2);
    }

    public static final void s(Function2 function2, AlertDialog alertDialog, View view) {
        function2.invoke(alertDialog, -1);
    }

    @NotNull
    public static final AlertDialog t(@NotNull Activity activity, int i, @Nullable CharSequence charSequence, int i2, int i3, @NotNull final Function1<? super Boolean, Unit> action) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        COUIAlertDialogBuilder title = new COUIAlertDialogBuilder(activity).setTitle(i);
        if (!t8n.b(charSequence)) {
            title.setMessage(charSequence);
        }
        AlertDialog alertDialogShow = title.setCancelable(false).setNegativeButton(i2, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.cki
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                kki.v(action, dialogInterface, i4);
            }
        }).setPositiveButton(i3, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.dki
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                kki.w(action, dialogInterface, i4);
            }
        }).show();
        Intrinsics.checkNotNullExpressionValue(alertDialogShow, "show(...)");
        return alertDialogShow;
    }

    public static /* synthetic */ AlertDialog u(Activity activity, int i, CharSequence charSequence, int i2, int i3, Function1 function1, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            charSequence = null;
        }
        CharSequence charSequence2 = charSequence;
        if ((i4 & 4) != 0) {
            i2 = com.heytap.health.base.R$string.lib_base_close;
        }
        int i5 = i2;
        if ((i4 & 8) != 0) {
            i3 = com.heytap.health.base.R$string.lib_base_dialog_confirm;
        }
        return t(activity, i, charSequence2, i5, i3, function1);
    }

    public static final void v(Function1 function1, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function1.invoke(Boolean.FALSE);
    }

    public static final void w(Function1 function1, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function1.invoke(Boolean.TRUE);
    }

    @Nullable
    public static final Object x(@NotNull Activity activity, int i, @Nullable CharSequence charSequence, int i2, int i3, @NotNull Continuation<? super Boolean> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        t(activity, i, charSequence, i2, i3, new b(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @NotNull
    public static final AlertDialog y(@NotNull Activity activity, @Nullable Integer num, @Nullable CharSequence charSequence, int i, int i2, int i3, @NotNull final Function2<? super DialogInterface, ? super Integer, Unit> action) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = num == null ? new COUIAlertDialogBuilder(activity) : new COUIAlertDialogBuilder(activity).setTitle(num.intValue());
        if (!t8n.b(charSequence)) {
            cOUIAlertDialogBuilder.setMessage(charSequence);
        }
        final AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.Z(i, null, true).setNeutralButton(i2, null).setNegativeButton(i3, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.hki
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                kki.C(action, dialogInterface, i4);
            }
        }).setCancelable(false).create();
        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
        alertDialogCreate.show();
        alertDialogCreate.getButton(-3).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.iki
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kki.A(action, alertDialogCreate, view);
            }
        });
        alertDialogCreate.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jki
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kki.B(action, alertDialogCreate, view);
            }
        });
        TextView textView = (TextView) alertDialogCreate.findViewById(R.id.message);
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        return alertDialogCreate;
    }

    public static /* synthetic */ AlertDialog z(Activity activity, Integer num, CharSequence charSequence, int i, int i2, int i3, Function2 function2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            num = null;
        }
        if ((i4 & 2) != 0) {
            charSequence = null;
        }
        if ((i4 & 16) != 0) {
            i3 = com.heytap.health.base.R$string.lib_base_close;
        }
        return y(activity, num, charSequence, i, i2, i3, function2);
    }
}
