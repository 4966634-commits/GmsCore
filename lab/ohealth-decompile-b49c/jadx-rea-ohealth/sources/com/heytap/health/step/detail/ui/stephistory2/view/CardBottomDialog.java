package com.heytap.health.step.detail.ui.stephistory2.view;

import android.content.Context;
import android.content.DialogInterface;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.detail.ui.stephistory2.view.CardBottomDialog;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.j9e;
import com.oplus.aiunit.vision.oth;
import com.support.panel.R$style;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/view/CardBottomDialog;", "Landroidx/lifecycle/LifecycleEventObserver;", "<init>", "()V", "Landroid/content/Context;", "context", "", DBHealthReviewPlan.TITLE, "subTitle", DataCollection.CONTENT, "", "regrexType", "Landroid/text/SpannableStringBuilder;", "style", "", "c", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILandroid/text/SpannableStringBuilder;)V", "text", "", "b", "(Ljava/lang/String;Landroid/content/Context;I)Ljava/lang/CharSequence;", "Landroidx/lifecycle/LifecycleOwner;", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$Event;)V", "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/coui/appcompat/panel/COUIBottomSheetDialog;", "dialog", "j", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class CardBottomDialog implements LifecycleEventObserver {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialog dialog;

    public static /* synthetic */ void d(CardBottomDialog cardBottomDialog, Context context, String str, String str2, String str3, int i, SpannableStringBuilder spannableStringBuilder, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        String str4 = str2;
        if ((i2 & 16) != 0) {
            i = 2;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            spannableStringBuilder = new SpannableStringBuilder();
        }
        cardBottomDialog.c(context, str, str4, str3, i3, spannableStringBuilder);
    }

    public static final void e(CardBottomDialog cardBottomDialog, DialogInterface dialogInterface) {
        f2b.o("StepDetailCardBottomDialog", "dialog has dismiss");
        cardBottomDialog.dialog = null;
    }

    @NotNull
    public final CharSequence b(@NotNull String text, @NotNull Context context, int regrexType) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(context, "context");
        Spannable spannableA = new j9e.a(context, text).h(ViewCompat.MEASURED_STATE_MASK).i(regrexType).j(oth.n(context, 34.0f)).g().a();
        Intrinsics.checkNotNullExpressionValue(spannableA, "getText(...)");
        return spannableA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(@NotNull Context context, @NotNull String title, @NotNull String subTitle, @NotNull String content, int regrexType, @NotNull SpannableStringBuilder style) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(style, "style");
        COUIBottomSheetDialog cOUIBottomSheetDialog = this.dialog;
        if (cOUIBottomSheetDialog != null) {
            cOUIBottomSheetDialog.dismiss();
        }
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.step_card_bottom_title_content, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(R$id.dialog_content);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.dialog_content2);
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.dialog_sub_title);
        if (style.length() > 0) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(style);
            textView2.setVisibility(0);
            textView2.setText(content);
        } else {
            textView.setText(content);
        }
        ((TextView) viewInflate.findViewById(R$id.dialog_title)).setText(title);
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().addObserver(this);
        }
        if (subTitle.length() == 0) {
            textView3.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            textView3.setText(b(subTitle, context, regrexType));
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog2 = new COUIBottomSheetDialog(context, R$style.DefaultBottomSheetDialog);
        this.dialog = cOUIBottomSheetDialog2;
        cOUIBottomSheetDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.oplus.aiunit.vision.bu2
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                CardBottomDialog.e(this.i, dialogInterface);
            }
        });
        COUIBottomSheetDialog cOUIBottomSheetDialog3 = this.dialog;
        if (cOUIBottomSheetDialog3 != null) {
            cOUIBottomSheetDialog3.setContentView(viewInflate);
        }
        COUIBottomSheetDialog cOUIBottomSheetDialog4 = this.dialog;
        if (cOUIBottomSheetDialog4 != null) {
            cOUIBottomSheetDialog4.show();
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        f2b.o("StepDetailCardBottomDialog", "onStateChanged " + event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            f2b.o("StepDetailCardBottomDialog", "onStateChanged onDestroy dialog dismiss");
            COUIBottomSheetDialog cOUIBottomSheetDialog = this.dialog;
            if (cOUIBottomSheetDialog != null) {
                cOUIBottomSheetDialog.dismiss();
            }
        }
    }
}
