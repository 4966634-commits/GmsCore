package com.heytap.sports.home;

import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.heytap.sports.home.SportsHomeFragment$initTabAndViewpager$3;
import com.heytap.sports.home.frag.RunningFragment;
import com.heytap.sports.home.frag.SportsHomeAllFragment;
import com.heytap.sports.home.frag.SportsNormalFragment;
import com.heytap.sports.home.frag.WalkFragment;
import com.heytap.sports.home.frag.badminton.BadmintonHomeFragment;
import com.oplus.aiunit.vision.SportsTabEnum;
import com.oplus.aiunit.vision.d3l;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.rfa;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR(\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"com/heytap/sports/home/SportsHomeFragment$initTabAndViewpager$3", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "getItemCount", "()I", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "(I)Landroidx/fragment/app/Fragment;", "", "Lkotlin/Function0;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/Map;", "keyToFrgMap", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeFragment.kt\ncom/heytap/sports/home/SportsHomeFragment$initTabAndViewpager$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,585:1\n1#2:586\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsHomeFragment$initTabAndViewpager$3 extends FragmentStateAdapter {

    /* renamed from: i, reason: from kotlin metadata */
    public final Map<Integer, Function0<Fragment>> keyToFrgMap;
    public final /* synthetic */ SportsHomeFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportsHomeFragment$initTabAndViewpager$3(SportsHomeFragment sportsHomeFragment) {
        super(sportsHomeFragment);
        this.j = sportsHomeFragment;
        this.keyToFrgMap = MapsKt.mapOf(TuplesKt.to(0, new Function0() { // from class: com.oplus.aiunit.vision.y0l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportsHomeFragment$initTabAndViewpager$3.x();
            }
        }), TuplesKt.to(1, new Function0() { // from class: com.oplus.aiunit.vision.z0l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportsHomeFragment$initTabAndViewpager$3.y();
            }
        }), TuplesKt.to(4, new Function0() { // from class: com.oplus.aiunit.vision.a1l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportsHomeFragment$initTabAndViewpager$3.z();
            }
        }), TuplesKt.to(2, new Function0() { // from class: com.oplus.aiunit.vision.b1l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportsHomeFragment$initTabAndViewpager$3.A();
            }
        }), TuplesKt.to(3, new Function0() { // from class: com.oplus.aiunit.vision.c1l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportsHomeFragment$initTabAndViewpager$3.B();
            }
        }));
    }

    public static final Fragment A() {
        return BadmintonHomeFragment.INSTANCE.b();
    }

    public static final Fragment B() {
        return rfa.a().c();
    }

    public static final SportsHomeAllFragment x() {
        return SportsHomeAllFragment.INSTANCE.a();
    }

    public static final Fragment y() {
        return RunningFragment.INSTANCE.a();
    }

    public static final Fragment z() {
        return WalkFragment.INSTANCE.a();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int position) {
        Fragment fragmentA;
        List list = this.j.tabList;
        Intrinsics.checkNotNullExpressionValue(list, "access$getTabList$p(...)");
        Integer num = (Integer) CollectionsKt.getOrNull(list, position);
        Iterator<Map.Entry<Integer, Function0<Fragment>>> it = this.keyToFrgMap.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                fragmentA = null;
                break;
            }
            Map.Entry<Integer, Function0<Fragment>> next = it.next();
            int iIntValue = next.getKey().intValue();
            if (num != null && iIntValue == num.intValue()) {
                fragmentA = next.getValue().invoke();
                break;
            }
        }
        if (fragmentA == null) {
            fragmentA = SportsNormalFragment.INSTANCE.a(num != null ? num.intValue() : 0);
        }
        SportsTabEnum sportsTabEnumC = d3l.c(num);
        f2b.c("SportsHomeFragment", "createFragment position = " + position + "; fragment = " + fragmentA + ", sportName = " + (sportsTabEnumC != null ? sportsTabEnumC.getSportName() : null));
        if (num != null) {
            this.j.mFragmentCacheMap.put(Integer.valueOf(num.intValue()), fragmentA);
        }
        return fragmentA;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        return this.j.tabList.size();
    }
}
