package com.coui.appcompat.completeview;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.grid.COUIPercentWidthLinearLayout;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.oplus.anim.EffectiveAnimationView;
import com.support.component.R$id;
import com.support.component.R$layout;
import com.support.component.R$raw;
import com.support.component.R$styleable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 O2\u00020\u0001:\u0001\fB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u000b2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000b2\b\b\u0001\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\b\b\u0001\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u0016\u0010\u001bJ\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u0019¢\u0006\u0004\b\u0018\u0010\u001bJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0017R\u0014\u0010$\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010#R\u0014\u0010(\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010#R*\u0010.\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010#\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\u0017R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R$\u00108\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00101\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001b\u0010F\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u001b\u0010I\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010C\u001a\u0004\bH\u0010ER\u001b\u0010L\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010C\u001a\u0004\bK\u0010\u001fR\u0016\u0010N\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010#¨\u0006P"}, d2 = {"Lcom/coui/appcompat/completeview/COUICompleteStateView;", "Lcom/coui/appcompat/grid/COUIPercentWidthLinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributes", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "onAttachedToWindow", "onDetachedFromWindow", "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", TtmlNode.RUBY_CONTAINER, "dispatchRestoreInstanceState", "(Landroid/util/SparseArray;)V", "res", "setTitleText", "(I)V", "setSubtitle", "", "titleStr", "(Ljava/lang/CharSequence;)V", "subTitleStr", "Lcom/oplus/anim/EffectiveAnimationView;", "getAnimationView", "()Lcom/oplus/anim/EffectiveAnimationView;", "rawRes", "b", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "successAnimRes", "j", "failedAnimRes", "k", "waitAnimRes", "value", CmcdData.STREAM_TYPE_LIVE, "getCompleteType", "()I", "setCompleteType", "completeType", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "titleText", "n", "getSubtitleText", "()Ljava/lang/String;", "setSubtitleText", "(Ljava/lang/String;)V", "subtitleText", "", "o", "Z", "getAutoPlay", "()Z", "setAutoPlay", "(Z)V", "autoPlay", "Landroid/widget/TextView;", TtmlNode.TAG_P, "Lkotlin/Lazy;", "getTitle", "()Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "q", "getSubTitle", "subTitle", "r", "getAnimView", "animView", CmcdData.STREAMING_FORMAT_SS, "rawAnimRes", "t", "coui-support-component_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUICompleteStateView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUICompleteStateView.kt\ncom/coui/appcompat/completeview/COUICompleteStateView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,195:1\n273#2:196\n254#2,2:197\n254#2,2:199\n254#2,2:201\n254#2,2:203\n*S KotlinDebug\n*F\n+ 1 COUICompleteStateView.kt\ncom/coui/appcompat/completeview/COUICompleteStateView\n*L\n147#1:196\n167#1:197,2\n174#1:199,2\n181#1:201,2\n188#1:203,2\n*E\n"})
/* loaded from: classes9.dex */
public final class COUICompleteStateView extends COUIPercentWidthLinearLayout {

    /* renamed from: i, reason: from kotlin metadata */
    public final int successAnimRes;

    /* renamed from: j, reason: from kotlin metadata */
    public final int failedAnimRes;

    /* renamed from: k, reason: from kotlin metadata */
    public final int waitAnimRes;

    /* renamed from: l, reason: from kotlin metadata */
    public int completeType;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public String titleText;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String subtitleText;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean autoPlay;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy title;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy subTitle;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy animView;

    /* renamed from: s, reason: from kotlin metadata */
    public int rawAnimRes;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUICompleteStateView(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final EffectiveAnimationView getAnimView() {
        Object value = this.animView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-animView>(...)");
        return (EffectiveAnimationView) value;
    }

    private final TextView getSubTitle() {
        Object value = this.subTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-subTitle>(...)");
        return (TextView) value;
    }

    private final TextView getTitle() {
        Object value = this.title.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-title>(...)");
        return (TextView) value;
    }

    public final void a() {
        if (getAnimView().r()) {
            getAnimView().k();
        }
        if (this.rawAnimRes > 0) {
            getAnimView().setAnimation(this.rawAnimRes);
            getAnimView().u();
        }
    }

    public final void b(int rawRes) {
        if (rawRes > 0) {
            this.rawAnimRes = rawRes;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(@Nullable SparseArray<Parcelable> container) {
    }

    @NotNull
    public final EffectiveAnimationView getAnimationView() {
        return getAnimView();
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final int getCompleteType() {
        return this.completeType;
    }

    @Nullable
    public final String getSubtitleText() {
        return this.subtitleText;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.autoPlay || getAnimView().getVisibility() == 4) {
            return;
        }
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (getAnimView().r()) {
            getAnimView().k();
        }
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final void setCompleteType(int i) {
        if (i == this.completeType) {
            return;
        }
        this.completeType = i;
        if (i == 1) {
            b(this.successAnimRes);
        } else if (i == 2) {
            b(this.failedAnimRes);
        } else if (i == 3) {
            b(this.waitAnimRes);
        }
        requestLayout();
    }

    public final void setSubtitle(@StringRes int res) {
        TextView subTitle = getSubTitle();
        subTitle.setText(res);
        CharSequence text = subTitle.getText();
        subTitle.setVisibility(text == null || text.length() == 0 ? 8 : 0);
    }

    public final void setSubtitleText(@Nullable String str) {
        this.subtitleText = str;
    }

    public final void setTitleText(@StringRes int res) {
        TextView title = getTitle();
        title.setText(res);
        CharSequence text = title.getText();
        title.setVisibility(text == null || text.length() == 0 ? 8 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUICompleteStateView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUICompleteStateView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ COUICompleteStateView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUICompleteStateView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.successAnimRes = R$raw.complete_page_success_anim;
        this.failedAnimRes = R$raw.complete_page_fail_anim;
        this.waitAnimRes = R$raw.complete_page_wait_anim;
        this.title = LazyKt.lazy(new Function0<TextView>() { // from class: com.coui.appcompat.completeview.COUICompleteStateView$title$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.complete_title);
            }
        });
        this.subTitle = LazyKt.lazy(new Function0<TextView>() { // from class: com.coui.appcompat.completeview.COUICompleteStateView$subTitle$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final TextView invoke() {
                return (TextView) this.this$0.findViewById(R$id.complete_subtitle);
            }
        });
        this.animView = LazyKt.lazy(new Function0<EffectiveAnimationView>() { // from class: com.coui.appcompat.completeview.COUICompleteStateView$animView$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final EffectiveAnimationView invoke() {
                return (EffectiveAnimationView) this.this$0.findViewById(R$id.complete_anim);
            }
        });
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        LayoutInflater.from(context).inflate(R$layout.coui_component_complete_state, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICompleteStateView, i, i2);
        this.autoPlay = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICompleteStateView_anim_autoPlay, true);
        this.titleText = typedArrayObtainStyledAttributes.getString(R$styleable.COUICompleteStateView_titleText);
        this.subtitleText = typedArrayObtainStyledAttributes.getString(R$styleable.COUICompleteStateView_subtitleText);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUICompleteStateView_anim_rawRes, 0);
        if (resourceId > 0) {
            b(resourceId);
        } else {
            setCompleteType(typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICompleteStateView_completeType, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        getTitle().setText(this.titleText);
        getSubTitle().setText(this.subtitleText);
    }

    public final void setSubtitle(@NotNull CharSequence subTitleStr) {
        Intrinsics.checkNotNullParameter(subTitleStr, "subTitleStr");
        TextView subTitle = getSubTitle();
        subTitle.setText(subTitleStr);
        CharSequence text = subTitle.getText();
        subTitle.setVisibility(text == null || text.length() == 0 ? 8 : 0);
    }

    public final void setTitleText(@NotNull CharSequence titleStr) {
        Intrinsics.checkNotNullParameter(titleStr, "titleStr");
        TextView title = getTitle();
        title.setText(titleStr);
        CharSequence text = title.getText();
        title.setVisibility(text == null || text.length() == 0 ? 8 : 0);
    }
}
