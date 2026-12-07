package com.heytap.health.watch.notification.impl.ui;

import android.content.Context;
import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watch.notification.INotificationBooleanCallback;
import com.heytap.health.watch.notification.impl.R$string;
import com.heytap.health.watch.notification.impl.ui.NotificationSyncAdapter;
import com.heytap.health.watch.notification.impl.ui.NotificationSyncAdapter$onBindViewHolder$3$onStartLoading$1;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.l1d;
import com.oplus.aiunit.vision.uv5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$onBindViewHolder$3$onStartLoading$1", "Lcom/heytap/health/watch/notification/INotificationBooleanCallback$Stub;", "onResult", "", "result", "", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationSyncAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationSyncAdapter.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$onBindViewHolder$3$onStartLoading$1\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,357:1\n38#2,5:358\n*S KotlinDebug\n*F\n+ 1 NotificationSyncAdapter.kt\ncom/heytap/health/watch/notification/impl/ui/NotificationSyncAdapter$onBindViewHolder$3$onStartLoading$1\n*L\n154#1:358,5\n*E\n"})
/* loaded from: classes2.dex */
public final class NotificationSyncAdapter$onBindViewHolder$3$onStartLoading$1 extends INotificationBooleanCallback.Stub {
    final /* synthetic */ NotificationSyncAdapter.Item $bean;
    final /* synthetic */ Context $context;
    final /* synthetic */ RecyclerView.ViewHolder $holder;
    final /* synthetic */ NotificationSyncAdapter this$0;

    public NotificationSyncAdapter$onBindViewHolder$3$onStartLoading$1(NotificationSyncAdapter notificationSyncAdapter, NotificationSyncAdapter.Item item, RecyclerView.ViewHolder viewHolder, Context context) {
        this.this$0 = notificationSyncAdapter;
        this.$bean = item;
        this.$holder = viewHolder;
        this.$context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResult$lambda$0(RecyclerView.ViewHolder viewHolder) throws Resources.NotFoundException {
        NotificationSyncAdapter.SwitchViewHolder switchViewHolder = (NotificationSyncAdapter.SwitchViewHolder) viewHolder;
        switchViewHolder.getCouiSwitch().H();
        switchViewHolder.getCouiSwitch().toggle();
    }

    @Override // com.heytap.health.watch.notification.INotificationBooleanCallback
    public void onResult(boolean result) {
        if (!result) {
            f2b.v("NTF_SyncAdapter", "onResult: set switch fail");
            final RecyclerView.ViewHolder viewHolder = this.$holder;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.o0d
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    NotificationSyncAdapter$onBindViewHolder$3$onStartLoading$1.onResult$lambda$0(viewHolder);
                }
            });
            if (this.$bean.getSwitchStatus()) {
                iin.e(this.$context.getString(R$string.settings_sync_notification_disable_fail));
                return;
            } else {
                iin.e(this.$context.getString(R$string.settings_sync_notification_enable_fail));
                return;
            }
        }
        this.this$0.A(this.$bean, ((NotificationSyncAdapter.SwitchViewHolder) this.$holder).getAdapterPosition(), ((NotificationSyncAdapter.SwitchViewHolder) this.$holder).getCouiSwitch());
        Object ability = this.this$0.getAbility();
        if (ability instanceof uv5) {
            if (((uv5) ability).B4()) {
                l1d.a.o(!this.$bean.getSwitchStatus());
            }
        } else {
            throw new RuntimeException(ability + " not is " + uv5.class.getCanonicalName());
        }
    }
}
