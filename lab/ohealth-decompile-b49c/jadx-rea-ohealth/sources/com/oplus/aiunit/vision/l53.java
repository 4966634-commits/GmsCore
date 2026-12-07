package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.TypefaceSpan;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.common.C;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJA\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u00042\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0016¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/l53;", "Lcom/oplus/aiunit/vision/t2n;", "", "sportStr", "", "days", "", "selected", "<init>", "(Ljava/lang/String;IZ)V", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", "numDays", "Landroid/content/Context;", "context", "", "c", "(ILandroid/content/Context;)Ljava/lang/CharSequence;", "j", "Ljava/lang/String;", "getSportStr", "()Ljava/lang/String;", "k", "I", "getDays", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class l53 extends t2n {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String sportStr;

    /* renamed from: k, reason: from kotlin metadata */
    public final int days;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l53(@NotNull String sportStr, int i, boolean z) {
        super(z);
        Intrinsics.checkNotNullParameter(sportStr, "sportStr");
        this.sportStr = sportStr;
        this.days = i;
    }

    public static final void d(OnViewClickListener onViewClickListener, l53 l53Var, View view) {
        if (onViewClickListener != null) {
            onViewClickListener.onItemClicked(view, l53Var);
        }
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.sports.R$layout.lib_ui_share_item_template_check_in;
    }

    public final CharSequence c(int numDays, Context context) {
        String strI = w0h.i(com.heytap.health.ui.R$plurals.lib_ui_share_template_day, context, numDays);
        SpannableString spannableString = new SpannableString(strI);
        spannableString.setSpan(new AbsoluteSizeSpan(32, true), 0, String.valueOf(numDays).length(), 33);
        spannableString.setSpan(new TypefaceSpan(C.SANS_SERIF_NAME), String.valueOf(numDays).length(), strI.length(), 33);
        return spannableString;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@Nullable JViewHolder holder, int position, @Nullable List<Object> payloads, @Nullable final OnViewClickListener<Object> viewClickListener) {
        if (holder != null) {
            holder.itemView.setSelected(getSelected());
            holder.setText(com.heytap.sports.R$id.share_template_check_in_text1, this.sportStr);
            int i = this.days;
            Context context = holder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            holder.setText(com.heytap.sports.R$id.share_template_check_in_text2, c(i, context));
            holder.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.k53
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l53.d(viewClickListener, this, view);
                }
            });
        }
    }
}
