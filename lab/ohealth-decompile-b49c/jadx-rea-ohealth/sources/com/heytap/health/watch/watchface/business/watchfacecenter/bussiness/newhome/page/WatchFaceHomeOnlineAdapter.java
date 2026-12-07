package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.base.view.pressanimation.NearPressAnimationConstraintLayout;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$dimen;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WfPreviewImageView;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.utn;
import com.oplus.aiunit.vision.vji;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public class WatchFaceHomeOnlineAdapter extends RecyclerView.Adapter<WatchFaceHolder> {
    public static final int[] o = {R$drawable.watch_face_home_tag_blue, R$drawable.watch_face_home_tag_orange};
    public Context i;
    public List<WatchFaceHomeCard.Item> j;
    public Proto.DeviceInfo k = onp.l().h();
    public b l;
    public int m;
    public int n;

    public class WatchFaceHolder extends RecyclerView.ViewHolder {
        public View i;
        public WfPreviewImageView j;
        public NearPressAnimationConstraintLayout k;
        public TextView l;
        public TextView m;
        public TextView n;

        public WatchFaceHolder(@NonNull View view) {
            super(view);
            this.i = view;
            this.k = (NearPressAnimationConstraintLayout) view.findViewById(R$id.watch_face_layout);
            this.j = (WfPreviewImageView) view.findViewById(R$id.iv_watch_face);
            this.l = (TextView) view.findViewById(R$id.tv_watch_face_name);
            this.n = (TextView) view.findViewById(R$id.wf_price);
            this.m = (TextView) view.findViewById(R$id.iv_operate_tag);
            WatchFaceHomeOnlineAdapter.this.v(this.j, WatchFaceHomeOnlineAdapter.this.k);
        }
    }

    public class a extends vji<Bitmap> {
        public final /* synthetic */ WfPreviewImageView l;
        public final /* synthetic */ WatchFaceHomeCard.Item m;

        public a(WfPreviewImageView wfPreviewImageView, WatchFaceHomeCard.Item item) {
            this.l = wfPreviewImageView;
            this.m = item;
        }

        @Override // com.oplus.aiunit.vision.ikm
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public void f(@NonNull Bitmap bitmap, @Nullable utn<? super Bitmap> utnVar) {
            if (this.l.getTag() == null || !Objects.equals(this.m.getThumbnailPic(), this.l.getTag())) {
                return;
            }
            this.l.setImageBitmap(bitmap);
        }
    }

    public interface b {
        void a(long j, WatchFaceHomeCard.Item item);
    }

    public WatchFaceHomeOnlineAdapter(Context context, List<WatchFaceHomeCard.Item> list) {
        this.i = context;
        this.j = list;
        this.m = this.i.getResources().getDimensionPixelOffset(R$dimen.watch_face_margin_12);
        this.n = this.i.getResources().getDimensionPixelOffset(R$dimen.watch_face_margin_4);
    }

    private void A(View view, int i, int i2) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i2;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(WfPreviewImageView wfPreviewImageView, Proto.DeviceInfo deviceInfo) {
        if (deviceInfo != null) {
            wfPreviewImageView.setDeviceInfo(this.k);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(WatchFaceHomeCard.Item item, View view) {
        b bVar = this.l;
        if (bVar != null) {
            bVar.a(item.getMasterId(), item);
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

    public void setOnClickListener(b bVar) {
        this.l = bVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull WatchFaceHolder watchFaceHolder, int i) {
        List<WatchFaceHomeCard.Item> list = this.j;
        if (list == null || list.size() == 0) {
            hnp.g("WatchFaceMyFacesAdapter", "[onBindViewHolder] mItemList is empty.");
        } else {
            y(watchFaceHolder, i);
            A(watchFaceHolder.i, i == 0 ? this.m : this.n, i == getItemCount() + (-1) ? this.m : this.n);
        }
    }

    public final void y(@NonNull WatchFaceHolder watchFaceHolder, int i) {
        final WatchFaceHomeCard.Item item = this.j.get(i);
        if (item != null) {
            watchFaceHolder.l.setText(item.getAppName());
            WfPreviewImageView wfPreviewImageView = watchFaceHolder.j;
            wfPreviewImageView.setTag(item.getThumbnailPic());
            watchFaceHolder.l.setText(item.getAppName());
            WatchFaceHomeCard.Item.AppTag appTag = item.getAppTag();
            if (appTag == null || TextUtils.isEmpty(appTag.getName())) {
                watchFaceHolder.m.setVisibility(8);
            } else {
                watchFaceHolder.m.setVisibility(0);
                watchFaceHolder.m.setText(appTag.getName());
                int cornerType = appTag.getCornerType() - 1;
                if (cornerType > 0) {
                    int[] iArr = o;
                    if (cornerType < iArr.length) {
                        watchFaceHolder.m.setBackgroundResource(iArr[cornerType]);
                    }
                }
            }
            watchFaceHolder.n.setText(R$string.watch_face_pay_free);
            watchFaceHolder.n.setTextColor(this.i.getColor(R$color.watch_face_item_free_color));
            if8.f(this.i, item.getThumbnailPic(), R$drawable.watch_face_default_bg, new a(wfPreviewImageView, item));
            watchFaceHolder.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.suo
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
        return new WatchFaceHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_home_item_common_faces, viewGroup, false));
    }
}
