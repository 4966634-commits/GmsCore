package com.heytap.sports.home;

import android.content.Context;
import android.view.View;
import android.widget.ImageButton;
import androidx.viewpager2.widget.ViewPager2;
import com.heytap.sports.R$id;
import com.heytap.sports.R$string;
import com.heytap.sports.home.SportsHomeFragment$mViewPagerPageCallback$1;
import com.oplus.aiunit.vision.SportsTabEnum;
import com.oplus.aiunit.vision.d3l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.u1;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/heytap/sports/home/SportsHomeFragment$mViewPagerPageCallback$1", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageSelected", "", "position", "", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeFragment.kt\ncom/heytap/sports/home/SportsHomeFragment$mViewPagerPageCallback$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,585:1\n1#2:586\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsHomeFragment$mViewPagerPageCallback$1 extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ SportsHomeFragment i;

    public SportsHomeFragment$mViewPagerPageCallback$1(SportsHomeFragment sportsHomeFragment) {
        this.i = sportsHomeFragment;
    }

    public static final void b(SportsHomeFragment sportsHomeFragment, View view) {
        pqc.a().a("moduleid", 2).a("position1", 999).a("sport_card_name", "自定义设置项").b();
        sportsHomeFragment.c1().O0();
        u1.c().a("/sports/SportsTabEditActivity").navigation(sportsHomeFragment.getContext());
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int position) {
        Integer sportName;
        Context context;
        String string = null;
        if (position != 0) {
            List list = this.i.tabList;
            Intrinsics.checkNotNullExpressionValue(list, "access$getTabList$p(...)");
            Integer num = (Integer) CollectionsKt.getOrNull(list, position);
            if (num != null) {
                SportsHomeFragment sportsHomeFragment = this.i;
                SportsTabEnum sportsTabEnumC = d3l.c(Integer.valueOf(num.intValue()));
                if (sportsTabEnumC != null && (sportName = sportsTabEnumC.getSportName()) != null) {
                    int iIntValue = sportName.intValue();
                    Context context2 = sportsHomeFragment.getContext();
                    if (context2 != null) {
                        string = context2.getString(iIntValue);
                    }
                }
            }
        } else if (this.i.getContext() != null && (context = this.i.getContext()) != null) {
            string = context.getString(R$string.sports_tab_all);
        }
        f2b.c("SportsHomeFragment", "onPageSelected position=" + position + "; sportCardName=" + string);
        pqc.a().a("moduleid", 2).a("position1", Integer.valueOf(position + 1)).a("sport_card_name", string).b();
        pqc.d().a("moduleid", -1).a("sport_card_name", string).b();
        this.i.Z0();
        ImageButton imageButton = (ImageButton) this.i.g0(R$id.sports_tab_bar_icon);
        final SportsHomeFragment sportsHomeFragment2 = this.i;
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.d1l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportsHomeFragment$mViewPagerPageCallback$1.b(sportsHomeFragment2, view);
            }
        });
    }
}
