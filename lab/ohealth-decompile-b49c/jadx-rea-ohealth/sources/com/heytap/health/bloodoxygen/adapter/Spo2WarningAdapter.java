package com.heytap.health.bloodoxygen.adapter;

import android.content.Context;
import android.text.format.DateFormat;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.Spo2Warning;
import com.heytap.health.base.base.BaseRecyclerAdapter;
import com.heytap.health.base.base.BaseViewHolder;
import com.heytap.health.bloodoxygen.R$id;
import com.heytap.health.bloodoxygen.R$layout;
import com.heytap.health.bloodoxygen.R$string;
import com.oplus.aiunit.vision.c3d;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\"\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/bloodoxygen/adapter/Spo2WarningAdapter;", "Lcom/heytap/health/base/base/BaseRecyclerAdapter;", "Lcom/heytap/databaseengine/model/Spo2Warning;", "Landroid/content/Context;", "context", "", "data", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Lcom/heytap/health/base/base/BaseViewHolder;", "holder", "", "position", "", "t", "(Lcom/heytap/health/base/base/BaseViewHolder;I)V", CmcdData.STREAM_TYPE_LIVE, "Landroid/content/Context;", CmcdData.OBJECT_TYPE_MANIFEST, "I", "getType", "()I", "y", "(I)V", "type", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class Spo2WarningAdapter extends BaseRecyclerAdapter<Spo2Warning> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: m, reason: from kotlin metadata */
    public int type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2WarningAdapter(@NotNull Context context, @NotNull List<? extends Spo2Warning> data) {
        super(data, R$layout.health_spo2_warning_view_item);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.context = context;
    }

    @Override // com.heytap.health.base.base.BaseRecyclerAdapter
    public void t(@NotNull BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.i.get(position);
        Intrinsics.checkNotNull(obj);
        Spo2Warning spo2Warning = (Spo2Warning) obj;
        TextView textView = (TextView) holder.getView(R$id.tv_time_range);
        TextView textView2 = (TextView) holder.getView(R$id.tv_warning_value);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = this.context.getString(R$string.health_blood_oxygen_warning_range);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{c3d.h(spo2Warning.getLowestValue()), c3d.h(spo2Warning.getHighestValue())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView2.setText("\u202a" + str + "\u202c");
        if (this.type == 0) {
            textView.setText(((Object) DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), "HH:mm"), spo2Warning.getStartTimestamp())) + " - " + ((Object) DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), "HH:mm"), spo2Warning.getStartTimestamp())));
            return;
        }
        textView.setText(((Object) DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMMd HH:mm"), spo2Warning.getStartTimestamp())) + " - " + ((Object) DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMMd HH:mm"), spo2Warning.getStartTimestamp())));
    }

    public final void y(int i) {
        this.type = i;
    }
}
