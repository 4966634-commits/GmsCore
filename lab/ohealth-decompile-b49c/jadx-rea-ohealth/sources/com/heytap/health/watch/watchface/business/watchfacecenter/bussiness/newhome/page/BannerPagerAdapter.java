package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.oplus.aiunit.vision.l4a;
import com.oplus.aiunit.vision.oth;
import java.util.List;

/* loaded from: classes2.dex */
public class BannerPagerAdapter extends PagerAdapter {
    public Context a;
    public List<WatchFaceHomeCard.Banner> b;
    public a c;
    public int d;

    public interface a {
        void a(WatchFaceHomeCard.Banner banner);
    }

    public BannerPagerAdapter(Context context, List<WatchFaceHomeCard.Banner> list) {
        this.d = 0;
        this.a = context;
        this.b = list;
        this.d = list != null ? list.size() : 0;
    }

    public final /* synthetic */ void b(WatchFaceHomeCard.Banner banner, View view) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.a(banner);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        int i = this.d;
        if (i <= 1) {
            return i;
        }
        return Integer.MAX_VALUE;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        COUIRoundImageView cOUIRoundImageView = new COUIRoundImageView(this.a);
        cOUIRoundImageView.setHasBorder(false);
        cOUIRoundImageView.setType(1);
        cOUIRoundImageView.setBorderRectRadius(oth.a(this.a, 18.0f));
        cOUIRoundImageView.setForceDarkAllowed(false);
        cOUIRoundImageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        final WatchFaceHomeCard.Banner banner = this.b.get(i % this.d);
        l4a.s(cOUIRoundImageView, banner.getImage().getUrl());
        cOUIRoundImageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.p21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.b(banner, view);
            }
        });
        viewGroup.addView(cOUIRoundImageView);
        return cOUIRoundImageView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public void setOnClickListener(a aVar) {
        this.c = aVar;
    }
}
