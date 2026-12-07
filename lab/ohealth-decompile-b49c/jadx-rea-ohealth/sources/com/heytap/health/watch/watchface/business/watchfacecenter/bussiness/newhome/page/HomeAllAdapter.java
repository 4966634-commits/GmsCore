package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WfPreviewImageView;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.l4a;
import java.util.List;

/* loaded from: classes2.dex */
public class HomeAllAdapter extends RecyclerView.Adapter<WatchFaceHolder> {
    public Context i;
    public List<WatchFaceHomeCard.Item> j;
    public Proto.DeviceInfo k;

    public class WatchFaceHolder extends RecyclerView.ViewHolder {
        public View i;
        public WfPreviewImageView j;
        public ImageView k;
        public ConstraintLayout l;
        public TextView m;
        public TextView n;

        public WatchFaceHolder(@NonNull View view) {
            super(view);
            this.i = view;
            this.l = (ConstraintLayout) view.findViewById(R$id.watch_face_layout);
            this.j = (WfPreviewImageView) view.findViewById(R$id.iv_watch_face);
            this.k = (ImageView) view.findViewById(R$id.iv_rank_img);
            this.m = (TextView) view.findViewById(R$id.tv_watch_face_name);
            this.n = (TextView) view.findViewById(R$id.wf_price);
            HomeAllAdapter.this.v(this.j, HomeAllAdapter.this.k);
        }
    }

    public interface a {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(WfPreviewImageView wfPreviewImageView, Proto.DeviceInfo deviceInfo) {
        if (deviceInfo != null) {
            wfPreviewImageView.setDeviceInfo(this.k);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<WatchFaceHomeCard.Item> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setOnItemClickListener(a aVar) {
    }

    public final /* synthetic */ void w(WatchFaceHomeCard.Item item, int i, View view) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull WatchFaceHolder watchFaceHolder, int i) {
        List<WatchFaceHomeCard.Item> list = this.j;
        if (list == null || list.size() == 0) {
            hnp.g("WatchFaceMyFacesAdapter", "[onBindViewHolder] mItemList is empty.");
        } else {
            y(watchFaceHolder, i);
        }
    }

    public final void y(@NonNull WatchFaceHolder watchFaceHolder, final int i) {
        final WatchFaceHomeCard.Item item = this.j.get(i);
        if (item != null) {
            watchFaceHolder.m.setText(item.getAppName());
            watchFaceHolder.n.setText(R$string.watch_face_pay_free);
            watchFaceHolder.n.setTextColor(Color.parseColor("#8CFFFFFF"));
            l4a.x(watchFaceHolder.j, item.getThumbnailPic(), R$drawable.watch_face_default_bg, this.k);
            watchFaceHolder.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ze9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.w(item, i, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public WatchFaceHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new WatchFaceHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_home_item_rank, viewGroup, false));
    }
}
