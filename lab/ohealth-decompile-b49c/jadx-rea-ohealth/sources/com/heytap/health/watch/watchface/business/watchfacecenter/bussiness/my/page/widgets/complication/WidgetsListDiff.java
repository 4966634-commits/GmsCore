package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.DiffUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListDiff;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;", "<init>", "()V", "oldItem", "newItem", "", "b", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "", "c", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;)Ljava/lang/Object;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class WidgetsListDiff extends DiffUtil.ItemCallback<ProviderApp> {
    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean areContentsTheSame(@NotNull ProviderApp oldItem, @NotNull ProviderApp newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return oldItem.getIsGroup() ? oldItem.getIsSelf() == newItem.getIsSelf() && oldItem.getIsExpand() == newItem.getIsExpand() : oldItem.getIsTitle() ? Intrinsics.areEqual(oldItem.getPackageName(), newItem.getPackageName()) : Intrinsics.areEqual(oldItem.getProviderComponentName(), newItem.getProviderComponentName()) && oldItem.getIsCurrent() == newItem.getIsCurrent();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean areItemsTheSame(@NotNull ProviderApp oldItem, @NotNull ProviderApp newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return oldItem.getIsTitle() == newItem.getIsTitle() || oldItem.getIsGroup() == newItem.getIsGroup();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Object getChangePayload(@NotNull ProviderApp oldItem, @NotNull ProviderApp newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return newItem.getAppName();
    }
}
