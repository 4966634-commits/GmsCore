package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.oplus.aiunit.vision.hkc;
import com.oplus.aiunit.vision.jf8;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b&\u0018\u00002\u00020\u0001:\u0001,B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u000eJ\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010!\u001a\u00020\u00122\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u00062\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0005R\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010*\"\u0004\b#\u0010+¨\u0006-"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView;", "Lcom/oplus/aiunit/vision/hkc;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "mode", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "", "d", "()Ljava/lang/String;", "", "j", "()Z", CmcdData.STREAM_TYPE_LIVE, "c", "k", "", CmcdData.OBJECT_TYPE_MANIFEST, "()V", CmcdData.STREAMING_FORMAT_HLS, "Landroid/view/View;", "rootView", "Landroid/widget/FrameLayout;", "subViewRoot", "g", "(Landroid/view/View;Landroid/widget/FrameLayout;)V", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "holder", "position", "Landroid/content/Context;", "context", "b", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILandroid/content/Context;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "f", "()Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "setMode", "Landroid/content/Context;", "e", "()Landroid/content/Context;", "(Landroid/content/Context;)V", "CARD_MODE", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public abstract class BaseItemView extends hkc {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public CARD_MODE mode;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Context context;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "", "<init>", "(Ljava/lang/String;I)V", "DAY", "WEEK", "MONTH", "YEAR", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CARD_MODE {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CARD_MODE[] $VALUES;
        public static final CARD_MODE DAY = new CARD_MODE("DAY", 0);
        public static final CARD_MODE WEEK = new CARD_MODE("WEEK", 1);
        public static final CARD_MODE MONTH = new CARD_MODE("MONTH", 2);
        public static final CARD_MODE YEAR = new CARD_MODE("YEAR", 3);

        private static final /* synthetic */ CARD_MODE[] $values() {
            return new CARD_MODE[]{DAY, WEEK, MONTH, YEAR};
        }

        static {
            CARD_MODE[] card_modeArr$values = $values();
            $VALUES = card_modeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(card_modeArr$values);
        }

        private CARD_MODE(String str, int i) {
        }

        @NotNull
        public static EnumEntries<CARD_MODE> getEntries() {
            return $ENTRIES;
        }

        public static CARD_MODE valueOf(String str) {
            return (CARD_MODE) Enum.valueOf(CARD_MODE.class, str);
        }

        public static CARD_MODE[] values() {
            return (CARD_MODE[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseItemView() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.oplus.aiunit.vision.hkc
    public int a() {
        return R$layout.step_detail_base_item;
    }

    @Override // com.oplus.aiunit.vision.hkc
    public void b(@Nullable RecyclerView.ViewHolder holder, int position, @Nullable Context context) {
        if (context == null) {
            context = jf8.a();
            Intrinsics.checkNotNullExpressionValue(context, "getAppContext(...)");
        }
        this.context = context;
        if ((holder != null ? holder.itemView : null) != null) {
            ((TextView) holder.itemView.findViewById(R$id.card_title)).setText(d());
            ((TextView) holder.itemView.findViewById(R$id.card_msg)).setText(c());
            ((ImageView) holder.itemView.findViewById(R$id.right_arrow)).setVisibility(j() ? 0 : 4);
            ((ImageView) holder.itemView.findViewById(R$id.divider_line)).setVisibility(l() ? 0 : 8);
            ((ImageView) holder.itemView.findViewById(R$id.cancel_button)).setVisibility(k() ? 0 : 4);
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            View viewFindViewById = holder.itemView.findViewById(R$id.sub_view);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            g(itemView, (FrameLayout) viewFindViewById);
        }
    }

    @NotNull
    public String c() {
        return "";
    }

    @NotNull
    public abstract String d();

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final CARD_MODE getMode() {
        return this.mode;
    }

    public void g(@NotNull View rootView, @NotNull FrameLayout subViewRoot) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(subViewRoot, "subViewRoot");
    }

    public final boolean h() {
        return this.mode == CARD_MODE.DAY;
    }

    public final void i(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public boolean j() {
        return true;
    }

    public boolean k() {
        return false;
    }

    public boolean l() {
        return true;
    }

    public void m() {
    }

    public BaseItemView(@NotNull CARD_MODE mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.mode = mode;
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        this.context = contextA;
    }

    public /* synthetic */ BaseItemView(CARD_MODE card_mode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CARD_MODE.DAY : card_mode);
    }
}
