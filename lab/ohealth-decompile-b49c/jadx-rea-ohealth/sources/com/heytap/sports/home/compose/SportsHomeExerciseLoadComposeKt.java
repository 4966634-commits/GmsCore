package com.heytap.sports.home.compose;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.text.Layout;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BasicTooltipDefaults;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.CornerRadiusKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.fastjson.asm.Opcodes;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;
import com.heytap.sports.R$color;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.R$string;
import com.heytap.sports.home.compose.SportsHomeExerciseLoadComposeKt;
import com.heytap.sports.record.load.ExerciseLoadActivity;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.wyk;
import com.oplus.aiunit.vision.z45;
import com.oplus.aiunit.vision.zo3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a+\u0010\u0006\u001a\u00020\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u0011\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/runtime/MutableState;", "Lcom/heytap/sports/home/compose/SportsHomeExerciseLoad;", "exerciseLoadCardState", "Lkotlin/Function0;", "", "onGuidGot", "t", "(Landroidx/compose/runtime/MutableState;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroid/content/Context;", "context", UserInfo.SEX_OTHER, "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "Landroidx/viewpager2/widget/ViewPager2;", "pager", "", "", "shownPages", "M", "(Landroidx/viewpager2/widget/ViewPager2;Ljava/util/Set;)V", "Landroid/widget/TextView;", "contentView", "", "K", "(Landroid/widget/TextView;)Z", "R", "(Landroid/content/Context;)V", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportsHomeExerciseLoadCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportsHomeExerciseLoadCompose.kt\ncom/heytap/sports/home/compose/SportsHomeExerciseLoadComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 12 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 13 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,507:1\n1225#2,6:508\n1225#2,6:516\n1225#2,6:559\n1225#2,6:565\n1225#2,6:571\n1225#2,6:577\n1225#2,6:583\n1225#2,6:589\n1225#2,6:595\n1225#2,6:601\n1225#2,6:607\n1225#2,6:695\n1225#2,6:701\n1225#2,6:707\n1225#2,6:748\n1225#2,6:795\n1225#2,6:842\n1225#2,6:919\n154#3:514\n154#3:515\n154#3:522\n154#3:613\n154#3:759\n154#3:806\n154#3:858\n154#3:859\n154#3:863\n154#3:864\n154#3:882\n154#3:918\n154#3:925\n74#4,6:523\n80#4:557\n84#4:658\n74#4,6:883\n80#4:917\n84#4:930\n78#5,11:529\n78#5,11:620\n91#5:652\n91#5:657\n78#5,11:666\n78#5,11:719\n91#5:757\n78#5,11:766\n91#5:804\n78#5,11:813\n91#5:851\n91#5:856\n78#5,11:889\n91#5:929\n456#6,8:540\n464#6,3:554\n456#6,8:631\n464#6,3:645\n467#6,3:649\n467#6,3:654\n456#6,8:677\n464#6,3:691\n456#6,8:730\n464#6,3:744\n467#6,3:754\n456#6,8:777\n464#6,3:791\n467#6,3:801\n456#6,8:824\n464#6,3:838\n467#6,3:848\n467#6,3:853\n456#6,8:900\n464#6,3:914\n467#6,3:926\n3737#7,6:548\n3737#7,6:639\n3737#7,6:685\n3737#7,6:738\n3737#7,6:785\n3737#7,6:832\n3737#7,6:908\n77#8:558\n68#9,6:614\n74#9:648\n78#9:653\n68#9,6:713\n74#9:747\n78#9:758\n68#9,6:760\n74#9:794\n78#9:805\n68#9,6:807\n74#9:841\n78#9:852\n86#10,7:659\n93#10:694\n97#10:857\n774#11:860\n865#11,2:861\n1#12:865\n234#13,5:866\n262#13,11:871\n*S KotlinDebug\n*F\n+ 1 SportsHomeExerciseLoadCompose.kt\ncom/heytap/sports/home/compose/SportsHomeExerciseLoadComposeKt\n*L\n118#1:508,6\n134#1:516,6\n261#1:559,6\n268#1:565,6\n274#1:571,6\n281#1:577,6\n288#1:583,6\n295#1:589,6\n302#1:595,6\n309#1:601,6\n316#1:607,6\n485#1:695,6\n486#1:701,6\n494#1:707,6\n496#1:748,6\n500#1:795,6\n504#1:842,6\n191#1:919,6\n126#1:514\n129#1:515\n136#1:522\n321#1:613\n498#1:759\n502#1:806\n192#1:858\n199#1:859\n204#1:863\n205#1:864\n183#1:882\n186#1:918\n248#1:925\n123#1:523,6\n123#1:557\n123#1:658\n182#1:883,6\n182#1:917\n182#1:930\n123#1:529,11\n321#1:620,11\n321#1:652\n123#1:657\n479#1:666,11\n495#1:719,11\n495#1:757\n499#1:766,11\n499#1:804\n503#1:813,11\n503#1:851\n479#1:856\n182#1:889,11\n182#1:929\n123#1:540,8\n123#1:554,3\n321#1:631,8\n321#1:645,3\n321#1:649,3\n123#1:654,3\n479#1:677,8\n479#1:691,3\n495#1:730,8\n495#1:744,3\n495#1:754,3\n499#1:777,8\n499#1:791,3\n499#1:801,3\n503#1:824,8\n503#1:838,3\n503#1:848,3\n479#1:853,3\n182#1:900,8\n182#1:914,3\n182#1:926,3\n123#1:548,6\n321#1:639,6\n479#1:685,6\n495#1:738,6\n499#1:785,6\n503#1:832,6\n182#1:908,6\n148#1:558\n321#1:614,6\n321#1:648\n321#1:653\n495#1:713,6\n495#1:747\n495#1:758\n499#1:760,6\n499#1:794\n499#1:805\n503#1:807,6\n503#1:841\n503#1:852\n479#1:659,7\n479#1:694\n479#1:857\n202#1:860\n202#1:861,2\n237#1:866,5\n237#1:871,11\n*E\n"})
/* loaded from: classes7.dex */
public final class SportsHomeExerciseLoadComposeKt {
    public static final Unit A(Context context) {
        R(context);
        return Unit.INSTANCE;
    }

    public static final Unit B(Context context) {
        R(context);
        return Unit.INSTANCE;
    }

    public static final Unit C(Context context) {
        R(context);
        return Unit.INSTANCE;
    }

    public static final Unit D(Context context) {
        R(context);
        return Unit.INSTANCE;
    }

    public static final Unit E(Context context) {
        R(context);
        return Unit.INSTANCE;
    }

    public static final Unit F(Context context) {
        R(context);
        return Unit.INSTANCE;
    }

    public static final Unit G(Context context) {
        R(context);
        return Unit.INSTANCE;
    }

    public static final Unit H(Context context) {
        R(context);
        return Unit.INSTANCE;
    }

    public static final Unit I(MutableState mutableState, Function0 function0, int i, Composer composer, int i2) {
        t(mutableState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final boolean K(final TextView textView) {
        if (textView.getScrollY() != 0 || !textView.canScrollVertically(1)) {
            return false;
        }
        Layout layout = textView.getLayout();
        int iCoerceAtLeast = layout != null ? RangesKt.coerceAtLeast((layout.getLineTop(textView.getLineCount()) - textView.getHeight()) + textView.getPaddingTop() + textView.getPaddingBottom(), 0) : 0;
        if (iCoerceAtLeast <= 0) {
            return false;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, RangesKt.coerceAtMost(iCoerceAtLeast, RangesKt.coerceAtLeast(textView.getLineHeight() * 2, 1)), 0);
        valueAnimatorOfInt.setDuration(BasicTooltipDefaults.TooltipDuration);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.aiunit.vision.vzk
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SportsHomeExerciseLoadComposeKt.L(textView, valueAnimator);
            }
        });
        valueAnimatorOfInt.start();
        return true;
    }

    public static final void L(TextView textView, ValueAnimator animator) {
        Intrinsics.checkNotNullParameter(animator, "animator");
        Object animatedValue = animator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        textView.scrollTo(0, ((Integer) animatedValue).intValue());
    }

    public static final void M(ViewPager2 viewPager2, final Set<Integer> set) {
        RecyclerView.LayoutManager layoutManager;
        View viewFindViewByPosition;
        final TextView textView;
        View childAt = viewPager2 != null ? viewPager2.getChildAt(0) : null;
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView == null) {
            return;
        }
        final int currentItem = viewPager2.getCurrentItem();
        if (set.contains(Integer.valueOf(currentItem)) || (layoutManager = recyclerView.getLayoutManager()) == null || (viewFindViewByPosition = layoutManager.findViewByPosition(currentItem)) == null || (textView = (TextView) viewFindViewByPosition.findViewById(R$id.content)) == null) {
            return;
        }
        textView.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.lzk
            @Override // java.lang.Runnable
            public final void run() {
                SportsHomeExerciseLoadComposeKt.N(textView, set, currentItem);
            }
        }, 400L);
    }

    public static final void N(TextView textView, Set set, int i) {
        if (K(textView)) {
            set.add(Integer.valueOf(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, android.view.View] */
    public static final void O(Context context, final Function0<Unit> function0) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        final AlertDialog alertDialogShow = new HealthAlertDialogBuilder(context).setView(R$layout.sports_home_exercise_load_guide_dialog).show();
        TextView textView = (TextView) alertDialogShow.findViewById(R$id.got_it);
        final int i = 2;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.rzk
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SportsHomeExerciseLoadComposeKt.P(objectRef, i, alertDialogShow, function0, view);
                }
            });
        }
        ?? FindViewById = alertDialogShow.findViewById(R$id.viewpager2);
        objectRef.element = FindViewById;
        ViewPager2 viewPager2 = (ViewPager2) FindViewById;
        final int i2 = 1;
        if (viewPager2 != null) {
            viewPager2.setUserInputEnabled(true);
        }
        ViewPager2 viewPager22 = (ViewPager2) objectRef.element;
        if (viewPager22 != null) {
            final int i3 = 0;
            viewPager22.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: com.heytap.sports.home.compose.SportsHomeExerciseLoadComposeKt$showGuidDialog$1$2
                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                /* renamed from: getItemCount, reason: from getter */
                public int getJ() {
                    return i;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    COUIRoundImageView cOUIRoundImageView = (COUIRoundImageView) holder.itemView.findViewById(R$id.img);
                    int i4 = (position != i3 && position == i2) ? R$drawable.sports_home_exercise_load_guide_img2 : R$drawable.sports_home_exercise_load_guide_img1;
                    cOUIRoundImageView.setImageResource(i4);
                    TextView textView2 = (TextView) holder.itemView.findViewById(R$id.title);
                    int i5 = (position != i3 && position == i2) ? R$string.sports_home_exercise_load_card_guide2_title : R$string.sports_home_exercise_load_card_guide1_title;
                    textView2.setText(i5);
                    TextView textView3 = (TextView) holder.itemView.findViewById(R$id.content);
                    int i6 = (position != i3 && position == i2) ? R$string.sports_home_exercise_load_card_guide2_content : R$string.sports_home_exercise_load_card_guide1_content;
                    textView3.setText(i6);
                    textView3.setMovementMethod(ScrollingMovementMethod.getInstance());
                    textView3.scrollTo(0, 0);
                }

                /* JADX WARN: Type inference failed for: r2v1, types: [com.heytap.sports.home.compose.SportsHomeExerciseLoadComposeKt$showGuidDialog$1$2$onCreateViewHolder$1] */
                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                /* renamed from: s, reason: merged with bridge method [inline-methods] */
                public SportsHomeExerciseLoadComposeKt$showGuidDialog$1$2$onCreateViewHolder$1 onCreateViewHolder(ViewGroup parent, int viewType) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    final View viewInflate = alertDialogShow.getLayoutInflater().inflate(R$layout.sports_home_exercise_load_guide_dialog_page, parent, false);
                    return new RecyclerView.ViewHolder(viewInflate) { // from class: com.heytap.sports.home.compose.SportsHomeExerciseLoadComposeKt$showGuidDialog$1$2$onCreateViewHolder$1
                    };
                }
            });
        }
        ViewPager2 viewPager23 = (ViewPager2) objectRef.element;
        if (viewPager23 != null) {
            viewPager23.post(new Runnable() { // from class: com.oplus.aiunit.vision.szk
                @Override // java.lang.Runnable
                public final void run() {
                    SportsHomeExerciseLoadComposeKt.Q(objectRef, linkedHashSet);
                }
            });
        }
        COUIPageIndicator cOUIPageIndicator = (COUIPageIndicator) alertDialogShow.findViewById(R$id.indicator);
        if (cOUIPageIndicator != null) {
            cOUIPageIndicator.setDotsCount(2);
        }
        if (cOUIPageIndicator != null) {
            cOUIPageIndicator.setPageIndicatorDotsColor(context.getColor(R$color.sports_home_exercise_load_guide_indicator_unselect));
        }
        if (cOUIPageIndicator != null) {
            cOUIPageIndicator.setTraceDotColor(context.getColor(R$color.sports_home_exercise_load_guide_indicator_select));
        }
        ViewPager2 viewPager24 = (ViewPager2) objectRef.element;
        if (viewPager24 != null) {
            viewPager24.registerOnPageChangeCallback(new SportsHomeExerciseLoadComposeKt$showGuidDialog$1$4(cOUIPageIndicator, objectRef, linkedHashSet));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void P(Ref.ObjectRef objectRef, int i, AlertDialog alertDialog, Function0 function0, View view) {
        ViewPager2 viewPager2 = (ViewPager2) objectRef.element;
        f2b.o("SportsHomeExerciseLoadC", "page(" + (viewPager2 != null ? Integer.valueOf(viewPager2.getCurrentItem()) : null) + ")");
        T t = objectRef.element;
        if (t != 0) {
            Intrinsics.checkNotNull(t);
            if (((ViewPager2) t).getCurrentItem() < i - 1) {
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                ViewPager2 viewPager22 = (ViewPager2) t2;
                viewPager22.setCurrentItem(viewPager22.getCurrentItem() + 1);
                return;
            }
        }
        alertDialog.dismiss();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(fw8.a.b("ExerciseLoad")), null, null, new SportsHomeExerciseLoadComposeKt$showGuidDialog$1$1$1(function0, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void Q(Ref.ObjectRef objectRef, Set set) {
        M((ViewPager2) objectRef.element, set);
    }

    public static final void R(Context context) {
        context.startActivity(new Intent(context, (Class<?>) ExerciseLoadActivity.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0386  */
    /* JADX WARN: Type inference failed for: r8v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v8 */
    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void t(@NotNull final MutableState<SportsHomeExerciseLoad> exerciseLoadCardState, @NotNull final Function0<Unit> onGuidGot, @Nullable Composer composer, final int i) {
        int i2;
        int i3;
        long sp;
        Function2<Composer, Integer, Unit> function2;
        String strStringResource;
        boolean z;
        Composer composer2;
        Intrinsics.checkNotNullParameter(exerciseLoadCardState, "exerciseLoadCardState");
        Intrinsics.checkNotNullParameter(onGuidGot, "onGuidGot");
        Composer composerStartRestartGroup = composer.startRestartGroup(2105478398);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(exerciseLoadCardState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onGuidGot) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2105478398, i2, -1, "com.heytap.sports.home.compose.ExerciseLoadItem (SportsHomeExerciseLoadCompose.kt:116)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.INSTANCE;
            if (objRememberedValue == companion.getEmpty()) {
                composerStartRestartGroup.updateRememberedValue(exerciseLoadCardState);
            }
            if (exerciseLoadCardState.getValue().getState() == -2) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.wzk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SportsHomeExerciseLoadComposeKt.u(exerciseLoadCardState, onGuidGot, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            int i4 = i2;
            Modifier modifierM201backgroundbw27NRU = BackgroundKt.m201backgroundbw27NRU(SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), Dp.m4370constructorimpl(Opcodes.IFLE)), ColorResources_androidKt.colorResource(R$color.sports_stat_card_bg, composerStartRestartGroup, 0), RoundedCornerShapeKt.m823RoundedCornerShape0680j_4(Dp.m4370constructorimpl(20)));
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            float f = 14;
            Modifier modifierM558paddingqDBjuR0$default = PaddingKt.m558paddingqDBjuR0$default(ClickableKt.m234clickableO2vRcR0$default(modifierM201backgroundbw27NRU, (MutableInteractionSource) objRememberedValue2, null, false, null, null, new Function0() { // from class: com.oplus.aiunit.vision.a0l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportsHomeExerciseLoadComposeKt.v(objectRef);
                }
            }, 28, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(f), 0.0f, 8, null);
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Arrangement.Vertical top = Arrangement.INSTANCE.getTop();
            Alignment.Companion companion3 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion4 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String strStringResource2 = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_card_title, composerStartRestartGroup, 0);
            long sp2 = TextUnitKt.getSp(14);
            int i5 = R$color.sports_color_black;
            boolean z2 = true;
            TextKt.m1514Text4IGK_g(strStringResource2, (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), sp2, (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ConfigPackage.FRAME_SIZE_4, 0, 130994);
            final Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalContext());
            Function2<Composer, Integer, Unit> function2B = zo3.a.b();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(410082997, true, new Function2() { // from class: com.oplus.aiunit.vision.b0l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsHomeExerciseLoadComposeKt.w(exerciseLoadCardState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            switch (exerciseLoadCardState.getValue().getState()) {
                case -1:
                    i3 = 0;
                    composerStartRestartGroup.startReplaceGroup(-1197110637);
                    String strStringResource3 = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_card_no_use_content, composerStartRestartGroup, 0);
                    sp = TextUnitKt.getSp(14);
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
                    if ((i4 & 112) != 32) {
                        z2 = false;
                    }
                    boolean z3 = z2 | zChangedInstance;
                    Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (!z3) {
                        T t = objRememberedValue3;
                        if (objRememberedValue3 == companion.getEmpty()) {
                            Function0 function0 = new Function0() { // from class: com.oplus.aiunit.vision.c0l
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SportsHomeExerciseLoadComposeKt.z(context, onGuidGot);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(function0);
                            t = function0;
                        }
                        objectRef.element = t;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit = Unit.INSTANCE;
                        function2 = function2B;
                        strStringResource = strStringResource3;
                        break;
                    }
                case 0:
                    z = false;
                    composerStartRestartGroup.startReplaceGroup(-1196823701);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_0, composerStartRestartGroup, 0);
                    sp = TextUnitKt.getSp(18);
                    boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context);
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        T t2 = objRememberedValue4;
                        if (objRememberedValue4 == companion.getEmpty()) {
                            Function0 function02 = new Function0() { // from class: com.oplus.aiunit.vision.d0l
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SportsHomeExerciseLoadComposeKt.A(context);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(function02);
                            t2 = function02;
                        }
                        objectRef.element = t2;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit2 = Unit.INSTANCE;
                        function2 = composableLambdaRememberComposableLambda;
                        i3 = z;
                        break;
                    }
                case 1:
                    z = false;
                    composerStartRestartGroup.startReplaceGroup(-1196557845);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_1, composerStartRestartGroup, 0);
                    sp = TextUnitKt.getSp(18);
                    boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(context);
                    Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance3) {
                        T t3 = objRememberedValue5;
                        if (objRememberedValue5 == companion.getEmpty()) {
                            Function0 function03 = new Function0() { // from class: com.oplus.aiunit.vision.mzk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SportsHomeExerciseLoadComposeKt.B(context);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(function03);
                            t3 = function03;
                        }
                        objectRef.element = t3;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit3 = Unit.INSTANCE;
                        function2 = composableLambdaRememberComposableLambda;
                        i3 = z;
                        break;
                    }
                case 2:
                    z = false;
                    composerStartRestartGroup.startReplaceGroup(-1196290997);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_2, composerStartRestartGroup, 0);
                    sp = TextUnitKt.getSp(18);
                    boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(context);
                    Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance4) {
                        T t4 = objRememberedValue6;
                        if (objRememberedValue6 == companion.getEmpty()) {
                            Function0 function04 = new Function0() { // from class: com.oplus.aiunit.vision.nzk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SportsHomeExerciseLoadComposeKt.C(context);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(function04);
                            t4 = function04;
                        }
                        objectRef.element = t4;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit4 = Unit.INSTANCE;
                        function2 = composableLambdaRememberComposableLambda;
                        i3 = z;
                        break;
                    }
                case 3:
                    z = false;
                    composerStartRestartGroup.startReplaceGroup(-1196024149);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_3, composerStartRestartGroup, 0);
                    sp = TextUnitKt.getSp(18);
                    boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(context);
                    Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance5) {
                        T t5 = objRememberedValue7;
                        if (objRememberedValue7 == companion.getEmpty()) {
                            Function0 function05 = new Function0() { // from class: com.oplus.aiunit.vision.ozk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SportsHomeExerciseLoadComposeKt.D(context);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(function05);
                            t5 = function05;
                        }
                        objectRef.element = t5;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit5 = Unit.INSTANCE;
                        function2 = composableLambdaRememberComposableLambda;
                        i3 = z;
                        break;
                    }
                case 4:
                    z = false;
                    composerStartRestartGroup.startReplaceGroup(-1195757301);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_4, composerStartRestartGroup, 0);
                    sp = TextUnitKt.getSp(18);
                    boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(context);
                    Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance6) {
                        T t6 = objRememberedValue8;
                        if (objRememberedValue8 == companion.getEmpty()) {
                            Function0 function06 = new Function0() { // from class: com.oplus.aiunit.vision.pzk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SportsHomeExerciseLoadComposeKt.E(context);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(function06);
                            t6 = function06;
                        }
                        objectRef.element = t6;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit6 = Unit.INSTANCE;
                        function2 = composableLambdaRememberComposableLambda;
                        i3 = z;
                        break;
                    }
                case 5:
                    z = false;
                    composerStartRestartGroup.startReplaceGroup(-1195490453);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_5, composerStartRestartGroup, 0);
                    sp = TextUnitKt.getSp(18);
                    boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(context);
                    Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance7) {
                        T t7 = objRememberedValue9;
                        if (objRememberedValue9 == companion.getEmpty()) {
                            Function0 function07 = new Function0() { // from class: com.oplus.aiunit.vision.qzk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SportsHomeExerciseLoadComposeKt.F(context);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(function07);
                            t7 = function07;
                        }
                        objectRef.element = t7;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit7 = Unit.INSTANCE;
                        function2 = composableLambdaRememberComposableLambda;
                        i3 = z;
                        break;
                    }
                case 6:
                    z = false;
                    composerStartRestartGroup.startReplaceGroup(-1195223605);
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_evaluate_6, composerStartRestartGroup, 0);
                    sp = TextUnitKt.getSp(18);
                    boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(context);
                    Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance8) {
                        T t8 = objRememberedValue10;
                        if (objRememberedValue10 == companion.getEmpty()) {
                            Function0 function08 = new Function0() { // from class: com.oplus.aiunit.vision.xzk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SportsHomeExerciseLoadComposeKt.G(context);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(function08);
                            t8 = function08;
                        }
                        objectRef.element = t8;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit8 = Unit.INSTANCE;
                        function2 = composableLambdaRememberComposableLambda;
                        i3 = z;
                        break;
                    }
                default:
                    composerStartRestartGroup.startReplaceGroup(-1194976225);
                    i3 = 0;
                    strStringResource = StringResources_androidKt.stringResource(R$string.sports_home_exercise_load_card_no_use_content, composerStartRestartGroup, 0);
                    sp = TextUnitKt.getSp(14);
                    boolean zChangedInstance9 = composerStartRestartGroup.changedInstance(context);
                    Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance9) {
                        T t9 = objRememberedValue11;
                        if (objRememberedValue11 == companion.getEmpty()) {
                            Function0 function09 = new Function0() { // from class: com.oplus.aiunit.vision.yzk
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return SportsHomeExerciseLoadComposeKt.H(context);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(function09);
                            t9 = function09;
                        }
                        objectRef.element = t9;
                        composerStartRestartGroup.endReplaceGroup();
                        Unit unit9 = Unit.INSTANCE;
                        function2 = function2B;
                        break;
                    }
            }
            long j = sp;
            Modifier modifierM558paddingqDBjuR0$default2 = PaddingKt.m558paddingqDBjuR0$default(companion2, 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null);
            composerStartRestartGroup.startReplaceableGroup(733328855);
            MeasurePolicy measurePolicyRememberBoxMeasurePolicy = BoxKt.rememberBoxMeasurePolicy(companion3.getTopStart(), i3, composerStartRestartGroup, i3);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, i3);
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = companion4.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifierM558paddingqDBjuR0$default2);
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM1583constructorimpl2 = Updater.m1583constructorimpl(composerStartRestartGroup);
            Updater.m1590setimpl(composerM1583constructorimpl2, measurePolicyRememberBoxMeasurePolicy, companion4.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl2, currentCompositionLocalMap2, companion4.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = companion4.getSetCompositeKeyHash();
            if (composerM1583constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composerM1583constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composerM1583constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, Integer.valueOf(i3));
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            TextKt.m1514Text4IGK_g(strStringResource, (Modifier) null, Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(i5, composerStartRestartGroup, i3), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), j, (FontStyle) null, new FontWeight(600), (FontFamily) FontFamily.INSTANCE.getSansSerif(), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 130962);
            Composer composer3 = composerStartRestartGroup;
            function2.invoke(composer3, Integer.valueOf(i3));
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            composer3.endNode();
            composer3.endReplaceableGroup();
            composer3.endReplaceableGroup();
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.zzk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SportsHomeExerciseLoadComposeKt.I(exerciseLoadCardState, onGuidGot, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit u(MutableState mutableState, Function0 function0, int i, Composer composer, int i2) {
        t(mutableState, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit v(Ref.ObjectRef objectRef) {
        Function0 function0 = (Function0) objectRef.element;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit w(final MutableState mutableState, Composer composer, int i) {
        Composer composer2 = composer;
        if ((i & 3) == 2 && composer2.getSkipping()) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(410082997, i, -1, "com.heytap.sports.home.compose.ExerciseLoadItem.<anonymous>.<anonymous> (SportsHomeExerciseLoadCompose.kt:180)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(45), 0.0f, 0.0f, 13, null), 0.0f, 1, null);
            composer2.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            composer2.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer2, 0);
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
            if (composer2.getApplier() == null) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor);
            } else {
                composer2.useNode();
            }
            Composer composerM1583constructorimpl = Updater.m1583constructorimpl(composer2);
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composer2)), composer2, 0);
            composer2.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            final long jColorResource = ColorResources_androidKt.colorResource(R$color.sports_home_exercise_load_icon_bg, composer2, 0);
            final float fM4370constructorimpl = Dp.m4370constructorimpl(43);
            Modifier modifierM589height3ABfNKs = SizeKt.m589height3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), fM4370constructorimpl);
            boolean zChanged = composer2.changed(jColorResource) | composer2.changed(mutableState);
            Object objRememberedValue = composer2.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                final int i2 = 7;
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.tzk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportsHomeExerciseLoadComposeKt.x(fM4370constructorimpl, jColorResource, mutableState, i2, (DrawScope) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            CanvasKt.Canvas(modifierM589height3ABfNKs, (Function1) objRememberedValue, composer2, 6);
            Long lastDateTime = ((SportsHomeExerciseLoad) mutableState.getValue()).getLastDateTime();
            String strD = lastDateTime != null ? z45.D(lastDateTime.longValue()) : null;
            if (strD == null || strD.length() == 0) {
                composer2.startReplaceGroup(1758363767);
            } else {
                composer2.startReplaceGroup(1768854322);
                TextKt.m1514Text4IGK_g(strD, PaddingKt.m558paddingqDBjuR0$default(companion, 0.0f, Dp.m4370constructorimpl(6), 0.0f, 0.0f, 13, null), Color.m2058copywmQWz5c$default(ColorResources_androidKt.colorResource(R$color.sports_color_black, composer2, 0), 0.54f, 0.0f, 0.0f, 0.0f, 14, null), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, wyk.c(0, 1, null), 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3120, 0, 130992);
                composer2 = composer;
            }
            composer2.endReplaceGroup();
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit x(float f, long j, MutableState mutableState, int i, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f2 = 2;
        float fMo305toPx0680j_4 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f2));
        int i2 = 3;
        float fMo305toPx0680j_42 = (Canvas.mo305toPx0680j_4(f) - (fMo305toPx0680j_4 * f2)) / 3;
        int i3 = 0;
        while (i3 < i2) {
            DrawScope.m2599drawRoundRectuAw5IA$default(Canvas, j, OffsetKt.Offset(0.0f, i3 * (fMo305toPx0680j_42 + fMo305toPx0680j_4)), androidx.compose.ui.geometry.SizeKt.Size(Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()), fMo305toPx0680j_42), CornerRadiusKt.CornerRadius$default(Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f2)), 0.0f, 2, null), null, 0.0f, null, 0, 240, null);
            i3++;
            f2 = f2;
            i2 = i2;
            fMo305toPx0680j_42 = fMo305toPx0680j_42;
        }
        float f3 = f2;
        List<Pair<Integer, Float>> list = ((SportsHomeExerciseLoad) mutableState.getValue()).getList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) ((Pair) obj).getSecond()).floatValue() > 0.0f) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            float fMo305toPx0680j_43 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(4));
            float fMo305toPx0680j_44 = Canvas.mo305toPx0680j_4(Dp.m4370constructorimpl(f3));
            float f4 = fMo305toPx0680j_43 - fMo305toPx0680j_44;
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            float fFloatValue = ((Number) ((Pair) it.next()).getSecond()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, ((Number) ((Pair) it.next()).getSecond()).floatValue());
            }
            float fCoerceAtLeast = RangesKt.coerceAtLeast(fFloatValue, 100.0f);
            float fM1887getWidthimpl = Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()) / i;
            float f5 = fM1887getWidthimpl / f3;
            float fM1884getHeightimpl = Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) - (2.0f * fMo305toPx0680j_43);
            float fM1884getHeightimpl2 = Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc()) - fMo305toPx0680j_43;
            long jColor = ColorKt.Color(4280804712L);
            Path Path = AndroidPath_androidKt.Path();
            Path Path2 = AndroidPath_androidKt.Path();
            Path Path3 = AndroidPath_androidKt.Path();
            Function2 function2 = new Function2() { // from class: com.oplus.aiunit.vision.uzk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return SportsHomeExerciseLoadComposeKt.y(((Float) obj2).floatValue(), (Offset) obj3);
                }
            };
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = size;
                float f6 = fCoerceAtLeast;
                long jOffset = OffsetKt.Offset(f5 + (((Number) ((Pair) arrayList.get(i4)).getFirst()).floatValue() * fM1887getWidthimpl), fM1884getHeightimpl2 - ((((Number) ((Pair) arrayList.get(i4)).getSecond()).floatValue() * fM1884getHeightimpl) / fCoerceAtLeast));
                Path.addOval((Rect) function2.invoke(Float.valueOf(fMo305toPx0680j_43), Offset.m1807boximpl(jOffset)));
                Path2.addOval((Rect) function2.invoke(Float.valueOf(fMo305toPx0680j_44), Offset.m1807boximpl(jOffset)));
                if (i4 == 0 || ((Number) ((Pair) arrayList.get(i4)).getFirst()).intValue() - ((Number) ((Pair) arrayList.get(i4 - 1)).getFirst()).intValue() != 1) {
                    Path3.moveTo(Offset.m1818getXimpl(jOffset), Offset.m1819getYimpl(jOffset));
                } else {
                    Path3.lineTo(Offset.m1818getXimpl(jOffset), Offset.m1819getYimpl(jOffset));
                }
                i4++;
                size = i5;
                fCoerceAtLeast = f6;
            }
            Path Path4 = AndroidPath_androidKt.Path();
            Path4.addRect(new Rect(0.0f, 0.0f, Size.m1887getWidthimpl(Canvas.mo2602getSizeNHjbRc()), Size.m1884getHeightimpl(Canvas.mo2602getSizeNHjbRc())));
            PathOperation.Companion companion = PathOperation.INSTANCE;
            Path4.mo1951opN5in7k0(Path4, Path, companion.m2349getDifferenceb3I0S0c());
            int iM2048getIntersectrtfAjoo = ClipOp.INSTANCE.m2048getIntersectrtfAjoo();
            DrawContext drawContext = Canvas.getDrawContext();
            long jMo2527getSizeNHjbRc = drawContext.mo2527getSizeNHjbRc();
            drawContext.getCanvas().save();
            drawContext.getTransform().mo2529clipPathmtrdDE(Path4, iM2048getIntersectrtfAjoo);
            DrawScope.m2593drawPathLG529CI$default(Canvas, Path3, jColor, 1.0f, new Stroke(f4, 0.0f, 0, 0, null, 30, null), null, 0, 48, null);
            drawContext.getCanvas().restore();
            drawContext.mo2528setSizeuvyYCjk(jMo2527getSizeNHjbRc);
            Path.mo1951opN5in7k0(Path, Path2, companion.m2349getDifferenceb3I0S0c());
            DrawScope.m2593drawPathLG529CI$default(Canvas, Path, jColor, 0.0f, null, null, 0, 60, null);
        }
        return Unit.INSTANCE;
    }

    public static final Rect y(float f, Offset offset) {
        return new Rect(Offset.m1818getXimpl(offset.getPackedValue()) - f, Offset.m1819getYimpl(offset.getPackedValue()) - f, Offset.m1818getXimpl(offset.getPackedValue()) + f, Offset.m1819getYimpl(offset.getPackedValue()) + f);
    }

    public static final Unit z(Context context, Function0 function0) {
        O(context, function0);
        return Unit.INSTANCE;
    }
}
