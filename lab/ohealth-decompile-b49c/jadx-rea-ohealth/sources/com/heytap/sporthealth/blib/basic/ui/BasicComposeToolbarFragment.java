package com.heytap.sporthealth.blib.basic.ui;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseViewSizeControl;
import com.heytap.health.ui.R$id;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.heytap.sporthealth.blib.basic.ui.BasicComposeToolbarFragment;
import com.oplus.aiunit.vision.oth;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b'\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000bH'¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0017\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/heytap/sporthealth/blib/basic/ui/BasicComposeToolbarFragment;", "Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "Lcom/heytap/health/base/base/BaseViewSizeControl;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "j0", "()Ljava/lang/Integer;", "i0", "(Landroidx/compose/runtime/Composer;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lkotlin/Lazy;", "getVm", "()Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "vm", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicComposeToolbarFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicComposeToolbarFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicComposeToolbarFragment\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,61:1\n157#2,8:62\n200#3:70\n200#3:71\n*S KotlinDebug\n*F\n+ 1 BasicComposeToolbarFragment.kt\ncom/heytap/sporthealth/blib/basic/ui/BasicComposeToolbarFragment\n*L\n27#1:62,8\n29#1:70\n30#1:71\n*E\n"})
/* loaded from: classes10.dex */
public abstract class BasicComposeToolbarFragment<VM extends BasicStateViewModel<?>> extends Fragment implements BaseViewSizeControl {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final Lazy vm;

    public BasicComposeToolbarFragment() {
        super(R$layout.lib_ui_activity_compose);
        this.vm = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ci1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BasicComposeToolbarFragment.l0(this.i);
            }
        });
    }

    @Composable
    public static final Unit k0(BasicComposeToolbarFragment basicComposeToolbarFragment, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1849995444, i, -1, "com.heytap.sporthealth.blib.basic.ui.BasicComposeToolbarFragment.onViewCreated.<anonymous> (BasicComposeToolbarFragment.kt:47)");
            }
            basicComposeToolbarFragment.i0(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final BasicStateViewModel l0(BasicComposeToolbarFragment basicComposeToolbarFragment) {
        FragmentActivity fragmentActivityRequireActivity = basicComposeToolbarFragment.requireActivity();
        Intrinsics.checkNotNull(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.heytap.sporthealth.blib.basic.ui.BasicStateActivity<VM of com.heytap.sporthealth.blib.basic.ui.BasicComposeToolbarFragment>");
        return ((BasicStateActivity) fragmentActivityRequireActivity).ua();
    }

    @Composable
    public abstract void i0(@Nullable Composer composer, int i);

    @Nullable
    public Integer j0() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        ActionBar supportActionBar;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        view.setPadding(view.getPaddingLeft(), oth.g(), view.getPaddingRight(), view.getPaddingBottom());
        COUIToolbar cOUIToolbar = (COUIToolbar) view.findViewById(R$id.lib_base_toolbar);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        if (!(fragmentActivityRequireActivity instanceof AppCompatActivity)) {
            fragmentActivityRequireActivity = null;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) fragmentActivityRequireActivity;
        if (appCompatActivity != null) {
            appCompatActivity.setSupportActionBar(cOUIToolbar);
        }
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        AppCompatActivity appCompatActivity2 = (AppCompatActivity) (fragmentActivityRequireActivity2 instanceof AppCompatActivity ? fragmentActivityRequireActivity2 : null);
        if (appCompatActivity2 != null && (supportActionBar = appCompatActivity2.getSupportActionBar()) != null) {
            supportActionBar.setDisplayHomeAsUpEnabled(true);
        }
        Integer numJ0 = j0();
        if (numJ0 != null) {
            cOUIToolbar.inflateMenu(numJ0.intValue());
            cOUIToolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.oplus.aiunit.vision.ai1
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    return this.a.onOptionsItemSelected(menuItem);
                }
            });
        }
        Bundle arguments = getArguments();
        int i = arguments != null ? arguments.getInt(DBHealthReviewPlan.TITLE) : 0;
        if (i != 0) {
            cOUIToolbar.setTitle(i);
        } else {
            cOUIToolbar.setTitle("");
        }
        ComposeView composeView = (ComposeView) view.findViewById(R$id.lib_ui_compose);
        handleContentView(composeView);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1849995444, true, new Function2() { // from class: com.oplus.aiunit.vision.bi1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BasicComposeToolbarFragment.k0(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
