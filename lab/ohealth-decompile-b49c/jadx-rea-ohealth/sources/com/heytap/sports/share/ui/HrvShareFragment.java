package com.heytap.sports.share.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.R$color;
import com.heytap.health.base.R$drawable;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.share.ShareType;
import com.heytap.health.base.share.SportShareDataBean;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.share.ui.HrvShareFragment;
import com.oplus.aiunit.vision.d68;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.heh;
import com.oplus.aiunit.vision.j6h;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.neh;
import com.oplus.aiunit.vision.ojo;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.tei;
import com.oplus.aiunit.vision.v9i;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.w31;
import com.oplus.aiunit.vision.x9i;
import com.oplus.aiunit.vision.xyg;
import com.oplus.aiunit.vision.zci;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 62\u00020\u00012\u00020\u0002:\u00017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u001d\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010*\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010%R\u0016\u0010-\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/heytap/sports/share/ui/HrvShareFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/oplus/aiunit/vision/w31;", "<init>", "()V", "", "t0", "Landroid/graphics/Bitmap;", "bitmap", "Lcom/oplus/aiunit/vision/v9i$a;", "r0", "(Landroid/graphics/Bitmap;)Lcom/oplus/aiunit/vision/v9i$a;", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "sportMode", "Lcom/heytap/health/base/share/ShareType;", "shareType", "p0", "(ILcom/heytap/health/base/share/ShareType;)V", "o0", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "Landroid/widget/ImageView;", "n", "Landroid/widget/ImageView;", "ivHeaderBg", "o", "ivCardList", TtmlNode.TAG_P, "ivAvatar", "Landroid/widget/TextView;", "q", "Landroid/widget/TextView;", "tvName", "r", "tvTitle", CmcdData.STREAMING_FORMAT_SS, "tvDate", "t", "Landroid/view/View;", "shareContent", "Lcom/heytap/health/base/share/SportShareDataBean;", "u", "Lcom/heytap/health/base/share/SportShareDataBean;", "dataBean", "Lcom/oplus/aiunit/vision/d68;", "v", "Lcom/oplus/aiunit/vision/d68;", "mShareFragmentCallBack", "w", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class HrvShareFragment extends BaseFragment implements w31 {
    public static final int x = 8;

    /* renamed from: n, reason: from kotlin metadata */
    public ImageView ivHeaderBg;

    /* renamed from: o, reason: from kotlin metadata */
    public ImageView ivCardList;

    /* renamed from: p, reason: from kotlin metadata */
    public ImageView ivAvatar;

    /* renamed from: q, reason: from kotlin metadata */
    public TextView tvName;

    /* renamed from: r, reason: from kotlin metadata */
    public TextView tvTitle;

    /* renamed from: s, reason: from kotlin metadata */
    public TextView tvDate;

    /* renamed from: t, reason: from kotlin metadata */
    public View shareContent;

    /* renamed from: u, reason: from kotlin metadata */
    public SportShareDataBean dataBean;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public d68 mShareFragmentCallBack;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/sports/share/ui/HrvShareFragment$b", "Lcom/oplus/aiunit/vision/neh;", "", "data", "", "s0", "(Ljava/lang/Object;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends neh<Object> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.neh
        public void s0(Object data) {
            if (data != null) {
                Bitmap bitmap = (Bitmap) data;
                f2b.c("HrvShareFragment", "receive long image bitmap, size = " + bitmap.getByteCount());
                ImageView imageView = HrvShareFragment.this.ivCardList;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivCardList");
                    imageView = null;
                }
                imageView.setImageBitmap(bitmap);
            }
            t0("VIEW_SHOT_MGS_CHART_LIST");
            dispose();
        }
    }

    public static final void q0(HrvShareFragment hrvShareFragment, ShareType shareType, int i, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        f2b.c("HrvShareFragment", "create bitmap for share successful, inner do share");
        zci.d().h((BaseActivity) hrvShareFragment.getActivity(), shareType, oth.f(hrvShareFragment.r0(hrvShareFragment.o0(bitmap))), new x9i(tei.a(i)));
    }

    private final v9i.a r0(Bitmap bitmap) {
        v9i.a aVarT = new v9i.a(bitmap).s(w0h.e(R$color.lib_base_common_background_color)).t(false);
        ImageView imageView = this.ivHeaderBg;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivHeaderBg");
            imageView = null;
        }
        v9i.a aVarP = aVarT.p(imageView);
        Intrinsics.checkNotNullExpressionValue(aVarP, "addDrawBgBitmap(...)");
        return aVarP;
    }

    public static final void s0(HrvShareFragment hrvShareFragment, View v, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(v, "v");
        d68 d68Var = hrvShareFragment.mShareFragmentCallBack;
        if (d68Var != null) {
            d68Var.m2(i2);
        }
    }

    private final void t0() {
        SportShareDataBean sportShareDataBean = this.dataBean;
        SportShareDataBean sportShareDataBean2 = null;
        if (sportShareDataBean == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBean");
            sportShareDataBean = null;
        }
        if (!TextUtils.isEmpty(sportShareDataBean.getAvatar())) {
            xyg xygVar = new xyg();
            int i = R$drawable.lib_base_avatar_def;
            xyg xygVarJ = xygVar.d0(i).j(i);
            Intrinsics.checkNotNullExpressionValue(xygVarJ, "error(...)");
            xyg xygVar2 = xygVarJ;
            Context context = getContext();
            SportShareDataBean sportShareDataBean3 = this.dataBean;
            if (sportShareDataBean3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataBean");
                sportShareDataBean3 = null;
            }
            String avatar = sportShareDataBean3.getAvatar();
            ImageView imageView = this.ivAvatar;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
                imageView = null;
            }
            m3a.g(context, avatar, imageView, xygVar2);
        }
        TextView textView = this.tvName;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvName");
            textView = null;
        }
        SportShareDataBean sportShareDataBean4 = this.dataBean;
        if (sportShareDataBean4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBean");
            sportShareDataBean4 = null;
        }
        textView.setText(sportShareDataBean4.getUserName());
        TextView textView2 = this.tvTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            textView2 = null;
        }
        SportShareDataBean sportShareDataBean5 = this.dataBean;
        if (sportShareDataBean5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBean");
            sportShareDataBean5 = null;
        }
        textView2.setText(sportShareDataBean5.getSubInfoLeft());
        TextView textView3 = this.tvDate;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDate");
            textView3 = null;
        }
        SportShareDataBean sportShareDataBean6 = this.dataBean;
        if (sportShareDataBean6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataBean");
        } else {
            sportShareDataBean2 = sportShareDataBean6;
        }
        textView3.setText(sportShareDataBean2.getSubInfoRight());
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.sports_fragment_share_hrv;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        SportShareDataBean sportShareDataBean;
        Intent intent;
        if (getActivity() == null) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (sportShareDataBean = (SportShareDataBean) intent.getParcelableExtra("sportShareDataKey")) == null) {
            sportShareDataBean = new SportShareDataBean();
        }
        this.dataBean = sportShareDataBean;
        if (heh.b().c("VIEW_SHOT_MGS_CHART_LIST")) {
            heh.b().e("VIEW_SHOT_MGS_CHART_LIST", new b());
        }
        t0();
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewG0 = g0(R$id.iv_share_hrv_bg);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        this.ivHeaderBg = (ImageView) viewG0;
        View viewG02 = g0(R$id.iv_sports_share_long_image_card_list_container);
        Intrinsics.checkNotNullExpressionValue(viewG02, "findViewById(...)");
        this.ivCardList = (ImageView) viewG02;
        View viewG03 = g0(R$id.iv_share_hrv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewG03, "findViewById(...)");
        this.ivAvatar = (ImageView) viewG03;
        View viewG04 = g0(R$id.tv_share_hrv_name);
        Intrinsics.checkNotNullExpressionValue(viewG04, "findViewById(...)");
        this.tvName = (TextView) viewG04;
        View viewG05 = g0(R$id.tv_share_hrv_title);
        Intrinsics.checkNotNullExpressionValue(viewG05, "findViewById(...)");
        this.tvTitle = (TextView) viewG05;
        View viewG06 = g0(R$id.tv_share_hrv_date);
        Intrinsics.checkNotNullExpressionValue(viewG06, "findViewById(...)");
        this.tvDate = (TextView) viewG06;
        View viewG07 = g0(R$id.cl_sports_share);
        Intrinsics.checkNotNullExpressionValue(viewG07, "findViewById(...)");
        this.shareContent = viewG07;
        KeyEventDispatcher.Component componentRequireActivity = requireActivity();
        this.mShareFragmentCallBack = componentRequireActivity instanceof d68 ? (d68) componentRequireActivity : null;
        ((ScrollView) g0(R$id.scroll_parent)).setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.hk9
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view2, int i, int i2, int i3, int i4) {
                HrvShareFragment.s0(this.a, view2, i, i2, i3, i4);
            }
        });
    }

    public final Bitmap o0(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight() - oth.a(getContext(), 88.0f));
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    public final void p0(final int sportMode, @NotNull final ShareType shareType) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        f2b.c("HrvShareFragment", "do share");
        View view = this.shareContent;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareContent");
            view = null;
        }
        new ojo.c(view).e(new j6h(oth.a(this.i, 0.0f), oth.a(this.i, 0.0f))).h(new ojo.d() { // from class: com.oplus.aiunit.vision.ik9
            @Override // com.oplus.aiunit.vision.ojo.d
            public final void a(Bitmap bitmap) {
                HrvShareFragment.q0(this.a, shareType, sportMode, bitmap);
            }
        }).f().e();
    }
}
