package com.heytap.sports.share.ui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.heytap.health.account.AccountUserInfo;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.resource.ResourceBean;
import com.heytap.health.base.share.ShareType;
import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.health.base.view.SquareImageView;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$style;
import com.heytap.sports.share.viewModel.SportShareViewModel;
import com.heytap.sports.stepView.card.bean.StepCardQrInfoBean;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fgl;
import com.oplus.aiunit.vision.fuf;
import com.oplus.aiunit.vision.j6h;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.ojo;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.tei;
import com.oplus.aiunit.vision.v9i;
import com.oplus.aiunit.vision.x9i;
import com.oplus.aiunit.vision.xyg;
import com.oplus.aiunit.vision.zci;

/* loaded from: classes7.dex */
public abstract class SportShareBaseFragment extends BaseFragment {
    public SportShareDataBean A;
    public COUIRoundImageView B;
    public TextView C;
    public TextView D;
    public TextView E;
    public TextView F;
    public TextView G;
    public TextView H;
    public TextView I;
    public SportShareViewModel n;
    public final MutableLiveData<ResourceBean> o = new MutableLiveData<>();
    public CardView p;
    public SquareImageView q;
    public SquareImageView r;
    public TextView s;
    public TextView t;
    public TextView u;
    public TextView v;
    public ViewGroup w;
    public TextView x;
    public int y;
    public Bitmap z;

    public class a implements Observer<StepCardQrInfoBean> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(StepCardQrInfoBean stepCardQrInfoBean) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean y0(View view) {
        f2b.o("SportShareBaseFragment", "long click view!");
        p0(r0().getSportMode());
        return true;
    }

    public final void A0() {
        this.D.setText(this.A.getCardTitle());
        this.n.o().observe(this, new a());
        Drawable drawable = getActivity().getDrawable(R$mipmap.ic_common_share);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.D.setCompoundDrawables(drawable, null, null, null);
        }
    }

    public boolean B0() {
        return true;
    }

    public void D0(Bitmap bitmap) {
        this.z = bitmap;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.sports_fragment_share_base;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        SportShareDataBean sportShareDataBean;
        this.C = (TextView) g0(R$id.tv_sports_share_base_card_record_list_name);
        this.F = (TextView) g0(R$id.tv_sports_share_base_card_info1);
        this.G = (TextView) g0(R$id.tv_sports_share_base_card_info2);
        this.H = (TextView) g0(R$id.tv_sports_share_base_card_info3);
        this.B = (COUIRoundImageView) g0(R$id.iv_sports_share_base_card_avatar);
        final FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (ml0.o(activity)) {
            this.p.setCardBackgroundColor(activity.getColor(R$color.lib_base_share_card_bg_night));
        }
        try {
            sportShareDataBean = (SportShareDataBean) activity.getIntent().getParcelableExtra("sportShareDataKey");
        } catch (Exception e) {
            f2b.c("SportShareBaseFragment", e.getMessage());
            sportShareDataBean = null;
        }
        if (sportShareDataBean == null) {
            f2b.g("SportShareBaseFragment", "SportShareDataBean is null");
            sportShareDataBean = new SportShareDataBean();
        }
        this.A = sportShareDataBean;
        bm.a().m().observe(this, new Observer() { // from class: com.oplus.aiunit.vision.bpk
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.i.x0(activity, (AccountUserInfo) obj);
            }
        });
        this.u.setText(DateUtils.formatDateTime(this.i, sportShareDataBean.getEndTime(), 21));
        if (TextUtils.isEmpty(sportShareDataBean.getRecordListName())) {
            Integer numE = fuf.e(r0().getSportMode());
            if (numE != null) {
                this.C.setText(jf8.a().getString(numE.intValue()));
            }
        } else {
            this.C.setText(sportShareDataBean.getRecordListName());
        }
        this.C.setVisibility(0);
        TextView textView = this.F;
        String subInfoLeft = sportShareDataBean.getSubInfoLeft();
        int i = R$style.sports_share_info_style;
        fgl.d(textView, Consistents.KEY, subInfoLeft, 0, i);
        fgl.d(this.G, Consistents.KEY, sportShareDataBean.getSubInfoMiddle(), 0, i);
        fgl.d(this.H, Consistents.KEY, sportShareDataBean.getSubInfoRight(), 0, i);
        if (sportShareDataBean.isMainInfoHasUnit()) {
            fgl.d(this.s, Consistents.KEY, sportShareDataBean.getMainInfo(), R$style.sports_share_not_main_info_style, R$style.sports_share_main_info_style);
        } else {
            this.s.setTextSize(22.0f);
            this.s.setMaxEms(6);
            this.s.setMaxLines(2);
            this.s.setEllipsize(TextUtils.TruncateAt.END);
            this.s.setText(sportShareDataBean.getMainInfo());
        }
        this.y = sportShareDataBean.getImageResourceType();
        A0();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(View view) {
        t0();
        this.p = (CardView) g0(R$id.card_sports_share_base);
        this.q = (SquareImageView) g0(R$id.iv_sports_share_base_card_image);
        this.r = (SquareImageView) g0(R$id.iv_sports_share_base_card_image_layer);
        this.s = (TextView) g0(R$id.tv_sports_share_base_main_info);
        this.t = (TextView) g0(R$id.tv_sports_share_base_nickname);
        this.u = (TextView) g0(R$id.tv_sports_share_base_time);
        this.v = (TextView) g0(R$id.btn_sports_share_image_delete);
        this.w = (ViewGroup) g0(R$id.ll_sports_share_base_card_info);
        this.x = (TextView) g0(R$id.tv_skit_ad);
        this.D = (TextView) g0(R$id.tv_sports_share_base_card_title);
        this.E = (TextView) g0(R$id.tv_sports_share_base_card_source);
        this.I = (TextView) g0(R$id.tv_icon);
        ConstraintLayout constraintLayout = (ConstraintLayout) g0(R$id.card_container_sports_share_base);
        int iA = oth.a(getContext(), 16.0f);
        constraintLayout.setPadding(iA, oth.a(getContext(), 12.0f), iA, 0);
        if (B0()) {
            constraintLayout.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.dpk
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return this.i.y0(view2);
                }
            });
        }
    }

    public void p0(final int i) {
        f2b.c("SportShareBaseFragment", "do share");
        if (ml0.o(this.i)) {
            this.p.setCardBackgroundColor(this.i.getColor(R$color.lib_base_share_card_bg_night));
        } else {
            this.p.setCardBackgroundColor(this.i.getColor(R$color.lib_base_common_background_color));
        }
        new ojo.c(this.p).e(new j6h(oth.a(this.i, 0.0f), oth.a(this.i, 0.0f))).h(new ojo.d() { // from class: com.oplus.aiunit.vision.epk
            @Override // com.oplus.aiunit.vision.ojo.d
            public final void a(Bitmap bitmap) {
                this.a.u0(i, bitmap);
            }
        }).f().e();
    }

    public void q0(final int i, final ShareType shareType) {
        f2b.c("SportShareBaseFragment", "do share");
        new ojo.c(this.p).e(new j6h(oth.a(this.i, 0.0f), oth.a(this.i, 0.0f))).h(new ojo.d() { // from class: com.oplus.aiunit.vision.cpk
            @Override // com.oplus.aiunit.vision.ojo.d
            public final void a(Bitmap bitmap) {
                this.a.w0(shareType, i, bitmap);
            }
        }).f().e();
    }

    public SportShareDataBean r0() {
        return this.A;
    }

    public v9i.a s0(Bitmap bitmap) {
        return new v9i.a(bitmap).s(this.p.getCardBackgroundColor().getDefaultColor()).t(false).p(this.q).p(this.r).u(ImageView.ScaleType.CENTER_CROP).r(oth.a(this.i, 312.0f), oth.a(this.i, 312.0f));
    }

    public void t0() {
        this.n = (SportShareViewModel) ViewModelProviders.of(requireActivity()).get(SportShareViewModel.class);
    }

    public final /* synthetic */ void u0(int i, Bitmap bitmap) {
        f2b.c("SportShareBaseFragment", "create bitmap for share successful, inner do share");
        zci.d().e((BaseActivity) getActivity(), oth.f(s0(bitmap)), new x9i(tei.a(i)));
        this.p.setCardBackgroundColor(this.i.getColor(R$color.lib_base_common_background_color));
    }

    public final /* synthetic */ void w0(ShareType shareType, int i, Bitmap bitmap) {
        f2b.c("SportShareBaseFragment", "create bitmap for share successful, inner do share");
        zci.d().h((BaseActivity) getActivity(), shareType, oth.f(s0(bitmap)), new x9i(tei.a(i)));
    }

    public final /* synthetic */ void x0(Activity activity, AccountUserInfo accountUserInfo) {
        this.t.setText(accountUserInfo.userName);
        xyg xygVar = new xyg();
        int i = R$drawable.lib_base_avatar_def;
        m3a.g(activity, accountUserInfo.avatarUrl, this.B, xygVar.d0(i).j(i).o0(true));
    }
}
