package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.base.custom;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.RoundedImageView;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.wearable.support.watchface.R$color;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import java.util.List;

/* loaded from: classes2.dex */
public class BaseWatchFaceCustomSettingAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public String i;
    public String j;
    public int k;
    public boolean l;
    public List<? extends WatchFaceCustomSettingItemBean> m;
    public int n;
    public int o;
    public int p;
    public GradientDrawable q;
    public a r;

    public static class WatchFaceCustomItemViewHolder extends RecyclerView.ViewHolder {
        public View i;
        public TextView j;
        public View k;
        public RoundedImageView l;

        public WatchFaceCustomItemViewHolder(View view) {
            super(view);
            this.i = view.findViewById(R$id.cl_item_root);
            this.j = (TextView) view.findViewById(R$id.tv_name);
            this.k = view.findViewById(R$id.view_selected_bg);
            this.l = (RoundedImageView) view.findViewById(R$id.iv_icon);
        }
    }

    public interface a {
        void s9(String str, int i, WatchFaceCustomSettingItemBean watchFaceCustomSettingItemBean);

        boolean y8(String str, int i, WatchFaceCustomSettingItemBean watchFaceCustomSettingItemBean);
    }

    public BaseWatchFaceCustomSettingAdapter(String str, String str2, List<? extends WatchFaceCustomSettingItemBean> list) {
        this(str, str2, list, 0, 0, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<? extends WatchFaceCustomSettingItemBean> list = this.m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, final int i) {
        a aVar;
        WatchFaceCustomItemViewHolder watchFaceCustomItemViewHolder = (WatchFaceCustomItemViewHolder) viewHolder;
        final WatchFaceCustomSettingItemBean watchFaceCustomSettingItemBean = this.m.get(i);
        if (TextUtils.isEmpty(watchFaceCustomSettingItemBean.getTitle())) {
            watchFaceCustomItemViewHolder.j.setVisibility(8);
        } else {
            watchFaceCustomItemViewHolder.j.setVisibility(0);
            watchFaceCustomItemViewHolder.j.setText(watchFaceCustomSettingItemBean.getTitle());
            int i2 = this.n;
            if (i2 != 0) {
                watchFaceCustomItemViewHolder.j.setTextColor(i2);
            }
        }
        if (watchFaceCustomSettingItemBean.getImageResource() != -1) {
            watchFaceCustomItemViewHolder.l.setImageResource(watchFaceCustomSettingItemBean.getImageResource());
        } else if (watchFaceCustomSettingItemBean.getBitmap() != null) {
            watchFaceCustomItemViewHolder.l.setImageBitmap(watchFaceCustomSettingItemBean.getBitmap());
        }
        if (watchFaceCustomSettingItemBean.getBackgroundColor() != -1) {
            watchFaceCustomItemViewHolder.l.setBackgroundColor(watchFaceCustomSettingItemBean.getBackgroundColor());
        } else {
            watchFaceCustomItemViewHolder.l.setBackgroundColor(watchFaceCustomItemViewHolder.i.getContext().getColor(R$color.transparent));
        }
        int i3 = this.p;
        if (i3 != 0) {
            watchFaceCustomItemViewHolder.l.setBorderColor(i3);
        }
        if (TextUtils.equals(this.j, "type_rectangle_device_adjust")) {
            w(watchFaceCustomItemViewHolder, watchFaceCustomSettingItemBean.getDeviceHeight(), watchFaceCustomSettingItemBean.getDeviceWidth(), watchFaceCustomSettingItemBean.getDeviceRadius());
        }
        watchFaceCustomItemViewHolder.k.setBackground(this.q);
        if (watchFaceCustomSettingItemBean.isSelected()) {
            this.k = i;
            if (!this.l && (aVar = this.r) != null) {
                this.l = true;
                aVar.s9(this.i, i, watchFaceCustomSettingItemBean);
            }
            watchFaceCustomItemViewHolder.k.setVisibility(0);
        } else {
            watchFaceCustomItemViewHolder.k.setVisibility(4);
        }
        watchFaceCustomItemViewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.fg1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.v(i, watchFaceCustomSettingItemBean, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        int i2 = R$layout.watch_face_custom_item_round;
        if (TextUtils.equals(this.j, "type_square_73_73") || TextUtils.equals(this.j, "type_square_69_69")) {
            i2 = R$layout.watch_face_custom_item_square;
        } else if (TextUtils.equals(this.j, "type_rectangle_69_82") || TextUtils.equals(this.j, "type_rectangle_device_adjust")) {
            i2 = R$layout.watch_face_custom_item_rectangle_vertical;
        }
        return new WatchFaceCustomItemViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup, false));
    }

    public void setOnItemClickListener(a aVar) {
        this.r = aVar;
    }

    public final void t(int i) {
        int size = this.m.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.m.get(i2).isSelected() && i2 != i) {
                this.m.get(i2).setSelected(false);
                notifyItemChanged(i2);
                return;
            }
        }
    }

    public final void u() {
        GradientDrawable gradientDrawable;
        this.q = (GradientDrawable) ContextCompat.getDrawable(jf8.a(), R$drawable.watch_face_custom_item_round_select_bg);
        if (TextUtils.equals(this.j, "type_square_73_73") || TextUtils.equals(this.j, "type_square_69_69")) {
            this.q = (GradientDrawable) ContextCompat.getDrawable(jf8.a(), R$drawable.watch_face_custom_item_square_select_bg);
        } else if (TextUtils.equals(this.j, "type_rectangle_69_82") || TextUtils.equals(this.j, "type_rectangle_device_adjust")) {
            this.q = (GradientDrawable) ContextCompat.getDrawable(jf8.a(), R$drawable.watch_face_custom_item_rectangle_vertical_select_bg);
        }
        if (this.o == 0 || (gradientDrawable = this.q) == null) {
            return;
        }
        GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.mutate();
        this.q = gradientDrawable2;
        gradientDrawable2.setStroke(oth.a(jf8.a(), 2.0f), this.o);
    }

    public final /* synthetic */ void v(int i, WatchFaceCustomSettingItemBean watchFaceCustomSettingItemBean, View view) {
        a aVar;
        if (this.k == i || (aVar = this.r) == null || !aVar.y8(this.i, i, watchFaceCustomSettingItemBean)) {
            return;
        }
        t(i);
        if (!watchFaceCustomSettingItemBean.isSelected()) {
            watchFaceCustomSettingItemBean.setSelected(true);
        }
        notifyItemChanged(i);
    }

    public final void w(WatchFaceCustomItemViewHolder watchFaceCustomItemViewHolder, int i, int i2, int i3) {
        if (i == 0 || i2 == 0) {
            hnp.g("BaseWatchFaceCustomSettingAdapter", "reLayoutView deviceHeight == 0 || deviceWidth == 0.");
            return;
        }
        float f = i2;
        ViewGroup.LayoutParams layoutParams = watchFaceCustomItemViewHolder.l.getLayoutParams();
        float f2 = layoutParams.width;
        layoutParams.height = (int) ((i / f) * f2);
        watchFaceCustomItemViewHolder.l.setLayoutParams(layoutParams);
        float f3 = i3;
        watchFaceCustomItemViewHolder.l.setCornerRadius((f2 / f) * f3);
        ViewGroup.LayoutParams layoutParams2 = watchFaceCustomItemViewHolder.k.getLayoutParams();
        int i4 = layoutParams2.width;
        layoutParams2.height = layoutParams.height + ((int) (jf8.a().getResources().getDimension(R$dimen.watch_face_width_2) * 2.0f));
        watchFaceCustomItemViewHolder.k.setLayoutParams(layoutParams2);
        this.q.setCornerRadius((i4 / f) * f3);
    }

    public void x(int i) {
        if (i >= this.m.size()) {
            hnp.g("BaseWatchFaceCustomSettingAdapter", "[setSelectedState] selectedPosition >= mCustomSettingItemBeanList.size()");
            return;
        }
        if (this.m.get(i).isSelected) {
            hnp.a("BaseWatchFaceCustomSettingAdapter", "[setSelectedState] had selected,and not change.");
            return;
        }
        int size = this.m.size();
        int i2 = 0;
        while (i2 < size) {
            this.m.get(i2).setSelected(i == i2);
            i2++;
        }
        notifyDataSetChanged();
    }

    public BaseWatchFaceCustomSettingAdapter(String str, String str2, List<? extends WatchFaceCustomSettingItemBean> list, int i, int i2, int i3) {
        this.i = str;
        this.j = str2;
        this.m = list;
        this.n = i;
        this.o = i2;
        this.p = i3;
        u();
    }
}
