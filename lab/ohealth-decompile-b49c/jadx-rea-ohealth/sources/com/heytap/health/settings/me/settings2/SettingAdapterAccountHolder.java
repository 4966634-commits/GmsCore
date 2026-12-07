package com.heytap.health.settings.me.settings2;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.account.IAccount;
import com.heytap.health.base.R$drawable;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.settings2.SettingAdapterAccountHolder;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.lz5;
import com.oplus.aiunit.vision.m3a;
import com.oplus.aiunit.vision.n56;
import com.oplus.aiunit.vision.xim;
import com.oplus.aiunit.vision.xt7;
import com.oplus.aiunit.vision.xyg;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/heytap/health/settings/me/settings2/SettingAdapterAccountHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "", "N", "()V", "M", "", "avatarUrl", UserInfo.SEX_OTHER, "(Ljava/lang/String;)V", "Landroid/widget/ImageView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/ImageView;", DBTableConstants.DBFamilyMemberInfoTable.AVATAR, "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "k", "subtitle", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SettingAdapterAccountHolder extends RecyclerView.ViewHolder {
    public static final int m = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ImageView avatar;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final TextView title;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final TextView subtitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingAdapterAccountHolder(@NotNull final View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R$id.ic_user_avatar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        this.avatar = imageView;
        View viewFindViewById2 = itemView.findViewById(R$id.tv_user_name);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.title = textView;
        View viewFindViewById3 = itemView.findViewById(R$id.tv_account_subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.subtitle = (TextView) viewFindViewById3;
        ((LinearLayout) itemView.findViewById(R$id.view_tourist_vip)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.m6i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingAdapterAccountHolder.J(this.i, view);
            }
        });
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.n6i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingAdapterAccountHolder.K(itemView, view);
            }
        });
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.o6i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingAdapterAccountHolder.L(itemView, this, view);
            }
        });
    }

    public static final void J(SettingAdapterAccountHolder settingAdapterAccountHolder, View view) {
        settingAdapterAccountHolder.M();
    }

    public static final void K(View view, View view2) {
        if (!xim.A() && bm.a().isLogin()) {
            bm.a().j((Activity) view.getContext());
        }
    }

    public static final void L(View view, SettingAdapterAccountHolder settingAdapterAccountHolder, View view2) {
        if (xim.A()) {
            return;
        }
        if (bm.a().isLogin()) {
            bm.a().j((Activity) view.getContext());
        } else {
            settingAdapterAccountHolder.M();
        }
    }

    public final void M() {
        boolean zIsLogin = bm.a().isLogin();
        f2b.o("AccountHolder", "register go login task ,user has login:" + zIsLogin);
        if (zIsLogin) {
            bm.a().s();
            return;
        }
        n56 n56VarC = lz5.c();
        if (Intrinsics.areEqual(n56VarC, n56.c.c)) {
            bm.a().k(xt7.j());
            return;
        }
        if (Intrinsics.areEqual(n56VarC, n56.d.c)) {
            bm.a().k(xt7.j());
            return;
        }
        if (Intrinsics.areEqual(n56VarC, n56.e.c)) {
            bm.a().l(xt7.j(), IAccount.HealthBrand.ONEPLUS);
        } else if (Intrinsics.areEqual(n56VarC, n56.f.c)) {
            bm.a().l(xt7.j(), IAccount.HealthBrand.OPPO);
        } else {
            bm.a().k(xt7.j());
        }
    }

    public final void N() {
        String strU = bm.a().u();
        Intrinsics.checkNotNullExpressionValue(strU, "getAvatar(...)");
        O(strU);
        if (bm.a().isLogin()) {
            this.title.setText(bm.a().i());
            this.subtitle.setText(bm.a().v());
        } else {
            this.title.setText(this.itemView.getContext().getString(R$string.settings_login_account));
            this.subtitle.setText(this.itemView.getContext().getString(R$string.settings_get_more_quality_services));
        }
    }

    public final void O(String avatarUrl) {
        f2b.c("AccountHolder", "showUserAvatar avatarUrl is " + avatarUrl);
        if (TextUtils.isEmpty(avatarUrl)) {
            this.avatar.setImageResource(R$drawable.lib_base_avatar_def);
            return;
        }
        if (!bm.a().isLogin()) {
            f2b.g("AccountHolder", "User is not login!");
            return;
        }
        xyg xygVar = new xyg();
        int i = R$drawable.lib_base_avatar_def;
        xyg xygVarJ = xygVar.d0(i).j(i);
        Intrinsics.checkNotNullExpressionValue(xygVarJ, "error(...)");
        m3a.g(this.itemView.getContext(), avatarUrl, this.avatar, xygVarJ);
    }
}
