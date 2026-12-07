package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.sports.home.SportsHomeViewModel;
import com.oplus.aiunit.vision.odk;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0004@\u0004X\u0085\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR(\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/odk;", "Lcom/heytap/health/base/view/recyclercard/a;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "Lcom/heytap/sports/home/SportsHomeViewModel;", "o", "Lcom/heytap/sports/home/SportsHomeViewModel;", "mViewModel", "value", TtmlNode.TAG_P, "Landroid/view/View;", "getMViewRoot", "()Landroid/view/View;", "mViewRoot", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public abstract class odk extends com.heytap.health.base.view.recyclercard.a {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int r = 8;

    /* renamed from: o, reason: from kotlin metadata */
    @JvmField
    @Nullable
    public SportsHomeViewModel mViewModel;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public View mViewRoot;

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062&\u0010\u000f\u001a\"\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0011\u0010\u0012J{\u0010\u0019\u001a\u00020\u0010\"\b\b\u0000\u0010\u0014*\u00020\u00132\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0018\u0010\u0018\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00170\u00152\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u000622\u0010\u000f\u001a.\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00028\u00000\u0015¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/oplus/aiunit/vision/odk$a;", "", "<init>", "()V", "", "closeDarkMode", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Lkotlin/Function1;", "Lcom/heytap/sports/home/SportsHomeViewModel;", "Lkotlin/ParameterName;", "name", "vm", "", "Landroidx/compose/runtime/Composable;", DataCollection.CONTENT, "Lcom/oplus/aiunit/vision/odk;", "b", "(ZLandroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function3;)Lcom/oplus/aiunit/vision/odk;", "Lcom/heytap/health/base/base/BaseViewModel;", ExifInterface.GPS_DIRECTION_TRUE, "", "", "Ljava/lang/Class;", "viewModelMap", "c", "(ZLjava/util/Map;Landroidx/lifecycle/LifecycleOwner;Lkotlin/jvm/functions/Function3;)Lcom/oplus/aiunit/vision/odk;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSportHomeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportHomeCard.kt\ncom/heytap/sports/home/card/SportHomeCard$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1#2:88\n*E\n"})
    /* renamed from: com.oplus.aiunit.vision.odk$a, reason: from kotlin metadata */
    public static final class Companion {

        @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/oplus/aiunit/vision/odk$a$a", "Lcom/oplus/aiunit/vision/odk;", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSportHomeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportHomeCard.kt\ncom/heytap/sports/home/card/SportHomeCard$Companion$getComposeCard$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,87:1\n216#2,2:88\n*S KotlinDebug\n*F\n+ 1 SportHomeCard.kt\ncom/heytap/sports/home/card/SportHomeCard$Companion$getComposeCard$2\n*L\n62#1:88,2\n*E\n"})
        /* renamed from: com.oplus.aiunit.vision.odk$a$a, reason: collision with other inner class name */
        public static final class C0546a extends odk {
            public final /* synthetic */ Map<String, Class<T>> s;
            public final /* synthetic */ boolean t;
            public final /* synthetic */ LifecycleOwner u;
            public final /* synthetic */ Function3<Map<String, ? extends T>, Composer, Integer, Unit> v;

            /* JADX WARN: Multi-variable type inference failed */
            public C0546a(Map<String, Class<T>> map, boolean z, LifecycleOwner lifecycleOwner, Function3<? super Map<String, ? extends T>, ? super Composer, ? super Integer, Unit> function3) {
                this.s = map;
                this.t = z;
                this.u = lifecycleOwner;
                this.v = function3;
            }

            @Composable
            public static final Unit q(LifecycleOwner lifecycleOwner, final Function3 function3, final Map map, Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(103121069, i, -1, "com.heytap.sports.home.card.SportHomeCard.Companion.getComposeCard.<no name provided>.renderView.<anonymous>.<anonymous> (SportHomeCard.kt:71)");
                    }
                    CompositionLocalKt.CompositionLocalProvider(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner().provides(lifecycleOwner), ComposableLambdaKt.rememberComposableLambda(670749677, true, new Function2() { // from class: com.oplus.aiunit.vision.ndk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return odk.Companion.C0546a.r(function3, map, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer, 54), composer, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            @Composable
            public static final Unit r(Function3 function3, Map map, Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(670749677, i, -1, "com.heytap.sports.home.card.SportHomeCard.Companion.getComposeCard.<no name provided>.renderView.<anonymous>.<anonymous>.<anonymous> (SportHomeCard.kt:72)");
                    }
                    function3.invoke(map, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            @Composable
            public static final Unit s(Function3 function3, Map map, Composer composer, int i) {
                if ((i & 3) == 2 && composer.getSkipping()) {
                    composer.skipToGroupEnd();
                } else {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-175435644, i, -1, "com.heytap.sports.home.card.SportHomeCard.Companion.getComposeCard.<no name provided>.renderView.<anonymous>.<anonymous> (SportHomeCard.kt:77)");
                    }
                    function3.invoke(map, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // com.heytap.health.base.view.recyclercard.a
            public int e() {
                return com.heytap.sports.R$layout.sports_home_compse_card;
            }

            @Override // com.oplus.aiunit.vision.odk, com.heytap.health.base.view.recyclercard.a
            public void k(Context context, View cardView) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(cardView, "cardView");
                super.k(context, cardView);
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                for (Map.Entry entry : this.s.entrySet()) {
                    linkedHashMap.put((String) entry.getKey(), new ViewModelProvider(fragmentActivity).get((Class) entry.getValue()));
                }
                View viewA = a(cardView, com.heytap.sports.R$id.content);
                Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type androidx.compose.ui.platform.ComposeView");
                ComposeView composeView = (ComposeView) viewA;
                boolean z = this.t;
                final LifecycleOwner lifecycleOwner = this.u;
                final Function3<Map<String, ? extends T>, Composer, Integer, Unit> function3 = this.v;
                if (z) {
                    composeView.setForceDarkAllowed(false);
                }
                if (lifecycleOwner != null) {
                    composeView.setContent(ComposableLambdaKt.composableLambdaInstance(103121069, true, new Function2() { // from class: com.oplus.aiunit.vision.ldk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return odk.Companion.C0546a.q(lifecycleOwner, function3, linkedHashMap, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }));
                } else {
                    composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-175435644, true, new Function2() { // from class: com.oplus.aiunit.vision.mdk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return odk.Companion.C0546a.s(function3, linkedHashMap, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }));
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ odk d(Companion companion, boolean z, LifecycleOwner lifecycleOwner, Function3 function3, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.b(z, lifecycleOwner, function3);
        }

        @Composable
        public static final Unit e(String str, Function3 function3, Map vmMap, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(vmMap, "vmMap");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-73531870, i, -1, "com.heytap.sports.home.card.SportHomeCard.Companion.getComposeCard.<anonymous> (SportHomeCard.kt:42)");
            }
            SportsHomeViewModel sportsHomeViewModel = (SportsHomeViewModel) vmMap.get(str);
            if (sportsHomeViewModel == null) {
                composer.startReplaceGroup(-154594804);
            } else {
                composer.startReplaceGroup(-154594803);
                function3.invoke(sportsHomeViewModel, composer, 0);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        }

        @ComposableInferredTarget(scheme = "[0[0]]")
        @NotNull
        public final odk b(boolean closeDarkMode, @NotNull LifecycleOwner lifecycleOwner, @NotNull final Function3<? super SportsHomeViewModel, ? super Composer, ? super Integer, Unit> content) {
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(content, "content");
            final String str = "SportHomeCard";
            return c(closeDarkMode, MapsKt.mapOf(TuplesKt.to("SportHomeCard", SportsHomeViewModel.class)), lifecycleOwner, ComposableLambdaKt.composableLambdaInstance(-73531870, true, new Function3() { // from class: com.oplus.aiunit.vision.kdk
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return odk.Companion.e(str, content, (Map) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }));
        }

        @ComposableInferredTarget(scheme = "[0[0]]")
        @NotNull
        public final <T extends BaseViewModel> odk c(boolean closeDarkMode, @NotNull Map<String, Class<T>> viewModelMap, @Nullable LifecycleOwner lifecycleOwner, @NotNull Function3<? super Map<String, ? extends T>, ? super Composer, ? super Integer, Unit> content) {
            Intrinsics.checkNotNullParameter(viewModelMap, "viewModelMap");
            Intrinsics.checkNotNullParameter(content, "content");
            return new C0546a(viewModelMap, closeDarkMode, lifecycleOwner, content);
        }

        public Companion() {
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@NotNull Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        super.k(context, cardView);
        this.mViewRoot = cardView;
        this.mViewModel = (SportsHomeViewModel) new ViewModelProvider((FragmentActivity) context).get(SportsHomeViewModel.class);
    }
}
