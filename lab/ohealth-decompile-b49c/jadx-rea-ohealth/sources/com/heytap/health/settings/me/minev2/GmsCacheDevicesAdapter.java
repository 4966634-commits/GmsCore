package com.heytap.health.settings.me.minev2;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicepair.ui.devicepair.DevicePairActivity;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.me.minev2.GmsCacheDevicesAdapter;
import com.oplus.aiunit.vision.a4p;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.ur5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0007\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/heytap/health/settings/me/minev2/GmsCacheDevicesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/settings/me/minev2/GmsCacheDevicesAdapter$DevicesViewHolder;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "z", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/settings/me/minev2/GmsCacheDevicesAdapter$DevicesViewHolder;", "getItemCount", "()I", "holder", "position", "", "y", "(Lcom/heytap/health/settings/me/minev2/GmsCacheDevicesAdapter$DevicesViewHolder;I)V", "Lcom/oplus/aiunit/vision/a4p;", "watchWrapper", "", "v", "(Lcom/oplus/aiunit/vision/a4p;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "", "j", "Ljava/util/List;", "getMData", "()Ljava/util/List;", "mData", "DevicesViewHolder", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class GmsCacheDevicesAdapter extends RecyclerView.Adapter<DevicesViewHolder> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "GmsCacheDevicesAdapter";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final List<a4p> mData = new ArrayList();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/settings/me/minev2/GmsCacheDevicesAdapter$DevicesViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/settings/me/minev2/GmsCacheDevicesAdapter;Landroid/view/View;)V", "Landroid/widget/Button;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/Button;", "G", "()Landroid/widget/Button;", "btRecon", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "H", "()Landroid/widget/TextView;", "tvName", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DevicesViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final Button btRecon;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final TextView tvName;
        public final /* synthetic */ GmsCacheDevicesAdapter k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DevicesViewHolder(@NotNull GmsCacheDevicesAdapter gmsCacheDevicesAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.k = gmsCacheDevicesAdapter;
            View viewFindViewById = itemView.findViewById(R$id.bt_recon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.btRecon = (Button) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R$id.tv_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.tvName = (TextView) viewFindViewById2;
        }

        @NotNull
        /* renamed from: G, reason: from getter */
        public final Button getBtRecon() {
            return this.btRecon;
        }

        @NotNull
        /* renamed from: H, reason: from getter */
        public final TextView getTvName() {
            return this.tvName;
        }
    }

    public static final void A(GmsCacheDevicesAdapter gmsCacheDevicesAdapter, DevicesViewHolder devicesViewHolder, ViewGroup viewGroup, View view) {
        a4p a4pVar = gmsCacheDevicesAdapter.mData.get(devicesViewHolder.getLayoutPosition());
        String strV = gmsCacheDevicesAdapter.v(a4pVar);
        String model = a4pVar.getModel();
        gp4.d(gmsCacheDevicesAdapter.TAG, "select " + d7b.a(a4pVar.getWatch().getMacAddress().orNull()) + " " + d7b.a(strV) + " " + model);
        Intent intent = new Intent(viewGroup.getContext(), (Class<?>) DevicePairActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("device_address", a4pVar.getWatch().getMacAddress().orNull());
        intent.putExtra("device_model", model);
        intent.putExtra("device_pair_gms_associate", true);
        intent.putExtra("device_pair_devicename", strV);
        viewGroup.getContext().startActivity(intent);
    }

    public static final boolean w(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return !applyMode.S5();
    }

    public static final String x(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.i7("");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        return this.mData.size();
    }

    public final String v(a4p watchWrapper) {
        String displayName = watchWrapper.getWatch().getDisplayName();
        gp4.a(this.TAG, "getDeviceName " + displayName);
        if (((Boolean) ur5.c(displayName).a(new Function1() { // from class: com.oplus.aiunit.vision.jg8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(GmsCacheDevicesAdapter.w((DeviceModel) obj));
            }
        })).booleanValue()) {
            displayName = (String) ur5.e(watchWrapper.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.kg8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GmsCacheDevicesAdapter.x((DeviceModel) obj);
                }
            });
        }
        gp4.a(this.TAG, "getDeviceName done " + displayName);
        return displayName;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull DevicesViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.getTvName().setText(v(this.mData.get(position)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public DevicesViewHolder onCreateViewHolder(@NotNull final ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.item_gms_cache_devices, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        final DevicesViewHolder devicesViewHolder = new DevicesViewHolder(this, viewInflate);
        devicesViewHolder.getBtRecon().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lg8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GmsCacheDevicesAdapter.A(this.i, devicesViewHolder, parent, view);
            }
        });
        return devicesViewHolder;
    }
}
