package com.heytap.sporthealth.blib.weiget.share.vb;

import android.text.SpannableString;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthIndicatorDetail;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJA\u0010\u0015\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!\"\u0004\b\u001b\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u001aR$\u0010/\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b\u001e\u0010.R$\u00104\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001c\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "", DBHealthReviewPlan.TITLE, "", "stable", "selected", DBHealthIndicatorDetail.UNIT, "value", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;)V", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "d", "j", "Z", "c", "()Z", "k", "b", "(Z)V", CmcdData.STREAM_TYPE_LIVE, "e", CmcdData.OBJECT_TYPE_MANIFEST, "f", "Landroid/text/SpannableString;", "n", "Landroid/text/SpannableString;", "getSpanStr", "()Landroid/text/SpannableString;", "(Landroid/text/SpannableString;)V", "spanStr", "o", "getFitnessStr", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)V", "fitnessStr", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DataType extends JViewBean {

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean stable;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public boolean selected;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public final String unit;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final String value;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public SpannableString spanStr;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public String fitnessStr;

    public DataType() {
        this(null, false, false, null, null, 31, null);
    }

    public static final void g(OnViewClickListener onViewClickListener, DataType dataType, View view) {
        if (onViewClickListener != null) {
            onViewClickListener.onItemClicked(view, dataType);
        }
    }

    /* renamed from: b, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return R$layout.lib_ui_share_options_item_text;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getStable() {
        return this.stable;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final String getUnit() {
        return this.unit;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final void h(@Nullable String str) {
        this.fitnessStr = str;
    }

    public final void i(boolean z) {
        this.selected = z;
    }

    public final void j(@Nullable SpannableString spannableString) {
        this.spanStr = spannableString;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@Nullable JViewHolder holder, int position, @Nullable List<Object> payloads, @Nullable final OnViewClickListener<Object> viewClickListener) {
        if (holder != null) {
            int i = R$id.share_option_text;
            holder.setText(i, this.name).G(i, this.selected);
            holder.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.x35
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DataType.g(viewClickListener, this, view);
                }
            });
        }
    }

    @NotNull
    public String toString() {
        return "DataType(name='" + this.name + "', selected=" + this.selected + ")";
    }

    public /* synthetic */ DataType(String str, boolean z, boolean z2, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? "" : str3);
    }

    public DataType(@NotNull String title, boolean z, boolean z2, @Nullable String str, @NotNull String value) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = title;
        this.stable = z;
        this.selected = z2;
        this.unit = str;
        this.value = value;
    }
}
