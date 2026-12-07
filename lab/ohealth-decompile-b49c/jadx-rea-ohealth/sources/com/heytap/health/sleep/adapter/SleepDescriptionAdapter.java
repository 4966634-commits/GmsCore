package com.heytap.health.sleep.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseRecyclerAdapter;
import com.heytap.health.base.base.BaseViewHolder;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.heytap.health.sleep.adapter.SleepDescriptionAdapter;
import com.oplus.aiunit.vision.a3j;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/sleep/adapter/SleepDescriptionAdapter;", "Lcom/heytap/health/base/base/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/a3j;", "Landroid/content/Context;", "context", "", "data", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Lcom/heytap/health/base/base/BaseViewHolder;", "holder", "", "position", "", "t", "(Lcom/heytap/health/base/base/BaseViewHolder;I)V", CmcdData.STREAM_TYPE_LIVE, "Landroid/content/Context;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepDescriptionAdapter extends BaseRecyclerAdapter<a3j> {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepDescriptionAdapter(@NotNull Context context, @NotNull List<a3j> data) {
        super(data, R$layout.health_sleep_act_description_item);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        this.context = context;
    }

    public static final void z(SleepDescriptionAdapter sleepDescriptionAdapter, a3j a3jVar, View view) {
        sleepDescriptionAdapter.context.startActivity(new Intent(sleepDescriptionAdapter.context, a3jVar.a()));
    }

    @Override // com.heytap.health.base.base.BaseRecyclerAdapter
    public void t(@NotNull BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = this.i.get(position);
        Intrinsics.checkNotNull(obj);
        final a3j a3jVar = (a3j) obj;
        ConstraintLayout constraintLayout = (ConstraintLayout) holder.getView(R$id.itemView);
        ((TextView) holder.getView(R$id.tv_title)).setText(a3jVar.getTitle());
        constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.z2j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepDescriptionAdapter.z(this.i, a3jVar, view);
            }
        });
    }
}
