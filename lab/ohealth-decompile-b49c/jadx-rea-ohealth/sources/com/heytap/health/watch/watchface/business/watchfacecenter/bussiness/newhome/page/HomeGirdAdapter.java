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
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WfPreviewImageView;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.l4a;
import java.util.List;

/* loaded from: classes2.dex */
public class HomeGirdAdapter extends RecyclerView.Adapter<WatchFaceHolder> {
    public Context i;
    public List<WatchFaceHomeCard.Item> j;
    public boolean k;
    public Proto.DeviceInfo l;
    public a m;
    public int[] n = {R$drawable.watch_face_home_rank_one, R$drawable.watch_face_home_rank_two, R$drawable.watch_face_home_rank_three, R$drawable.watch_face_home_rank_four, R$drawable.watch_face_home_rank_five, R$drawable.watch_face_home_rank_six};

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
            HomeGirdAdapter.this.v(this.j, HomeGirdAdapter.this.l);
        }
    }

    public interface a {
        void a(WatchFaceHomeCard.Item item);
    }

    public HomeGirdAdapter(Context context, Proto.DeviceInfo deviceInfo, List<WatchFaceHomeCard.Item> list, boolean z) {
        this.i = context;
        this.j = list;
        this.l = deviceInfo;
        this.k = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(WfPreviewImageView wfPreviewImageView, Proto.DeviceInfo deviceInfo) {
        if (deviceInfo != null) {
            wfPreviewImageView.setDeviceInfo(this.l);
        }
    }

    public final void A(ViewGroup viewGroup, int i, View view, int i2, int i3) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewGroup.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = i;
        viewGroup.setLayoutParams(layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = i2;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i3;
        view.setLayoutParams(layoutParams2);
    }

    public final void B(int i, WatchFaceHolder watchFaceHolder) {
        if (i == 0) {
            watchFaceHolder.j.f(Color.parseColor("#FFD999"), Color.parseColor("#5A401F"));
        } else if (i == 1) {
            watchFaceHolder.j.f(Color.parseColor("#CFCECE"), Color.parseColor("#494949"));
        } else if (i == 2) {
            watchFaceHolder.j.f(Color.parseColor("#C59E7A"), Color.parseColor("#543A22"));
        }
        int[] iArr = this.n;
        if (i < iArr.length) {
            watchFaceHolder.k.setImageResource(iArr[i]);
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
        this.m = aVar;
    }

    public final /* synthetic */ void w(WatchFaceHomeCard.Item item, View view) {
        a aVar = this.m;
        if (aVar != null) {
            aVar.a(item);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull WatchFaceHolder watchFaceHolder, int i) {
        if (this.k) {
            B(i, watchFaceHolder);
            int iDp2px = DensityUtil.dp2px(this.i, 4.0f);
            A(watchFaceHolder.l, DensityUtil.dp2px(this.i, 104.0f), watchFaceHolder.j, iDp2px, iDp2px);
        } else {
            A(watchFaceHolder.l, DensityUtil.dp2px(this.i, 100.0f), watchFaceHolder.j, 0, 0);
        }
        List<WatchFaceHomeCard.Item> list = this.j;
        if (list == null || list.size() == 0) {
            hnp.g("WatchFaceMyFacesAdapter", "[onBindViewHolder] mItemList is empty.");
        } else {
            y(watchFaceHolder, i);
        }
    }

    public final void y(@NonNull WatchFaceHolder watchFaceHolder, int i) {
        final WatchFaceHomeCard.Item item = this.j.get(i);
        if (item != null) {
            watchFaceHolder.m.setText(item.getAppName());
            watchFaceHolder.n.setText(R$string.watch_face_pay_free);
            watchFaceHolder.n.setTextColor(this.i.getColor(R$color.watch_face_item_free_color));
            l4a.x(watchFaceHolder.j, item.getThumbnailPic(), R$drawable.watch_face_default_bg, this.l);
            watchFaceHolder.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.wf9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.w(item, view);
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
