package com.coui.appcompat.card;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.preference.PreferenceViewHolder;
import com.oplus.aiunit.vision.cc2;
import com.oplus.aiunit.vision.jh2;
import com.oplus.aiunit.vision.zb2;
import com.support.appcompat.R$attr;
import com.support.card.R$layout;
import com.support.card.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 52\u00020\u0001:\u00016B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0015J\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR*\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0019\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u0011R*\u0010)\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00178\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010\u001aR*\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u00178\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010\u001aR*\u00100\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0019\u001a\u0004\b.\u0010\"\"\u0004\b/\u0010\u0011R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/coui/appcompat/card/COUICardEntrancePreference;", "Lcom/coui/appcompat/card/COUIPressFeedbackJumpPreference;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "summary", "", "setSummary", "(Ljava/lang/CharSequence;)V", "summaryResId", "(I)V", "Landroidx/preference/PreferenceViewHolder;", "holder", "B", "(Landroidx/preference/PreferenceViewHolder;)V", "onBindViewHolder", "", "statusOn", "I", "(Z)V", "q", "cardType", "u", "(I)I", "value", "d0", "r", "()I", "C", "e0", "Z", "getShowSummary", "()Z", "H", "showSummary", "f0", "getStatusOn", "setStatusOn", "g0", "getTintIcon", "J", "tintIcon", "Landroid/widget/TextView;", "h0", "Landroid/widget/TextView;", "summaryView", "i0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOUICardEntrancePreference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COUICardEntrancePreference.kt\ncom/coui/appcompat/card/COUICardEntrancePreference\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n1#2:207\n*E\n"})
/* loaded from: classes9.dex */
public class COUICardEntrancePreference extends COUIPressFeedbackJumpPreference {
    public static final int j0 = R$layout.coui_component_card_entrance_preference_type_small;
    public static final int k0 = R$layout.coui_component_card_entrance_preference_type_large;

    /* renamed from: d0, reason: from kotlin metadata */
    public int cardType;

    /* renamed from: e0, reason: from kotlin metadata */
    public boolean showSummary;

    /* renamed from: f0, reason: from kotlin metadata */
    public boolean statusOn;

    /* renamed from: g0, reason: from kotlin metadata */
    public int tintIcon;

    /* renamed from: h0, reason: from kotlin metadata */
    @Nullable
    public TextView summaryView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUICardEntrancePreference(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void B(@NotNull PreferenceViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        View viewFindViewById = holder.findViewById(R.id.summary);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById;
        this.summaryView = textView;
        if (textView != null) {
            cc2.c(textView, false);
        }
        I(this.statusOn);
    }

    public final void C(int i) {
        setLayoutResource(u(i));
        this.cardType = i;
        notifyChanged();
    }

    public final void H(boolean z) {
        this.showSummary = z;
        notifyChanged();
    }

    @SuppressLint({"PrivateResource"})
    public final void I(boolean statusOn) {
        int iB = zb2.b(getContext(), R$attr.couiColorSecondNeutral, 0);
        int iB2 = zb2.b(getContext(), R$attr.couiColorPrimaryText, 0);
        TextView textView = this.summaryView;
        if (textView != null) {
            if (statusOn) {
                iB = iB2;
            }
            textView.setTextColor(iB);
        }
    }

    public final void J(int i) {
        this.tintIcon = i;
        notifyChanged();
    }

    @Override // com.coui.appcompat.card.COUIPressFeedbackJumpPreference, com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(@NotNull PreferenceViewHolder holder) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder);
        cc2.c(holder.itemView, false);
        B(holder);
        q(holder);
    }

    public final void q(PreferenceViewHolder holder) {
        int i = this.tintIcon;
        if (i == 2 || i == 1) {
            jh2 jh2VarI = jh2.i();
            Context context = getContext();
            View viewFindViewById = holder.findViewById(R.id.icon);
            jh2VarI.a(context, viewFindViewById instanceof ImageView ? (ImageView) viewFindViewById : null, this.tintIcon == 2);
        }
    }

    /* renamed from: r, reason: from getter */
    public final int getCardType() {
        return this.cardType;
    }

    @Override // androidx.preference.Preference
    public void setSummary(@Nullable CharSequence summary) {
        if (this.showSummary) {
            super.setSummary(summary);
        } else {
            n(summary);
        }
    }

    public final int u(int cardType) {
        if (cardType != 1 && cardType == 2) {
            return k0;
        }
        return j0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUICardEntrancePreference(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ COUICardEntrancePreference(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? com.support.preference.R$attr.couiJumpPreferenceStyle : i, (i3 & 8) != 0 ? 0 : i2);
    }

    @Override // androidx.preference.Preference
    public void setSummary(int summaryResId) {
        setSummary(getContext().getString(summaryResId));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public COUICardEntrancePreference(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cardType = 1;
        this.showSummary = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICardEntrancePreference, i, i2);
        C(typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICardEntrancePreference_entranceCardType, 1));
        H(typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUICardEntrancePreference_showSummary, true));
        J(typedArrayObtainStyledAttributes.getInteger(R$styleable.COUICardEntrancePreference_tintIcon, 0));
        typedArrayObtainStyledAttributes.recycle();
    }
}
