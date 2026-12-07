package com.heytap.health.watchpair.view;

import android.content.Context;
import android.text.Editable;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.completeview.COUICompleteStateView;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.view.PairFailView;
import com.oplus.aiunit.vision.nsa;
import com.support.component.R$id;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0010\u0010\fJ\u001d\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u000fJ\u001d\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010\fJ\u000f\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010\fJ\u0011\u0010$\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010\fJ\u000f\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010\fR\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0004\u0018\u0001048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/heytap/health/watchpair/view/PairFailView;", "Lcom/heytap/health/watchpair/view/OobeLayoutView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onAttachedToWindow", "()V", "visibility", "setVisibility", "(I)V", "onDetachedFromWindow", "", DBHealthReviewPlan.TITLE, "tip", TtmlNode.TAG_P, "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "imgRes", "setTopImg", "", "firstStr", "secondStr", "o", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/view/View$OnClickListener;", "onClickListener", "setFirstOnclicklistener", "(Landroid/view/View$OnClickListener;)V", "setSecondOnclicklistener", "q", "n", CmcdData.OBJECT_TYPE_MANIFEST, "()Lcom/heytap/health/watchpair/view/OobeLayoutView;", CmcdData.STREAM_TYPE_LIVE, "r", "Lcom/coui/appcompat/completeview/COUICompleteStateView;", "z", "Lcom/coui/appcompat/completeview/COUICompleteStateView;", "completeView", "Landroid/widget/Button;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/widget/Button;", "firstBtn", "Lcom/coui/appcompat/button/COUIButton;", "B", "Lcom/coui/appcompat/button/COUIButton;", "secondBtn", "Landroid/widget/TextView;", "C", "Landroid/widget/TextView;", "completeSubtitle", "D", "Ljava/lang/Integer;", "hostStepIconPrevVisibility", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPairFailView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PairFailView.kt\ncom/heytap/health/watchpair/view/PairFailView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,176:1\n1#2:177\n*E\n"})
/* loaded from: classes2.dex */
public final class PairFailView extends OobeLayoutView {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public Button firstBtn;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public COUIButton secondBtn;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public final TextView completeSubtitle;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public Integer hostStepIconPrevVisibility;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final COUICompleteStateView completeView;

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/heytap/health/watchpair/view/PairFailView$a", "Landroid/text/TextWatcher;", "", CmcdData.STREAMING_FORMAT_SS, "", TtmlNode.START, DataCollection.COUNT, TtmlNode.ANNOTATION_POSITION_AFTER, "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", TtmlNode.ANNOTATION_POSITION_BEFORE, "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements TextWatcher {
        public a() {
        }

        public static final void b(PairFailView pairFailView) {
            pairFailView.l();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            TextView tvTitleTip = PairFailView.this.getTvTitleTip();
            final PairFailView pairFailView = PairFailView.this;
            tvTitleTip.post(new Runnable() { // from class: com.oplus.aiunit.vision.m6e
                @Override // java.lang.Runnable
                public final void run() {
                    PairFailView.a.b(pairFailView);
                }
            });
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PairFailView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Unit j(PairFailView pairFailView, ConstraintLayout.LayoutParams it) {
        Intrinsics.checkNotNullParameter(it, "it");
        pairFailView.f(it);
        return Unit.INSTANCE;
    }

    public final void l() {
        CharSequence text = getTvTitleTip().getText();
        if (text == null) {
            return;
        }
        this.completeView.setSubtitle(text);
        TextView textView = this.completeSubtitle;
        if (textView == null && (textView = (TextView) this.completeView.findViewById(R$id.complete_subtitle)) == null) {
            return;
        }
        textView.setText(text);
        if ((getTvTitleTip().getGravity() & GravityCompat.START) == 8388611) {
            textView.setTextAlignment(2);
        }
        if (text instanceof Spanned) {
            Object[] spans = ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
            Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
            if (spans.length == 0) {
                return;
            }
            MovementMethod movementMethod = getTvTitleTip().getMovementMethod();
            if (movementMethod == null) {
                movementMethod = LinkMovementMethod.getInstance();
            }
            textView.setMovementMethod(movementMethod);
            textView.setLinksClickable(true);
            textView.setClickable(true);
            textView.setFocusable(true);
        }
    }

    public final OobeLayoutView m() {
        for (Object parent = getParent(); parent instanceof View; parent = ((View) parent).getParent()) {
            if ((parent instanceof OobeLayoutView) && parent != this) {
                return (OobeLayoutView) parent;
            }
        }
        return null;
    }

    public final void n() {
        OobeLayoutView oobeLayoutViewM = m();
        if (oobeLayoutViewM == null) {
            return;
        }
        Integer num = this.hostStepIconPrevVisibility;
        if (num != null) {
            oobeLayoutViewM.getStepIcon().setVisibility(num.intValue());
        }
        this.hostStepIconPrevVisibility = null;
    }

    public final void o(@NotNull String firstStr, @NotNull String secondStr) {
        Intrinsics.checkNotNullParameter(firstStr, "firstStr");
        Intrinsics.checkNotNullParameter(secondStr, "secondStr");
        this.firstBtn.setText(firstStr);
        this.secondBtn.setText(secondStr);
        this.secondBtn.setVisibility(secondStr.length() == 0 ? 8 : 0);
        r();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        n();
        super.onDetachedFromWindow();
    }

    public final void p(@NotNull CharSequence title, @NotNull CharSequence tip) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tip, "tip");
        getTvTitle().setText(title);
        this.completeView.setTitleText(title);
        getTvTitleTip().setText(tip);
        getTitleTipRoot().setVisibility(8);
        getTvTitle().setVisibility(8);
        l();
    }

    public final void q() {
        OobeLayoutView oobeLayoutViewM = m();
        if (oobeLayoutViewM == null) {
            return;
        }
        if (getVisibility() != 0) {
            n();
            return;
        }
        if (this.hostStepIconPrevVisibility == null) {
            this.hostStepIconPrevVisibility = Integer.valueOf(oobeLayoutViewM.getStepIcon().getVisibility());
        }
        oobeLayoutViewM.getStepIcon().setVisibility(8);
    }

    public final void r() {
        ViewGroup.LayoutParams layoutParams = this.firstBtn.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        if (this.secondBtn.getVisibility() == 0) {
            marginLayoutParams.bottomMargin = 0;
        } else {
            marginLayoutParams.bottomMargin = (int) (24 * getResources().getDisplayMetrics().density);
        }
        this.firstBtn.setLayoutParams(marginLayoutParams);
    }

    public final void setFirstOnclicklistener(@NotNull View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.firstBtn.setOnClickListener(onClickListener);
    }

    public final void setSecondOnclicklistener(@NotNull View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.secondBtn.setOnClickListener(onClickListener);
    }

    public final void setTopImg(int imgRes) {
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        q();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PairFailView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PairFailView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PairFailView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        getStepIcon().setVisibility(8);
        getTvTitle().setVisibility(8);
        getTitleTipRoot().setVisibility(8);
        getTipMask().setVisibility(8);
        d(new nsa(R$layout.layout_oobe_fail_body, new Function1() { // from class: com.oplus.aiunit.vision.l6e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PairFailView.j(this.i, (ConstraintLayout.LayoutParams) obj);
            }
        }));
        View viewFindViewById = findViewById(com.heytap.health.watchpair.R$id.oobe_fail_complete);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        COUICompleteStateView cOUICompleteStateView = (COUICompleteStateView) viewFindViewById;
        this.completeView = cOUICompleteStateView;
        cOUICompleteStateView.setCompleteType(2);
        View viewFindViewById2 = findViewById(com.heytap.health.watchpair.R$id.btn_btm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.firstBtn = (Button) viewFindViewById2;
        View viewFindViewById3 = findViewById(com.heytap.health.watchpair.R$id.btn_btmtip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.secondBtn = (COUIButton) viewFindViewById3;
        TextView textView = (TextView) cOUICompleteStateView.findViewById(R$id.complete_subtitle);
        this.completeSubtitle = textView;
        if (textView != null) {
            textView.setTextAlignment(2);
        }
        getTvTitleTip().addTextChangedListener(new a());
        r();
    }
}
