package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.view.pressanimation.NearPressAnimationConstraintLayout;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.main.util.GirdItemDecoration;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.BannerPagerAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.BannerPagerFoldAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.HomeCategoryAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.HomeGirdAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.HomeListAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.HomeOperationAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.WatchFaceHomeOnlineAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.base.BaseListDifferAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WfPreviewImageView;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.c8e;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.if8;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.l4a;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.r21;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u1o;
import com.oplus.aiunit.vision.utn;
import com.oplus.aiunit.vision.vd8;
import com.oplus.aiunit.vision.vji;
import java.util.List;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes2.dex */
public class HomeListAdapter extends BaseListDifferAdapter<WatchFaceHomeCard, RecyclerView.ViewHolder> {
    public final Context o;
    public Proto.DeviceInfo p;
    public boolean q;
    public boolean r;
    public m s;
    public r21 t;

    public class HomeAllHolder extends RecyclerView.ViewHolder {
        public View i;
        public WfPreviewImageView j;
        public ImageView k;
        public NearPressAnimationConstraintLayout l;
        public TextView m;
        public TextView n;

        public HomeAllHolder(@NonNull View view) {
            super(view);
            this.i = view;
            this.l = (NearPressAnimationConstraintLayout) view.findViewById(R$id.watch_face_layout);
            this.j = (WfPreviewImageView) view.findViewById(R$id.iv_watch_face);
            this.k = (ImageView) view.findViewById(R$id.iv_rank_img);
            this.m = (TextView) view.findViewById(R$id.tv_watch_face_name);
            this.n = (TextView) view.findViewById(R$id.wf_price);
            HomeListAdapter.this.M(this.j, HomeListAdapter.this.p);
        }
    }

    public class a implements ViewPager.OnPageChangeListener {
        public final /* synthetic */ int i;
        public final /* synthetic */ f j;

        public a(int i, f fVar) {
            this.i = i;
            this.j = fVar;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            this.j.j.q(i);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            this.j.j.setCurrentPosition(i % this.i);
        }
    }

    public class b extends vji<Bitmap> {
        public final /* synthetic */ h l;
        public final /* synthetic */ WatchFaceHomeCard m;

        public b(h hVar, WatchFaceHomeCard watchFaceHomeCard) {
            this.l = hVar;
            this.m = watchFaceHomeCard;
        }

        public static /* synthetic */ void j(h hVar, WatchFaceHomeCard watchFaceHomeCard, Drawable drawable) {
            View view = hVar.j;
            if (view == null || !TextUtils.equals((String) view.getTag(), watchFaceHomeCard.getTitle())) {
                return;
            }
            hVar.j.setBackground(drawable);
        }

        @Override // com.oplus.aiunit.vision.ikm
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public void f(@NonNull Bitmap bitmap, @Nullable utn<? super Bitmap> utnVar) {
            this.l.j.setTag(this.m.getTitle());
            ocd ocdVarH0 = ocd.d0(in1.c(in1.E(bitmap, 16.0f))).D0(mqh.d()).h0(oc0.b());
            final h hVar = this.l;
            final WatchFaceHomeCard watchFaceHomeCard = this.m;
            ocdVarH0.d(new a04() { // from class: com.oplus.aiunit.vision.eg9
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    HomeListAdapter.b.j(hVar, watchFaceHomeCard, (Drawable) obj);
                }
            });
        }
    }

    public class c extends RecyclerView.ViewHolder {
        public View i;
        public RecyclerView j;
        public GridLayoutManager k;

        public c(@NonNull View view) {
            super(view);
            this.i = view;
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.rv_content);
            this.j = recyclerView;
            recyclerView.setItemAnimator(null);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(HomeListAdapter.this.o, 4);
            this.k = gridLayoutManager;
            this.j.setLayoutManager(gridLayoutManager);
        }

        public final /* synthetic */ void H(String str, int i, String str2) {
            if (HomeListAdapter.this.s != null) {
                HomeListAdapter.this.s.C1(i, str2);
            }
        }

        public void I(List<WatchFaceHomeCard.MenuItem> list) {
            int size = list.size();
            HomeOperationAdapter homeOperationAdapter = new HomeOperationAdapter(HomeListAdapter.this.o, list);
            this.j.setAdapter(homeOperationAdapter);
            if (this.k.getSpanCount() != size) {
                this.k.setSpanCount(size);
            }
            homeOperationAdapter.setOnClickListener(new HomeOperationAdapter.a() { // from class: com.oplus.aiunit.vision.fg9
                @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.HomeOperationAdapter.a
                public final void a(String str, int i, String str2) {
                    this.a.H(str, i, str2);
                }
            });
        }
    }

    public class d extends RecyclerView.ViewHolder {
        public TextView i;

        public d(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
        }
    }

    public class e extends RecyclerView.ViewHolder {
        public RecyclerView i;

        public class a extends RecyclerView.ItemDecoration {
            public final /* synthetic */ List a;
            public final /* synthetic */ int b;

            public a(List list, int i) {
                this.a = list;
                this.b = i;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(@NonNull Rect rect, int i, @NonNull RecyclerView recyclerView) {
                super.getItemOffsets(rect, i, recyclerView);
                if (i != this.a.size() - 1) {
                    rect.right = this.b;
                }
            }
        }

        public e(@NonNull View view) {
            super(view);
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.vp_banner_pic);
            this.i = recyclerView;
            recyclerView.setItemAnimator(null);
            this.i.setLayoutManager(new LinearLayoutManager(HomeListAdapter.this.o, 0, false));
        }

        public final /* synthetic */ void I(WatchFaceHomeCard.Banner banner) {
            if (HomeListAdapter.this.s != null) {
                HomeListAdapter.this.s.C1(banner.getActionType(), banner.getActionParam());
            }
        }

        public void J(List<WatchFaceHomeCard.Banner> list) {
            BannerPagerFoldAdapter bannerPagerFoldAdapter = new BannerPagerFoldAdapter(HomeListAdapter.this.o, list);
            bannerPagerFoldAdapter.setOnClickListener(new BannerPagerFoldAdapter.a() { // from class: com.oplus.aiunit.vision.gg9
                @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.BannerPagerFoldAdapter.a
                public final void a(WatchFaceHomeCard.Banner banner) {
                    this.a.I(banner);
                }
            });
            this.i.setAdapter(bannerPagerFoldAdapter);
            if (this.i.getItemDecorationCount() == 0) {
                this.i.addItemDecoration(new a(list, DensityUtil.dp2px(HomeListAdapter.this.o, 20.0f)));
            }
        }
    }

    public class f extends RecyclerView.ViewHolder {
        public ViewPager i;
        public COUIPageIndicator j;

        public f(@NonNull View view) {
            super(view);
            this.i = (ViewPager) view.findViewById(R$id.vp_banner_pic);
            this.j = (COUIPageIndicator) view.findViewById(R$id.vp_banner_indicator);
        }
    }

    public class g extends RecyclerView.ViewHolder {
        public View i;
        public TextView j;
        public ImageView k;
        public RecyclerView l;
        public GridLayoutManager m;

        public g(@NonNull View view) {
            super(view);
            this.i = view;
            this.j = (TextView) view.findViewById(R$id.tv_title);
            ImageView imageView = (ImageView) view.findViewById(R$id.img_arrow);
            this.k = imageView;
            imageView.setVisibility(8);
            this.l = (RecyclerView) view.findViewById(R$id.rv_content);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(HomeListAdapter.this.o, 2);
            this.m = gridLayoutManager;
            this.l.setLayoutManager(gridLayoutManager);
            this.l.setItemAnimator(null);
            int iDp2px = DensityUtil.dp2px(HomeListAdapter.this.o, 16.0f);
            HomeListAdapter.this.m0(this.l, iDp2px, iDp2px);
            GirdItemDecoration girdItemDecoration = new GirdItemDecoration(HomeListAdapter.this.o, 8.0f, 10.0f, -8.0f);
            girdItemDecoration.c(false);
            this.l.addItemDecoration(girdItemDecoration);
        }

        public final /* synthetic */ void I(int i, String str) {
            if (HomeListAdapter.this.s != null) {
                HomeListAdapter.this.s.C1(i, str);
            }
        }

        public final /* synthetic */ void J(HomeCategoryAdapter homeCategoryAdapter, NearUIConfig.Status status) {
            if (status == NearUIConfig.Status.FOLD) {
                this.m.setSpanCount(2);
            } else {
                this.m.setSpanCount(4);
            }
            homeCategoryAdapter.notifyDataSetChanged();
        }

        public void K(List<WatchFaceHomeCard.CategoryItem> list) {
            final HomeCategoryAdapter homeCategoryAdapter = new HomeCategoryAdapter(HomeListAdapter.this.o, list);
            this.l.setAdapter(homeCategoryAdapter);
            homeCategoryAdapter.setOnClickListener(new HomeCategoryAdapter.b() { // from class: com.oplus.aiunit.vision.hg9
                @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.HomeCategoryAdapter.b
                public final void a(int i, String str) {
                    this.a.I(i, str);
                }
            });
            com.heytap.health.base.resposiveui.config.a.m((AppCompatActivity) HomeListAdapter.this.o).p().observe((AppCompatActivity) HomeListAdapter.this.o, new Observer() { // from class: com.oplus.aiunit.vision.ig9
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.i.J(homeCategoryAdapter, (NearUIConfig.Status) obj);
                }
            });
        }
    }

    public class h extends RecyclerView.ViewHolder {
        public TextView i;
        public View j;
        public WfPreviewImageView k;
        public TextView l;
        public TextView m;

        public h(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = view.findViewById(R$id.cl_root);
            this.k = (WfPreviewImageView) view.findViewById(R$id.fv_preview);
            this.l = (TextView) view.findViewById(R$id.tv_wf_name);
            this.m = (TextView) view.findViewById(R$id.tv_wf_desc);
            this.k.setDeviceInfo(HomeListAdapter.this.p);
        }
    }

    public class i extends RecyclerView.ViewHolder {
        public View i;
        public View j;
        public TextView k;
        public ImageView l;
        public RecyclerView m;

        public i(@NonNull View view) {
            super(view);
            this.i = view;
            this.j = view.findViewById(R$id.cl_title_bar);
            this.k = (TextView) view.findViewById(R$id.tv_title);
            this.l = (ImageView) view.findViewById(R$id.img_arrow);
            this.m = (RecyclerView) view.findViewById(R$id.rv_content);
        }
    }

    public class j extends RecyclerView.ViewHolder {
        public COUIButton i;

        public j(@NonNull View view) {
            super(view);
            this.i = (COUIButton) view.findViewById(R$id.nb_more);
            view.setVisibility(c8e.a.a(HomeListAdapter.this.p.getDeviceMac()) ? 8 : 0);
            this.i.setText(HomeListAdapter.this.r ? R$string.watch_face_google_play_enter : R$string.watch_face_more_wf);
        }
    }

    public class k extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;

        public k(@NonNull View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_sub_title);
        }
    }

    public class l extends RecyclerView.ViewHolder {
        public View i;
        public View j;
        public TextView k;
        public ImageView l;
        public RecyclerView m;
        public GridLayoutManager n;
        public GirdItemDecoration o;

        public l(@NonNull View view) {
            super(view);
            this.i = view;
            this.j = view.findViewById(R$id.cl_title_bar);
            this.k = (TextView) view.findViewById(R$id.tv_title);
            this.l = (ImageView) view.findViewById(R$id.img_arrow);
            this.m = (RecyclerView) view.findViewById(R$id.rv_content);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(HomeListAdapter.this.o, 3);
            this.n = gridLayoutManager;
            this.m.setLayoutManager(gridLayoutManager);
            this.m.setItemAnimator(null);
            float fB = vd8.b(HomeListAdapter.this.o, 16, 3, 4);
            GirdItemDecoration girdItemDecoration = new GirdItemDecoration(HomeListAdapter.this.o, fB, 14.0f, -fB);
            this.o = girdItemDecoration;
            girdItemDecoration.c(false);
            this.o.b(new GirdItemDecoration.b() { // from class: com.oplus.aiunit.vision.jg9
                @Override // com.heytap.health.watch.watchface.business.main.util.GirdItemDecoration.b
                public final void a(Rect rect, int i, int i2) {
                    HomeListAdapter.l.H(rect, i, i2);
                }
            });
            this.m.addItemDecoration(this.o);
            int iDp2px = DensityUtil.dp2px(HomeListAdapter.this.o, 16.0f);
            HomeListAdapter.this.m0(this.m, iDp2px, iDp2px);
        }

        public static /* synthetic */ void H(Rect rect, int i, int i2) {
            if (i / i2 == 1) {
                rect.bottom = 0;
            }
        }

        public final /* synthetic */ void I(WatchFaceHomeCard.Item item) {
            if (HomeListAdapter.this.s != null) {
                HomeListAdapter.this.s.C3(item);
            }
        }

        public void J(List<WatchFaceHomeCard.Item> list) {
            HomeGirdAdapter homeGirdAdapter = new HomeGirdAdapter(HomeListAdapter.this.o, HomeListAdapter.this.p, list, true);
            this.m.setAdapter(homeGirdAdapter);
            homeGirdAdapter.setOnItemClickListener(new HomeGirdAdapter.a() { // from class: com.oplus.aiunit.vision.kg9
                @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.HomeGirdAdapter.a
                public final void a(WatchFaceHomeCard.Item item) {
                    this.a.I(item);
                }
            });
            vd8.a((AppCompatActivity) HomeListAdapter.this.o, this.n, this.o, homeGirdAdapter, 4);
        }
    }

    public interface m {
        void C1(int i, String str);

        void C3(WatchFaceHomeCard.Item item);

        void E2();

        void R0(int i, String str);
    }

    public HomeListAdapter(Context context, @NonNull DiffUtil.ItemCallback<WatchFaceHomeCard> itemCallback) {
        super(itemCallback);
        this.o = context;
        this.t = new r21();
        this.r = tkp.a(lo4.managerApi.getCurrentConnectId()).l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(WfPreviewImageView wfPreviewImageView, Proto.DeviceInfo deviceInfo) {
        if (deviceInfo != null) {
            wfPreviewImageView.setDeviceInfo(this.p);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(View view, int i2, int i3) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i2;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i3;
        view.setLayoutParams(layoutParams);
    }

    public final WatchFaceHomeCard N(int i2) {
        return getCurrentList().get(i2);
    }

    public final int O(WatchFaceHomeCard watchFaceHomeCard) {
        int code = watchFaceHomeCard.getCode();
        if (code == 10001) {
            return 4;
        }
        if (code == 10002) {
            return 8;
        }
        if (code == 99999) {
            return 3;
        }
        switch (code) {
        }
        return 0;
    }

    public boolean P(int i2) {
        return getItemViewType(i2) == 8;
    }

    public final /* synthetic */ void Q(WatchFaceHomeCard.Item item, View view) {
        m mVar = this.s;
        if (mVar != null) {
            mVar.C3(item);
        }
    }

    public final /* synthetic */ void R(WatchFaceHomeCard.Banner banner) {
        m mVar = this.s;
        if (mVar != null) {
            mVar.C1(banner.getActionType(), banner.getActionParam());
        }
    }

    public final /* synthetic */ void S(WatchFaceHomeCard watchFaceHomeCard, int i2, View view) {
        String actionParam = watchFaceHomeCard.getActionParam();
        int creationWfType = watchFaceHomeCard.getCreationWfType();
        m mVar = this.s;
        if (mVar != null) {
            mVar.R0(creationWfType, actionParam);
            u1o.d(3, watchFaceHomeCard.getTitle(), i2 + 1, -1);
        }
    }

    public final /* synthetic */ void T(View view) {
        m mVar = this.s;
        if (mVar != null) {
            mVar.E2();
        }
    }

    public final /* synthetic */ void U(long j2, WatchFaceHomeCard.Item item) {
        m mVar = this.s;
        if (mVar != null) {
            mVar.C3(item);
        }
    }

    public final /* synthetic */ void V(WatchFaceHomeCard watchFaceHomeCard, View view) {
        if (this.s != null) {
            this.s.C1(watchFaceHomeCard.getActionType(), watchFaceHomeCard.getActionParam());
        }
    }

    public final /* synthetic */ void W(WatchFaceHomeCard watchFaceHomeCard, View view) {
        if (this.s != null) {
            this.s.C1(watchFaceHomeCard.getActionType(), watchFaceHomeCard.getActionParam());
        }
    }

    public final void X(@NonNull c cVar, int i2) {
        if ("action_tag".equals((String) cVar.j.getTag())) {
            return;
        }
        cVar.I(N(i2).getMenuList());
        cVar.j.setTag("action_tag");
    }

    public final void Y(HomeAllHolder homeAllHolder, int i2) {
        final WatchFaceHomeCard.Item item = N(i2).getItems().get(0);
        if (item != null) {
            homeAllHolder.m.setText(item.getAppName());
            homeAllHolder.n.setText(R$string.watch_face_pay_free);
            homeAllHolder.n.setTextColor(this.o.getColor(R$color.watch_face_item_free_color));
            l4a.x(homeAllHolder.j, item.getThumbnailPic(), R$drawable.watch_face_default_bg, this.p);
            homeAllHolder.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zf9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.Q(item, view);
                }
            });
        }
        l0(homeAllHolder.i, DensityUtil.dp2px(this.o, 14.0f));
    }

    public final void Z(d dVar, int i2) {
        hnp.a("HomeListAdapter", "onBindAllHolder position " + i2 + " holder " + dVar);
        String title = N(i2).getTitle();
        if (TextUtils.isEmpty(title)) {
            return;
        }
        dVar.i.setText(title);
    }

    public final void a0(e eVar, int i2) {
        List<WatchFaceHomeCard.Banner> banners = N(i2).getBanners();
        if (banners == null) {
            hnp.a("HomeListAdapter", "[onBindBannerHolder] banners==null.");
            return;
        }
        if (banners.size() == 0) {
            hnp.a("HomeListAdapter", "[onBindBannerHolder] size == 0.");
            return;
        }
        Pair<Integer, Integer> pairT = BannerPagerFoldAdapter.t(this.o, banners.get(0));
        if (pairT != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) eVar.i.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams).height = ((Integer) pairT.second).intValue();
            eVar.i.setLayoutParams(layoutParams);
        }
        eVar.J(banners);
    }

    public final void b0(@NonNull f fVar, int i2) throws Resources.NotFoundException {
        if ("banner_tag".equals((String) fVar.i.getTag())) {
            return;
        }
        List<WatchFaceHomeCard.Banner> banners = N(i2).getBanners();
        if (banners == null) {
            hnp.a("HomeListAdapter", "[onBindBannerHolder] banners==null.");
            return;
        }
        int size = banners.size();
        if (size == 0) {
            hnp.a("HomeListAdapter", "[onBindBannerHolder] size == 0.");
            return;
        }
        fVar.j.setDotsCount(size);
        boolean z = size > 1;
        if (!z) {
            fVar.j.setVisibility(8);
        }
        WatchFaceHomeCard.Banner.Image image = banners.get(0).getImage();
        if (image != null) {
            int screenWidth = ((DensityUtil.getScreenWidth(this.o) - (DensityUtil.dp2px(this.o, 20.0f) * 2)) * image.getHeight()) / image.getWidth();
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) fVar.i.getLayoutParams();
            layoutParams.height = screenWidth;
            fVar.i.setLayoutParams(layoutParams);
        }
        BannerPagerAdapter bannerPagerAdapter = new BannerPagerAdapter(this.o, banners);
        bannerPagerAdapter.setOnClickListener(new BannerPagerAdapter.a() { // from class: com.oplus.aiunit.vision.dg9
            @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.BannerPagerAdapter.a
            public final void a(WatchFaceHomeCard.Banner banner) {
                this.a.R(banner);
            }
        });
        fVar.i.setAdapter(bannerPagerAdapter);
        fVar.i.addOnPageChangeListener(new a(size, fVar));
        fVar.i.setTag("banner_tag");
        fVar.i.setCurrentItem(z ? (size - (LockFreeTaskQueueCore.MAX_CAPACITY_MASK % size)) + LockFreeTaskQueueCore.MAX_CAPACITY_MASK : 0);
        this.t.e(fVar.i, size);
    }

    public final void c0(g gVar, int i2) {
        hnp.a("HomeListAdapter", "onBindCategoryHolder position " + i2 + " holder " + gVar);
        if ("category_tag".equals((String) gVar.l.getTag())) {
            return;
        }
        WatchFaceHomeCard watchFaceHomeCardN = N(i2);
        gVar.j.setText(watchFaceHomeCardN.getTitle());
        gVar.K(watchFaceHomeCardN.getTags());
        gVar.l.setTag("category_tag");
    }

    public final void d0(@NonNull h hVar, final int i2) {
        final WatchFaceHomeCard watchFaceHomeCardN = N(i2);
        hnp.a("HomeListAdapter", "[onBindCreationWfHolder] " + watchFaceHomeCardN);
        hVar.i.setText(watchFaceHomeCardN.getTitle());
        hVar.l.setText(watchFaceHomeCardN.getSubTitle());
        hVar.m.setText(watchFaceHomeCardN.getDesc());
        if8.f(this.o, watchFaceHomeCardN.getBackPicture(), R$drawable.watch_face_home_creation_default, new b(hVar, watchFaceHomeCardN));
        l4a.x(hVar.k, watchFaceHomeCardN.getThumbnailPic(), R$drawable.watch_face_default_bg, this.p);
        hVar.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.xf9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.S(watchFaceHomeCardN, i2, view);
            }
        });
        if (this.q) {
            i0(hVar.itemView);
        }
    }

    public final void e0(@NonNull j jVar) {
        jVar.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ag9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.T(view);
            }
        });
    }

    public final void f0(@NonNull k kVar, int i2) {
        WatchFaceHomeCard watchFaceHomeCardN = N(i2);
        kVar.i.setText(watchFaceHomeCardN.getTitle());
        kVar.j.setText(watchFaceHomeCardN.getSubTitle());
    }

    public final void g0(@NonNull i iVar, int i2) {
        final WatchFaceHomeCard watchFaceHomeCardN = N(i2);
        String str = (String) iVar.m.getTag();
        String str2 = "online_" + watchFaceHomeCardN.getTitle();
        if (str2.equals(str)) {
            return;
        }
        iVar.k.setText(watchFaceHomeCardN.getTitle());
        iVar.m.setItemAnimator(null);
        WatchFaceHomeOnlineAdapter watchFaceHomeOnlineAdapter = new WatchFaceHomeOnlineAdapter(this.o, watchFaceHomeCardN.getItems());
        iVar.m.setAdapter(watchFaceHomeOnlineAdapter);
        watchFaceHomeOnlineAdapter.setOnClickListener(new WatchFaceHomeOnlineAdapter.b() { // from class: com.oplus.aiunit.vision.bg9
            @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page.WatchFaceHomeOnlineAdapter.b
            public final void a(long j2, WatchFaceHomeCard.Item item) {
                this.a.U(j2, item);
            }
        });
        iVar.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.cg9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.V(watchFaceHomeCardN, view);
            }
        });
        iVar.m.setTag(str2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        return O(N(i2));
    }

    public final void h0(l lVar, int i2) {
        if ("rank_tag".equals((String) lVar.m.getTag())) {
            return;
        }
        final WatchFaceHomeCard watchFaceHomeCardN = N(i2);
        lVar.k.setText(watchFaceHomeCardN.getTitle());
        lVar.J(watchFaceHomeCardN.getItems());
        lVar.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.yf9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.W(watchFaceHomeCardN, view);
            }
        });
        lVar.m.setTag("rank_tag");
    }

    public final void i0(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = DensityUtil.getScreenWidth(this.o) / 2;
        view.setLayoutParams(layoutParams);
    }

    public void j0(Proto.DeviceInfo deviceInfo) {
        this.p = deviceInfo;
    }

    public void k0(boolean z) {
        this.q = z;
    }

    public final void l0(View view, int i2) {
        GridLayoutManager.LayoutParams layoutParams = (GridLayoutManager.LayoutParams) view.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i2;
        view.setLayoutParams(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i2) throws Resources.NotFoundException {
        if (viewHolder instanceof k) {
            f0((k) viewHolder, i2);
            return;
        }
        if (viewHolder instanceof i) {
            g0((i) viewHolder, i2);
            return;
        }
        if (viewHolder instanceof h) {
            d0((h) viewHolder, i2);
            return;
        }
        if (viewHolder instanceof f) {
            b0((f) viewHolder, i2);
            return;
        }
        if (viewHolder instanceof e) {
            a0((e) viewHolder, i2);
            return;
        }
        if (viewHolder instanceof c) {
            X((c) viewHolder, i2);
            return;
        }
        if (viewHolder instanceof l) {
            h0((l) viewHolder, i2);
            return;
        }
        if (viewHolder instanceof g) {
            c0((g) viewHolder, i2);
            return;
        }
        if (viewHolder instanceof HomeAllHolder) {
            Y((HomeAllHolder) viewHolder, i2);
        } else if (viewHolder instanceof d) {
            Z((d) viewHolder, i2);
        } else if (viewHolder instanceof j) {
            e0((j) viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
        return i2 == 0 ? new k(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_home_header, viewGroup, false)) : i2 == 1 ? new i(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_home_content_online_wf, viewGroup, false)) : i2 == 2 ? new h(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_home_content_creation_wf, viewGroup, false)) : i2 == 4 ? this.q ? new e(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_home_banner_fs_adapt, viewGroup, false)) : new f(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_home_banner, viewGroup, false)) : i2 == 5 ? new c(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_home_action, viewGroup, false)) : i2 == 6 ? new l(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_home_content_online_wf, viewGroup, false)) : i2 == 7 ? new g(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_home_content_online_wf, viewGroup, false)) : i2 == 8 ? new HomeAllHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_home_item_rank, viewGroup, false)) : i2 == 9 ? new d(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_home_all_title, viewGroup, false)) : i2 == 3 ? new j(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_home_foot, viewGroup, false)) : new d(new View(this.o));
    }

    public void setOnItemClickListener(m mVar) {
        this.s = mVar;
    }
}
