package com.heytap.health.sleep.description;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import androidx.activity.compose.ComponentActivityKt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.AndroidTypeface_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.R$anim;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.health_base.R$color;
import com.heytap.health.sleep.R$string;
import com.heytap.health.sleep.description.SleepCountDescriptionActivity;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.vision.b5c;
import com.oplus.aiunit.vision.dv0;
import com.oplus.aiunit.vision.pt8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/sleep/description/SleepCountDescriptionActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "", "<init>", "()V", "", "xa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "finish", "", "allowViewSizeControl", "()Z", "Landroidx/appcompat/app/AppCompatActivity;", "attachedActivity", "sa", "(Landroidx/appcompat/app/AppCompatActivity;Landroidx/compose/runtime/Composer;I)V", "va", "", "Lcom/oplus/aiunit/vision/b5c;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/List;", "messageList", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepCountDescriptionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepCountDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepCountDescriptionActivity\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,289:1\n154#2:290\n154#2:291\n154#2:292\n154#2:293\n154#2:294\n154#2:295\n154#2:296\n154#2:297\n154#2:298\n154#2:299\n154#2:300\n154#2:301\n154#2:302\n154#2:303\n154#2:304\n154#2:305\n154#2:306\n154#2:307\n154#2:308\n154#2:309\n154#2:310\n154#2:311\n154#2:312\n154#2:313\n154#2:314\n154#2:315\n154#2:316\n154#2:317\n154#2:359\n154#2:360\n154#2:361\n154#2:362\n73#3,7:318\n80#3:353\n84#3:358\n74#3,6:363\n80#3:397\n84#3:404\n78#4,11:325\n91#4:357\n78#4,11:369\n91#4:403\n456#5,8:336\n464#5,3:350\n467#5,3:354\n456#5,8:380\n464#5,3:394\n467#5,3:400\n3737#6,6:344\n3737#6,6:388\n1869#7,2:398\n*S KotlinDebug\n*F\n+ 1 SleepCountDescriptionActivity.kt\ncom/heytap/health/sleep/description/SleepCountDescriptionActivity\n*L\n54#1:290\n61#1:291\n68#1:292\n75#1:293\n82#1:294\n89#1:295\n96#1:296\n103#1:297\n111#1:298\n119#1:299\n126#1:300\n134#1:301\n141#1:302\n149#1:303\n157#1:304\n164#1:305\n172#1:306\n179#1:307\n187#1:308\n194#1:309\n201#1:310\n209#1:311\n216#1:312\n223#1:313\n231#1:314\n238#1:315\n246#1:316\n253#1:317\n278#1:359\n279#1:360\n280#1:361\n281#1:362\n267#1:318,7\n267#1:353\n267#1:358\n278#1:363,6\n278#1:397\n278#1:404\n267#1:325,11\n267#1:357\n278#1:369,11\n278#1:403\n267#1:336,8\n267#1:350,3\n267#1:354,3\n278#1:380,8\n278#1:394,3\n278#1:400,3\n267#1:344,6\n278#1:388,6\n283#1:398,2\n*E\n"})
/* loaded from: classes11.dex */
public final class SleepCountDescriptionActivity extends BaseActivity {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<b5c> messageList = new ArrayList();

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit ta(SleepCountDescriptionActivity sleepCountDescriptionActivity, AppCompatActivity appCompatActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2027405967, i, -1, "com.heytap.health.sleep.description.SleepCountDescriptionActivity.ContentView.<anonymous>.<anonymous> (SleepCountDescriptionActivity.kt:270)");
            }
            sleepCountDescriptionActivity.va(appCompatActivity, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit ua(SleepCountDescriptionActivity sleepCountDescriptionActivity, AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        sleepCountDescriptionActivity.sa(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final Unit wa(SleepCountDescriptionActivity sleepCountDescriptionActivity, AppCompatActivity appCompatActivity, int i, Composer composer, int i2) {
        sleepCountDescriptionActivity.va(appCompatActivity, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private final void xa() {
        this.messageList.clear();
        List<b5c> list = this.messageList;
        String string = getString(R$string.health_sleep_count_description_desc1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        long sp = TextUnitKt.getSp(14);
        Resources resources = getResources();
        int i = R$color.health_base_black_55alpha;
        list.add(new b5c(string, sp, 0.0f, ColorKt.Color(resources.getColor(i, getTheme())), null, 20, null));
        List<b5c> list2 = this.messageList;
        String string2 = getString(R$string.health_sleep_count_description_desc2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        long sp2 = TextUnitKt.getSp(16);
        Resources resources2 = getResources();
        int i2 = R$color.health_base_black;
        long jColor = ColorKt.Color(resources2.getColor(i2, getTheme()));
        Typeface typefaceCreate = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate, "create(...)");
        list2.add(new b5c(string2, sp2, Dp.m4370constructorimpl(20), jColor, AndroidTypeface_androidKt.FontFamily(typefaceCreate), null));
        List<b5c> list3 = this.messageList;
        String string3 = getString(R$string.health_sleep_count_description_desc3);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        float f = 8;
        list3.add(new b5c(string3, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list4 = this.messageList;
        String string4 = getString(R$string.health_sleep_count_description_desc4);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        float f2 = 12;
        list4.add(new b5c(string4, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f2), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list5 = this.messageList;
        String string5 = getString(R$string.health_sleep_count_description_desc5);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        list5.add(new b5c(string5, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f2), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list6 = this.messageList;
        String string6 = getString(R$string.health_sleep_count_description_desc6);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        list6.add(new b5c(string6, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f2), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list7 = this.messageList;
        String string7 = getString(R$string.health_sleep_count_description_desc6_1);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        list7.add(new b5c(string7, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f2), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list8 = this.messageList;
        String string8 = getString(R$string.health_sleep_count_description_desc7_1);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        list8.add(new b5c(string8, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f2), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list9 = this.messageList;
        String string9 = getString(R$string.health_sleep_count_description_desc8_1);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        list9.add(new b5c(string9, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f2), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list10 = this.messageList;
        String string10 = getString(R$string.health_sleep_count_description_desc9);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        long sp3 = TextUnitKt.getSp(16);
        long jColor2 = ColorKt.Color(getResources().getColor(i2, getTheme()));
        Typeface typefaceCreate2 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate2, "create(...)");
        FontFamily FontFamily = AndroidTypeface_androidKt.FontFamily(typefaceCreate2);
        float f3 = 30;
        list10.add(new b5c(string10, sp3, Dp.m4370constructorimpl(f3), jColor2, FontFamily, null));
        List<b5c> list11 = this.messageList;
        String string11 = getString(R$string.health_sleep_count_description_desc10);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        long sp4 = TextUnitKt.getSp(14);
        long jColor3 = ColorKt.Color(getResources().getColor(i2, getTheme()));
        Typeface typefaceCreate3 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate3, "create(...)");
        list11.add(new b5c(string11, sp4, Dp.m4370constructorimpl(f), jColor3, AndroidTypeface_androidKt.FontFamily(typefaceCreate3), null));
        List<b5c> list12 = this.messageList;
        String string12 = getString(R$string.health_sleep_count_description_desc11);
        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
        list12.add(new b5c(string12, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list13 = this.messageList;
        String string13 = getString(R$string.health_sleep_count_description_desc12);
        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
        long sp5 = TextUnitKt.getSp(14);
        long jColor4 = ColorKt.Color(getResources().getColor(i2, getTheme()));
        Typeface typefaceCreate4 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate4, "create(...)");
        list13.add(new b5c(string13, sp5, Dp.m4370constructorimpl(f), jColor4, AndroidTypeface_androidKt.FontFamily(typefaceCreate4), null));
        List<b5c> list14 = this.messageList;
        String string14 = getString(R$string.health_sleep_count_description_desc13);
        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
        list14.add(new b5c(string14, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list15 = this.messageList;
        String string15 = getString(R$string.health_sleep_count_description_desc14);
        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
        long sp6 = TextUnitKt.getSp(16);
        long jColor5 = ColorKt.Color(getResources().getColor(i2, getTheme()));
        Typeface typefaceCreate5 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate5, "create(...)");
        list15.add(new b5c(string15, sp6, Dp.m4370constructorimpl(f3), jColor5, AndroidTypeface_androidKt.FontFamily(typefaceCreate5), null));
        List<b5c> list16 = this.messageList;
        String string16 = getString(R$string.health_sleep_count_description_desc15);
        Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
        long sp7 = TextUnitKt.getSp(14);
        long jColor6 = ColorKt.Color(getResources().getColor(i2, getTheme()));
        Typeface typefaceCreate6 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate6, "create(...)");
        list16.add(new b5c(string16, sp7, Dp.m4370constructorimpl(f), jColor6, AndroidTypeface_androidKt.FontFamily(typefaceCreate6), null));
        List<b5c> list17 = this.messageList;
        String string17 = getString(R$string.health_sleep_count_description_desc16);
        Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
        list17.add(new b5c(string17, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list18 = this.messageList;
        String string18 = getString(R$string.health_sleep_count_description_desc17);
        Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
        long sp8 = TextUnitKt.getSp(14);
        long jColor7 = ColorKt.Color(getResources().getColor(i2, getTheme()));
        Typeface typefaceCreate7 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate7, "create(...)");
        list18.add(new b5c(string18, sp8, Dp.m4370constructorimpl(f), jColor7, AndroidTypeface_androidKt.FontFamily(typefaceCreate7), null));
        List<b5c> list19 = this.messageList;
        String string19 = getString(R$string.health_sleep_count_description_desc18);
        Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
        list19.add(new b5c(string19, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list20 = this.messageList;
        String string20 = getString(R$string.health_sleep_count_description_desc19);
        Intrinsics.checkNotNullExpressionValue(string20, "getString(...)");
        long sp9 = TextUnitKt.getSp(16);
        long jColor8 = ColorKt.Color(getResources().getColor(i2, getTheme()));
        Typeface typefaceCreate8 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate8, "create(...)");
        list20.add(new b5c(string20, sp9, Dp.m4370constructorimpl(f3), jColor8, AndroidTypeface_androidKt.FontFamily(typefaceCreate8), null));
        List<b5c> list21 = this.messageList;
        String string21 = getString(R$string.health_sleep_count_description_desc20);
        Intrinsics.checkNotNullExpressionValue(string21, "getString(...)");
        list21.add(new b5c(string21, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list22 = this.messageList;
        String string22 = getString(R$string.health_sleep_count_description_desc21);
        Intrinsics.checkNotNullExpressionValue(string22, "getString(...)");
        list22.add(new b5c(string22, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f2), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list23 = this.messageList;
        String string23 = getString(R$string.health_sleep_count_description_desc22);
        Intrinsics.checkNotNullExpressionValue(string23, "getString(...)");
        long sp10 = TextUnitKt.getSp(16);
        long jColor9 = ColorKt.Color(getResources().getColor(i2, getTheme()));
        Typeface typefaceCreate9 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate9, "create(...)");
        list23.add(new b5c(string23, sp10, Dp.m4370constructorimpl(f3), jColor9, AndroidTypeface_androidKt.FontFamily(typefaceCreate9), null));
        List<b5c> list24 = this.messageList;
        String string24 = getString(R$string.health_sleep_count_description_desc23);
        Intrinsics.checkNotNullExpressionValue(string24, "getString(...)");
        list24.add(new b5c(string24, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list25 = this.messageList;
        String string25 = getString(R$string.health_sleep_count_description_desc24);
        Intrinsics.checkNotNullExpressionValue(string25, "getString(...)");
        list25.add(new b5c(string25, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f2), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list26 = this.messageList;
        String string26 = getString(R$string.health_sleep_count_description_desc25);
        Intrinsics.checkNotNullExpressionValue(string26, "getString(...)");
        long sp11 = TextUnitKt.getSp(16);
        long jColor10 = ColorKt.Color(getResources().getColor(i2, getTheme()));
        Typeface typefaceCreate10 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate10, "create(...)");
        list26.add(new b5c(string26, sp11, Dp.m4370constructorimpl(f3), jColor10, AndroidTypeface_androidKt.FontFamily(typefaceCreate10), null));
        List<b5c> list27 = this.messageList;
        String string27 = getString(R$string.health_sleep_count_description_desc26);
        Intrinsics.checkNotNullExpressionValue(string27, "getString(...)");
        list27.add(new b5c(string27, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
        List<b5c> list28 = this.messageList;
        String string28 = getString(R$string.health_sleep_count_description_desc27);
        Intrinsics.checkNotNullExpressionValue(string28, "getString(...)");
        long sp12 = TextUnitKt.getSp(16);
        long jColor11 = ColorKt.Color(getResources().getColor(i2, getTheme()));
        Typeface typefaceCreate11 = Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0);
        Intrinsics.checkNotNullExpressionValue(typefaceCreate11, "create(...)");
        list28.add(new b5c(string28, sp12, Dp.m4370constructorimpl(f3), jColor11, AndroidTypeface_androidKt.FontFamily(typefaceCreate11), null));
        List<b5c> list29 = this.messageList;
        String string29 = getString(R$string.health_sleep_count_description_desc29_v2);
        Intrinsics.checkNotNullExpressionValue(string29, "getString(...)");
        list29.add(new b5c(string29, TextUnitKt.getSp(14), Dp.m4370constructorimpl(f), ColorKt.Color(getResources().getColor(i, getTheme())), null, 16, null));
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit ya(SleepCountDescriptionActivity sleepCountDescriptionActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1727723033, i, -1, "com.heytap.health.sleep.description.SleepCountDescriptionActivity.onCreate.<anonymous> (SleepCountDescriptionActivity.kt:35)");
            }
            sleepCountDescriptionActivity.sa(sleepCountDescriptionActivity, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseViewSizeControl
    public boolean allowViewSizeControl() {
        return false;
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R$anim.lib_base_top_to_bottom_in, R$anim.lib_base_top_to_bottom_out);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        overridePendingTransition(R$anim.lib_base_bottom_to_top_in, R$anim.lib_base_bottom_to_top_out);
        super.onCreate(savedInstanceState);
        xa();
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1727723033, true, new Function2() { // from class: com.oplus.aiunit.vision.pwi
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SleepCountDescriptionActivity.ya(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void sa(@NotNull final AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        int i2;
        final AppCompatActivity appCompatActivity;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1987311515);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(attachedActivity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            appCompatActivity = attachedActivity;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1987311515, i2, -1, "com.heytap.health.sleep.description.SleepCountDescriptionActivity.ContentView (SleepCountDescriptionActivity.kt:265)");
            }
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(companion);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion2.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion2.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion2.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            String string = attachedActivity.getString(R$string.health_sleep_description_title3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pt8.n(attachedActivity, true, string, composerStartRestartGroup, (i2 & 14) | 48);
            appCompatActivity = attachedActivity;
            pt8.i(null, appCompatActivity, ComposableLambdaKt.rememberComposableLambda(2027405967, true, new Function2() { // from class: com.oplus.aiunit.vision.qwi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepCountDescriptionActivity.ta(this.i, attachedActivity, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 << 3) & 112) | RendererCapabilities.DECODER_SUPPORT_MASK, 1);
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.rwi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepCountDescriptionActivity.ua(this.i, appCompatActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void va(@NotNull final AppCompatActivity attachedActivity, @Nullable Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(attachedActivity, "attachedActivity");
        Composer composerStartRestartGroup = composer.startRestartGroup(-597006105);
        if ((i & 48) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 17) == 16 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-597006105, i2, -1, "com.heytap.health.sleep.description.SleepCountDescriptionActivity.Description (SleepCountDescriptionActivity.kt:276)");
            }
            float f = 24;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(dv0.c(Modifier.INSTANCE), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(20), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(40));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifierM557paddingqDBjuR0);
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
            Updater.m1590setimpl(composerM1583constructorimpl, measurePolicyColumnMeasurePolicy, companion.getSetMeasurePolicy());
            Updater.m1590setimpl(composerM1583constructorimpl, currentCompositionLocalMap, companion.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = companion.getSetCompositeKeyHash();
            if (composerM1583constructorimpl.getInserting() || !Intrinsics.areEqual(composerM1583constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composerM1583constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composerM1583constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m1574boximpl(SkippableUpdater.m1575constructorimpl(composerStartRestartGroup)), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerStartRestartGroup.startReplaceGroup(1273504782);
            Iterator<T> it = this.messageList.iterator();
            while (it.hasNext()) {
                pt8.r((b5c) it.next(), composerStartRestartGroup, b5c.f);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endReplaceableGroup();
            composerStartRestartGroup.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.swi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SleepCountDescriptionActivity.wa(this.i, attachedActivity, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
