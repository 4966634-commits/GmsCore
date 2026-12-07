package com.heytap.health.device.tab.itemview.wearable;

import android.content.Intent;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.heytap.health.device.tab.itemview.wearable.GmsCacheDevicesItem;
import com.heytap.health.device_settings.impl.R$dimen;
import com.heytap.health.device_settings.impl.R$id;
import com.heytap.health.device_settings.impl.R$layout;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.devicepair.ui.devicepair.DevicePairActivity;
import com.oplus.aiunit.vision.GmsCacheDeviceWrapper;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.frg;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.w07;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 +2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0002,-B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001e\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001d\u0010\u0012R\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u00060'R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006."}, d2 = {"Lcom/heytap/health/device/tab/itemview/wearable/GmsCacheDevicesItem;", "Lcom/oplus/aiunit/vision/k61;", "", "Lcom/oplus/aiunit/vision/ig8;", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "controller", "<init>", "(Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;)V", "Landroid/graphics/Rect;", "P", "()Landroid/graphics/Rect;", "Lcom/oplus/aiunit/vision/w07;", "type", "Lcom/oplus/aiunit/vision/frg;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lcom/oplus/aiunit/vision/w07;)Lcom/oplus/aiunit/vision/frg;", "", UserInfo.SEX_OTHER, "()I", "r", "Landroid/view/View;", "itemView", "", "J", "(Landroid/view/View;)V", "data", "E0", "(Ljava/util/List;)V", "I", "getPadding_startend", "padding_startend", "Landroidx/recyclerview/widget/RecyclerView;", CmcdData.STREAMING_FORMAT_SS, "Landroidx/recyclerview/widget/RecyclerView;", "mRvList", "Landroid/widget/ImageView;", "t", "Landroid/widget/ImageView;", "mIvClose", "Lcom/heytap/health/device/tab/itemview/wearable/GmsCacheDevicesItem$GmsCacheDeviceRowAdapter;", "u", "Lcom/heytap/health/device/tab/itemview/wearable/GmsCacheDevicesItem$GmsCacheDeviceRowAdapter;", "mAdapter", "v", "GmsCacheDeviceRowAdapter", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class GmsCacheDevicesItem extends k61<List<? extends GmsCacheDeviceWrapper>> {
    public static final int w = 8;

    /* renamed from: r, reason: from kotlin metadata */
    public final int padding_startend;

    /* renamed from: s, reason: from kotlin metadata */
    public RecyclerView mRvList;

    /* renamed from: t, reason: from kotlin metadata */
    public ImageView mIvClose;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final GmsCacheDeviceRowAdapter mAdapter;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0016\u001a\u00020\t2\u000e\u0010\u0014\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/device/tab/itemview/wearable/GmsCacheDevicesItem$GmsCacheDeviceRowAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/device/tab/itemview/wearable/GmsCacheDevicesItem$GmsCacheDeviceRowAdapter$DeviceViewHolder;", "Lcom/heytap/health/device/tab/itemview/wearable/GmsCacheDevicesItem;", "<init>", "(Lcom/heytap/health/device/tab/itemview/wearable/GmsCacheDevicesItem;)V", "", "Lcom/oplus/aiunit/vision/ig8;", "newData", "", ExifInterface.LONGITUDE_EAST, "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Landroid/view/ViewGroup;I)Lcom/heytap/health/device/tab/itemview/wearable/GmsCacheDevicesItem$GmsCacheDeviceRowAdapter$DeviceViewHolder;", "getItemCount", "()I", "holder", "position", "x", "(Lcom/heytap/health/device/tab/itemview/wearable/GmsCacheDevicesItem$GmsCacheDeviceRowAdapter$DeviceViewHolder;I)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "mData", "DeviceViewHolder", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class GmsCacheDeviceRowAdapter extends RecyclerView.Adapter<DeviceViewHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final List<GmsCacheDeviceWrapper> mData = new ArrayList();

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/device/tab/itemview/wearable/GmsCacheDevicesItem$GmsCacheDeviceRowAdapter$DeviceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/heytap/health/device/tab/itemview/wearable/GmsCacheDevicesItem$GmsCacheDeviceRowAdapter;Landroid/view/View;)V", "Landroid/widget/Button;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/Button;", "G", "()Landroid/widget/Button;", "btRecon", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "H", "()Landroid/widget/TextView;", "tvName", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public final class DeviceViewHolder extends RecyclerView.ViewHolder {

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final Button btRecon;

            /* renamed from: j, reason: from kotlin metadata */
            @NotNull
            public final TextView tvName;
            public final /* synthetic */ GmsCacheDeviceRowAdapter k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DeviceViewHolder(@NotNull GmsCacheDeviceRowAdapter gmsCacheDeviceRowAdapter, View itemView) {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                this.k = gmsCacheDeviceRowAdapter;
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

        public GmsCacheDeviceRowAdapter() {
        }

        public static final void B(DeviceViewHolder deviceViewHolder, GmsCacheDeviceRowAdapter gmsCacheDeviceRowAdapter, ViewGroup viewGroup, View view) {
            int adapterPosition = deviceViewHolder.getAdapterPosition();
            if (adapterPosition == -1) {
                return;
            }
            GmsCacheDeviceWrapper gmsCacheDeviceWrapper = gmsCacheDeviceRowAdapter.mData.get(adapterPosition);
            Watch watch = gmsCacheDeviceWrapper.getWatch();
            String strOrNull = watch.getMacAddress().orNull();
            if (strOrNull == null) {
                return;
            }
            String displayName = watch.getDisplayName();
            if (((Boolean) ur5.c(displayName).a(new Function1() { // from class: com.oplus.aiunit.vision.qg8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(GmsCacheDevicesItem.GmsCacheDeviceRowAdapter.C((DeviceModel) obj));
                }
            })).booleanValue()) {
                displayName = (String) ur5.e(gmsCacheDeviceWrapper.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.rg8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GmsCacheDevicesItem.GmsCacheDeviceRowAdapter.D((DeviceModel) obj);
                    }
                });
            }
            gp4.d("GmsCacheDevicesItem", "GMS reconnect: mac=" + d7b.a(strOrNull) + " model=" + gmsCacheDeviceWrapper.getModel() + " name=" + displayName);
            Intent intent = new Intent(viewGroup.getContext(), (Class<?>) DevicePairActivity.class);
            intent.setFlags(335544320);
            intent.putExtra("device_address", strOrNull);
            intent.putExtra("device_model", gmsCacheDeviceWrapper.getModel());
            intent.putExtra("device_pair_gms_associate", true);
            intent.putExtra("device_pair_devicename", displayName);
            viewGroup.getContext().startActivity(intent);
        }

        public static final boolean C(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return !applyMode.S5();
        }

        public static final String D(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return applyMode.i7("");
        }

        public static final boolean y(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return !applyMode.S5();
        }

        public static final String z(DeviceModel applyMode) {
            Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
            return applyMode.i7("");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: A, reason: merged with bridge method [inline-methods] */
        public DeviceViewHolder onCreateViewHolder(@NotNull final ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.device_settings_gms_cache_device_row, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            final DeviceViewHolder deviceViewHolder = new DeviceViewHolder(this, viewInflate);
            deviceViewHolder.getBtRecon().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ng8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GmsCacheDevicesItem.GmsCacheDeviceRowAdapter.B(deviceViewHolder, this, parent, view);
                }
            });
            return deviceViewHolder;
        }

        public final void E(@NotNull List<GmsCacheDeviceWrapper> newData) {
            Intrinsics.checkNotNullParameter(newData, "newData");
            this.mData.clear();
            this.mData.addAll(newData);
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return this.mData.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: x, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull DeviceViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            GmsCacheDeviceWrapper gmsCacheDeviceWrapper = this.mData.get(position);
            String displayName = gmsCacheDeviceWrapper.getWatch().getDisplayName();
            if (((Boolean) ur5.c(displayName).a(new Function1() { // from class: com.oplus.aiunit.vision.og8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(GmsCacheDevicesItem.GmsCacheDeviceRowAdapter.y((DeviceModel) obj));
                }
            })).booleanValue()) {
                displayName = (String) ur5.e(gmsCacheDeviceWrapper.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.pg8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GmsCacheDevicesItem.GmsCacheDeviceRowAdapter.z((DeviceModel) obj);
                    }
                });
            }
            holder.getTvName().setText(displayName);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GmsCacheDevicesItem(@NotNull DeviceTabAdapterController controller) {
        super("GmsCacheDevicesItem", controller);
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.padding_startend = jf8.a().getResources().getDimensionPixelOffset(R$dimen.device_settings_start_end_padding);
        this.mAdapter = new GmsCacheDeviceRowAdapter();
        Z(CollectionsKt.emptyList());
    }

    public static final void F0(GmsCacheDevicesItem gmsCacheDevicesItem, View view) {
        gmsCacheDevicesItem.Z(CollectionsKt.emptyList());
        gmsCacheDevicesItem.mAdapter.E(CollectionsKt.emptyList());
        WearOsHelper.j(WearOsHelper.a, null, 1, null);
        gmsCacheDevicesItem.Q();
    }

    @Override // com.oplus.aiunit.vision.ow7
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public void I(@NotNull List<GmsCacheDeviceWrapper> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mAdapter.E(data);
    }

    @Override // com.oplus.aiunit.vision.ow7
    public void J(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R$id.rv_gms_cache);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.mRvList = recyclerView;
        ImageView imageView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRvList");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(o()));
        RecyclerView recyclerView2 = this.mRvList;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRvList");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(this.mAdapter);
        View viewFindViewById2 = itemView.findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewFindViewById2;
        this.mIvClose = imageView2;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvClose");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mg8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GmsCacheDevicesItem.F0(this.i, view);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int O() {
        return R$layout.device_settings_gms_cache_devices_item;
    }

    @Override // com.oplus.aiunit.vision.ow7
    @NotNull
    public Rect P() {
        int i = this.padding_startend;
        return new Rect(i, 0, i, 0);
    }

    @Override // com.oplus.aiunit.vision.ow7
    @NotNull
    public frg V(@NotNull w07 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<? extends GmsCacheDeviceWrapper> listQ = q();
        return (listQ == null || listQ.isEmpty() || r0()) ? frg.c.a : frg.b.a;
    }

    @Override // com.oplus.aiunit.vision.ow7
    public int r() {
        return 86;
    }
}
