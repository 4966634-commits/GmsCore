package com.oplus.aiunit.vision;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.TextFieldColors;
import androidx.compose.material.TextFieldKt;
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
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.RendererCapabilities;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.protocol.file.FileProto$Language;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0012\u001a\u00020\u00062\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0018\u0010\u0019R!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001b0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u001b0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u001b0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001e\u00106\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00069²\u0006\u000e\u00107\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00108\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/oplus/aiunit/vision/z5n;", "Lcom/oplus/aiunit/vision/o7a;", "<init>", "()V", "Landroid/widget/FrameLayout;", "frameLayout", "", "Y", "(Landroid/widget/FrameLayout;)V", "", "n", "()Z", "Landroidx/lifecycle/MutableLiveData;", "liveData", "", "byte", "", "delaySecond", "z", "(Landroidx/lifecycle/MutableLiveData;[BI)V", "Ljava/io/File;", "screenShotFile", "y", "(Ljava/io/File;)V", "J", "(Landroidx/compose/runtime/Composer;I)V", "", "", "Lkotlin/Lazy;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()Ljava/util/List;", "languages", "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/util/List;", "takingShotLanguages", "B", "Ljava/lang/String;", "takingLanguage", "C", "savePath", "Landroidx/compose/runtime/MutableState;", "D", "Landroidx/compose/runtime/MutableState;", "entryNum", ExifInterface.LONGITUDE_EAST, "delaySec", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", UserInfo.SEX_FEMALE, "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "selectedLanguages", "Lkotlin/Function0;", "G", "Lkotlin/jvm/functions/Function0;", "doScreenShotAction", "show", "delaySecd", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTestScreenShoutRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TestScreenShoutRepository.kt\ncom/heytap/health/settings/watch/screenshot/TestScreenShoutRepository\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,275:1\n154#2:276\n154#2:342\n74#3,6:277\n80#3:311\n84#3:353\n78#4,11:283\n91#4:352\n456#5,8:294\n464#5,3:308\n467#5,3:349\n3737#6,6:302\n1225#7,6:312\n1225#7,6:318\n1225#7,6:324\n1225#7,6:330\n1225#7,6:336\n1225#7,6:343\n81#8:354\n107#8,2:355\n81#8:357\n107#8,2:358\n*S KotlinDebug\n*F\n+ 1 TestScreenShoutRepository.kt\ncom/heytap/health/settings/watch/screenshot/TestScreenShoutRepository\n*L\n136#1:276\n172#1:342\n133#1:277,6\n133#1:311\n133#1:353\n133#1:283,11\n133#1:352\n133#1:294,8\n133#1:308,3\n133#1:349,3\n133#1:302,6\n138#1:312,6\n140#1:318,6\n142#1:324,6\n151#1:330,6\n165#1:336,6\n175#1:343,6\n138#1:354\n138#1:355,2\n140#1:357\n140#1:358,2\n*E\n"})
/* loaded from: classes11.dex */
public final class z5n extends o7a {

    /* renamed from: B, reason: from kotlin metadata */
    @Nullable
    public static String takingLanguage;

    /* renamed from: G, reason: from kotlin metadata */
    @Nullable
    public static Function0<Unit> doScreenShotAction;

    @NotNull
    public static final z5n y = new z5n();

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final Lazy languages = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.s5n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return z5n.W();
        }
    });

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<String> takingShotLanguages = new ArrayList();

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final String savePath = jf8.a().getPackageName() + "/screenshots";

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final MutableState<String> entryNum = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final MutableState<String> delaySec = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("1", null, 2, null);

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final SnapshotStateList<String> selectedLanguages = SnapshotStateKt.mutableStateListOf();
    public static final int H = 8;

    public static final Unit K(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        R(mutableState, it);
        return Unit.INSTANCE;
    }

    public static final Unit L(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        P(mutableState, it);
        return Unit.INSTANCE;
    }

    public static final Unit M() {
        SnapshotStateList<String> snapshotStateList = selectedLanguages;
        int size = snapshotStateList.size();
        z5n z5nVar = y;
        if (size == z5nVar.V().size()) {
            snapshotStateList.clear();
        } else {
            snapshotStateList.addAll(CollectionsKt.minus((Iterable) z5nVar.V(), (Iterable) snapshotStateList));
        }
        return Unit.INSTANCE;
    }

    public static final Unit N(LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.items$default(LazyColumn, y.V().size(), null, null, mp3.a.h(), 6, null);
        return Unit.INSTANCE;
    }

    public static final String O(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    public static final void P(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    public static final String Q(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    public static final void R(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    public static final Unit S(z5n z5nVar, int i, Composer composer, int i2) {
        z5nVar.J(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List W() {
        File file = new File(jf8.a().getCacheDir(), "auto_language.txt");
        if (file.exists()) {
            f2b.o(y.getTAG(), "TestScreenShoutRepository language has config file");
            try {
                Result.Companion companion = Result.INSTANCE;
                return FilesKt.readLines$default(file, null, 1, null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(Result.m4889constructorimpl(ResultKt.createFailure(th)));
                if (thM4892exceptionOrNullimpl != null) {
                    f2b.g(y.getTAG(), "Read language fail:" + thM4892exceptionOrNullimpl);
                }
            }
        }
        return CollectionsKt.listOf((Object[]) new String[]{"zh-CN", "zh-TW", "en-US", "zh-HK", "id-ID", "th-TH", "vi-VN", "ru-RU", "tr-TR", "it-IT", "fr-FR", "es-ES", "nl-NL", "de-DE", "ja-JP", "pt-PT", "pl-PL", "hi-IN", "en-GB", "ms-MY", "es-US", "fi-FI", "sv-SE", "uk-UA", "ro-RO", "el-GR", "da-DK", "cs-CZ", "sk-SK", "en-NZ", "en-AU", "hu-HU", "iw-IL", "es-MX", "pt-BR", "ne-NP", "my-MM", "bn-BD", "hr-HR", "fil-PH"});
    }

    public static final Unit X(MutableLiveData mutableLiveData) throws NumberFormatException {
        takingLanguage = takingShotLanguages.remove(0);
        z5n z5nVar = y;
        f2b.o(z5nVar.getTAG(), "start to screen shot for language:" + takingLanguage);
        int i = Integer.parseInt(delaySec.getValue());
        super.z(mutableLiveData, FileProto$Language.newBuilder().setLanguage(takingLanguage).setDelaySec(i).build().toByteArray(), i);
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public final void J(Composer composer, final int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1292048187);
        if ((i & 1) == 0 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1292048187, i, -1, "com.heytap.health.settings.watch.screenshot.TestScreenShoutRepository.TestContent (TestScreenShoutRepository.kt:131)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            float f = 16;
            Modifier modifierM557paddingqDBjuR0 = PaddingKt.m557paddingqDBjuR0(SizeKt.fillMaxSize$default(companion, 0.0f, 1, null), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(83), Dp.m4370constructorimpl(f), Dp.m4370constructorimpl(130));
            composerStartRestartGroup.startReplaceableGroup(-483455358);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            composerStartRestartGroup.startReplaceableGroup(-1323940314);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            ComposeUiNode.Companion companion2 = ComposeUiNode.INSTANCE;
            Function0<ComposeUiNode> constructor = companion2.getConstructor();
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
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion3 = Composer.INSTANCE;
            if (objRememberedValue == companion3.getEmpty()) {
                objRememberedValue = entryNum;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion3.getEmpty()) {
                objRememberedValue2 = delaySec;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            String strQ = Q(mutableState2);
            KeyboardType.Companion companion4 = KeyboardType.INSTANCE;
            int iM4098getNumberPjHm6EE = companion4.m4098getNumberPjHm6EE();
            ImeAction.Companion companion5 = ImeAction.INSTANCE;
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, false, iM4098getNumberPjHm6EE, companion5.m4048getDoneeUduSuo(), null, 19, null);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion3.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.u5n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return z5n.K(mutableState2, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mp3 mp3Var = mp3.a;
            TextFieldKt.TextField(strQ, (Function1<? super String, Unit>) objRememberedValue3, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) mp3Var.j(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 12583344, RendererCapabilities.DECODER_SUPPORT_MASK, 1044344);
            String strO = O(mutableState);
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, false, companion4.m4098getNumberPjHm6EE(), companion5.m4048getDoneeUduSuo(), null, 19, null);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion3.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.oplus.aiunit.vision.v5n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return z5n.L(mutableState, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            TextFieldKt.TextField(strO, (Function1<? super String, Unit>) objRememberedValue4, modifierFillMaxWidth$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) mp3Var.g(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions2, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 12583344, RendererCapabilities.DECODER_SUPPORT_MASK, 1044344);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == companion3.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.oplus.aiunit.vision.w5n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return z5n.M();
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            TextKt.m1514Text4IGK_g("选择你要截图的语言", PaddingKt.m558paddingqDBjuR0$default(ClickableKt.m236clickableXHw0xAI$default(modifierFillMaxWidth$default3, false, null, null, (Function0) objRememberedValue5, 7, null), 0.0f, Dp.m4370constructorimpl(f), 0.0f, Dp.m4370constructorimpl(8), 5, null), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composerStartRestartGroup, 6, 0, 131068);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == companion3.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.oplus.aiunit.vision.x5n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return z5n.N((LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            LazyDslKt.LazyColumn(null, null, null, false, null, null, null, false, (Function1) objRememberedValue6, composerStartRestartGroup, 100663296, 255);
            composer2 = composerStartRestartGroup;
            composer2.endReplaceableGroup();
            composer2.endNode();
            composer2.endReplaceableGroup();
            composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.oplus.aiunit.vision.y5n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return z5n.S(this.i, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final List<String> V() {
        return (List) languages.getValue();
    }

    public final void Y(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        Context context = frameLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setContent(mp3.a.i());
        frameLayout.addView(composeView, -1, -1);
    }

    @Override // com.oplus.aiunit.vision.o7a
    /* renamed from: n */
    public boolean getIsTakingScreenshot() {
        return !takingShotLanguages.isEmpty();
    }

    @Override // com.oplus.aiunit.vision.o7a
    public void y(@NotNull File screenShotFile) {
        Intrinsics.checkNotNullParameter(screenShotFile, "screenShotFile");
        String value = entryNum.getValue();
        String str = ((Object) value) + "_" + takingLanguage + ".png";
        Context contextA = jf8.a();
        Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
        xs.d.a(screenShotFile, contextA, str, savePath + "/" + takingLanguage);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" 保存成功");
        xt7.m(sb.toString());
        if (takingShotLanguages.isEmpty()) {
            MutableLiveData<Boolean> mutableLiveDataP = p();
            if (mutableLiveDataP != null) {
                mutableLiveDataP.postValue(Boolean.TRUE);
                return;
            }
            return;
        }
        Function0<Unit> function0 = doScreenShotAction;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.oplus.aiunit.vision.o7a
    public void z(@NotNull final MutableLiveData<Boolean> liveData, @Nullable byte[] bArr, int delaySecond) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        if (t8n.b(entryNum.getValue())) {
            xt7.m("请输入词条ID。。");
            MutableLiveData<Boolean> mutableLiveDataP = p();
            if (mutableLiveDataP != null) {
                mutableLiveDataP.postValue(Boolean.FALSE);
                return;
            }
            return;
        }
        if (delaySec.getValue().length() == 0) {
            xt7.m("请输入延迟时间。。");
            MutableLiveData<Boolean> mutableLiveDataP2 = p();
            if (mutableLiveDataP2 != null) {
                mutableLiveDataP2.postValue(Boolean.FALSE);
                return;
            }
            return;
        }
        SnapshotStateList<String> snapshotStateList = selectedLanguages;
        if (snapshotStateList.isEmpty()) {
            xt7.m("请选择要截图的语言。。");
            MutableLiveData<Boolean> mutableLiveDataP3 = p();
            if (mutableLiveDataP3 != null) {
                mutableLiveDataP3.postValue(Boolean.FALSE);
                return;
            }
            return;
        }
        List<String> list = takingShotLanguages;
        if (list.isEmpty()) {
            list.addAll(snapshotStateList.toList());
            Function0<Unit> function0 = new Function0() { // from class: com.oplus.aiunit.vision.t5n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return z5n.X(liveData);
                }
            };
            doScreenShotAction = function0;
            function0.invoke();
            return;
        }
        xt7.m("截图任务还在进行中。。");
        MutableLiveData<Boolean> mutableLiveDataP4 = p();
        if (mutableLiveDataP4 != null) {
            mutableLiveDataP4.postValue(Boolean.FALSE);
        }
    }
}
