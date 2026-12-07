package com.heytap.sports.share.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.heytap.health.sport.R$string;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sporthealth.blib.weiget.share.SportDataSelectView;
import com.heytap.sporthealth.blib.weiget.share.vb.DataType;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$style;
import com.heytap.sports.record.details.widget.SpeedTipsColorView;
import com.heytap.sports.share.ui.SportShareMapFragment;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.d68;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fgl;
import com.oplus.aiunit.vision.fuf;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.pkg;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xyg;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0003R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR$\u0010$\u001a\u0004\u0018\u00010\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R(\u00104\u001a\b\u0012\u0004\u0012\u00020\u00140-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\t8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, d2 = {"Lcom/heytap/sports/share/ui/SportShareMapFragment;", "Lcom/heytap/sports/share/ui/SportShareBaseFragment;", "<init>", "()V", "Landroid/app/Activity;", "activity", "", "onAttach", "(Landroid/app/Activity;)V", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "", "B0", "()Z", "S0", "X0", "P0", "Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;", "dataType", "T0", "(Lcom/heytap/sporthealth/blib/weiget/share/vb/DataType;)V", "U0", "V0", "W0", "Landroid/widget/TextView;", "L", "Landroid/widget/TextView;", "recordDevice", "M", "Q0", "()Landroid/widget/TextView;", "setBottomTextView", "(Landroid/widget/TextView;)V", "bottomTextView", "Lcom/heytap/sports/record/details/widget/SpeedTipsColorView;", "Q", "Lcom/heytap/sports/record/details/widget/SpeedTipsColorView;", "tipsColorView", "", "R", "Ljava/lang/String;", "TAG", "", ExifInterface.LONGITUDE_WEST, "Ljava/util/List;", "R0", "()Ljava/util/List;", "setDataTypeList", "(Ljava/util/List;)V", "dataTypeList", "X", "Landroid/view/View;", "userLayout", "Lcom/oplus/aiunit/vision/d68;", "Y", "Lcom/oplus/aiunit/vision/d68;", "callback", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportShareMapFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportShareMapFragment.kt\ncom/heytap/sports/share/ui/SportShareMapFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,378:1\n1#2:379\n*E\n"})
/* loaded from: classes7.dex */
public class SportShareMapFragment extends SportShareBaseFragment {

    /* renamed from: L, reason: from kotlin metadata */
    @Nullable
    public TextView recordDevice;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public TextView bottomTextView;

    /* renamed from: Q, reason: from kotlin metadata */
    @Nullable
    public SpeedTipsColorView tipsColorView;

    /* renamed from: R, reason: from kotlin metadata */
    @NotNull
    public String TAG = "SportShareMapFragment";

    /* renamed from: W, reason: from kotlin metadata */
    @NotNull
    public List<DataType> dataTypeList = new ArrayList();

    /* renamed from: X, reason: from kotlin metadata */
    @JvmField
    @Nullable
    public View userLayout;

    /* renamed from: Y, reason: from kotlin metadata */
    @Nullable
    public d68 callback;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/sports/share/ui/SportShareMapFragment$a", "Lcom/heytap/sporthealth/blib/weiget/share/SportDataSelectView$OnItemClickStatusListener;", "", "Landroid/view/View;", "view", "itemData", "", "itemStatus", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/View;Ljava/lang/Object;I)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements SportDataSelectView.OnItemClickStatusListener<Object> {
        public final /* synthetic */ SportDataSelectView b;

        public a(SportDataSelectView sportDataSelectView) {
            this.b = sportDataSelectView;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.heytap.sporthealth.blib.weiget.share.SportDataSelectView.OnItemClickStatusListener
        public void a(View view, Object itemData, int itemStatus) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (itemData == null || itemStatus == 0 || itemStatus == 2) {
                SportShareMapFragment.this.F.setBackground(null);
                SportShareMapFragment.this.G.setBackground(null);
                SportShareMapFragment.this.H.setBackground(null);
                TextView bottomTextView = SportShareMapFragment.this.getBottomTextView();
                Intrinsics.checkNotNull(bottomTextView);
                bottomTextView.setVisibility(0);
                d68 d68Var = SportShareMapFragment.this.callback;
                if (d68Var != null) {
                    d68Var.t7(true);
                }
            }
            if (TypeIntrinsics.isMutableList(itemData)) {
                Intrinsics.checkNotNull(itemData, "null cannot be cast to non-null type kotlin.collections.MutableList<com.heytap.sporthealth.blib.weiget.share.vb.DataType>");
                List listAsMutableList = TypeIntrinsics.asMutableList(itemData);
                int size = ((List) itemData).size();
                if (size == 0) {
                    SportShareMapFragment.this.F.setText("");
                    SportShareMapFragment.this.G.setText("");
                    SportShareMapFragment.this.H.setText("");
                } else if (size == 1) {
                    SportShareMapFragment.this.T0((DataType) listAsMutableList.get(0));
                    SportShareMapFragment.this.G.setText("");
                    SportShareMapFragment.this.H.setText("");
                } else if (size == 2) {
                    SportShareMapFragment.this.T0((DataType) listAsMutableList.get(0));
                    SportShareMapFragment.this.U0((DataType) listAsMutableList.get(1));
                    SportShareMapFragment.this.H.setText("");
                } else if (size == 3) {
                    SportShareMapFragment.this.T0((DataType) listAsMutableList.get(0));
                    SportShareMapFragment.this.U0((DataType) listAsMutableList.get(1));
                    SportShareMapFragment.this.V0((DataType) listAsMutableList.get(2));
                }
                if (itemStatus == 2) {
                    StringBuilder sb = new StringBuilder();
                    int size2 = SportShareMapFragment.this.R0().size();
                    for (int i = 0; i < size2; i++) {
                        String name = SportShareMapFragment.this.R0().get(i).getName();
                        DataType dataType = (DataType) listAsMutableList.get(0);
                        if (Intrinsics.areEqual(name, dataType != null ? dataType.getName() : null)) {
                            SportShareMapFragment.this.R0().set(i, listAsMutableList.get(0));
                            sb.append(SportShareMapFragment.this.R0().get(i).getName());
                        } else {
                            String name2 = SportShareMapFragment.this.R0().get(i).getName();
                            DataType dataType2 = (DataType) listAsMutableList.get(1);
                            if (Intrinsics.areEqual(name2, dataType2 != null ? dataType2.getName() : null)) {
                                SportShareMapFragment.this.R0().set(i, listAsMutableList.get(1));
                                sb.append("\\" + SportShareMapFragment.this.R0().get(i).getName());
                            } else {
                                String name3 = SportShareMapFragment.this.R0().get(i).getName();
                                DataType dataType3 = (DataType) listAsMutableList.get(2);
                                if (Intrinsics.areEqual(name3, dataType3 != null ? dataType3.getName() : null)) {
                                    SportShareMapFragment.this.R0().set(i, listAsMutableList.get(2));
                                    sb.append("\\" + SportShareMapFragment.this.R0().get(i).getName());
                                }
                            }
                        }
                    }
                    pqc.a().a("moduleid", 1).a("position1", 1).a("position2", 1).a("element", sb.toString()).b();
                    this.b.f(SportShareMapFragment.this.R0());
                }
            }
        }
    }

    public static final void Z0(SportShareMapFragment sportShareMapFragment, final ScrollView scrollView, View view) {
        d68 d68Var = sportShareMapFragment.callback;
        if (d68Var != null) {
            d68Var.t7(false);
        }
        TextView textView = sportShareMapFragment.bottomTextView;
        Intrinsics.checkNotNull(textView);
        textView.setVisibility(8);
        scrollView.post(new Runnable() { // from class: com.oplus.aiunit.vision.ipk
            @Override // java.lang.Runnable
            public final void run() {
                SportShareMapFragment.a1(scrollView);
            }
        });
        TextView textView2 = sportShareMapFragment.F;
        int i = R$drawable.sports_bg_share_short_data;
        textView2.setBackgroundResource(i);
        sportShareMapFragment.G.setBackgroundResource(i);
        sportShareMapFragment.H.setBackgroundResource(i);
        sportShareMapFragment.P0();
    }

    public static final void a1(ScrollView scrollView) {
        scrollView.fullScroll(130);
    }

    @Override // com.heytap.sports.share.ui.SportShareBaseFragment
    public boolean B0() {
        return false;
    }

    public final void P0() {
        SportDataSelectView sportDataSelectView = (SportDataSelectView) g0(R$id.view_select);
        sportDataSelectView.setVisibility(0);
        sportDataSelectView.f(this.dataTypeList);
        sportDataSelectView.setOnViewClickListener(new a(sportDataSelectView));
    }

    @Nullable
    /* renamed from: Q0, reason: from getter */
    public final TextView getBottomTextView() {
        return this.bottomTextView;
    }

    @NotNull
    public final List<DataType> R0() {
        return this.dataTypeList;
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public final void S0() {
        AppCompatImageView appCompatImageView = (AppCompatImageView) g0(R$id.iv_sport_icon);
        appCompatImageView.setVisibility(0);
        int sportMode = r0().getSportMode();
        if (bfk.j.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_outdoor));
        } else if (bfk.k.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_ball));
        } else if (bfk.p.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_custom));
        } else if (bfk.i.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_dance));
        } else if (bfk.g.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_fit));
        } else if (sportMode == 38) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_game));
        } else if (bfk.l.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_ice));
        } else if (bfk.n.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_leisure));
        } else if (bfk.e.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_ride));
        } else if (bfk.a.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_run));
        } else if (bfk.f.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_swim));
        } else if (bfk.c.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_walk));
        } else if (bfk.m.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_water));
        } else if (bfk.h.contains(Integer.valueOf(sportMode))) {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_yoga));
        } else {
            this.q.setBackgroundColor(w0h.e(R$color.sports_share_bg_default));
        }
        Integer numD = fuf.d(r0().getSportMode());
        if (numD != null) {
            int iIntValue = numD.intValue();
            Resources resources = getResources();
            Context context = getContext();
            VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(resources, iIntValue, context != null ? context.getTheme() : null);
            if (vectorDrawableCompatCreate != null) {
                vectorDrawableCompatCreate.setTint(getResources().getColor(com.heytap.health.ui.R$color.black_8alpha));
            }
            appCompatImageView.setImageDrawable(vectorDrawableCompatCreate);
        }
    }

    public final void T0(DataType dataType) {
        r0().setSubInfoLeft((dataType != null ? dataType.getValue() : null) + ((dataType != null ? dataType.getUnit() : null) != null ? dataType != null ? dataType.getUnit() : null : "") + "\n" + (dataType != null ? dataType.getName() : null));
        fgl.d(this.F, Consistents.KEY, r0().getSubInfoLeft(), 0, R$style.sports_share_info_style);
    }

    public final void U0(DataType dataType) {
        r0().setSubInfoMiddle((dataType != null ? dataType.getValue() : null) + ((dataType != null ? dataType.getUnit() : null) != null ? dataType != null ? dataType.getUnit() : null : "") + "\n" + (dataType != null ? dataType.getName() : null));
        fgl.d(this.G, Consistents.KEY, r0().getSubInfoMiddle(), 0, R$style.sports_share_info_style);
    }

    public final void V0(DataType dataType) {
        r0().setSubInfoRight((dataType != null ? dataType.getValue() : null) + ((dataType != null ? dataType.getUnit() : null) != null ? dataType != null ? dataType.getUnit() : null : "") + "\n" + (dataType != null ? dataType.getName() : null));
        fgl.d(this.H, Consistents.KEY, r0().getSubInfoRight(), 0, R$style.sports_share_info_style);
    }

    public final void W0() {
        if (TextUtils.isEmpty(r0().getAvatar())) {
            return;
        }
        xyg xygVar = new xyg();
        int i = com.heytap.health.base.R$drawable.lib_base_avatar_def;
        xyg xygVarJ = xygVar.d0(i).j(i);
        Intrinsics.checkNotNullExpressionValue(xygVarJ, "error(...)");
        m3a.g(getContext(), r0().getAvatar(), this.B, xygVarJ);
        this.B.setVisibility(0);
        g0(R$id.iv_sports_share_base_card_avatar_bg).setVisibility(0);
    }

    public final void X0() {
        this.bottomTextView = (TextView) g0(R$id.tv_edit_sport);
        final ScrollView scrollView = (ScrollView) g0(R$id.scroll_parent);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new SportShareMapFragment$showSportBean$1(this, null), 3, null);
        TextView textView = this.bottomTextView;
        Intrinsics.checkNotNull(textView);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hpk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportShareMapFragment.Z0(this.i, scrollView, view);
            }
        });
    }

    @Override // com.heytap.sports.share.ui.SportShareBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initData() {
        super.initData();
        TextView textView = (TextView) g0(R$id.tv_distance_unit);
        this.D.setText(getString(R$string.sports_share_qr_title));
        this.D.setCompoundDrawables(null, null, null, null);
        String strR = pkg.a.r(r0().getSportMode(), r0().getSource());
        if (!TextUtils.isEmpty(strR)) {
            this.E.setVisibility(0);
            this.E.setText(strR);
        }
        TextView textView2 = this.recordDevice;
        Intrinsics.checkNotNull(textView2);
        textView2.setText(Intrinsics.areEqual(getString(com.heytap.health.base.R$string.lib_base_share_title_health), r0().getDeviceName()) ? "" : r0().getDeviceName());
        this.t.setText(r0().getUserName());
        this.u.setText(DateUtils.formatDateTime(this.i, r0().getEndTime(), 21));
        fgl.d(this.s, Consistents.KEY, bfk.b(r0().getSportMode()) ? r0().getMainInfo() : r0().getMainData(), 0, R$style.sports_share_main_info_style_black);
        textView.setText(r0().getDataUnit());
        if (bfk.b(r0().getSportMode())) {
            this.C.setText(r0().getMainData());
        }
        this.s.setTextSize(34.0f);
        TextView textView3 = this.s;
        Context context = this.i;
        Intrinsics.checkNotNull(context);
        int i = com.heytap.health.base.R$color.lib_base_color_text_black_F0;
        textView3.setTextColor(context.getColor(i));
        f2b.c(this.TAG, "SportShareDataBean is " + r0());
        if (this.z != null) {
            View view = this.userLayout;
            Intrinsics.checkNotNull(view);
            view.setVisibility(0);
            f2b.o(this.TAG, "mapBitmap != null");
            TextView textView4 = this.t;
            Context context2 = this.i;
            Intrinsics.checkNotNull(context2);
            textView4.setTextColor(context2.getColor(i));
            this.r.setVisibility(4);
            this.q.setImageBitmap(this.z);
            this.q.setVisibility(0);
            if ((r0().getSportMode() == 705 || r0().getSportMode() == 704) && !TextUtils.isEmpty(r0().getSticker())) {
                this.x.setVisibility(0);
                this.x.setText(r0().getSticker());
                TextView textView5 = this.F;
                String subInfoLeft = r0().getSubInfoLeft();
                int i2 = R$style.sports_share_info_style;
                fgl.d(textView5, Consistents.KEY, subInfoLeft, 0, i2);
                fgl.d(this.G, Consistents.KEY, r0().getSubInfoMiddle(), 0, i2);
                fgl.d(this.H, Consistents.KEY, r0().getSubInfoRight(), 0, i2);
            }
            g0(R$id.top_line_0).setVisibility(8);
            ((SpeedTipsColorView) g0(R$id.track_speed_tips)).setVisibility(0);
        } else {
            f2b.c(this.TAG, "mapBitmap == null，getDataBean().isRouteSport() = " + r0().isRouteSport());
            S0();
            this.q.setVisibility(0);
        }
        W0();
        X0();
    }

    @Override // com.heytap.sports.share.ui.SportShareBaseFragment, com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        this.recordDevice = (TextView) g0(R$id.sports_running_device_source);
        this.userLayout = g0(R$id.layout_user);
        this.tipsColorView = (SpeedTipsColorView) g0(R$id.track_speed_tips);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        if (activity instanceof d68) {
            this.callback = (d68) activity;
        }
    }
}
