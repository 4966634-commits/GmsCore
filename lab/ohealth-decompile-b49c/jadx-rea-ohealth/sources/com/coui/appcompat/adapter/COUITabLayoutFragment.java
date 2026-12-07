package com.coui.appcompat.adapter;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.adapter.COUIMultiTabAdapter;
import com.coui.appcompat.adapter.COUITabLayoutFragment;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.coui.appcompat.tablayout.COUITabLayout;
import com.coui.appcompat.tablayout.a;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.aiunit.vision.fh2;
import com.support.nearx.R$id;
import com.support.nearx.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R$\u0010*\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006-"}, d2 = {"Lcom/coui/appcompat/adapter/COUITabLayoutFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TableItemData;", "item", "i0", "(Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TableItemData;)V", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "Lcom/coui/appcompat/viewpager/COUIViewPager2;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/coui/appcompat/viewpager/COUIViewPager2;", "viewpager", "Lcom/coui/appcompat/tablayout/COUITabLayout;", "j", "Lcom/coui/appcompat/tablayout/COUITabLayout;", "tabLayout", "k", "Lcom/coui/appcompat/adapter/COUIMultiTabAdapter$TableItemData;", "itemData", "Lcom/coui/appcompat/tablayout/a;", CmcdData.STREAM_TYPE_LIVE, "Lcom/coui/appcompat/tablayout/a;", "getTabLayoutMediator", "()Lcom/coui/appcompat/tablayout/a;", "setTabLayoutMediator", "(Lcom/coui/appcompat/tablayout/a;)V", "tabLayoutMediator", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "coui-support-nearx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public class COUITabLayoutFragment extends Fragment {

    /* renamed from: i, reason: from kotlin metadata */
    public COUIViewPager2 viewpager;

    /* renamed from: j, reason: from kotlin metadata */
    public COUITabLayout tabLayout;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public COUIMultiTabAdapter.TableItemData itemData;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public a tabLayoutMediator;

    public static final void h0(COUITabLayoutFragment this$0, fh2 tab, int i) {
        List<COUIMultiTabAdapter.TabData> tabNames;
        COUIMultiTabAdapter.TabData tabData;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(tab, "tab");
        COUIMultiTabAdapter.TableItemData tableItemData = this$0.itemData;
        if (tableItemData == null || (tabNames = tableItemData.getTabNames()) == null || (tabData = tabNames.get(i)) == null) {
            return;
        }
        if (tabData.getResourceId() > 0) {
            tab.m(tabData.getResourceId());
            tab.q("");
        } else {
            tab.q(tabData.getName());
        }
        Drawable tabViewBackground = tabData.getTabViewBackground();
        if (tabViewBackground != null) {
            tab.g().setBackground(tabViewBackground);
        }
        COUIMultiTabAdapter.TableItemData tableItemData2 = this$0.itemData;
        Boolean boolValueOf = tableItemData2 != null ? Boolean.valueOf(tableItemData2.getIsAutoBold()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        tab.k(boolValueOf.booleanValue());
        if (tabData.getPointNum() == 0) {
            COUIHintRedDot cOUIHintRedDotE = tab.e();
            if (cOUIHintRedDotE != null) {
                cOUIHintRedDotE.setPointMode(1);
            }
        } else if (tabData.getPointNum() < 0) {
            COUIHintRedDot cOUIHintRedDotE2 = tab.e();
            if (cOUIHintRedDotE2 != null) {
                cOUIHintRedDotE2.setPointMode(0);
            }
        } else if (tabData.getPointNum() > 0) {
            COUIHintRedDot cOUIHintRedDotE3 = tab.e();
            if (cOUIHintRedDotE3 != null) {
                cOUIHintRedDotE3.setPointMode(2);
            }
            COUIHintRedDot cOUIHintRedDotE4 = tab.e();
            if (cOUIHintRedDotE4 != null) {
                cOUIHintRedDotE4.setPointNumber(tabData.getPointNum());
            }
        }
        tab.r();
    }

    public final void i0(@NotNull COUIMultiTabAdapter.TableItemData item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.itemData = item;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.coui_multi_tab_layout_item, container);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        COUIMultiTabAdapter.TableItemData tableItemData = this.itemData;
        if (tableItemData != null) {
            outState.putParcelable("data", tableItemData);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R$id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.viewpager)");
        this.viewpager = (COUIViewPager2) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.tab_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "view.findViewById(R.id.tab_layout)");
        this.tabLayout = (COUITabLayout) viewFindViewById2;
        COUIViewPager2 cOUIViewPager2 = this.viewpager;
        COUIViewPager2 cOUIViewPager22 = null;
        if (cOUIViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            cOUIViewPager2 = null;
        }
        cOUIViewPager2.setOffscreenPageLimit(1);
        if (this.itemData == null) {
            this.itemData = savedInstanceState != null ? (COUIMultiTabAdapter.TableItemData) savedInstanceState.getParcelable("data") : null;
        }
        COUIMultiTabAdapter.TableItemData tableItemData = this.itemData;
        if (tableItemData != null) {
            cOUIViewPager2.setAdapter(new COUIMultiTabAdapter(this, tableItemData));
            view.setPadding(tableItemData.getLeftPadding(), tableItemData.getTopPadding(), tableItemData.getRightPadding(), tableItemData.getBottomPadding());
            if ((tableItemData.getTextNormalColor() != -1) & (tableItemData.getTextSelectedColor() != -1)) {
                COUITabLayout cOUITabLayout = this.tabLayout;
                if (cOUITabLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    cOUITabLayout = null;
                }
                cOUITabLayout.i0(tableItemData.getTextNormalColor(), tableItemData.getTextSelectedColor());
            }
            Drawable tabLayoutBackground = tableItemData.getTabLayoutBackground();
            if (tabLayoutBackground != null) {
                COUITabLayout cOUITabLayout2 = this.tabLayout;
                if (cOUITabLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    cOUITabLayout2 = null;
                }
                cOUITabLayout2.setBackground(tabLayoutBackground);
            }
            if (tableItemData.getSelectedTabIndicatorColor() != -1) {
                COUITabLayout cOUITabLayout3 = this.tabLayout;
                if (cOUITabLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    cOUITabLayout3 = null;
                }
                cOUITabLayout3.setSelectedTabIndicatorColor(tableItemData.getSelectedTabIndicatorColor());
            }
            if (tableItemData.getTextSize() >= 0.0f) {
                COUITabLayout cOUITabLayout4 = this.tabLayout;
                if (cOUITabLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
                    cOUITabLayout4 = null;
                }
                cOUITabLayout4.setTabTextSize(tableItemData.getTextSize());
            }
        }
        COUITabLayout cOUITabLayout5 = this.tabLayout;
        if (cOUITabLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            cOUITabLayout5 = null;
        }
        COUIViewPager2 cOUIViewPager23 = this.viewpager;
        if (cOUIViewPager23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
            cOUIViewPager23 = null;
        }
        a aVar = new a(cOUITabLayout5, cOUIViewPager23, new a.InterfaceC0183a() { // from class: com.oplus.aiunit.vision.gh2
            @Override // com.coui.appcompat.tablayout.a.InterfaceC0183a
            public final void a(fh2 fh2Var, int i) {
                COUITabLayoutFragment.h0(this.a, fh2Var, i);
            }
        });
        COUIViewPager2 cOUIViewPager24 = this.viewpager;
        if (cOUIViewPager24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewpager");
        } else {
            cOUIViewPager22 = cOUIViewPager24;
        }
        if (cOUIViewPager22.getAdapter() != null) {
            aVar.a();
        }
        this.tabLayoutMediator = aVar;
    }
}
