package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page;

import android.content.Context;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.view.RoundImageView;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.l4a;
import java.util.List;

/* loaded from: classes2.dex */
public class BannerPagerFoldAdapter extends RecyclerView.Adapter<WatchFaceHolder> {
    public Context i;
    public List<WatchFaceHomeCard.Banner> j;
    public a k;
    public int l;
    public int m;

    public static class WatchFaceHolder extends RecyclerView.ViewHolder {
        public RoundImageView i;

        public WatchFaceHolder(@NonNull View view) {
            super(view);
            RoundImageView roundImageView = (RoundImageView) view.findViewById(R$id.iv_image);
            this.i = roundImageView;
            roundImageView.setForceDarkAllowed(false);
        }
    }

    public interface a {
        void a(WatchFaceHomeCard.Banner banner);
    }

    public BannerPagerFoldAdapter(Context context, List<WatchFaceHomeCard.Banner> list) {
        this.i = context;
        this.j = list;
        u(list);
    }

    public static Pair<Integer, Integer> t(Context context, WatchFaceHomeCard.Banner banner) {
        if (banner == null || banner.getImage() == null) {
            return null;
        }
        int screenWidth = (DensityUtil.getScreenWidth(context) - (DensityUtil.dp2px(context, 20.0f) * 3)) / 2;
        return new Pair<>(Integer.valueOf(screenWidth), Integer.valueOf((banner.getImage().getHeight() * screenWidth) / banner.getImage().getWidth()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<WatchFaceHomeCard.Banner> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public void setOnClickListener(a aVar) {
        this.k = aVar;
    }

    public final void u(List<WatchFaceHomeCard.Banner> list) {
        Pair<Integer, Integer> pairT = t(this.i, list.get(0));
        if (pairT != null) {
            this.l = ((Integer) pairT.first).intValue();
            this.m = ((Integer) pairT.second).intValue();
        }
    }

    public final /* synthetic */ void v(WatchFaceHomeCard.Banner banner, View view) {
        a aVar = this.k;
        if (aVar != null) {
            aVar.a(banner);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull WatchFaceHolder watchFaceHolder, int i) {
        final WatchFaceHomeCard.Banner banner = this.j.get(i);
        hnp.a("BannerPagerFoldAdapter", "onBindViewHolder " + banner);
        l4a.s(watchFaceHolder.i, banner.getImage().getUrl());
        y(watchFaceHolder);
        watchFaceHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.q21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.v(banner, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public WatchFaceHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new WatchFaceHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_item_banner_fold_image, viewGroup, false));
    }

    public final void y(@NonNull WatchFaceHolder watchFaceHolder) {
        ViewGroup.LayoutParams layoutParams = watchFaceHolder.i.getLayoutParams();
        layoutParams.width = this.l;
        layoutParams.height = this.m;
        watchFaceHolder.i.setLayoutParams(layoutParams);
    }
}
